package com.contextAdaptiveSystem.views.cogHelper;

import com.intellij.openapi.ui.SimpleToolWindowPanel;
import com.intellij.openapi.wm.ToolWindow;

import javax.swing.*;
import java.awt.*;

public class CognitiveHelperWindow extends SimpleToolWindowPanel {


    private JPanel myToolWindowContent;
    private JEditorPane info;


    public CognitiveHelperWindow(ToolWindow toolWindow) {
        super(false, true);

        myToolWindowContent = new JPanel();
        myToolWindowContent.setLayout(new BorderLayout());

        info = new JEditorPane();
        info.setEditable(false);
        info.setContentType("text/html");


        JScrollPane scrollPane = new JScrollPane(info);

        myToolWindowContent.add(scrollPane, BorderLayout.CENTER);

        setContent(myToolWindowContent);
    }





    public JPanel getContent() {
        return myToolWindowContent;
    }



}