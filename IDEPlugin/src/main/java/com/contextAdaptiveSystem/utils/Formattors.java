package com.contextAdaptiveSystem.utils;

import com.intellij.psi.PsiMethod;

public class Formattors {

    public static String formatResponse(String response, PsiMethod method) {
        return "<html>" +
                "<head>" +
                "<style>" +
                "body { font-family: Arial, sans-serif; margin: 20px; }" +
                "h1 { font-size: 20px; }" +
                "p { line-height: 1.6; }" +
                ".highlight { padding: 10px; border: 1px solid #000; border-radius: 5px; }" +
                "</style>" +
                "</head>" +
                "<body>" +
                "<h1>Cognitive Helper</h1>" +
                "<p><b>It seems that you are challenged with the method: <font color='yellow'><code>" + method.getName() + "()</code></font></b></p>" +
                "<p><i>Here is a short explanation of this method:</i></p><br>" +
                "<div class='highlight'>" + formatText(response) + "</div>" +
                "</body>" +
                "</html>";
    }

    private static String formatText(String content) {
        StringBuilder formattedText = new StringBuilder();
        String[] sentences = content.split("(?<=[.!?])\\s*");

        for (String sentence : sentences) {
            formattedText.append(sentence.trim()).append("<br>");
        }

        return formattedText.toString().trim();
    }

}
