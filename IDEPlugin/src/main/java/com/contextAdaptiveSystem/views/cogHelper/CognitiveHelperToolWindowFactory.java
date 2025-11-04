package com.contextAdaptiveSystem.views.cogHelper;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.wm.ToolWindow;
import com.intellij.openapi.wm.ToolWindowFactory;
import com.intellij.ui.content.Content;
import com.intellij.ui.content.ContentFactory;
import org.jetbrains.annotations.NotNull;


public class CognitiveHelperToolWindowFactory implements ToolWindowFactory {


    public void createToolWindowContent(@NotNull Project project, @NotNull ToolWindow toolWindow) {
        CognitiveHelperWindow myToolWindow = new CognitiveHelperWindow(toolWindow);
        ContentFactory contentFactory = ContentFactory.SERVICE.getInstance();
        Content content = contentFactory.createContent(myToolWindow.getContent(), "", false);
        toolWindow.getContentManager().addContent(content);

        System.out.println("ToolWindow Factory INVOKED!");
    }

}