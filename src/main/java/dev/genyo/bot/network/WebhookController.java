package dev.genyo.bot.network;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.genyo.bot.Main;
import dev.genyo.bot.utils.Utils;
import io.github.cdimascio.dotenv.Dotenv;
import net.dv8tion.jda.api.components.MessageTopLevelComponent;
import net.dv8tion.jda.api.components.actionrow.ActionRow;
import net.dv8tion.jda.api.components.buttons.Button;
import net.dv8tion.jda.api.components.buttons.ButtonStyle;
import net.dv8tion.jda.api.components.container.Container;
import net.dv8tion.jda.api.components.section.Section;
import net.dv8tion.jda.api.components.separator.Separator;
import net.dv8tion.jda.api.components.textdisplay.TextDisplay;
import net.dv8tion.jda.api.components.thumbnail.Thumbnail;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.utils.TimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static dev.genyo.bot.Main.LOG;

@RestController
@RequestMapping("/webhooks")
public class WebhookController {

    private final String webhookSecret = Dotenv.load().get("WEBHOOK_SECRET");
    private final ObjectMapper objectMapper = new ObjectMapper();

    @PostMapping("/github")
    public ResponseEntity<String> handleWebhook(
            @RequestBody String payload,
            @RequestHeader("X-Hub-Signature-256") String signature,
            @RequestHeader("X-GitHub-Event") String eventType,
            @RequestHeader("X-GitHub-Delivery") String deliveryId
    ) {
        if (!Main.CONFIG.toggled) return ResponseEntity.ok("The bot is turned off.");

        LOG.info("Received webhook: {} - {}", eventType, deliveryId);

        // verify the signature
        if (!isValidSignature(payload, signature)) {
            LOG.warn("Invalid signature for webhook {}", deliveryId);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid signature");
        }

        if (eventType.equals("release")) {
            new Thread(() -> processWebhook(payload)).start();
        } else {
            LOG.info("Ignoring event type: {}", eventType);
        }

        return ResponseEntity.ok("Received webhook");
    }

    private boolean isValidSignature(String payload, String signHeader) {
        try {
            String expected = "sha256=" + hmacSha256Hex(payload, webhookSecret);
            return MessageDigest.isEqual(
                    expected.getBytes(StandardCharsets.UTF_8),
                    signHeader.getBytes(StandardCharsets.UTF_8)
            );
        } catch (Exception e) {
            LOG.error("Error validating signature", e);
            return false;
        }
    }

    /**
     * helper from ai
     *
     * @param data
     * @param key
     * @return
     * @throws Exception
     */
    private String hmacSha256Hex(String data, String key) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
        byte[] hash = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        for (byte b : hash) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    private void processWebhook(String payload) {
        try {
            JsonNode root = objectMapper.readTree(payload);
            String action = root.get("action").asText();

            if (!action.equals("published")) return;

            JsonNode release = root.get("release");

            // to verify if it's the same as the latest
            String tag = release.get("tag_name").asText();
            Main.LOG.info("Tag from webhook: " + tag + ", tag from fetcher: " + Main.FETCHER.getLatestReleaseTag());

            sendWebhookMessage();
        } catch (Exception e) {
            LOG.error("Error processing webhook ", e);
        }
    }

    /**
     * Sends the actual message - CV2
     */
    private void sendWebhookMessage() {
        TextChannel channel = Main.getChannel();
        if (channel == null) {
            LOG.error("Channel not found");
            return;
        }

        Random r = new Random();

        List<MessageTopLevelComponent> components = Arrays.asList(
                Container.of(
                        TextDisplay.of("A new Genyo release has been posted!"),
                        Separator.createDivider(Separator.Spacing.SMALL),
                        Section.of(
                                Thumbnail.fromFile(Utils.getResourceAsFileUpload("/genyo512.png")),
                                TextDisplay.of(Main.FETCHER.getLatestBody())
                        ),
                        Separator.createDivider(Separator.Spacing.SMALL),
                        TextDisplay.of("## Links"),
                        Section.of(
                                Button.of(
                                        ButtonStyle.LINK,
                                        Main.FETCHER.getLatestReleaseUrl(),
                                        "GitHub Release"
                                ),
                                TextDisplay.of("Check out the release on GitHub:")
                        ),
                        Section.of(
                                Button.of(
                                        ButtonStyle.LINK,
                                        Main.FETCHER.getLatestJar(),
                                        "Download"
                                ),
                                TextDisplay.of("Download the .jar file directly:")
                        ),
                        Separator.createDivider(Separator.Spacing.SMALL),
                        TextDisplay.of("-# Released on " + TimeFormat.DATE_LONG.now())
                ).withAccentColor(new Color(r.nextInt(255), r.nextInt(255), r.nextInt(255)))
        );

        channel.sendMessage("@here").queue();
        channel.sendMessageComponents(components)
                .useComponentsV2()
                .queue();

        LOG.info("Sent release notification to Discord");
    }


}
