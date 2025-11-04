package com.contextAdaptiveSystem.utils;

import com.contextAdaptiveSystem.domain.Fixation;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.editor.LogicalPosition;
import com.intellij.openapi.editor.impl.EditorComponentImpl;
import com.intellij.openapi.project.Project;
import com.intellij.psi.PsiDocumentManager;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiFile;
import com.intellij.psi.PsiMethod;
import com.intellij.psi.util.PsiTreeUtil;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.Arrays;

import static com.contextAdaptiveSystem.utils.Aggregators.findMode;
import static com.contextAdaptiveSystem.utils.Enactors.triggerCodeHelper;

public class Contextualization {

    public static void IdentifyMethodsUnderlyingFixations(String jsonBody, Project project) throws IOException {

        ObjectMapper mapper = new ObjectMapper();
        Fixation[] fixations = mapper.readValue(jsonBody, Fixation[].class);

        // Schedule the task to run on the EDT
        ApplicationManager.getApplication().invokeLater(() -> {
            try {

                Arrays.stream(fixations).forEach(fixation -> {

                    // Get the editor component under the given screen coordinates
                    int x = (int) Math.round(fixation.getFixationX());
                    int y = (int) Math.round(fixation.getFixationY());

                    Editor editor = findEditorUnderCoordinates(x, y);
                    if (editor == null) {
                        // TODO: MOVE TO LOGGER OR THROW EXECPETIONS
                        System.err.println("No open editors found.");
                        return;
                    }

                    // Convert screen coordinates to editor-relative coordinates
                    Point editorPoint = convertScreenToEditorCoordinates(editor, x, y);
                    if (editorPoint == null) {
                        // TODO: MOVE TO LOGGER OR THROW EXECPETIONS
                        System.err.println("Coordinates out of editor bounds.");
                        return;
                    }

                    LogicalPosition logicalPosition = editor.xyToLogicalPosition(editorPoint);
                    int offset = editor.logicalPositionToOffset(logicalPosition);
                    PsiFile psiFile = PsiDocumentManager.getInstance(project).getPsiFile(editor.getDocument());

                    if (psiFile != null) {
                        PsiElement element = psiFile.findElementAt(offset);
                        PsiMethod method = PsiTreeUtil.getParentOfType(element, PsiMethod.class, false);

                        if (method != null) {
                            System.err.println(method.getName());
                            fixation.setMethod(method);
                        } else {
                            // TODO: MOVE TO LOGGER OR THROW EXECPETIONS
                            System.err.println("No method underneeth the given coordinates");
                            return;
                        }
                    } else {
                        // TODO: MOVE TO LOGGER OR THROW EXECPETIONS
                        System.err.println("No file found at the provided editor coordinates.");
                        return;
                    }


                });

                PsiMethod method = findMode(fixations);

                // TODO: MOVE TO LOGGER
                System.out.println("Mode "+method.getName());

                // Enact
                triggerCodeHelper(method,project);


            } catch (Exception e) {
                e.printStackTrace();
            }

        });
    }

    private static Editor findEditorUnderCoordinates(int x, int y) {
        Window[] windows = Window.getWindows();
        for (Window window : windows) {
            if (window.isShowing()) {
                Point point = new Point(x, y);
                SwingUtilities.convertPointFromScreen(point, window);
                Component component = SwingUtilities.getDeepestComponentAt(window, point.x, point.y);
                if (component instanceof EditorComponentImpl) {
                    return ((EditorComponentImpl) component).getEditor();
                } else {
                    // TODO: MOVE TO LOGGER OR THROW EXECPETIONS
                    System.out.println("Component at coordinates (" + x + ", " + y + ") is not an EditorComponentImpl: " + component);
                    return null;
                }
            }
        }
        return null;
    }



    private static Point convertScreenToEditorCoordinates(Editor editor, int x, int y) {
        // Get the editor component
        JComponent editorComponent = editor.getContentComponent();

        // Convert screen coordinates to editor-relative coordinates
        Point screenPoint = new Point(x, y);
        SwingUtilities.convertPointFromScreen(screenPoint, editorComponent);

        return screenPoint;
    }


}
