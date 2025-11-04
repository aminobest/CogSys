package com.contextAdaptiveSystem.utils;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.wm.ToolWindow;
import com.intellij.openapi.wm.ToolWindowManager;
import com.intellij.psi.PsiMethod;
import com.intellij.ui.content.Content;

import static com.contextAdaptiveSystem.utils.Formattors.formatResponse;

public class Enactors {

    private static String latestMethod = "";

    public static void triggerCodeHelper(PsiMethod method, Project project) {

        //TODO: MOVE TO LOGGER
        System.out.println("triggerCodeHelper called ");

        ToolWindow toolWindow = ToolWindowManager.getInstance(project).getToolWindow("Cognitive Helper"); // this will give the toolWindow
        Content content = toolWindow.getContentManager().getContent(0); // this will give the first tab
        javax.swing.JPanel myToolWindowPanel = (javax.swing.JPanel) content.getComponent(); // this will give the MyToolWindowPanel reference
        javax.swing.JScrollPane scrollPane = (javax.swing.JScrollPane) myToolWindowPanel.getComponent(0);
        javax.swing.JViewport viewport = scrollPane.getViewport();
        javax.swing.JEditorPane textArea = (javax.swing.JEditorPane) viewport.getView();


        if(!method.getName().equals(latestMethod)) {
            String response = GPTClient.deriveResponse(GPTClient.callChatGPT(method.getText()));

            // display response to the user
            textArea.setText(formatResponse(response,method));

            latestMethod = method.getName();
        }
        else {
            // TODO: MOVE TO LOGGER
            System.out.println("method did not change");
        }



    }




}
