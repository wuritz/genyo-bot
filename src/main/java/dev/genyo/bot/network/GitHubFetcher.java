package dev.genyo.bot.network;

import dev.genyo.bot.Main;
import org.kohsuke.github.GHRelease;
import org.kohsuke.github.GHRepository;
import org.kohsuke.github.GitHub;

import java.io.IOException;

public class GitHubFetcher {

    private GitHub github;
    private GHRepository repo;

    public GitHubFetcher() {
        try {
            Main.LOG.info("Starting fetcher.");

            github = GitHub.connectAnonymously();
            repo = github.getRepository("wuritz/genyo-addon");

            Main.LOG.info("Fetcher is ready.");
        } catch (Exception e) {
            Main.LOG.error(e.getMessage());
            github = null;
        }
    }

    public String getLatestBody() {
        if(github == null) return "";

        try {
            GHRelease latest = repo.getLatestRelease();

            return latest.getBody();
        } catch (Exception e) {
            Main.LOG.error(e.getMessage());
            return "";
        }
    }

    public String getLatestJar() {
        if (github == null) return "";

        try {
            GHRelease latest = repo.getLatestRelease();

            return latest.getAssets().getFirst().getBrowserDownloadUrl();
        } catch (Exception e) {
            Main.LOG.error(e.getMessage());
            return "";
        }
    }

    public String getLatestReleaseTag() {
        if (github == null) return "";

        try {
            GHRelease latest = repo.getLatestRelease();

            return latest.getTagName();
        } catch (Exception e) {
            Main.LOG.error(e.getMessage());
            return "";
        }
    }

    public String getLatestReleaseUrl() {
        if (github == null) return "";

        try {
            GHRelease latest = repo.getLatestRelease();
            String tag = latest.getTagName();

            return "https://github.com/wuritz/genyo-addon/releases/tag/" + tag;
        } catch (Exception e) {
            Main.LOG.error(e.getMessage());
            return "";
        }
    }

}
