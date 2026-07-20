package dev.genyo.bot.network;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.genyo.bot.Main;
import dev.genyo.bot.commands.PostnewCommand;
import io.github.cdimascio.dotenv.Dotenv;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import org.springframework.core.io.support.ResourcePropertySource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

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
     * helper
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

            // to verify if its the same as the latest
            String tag = release.get("tag_name").asText();

            TextChannel channel = Main.CONFIG.getChannel();
            if (channel == null) {
                LOG.error("Channel not found");
                return;
            }

            // TODO: send actual message

            LOG.info("Sent release notification to Discord");
        } catch (Exception e) {
            LOG.error("Error processing webhook ", e);
        }
    }


}
