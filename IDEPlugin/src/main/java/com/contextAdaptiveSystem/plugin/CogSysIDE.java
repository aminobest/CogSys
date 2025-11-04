package com.contextAdaptiveSystem.plugin;


import com.contextAdaptiveSystem.utils.HTTPServer;
import com.intellij.openapi.diagnostic.Logger;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.startup.StartupActivity;
import org.jetbrains.annotations.NotNull;

public class CogSysIDE implements StartupActivity {
    private static final Logger LOG = Logger.getInstance(CogSysIDE.class);

    public void runActivity(@NotNull Project project) {

        // TODO: Move to logger
        System.out.println("INFO -- PostStartupMainActivity Executing");

        HTTPServer.startServer(project);

    }
}