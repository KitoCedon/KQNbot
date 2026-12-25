package org.cedon.kqnbot.config;

import java.nio.file.Path;

import org.springframework.boot.system.ApplicationHome;
import org.springframework.stereotype.Component;

@Component
public class BasePathRegistry {
    private final Path basePath;

    public BasePathRegistry() {
        this.basePath = new ApplicationHome().getDir().toPath();
    }

    public Path getBasePath() {
        return basePath;
    }
}
