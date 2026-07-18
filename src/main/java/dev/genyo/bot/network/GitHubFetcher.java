package dev.genyo.bot.network;

import dev.genyo.bot.Main;
import org.kohsuke.github.GHRelease;
import org.kohsuke.github.GHRepository;
import org.kohsuke.github.GitHub;

public class GitHubFetcher {

    public static String getLatestBody() {
        try {
            GitHub github = GitHub.connectAnonymously();

            GHRepository repo = github.getRepository("wuritz/genyo-addon");
            GHRelease latest = repo.getLatestRelease();
            return latest.getBody();
        } catch (Exception e) {
            Main.LOG.error(e.getMessage());

            return "";
        }
    }

}
