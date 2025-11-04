package com.contextAdaptiveSystem.views.cogHelper;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.wm.ToolWindowManager;
import org.jetbrains.annotations.NotNull;

public class ShowCognitiveHelperWindowAction extends AnAction {

    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        ToolWindowManager.getInstance(e.getProject()).getToolWindow("Cognitive Helper").show(null);
    }
}
