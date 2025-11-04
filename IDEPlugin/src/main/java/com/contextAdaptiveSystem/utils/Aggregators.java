package com.contextAdaptiveSystem.utils;

import com.contextAdaptiveSystem.domain.Fixation;
import com.intellij.psi.PsiMethod;

import java.util.HashMap;
import java.util.Map;

public class Aggregators {

    public static PsiMethod findMode(Fixation[] fixations) {

        Map<PsiMethod, Integer> methodCount = new HashMap<>();
        for (Fixation fixation : fixations) {
            PsiMethod method = fixation.getMethod();
            methodCount.put(method, methodCount.getOrDefault(method, 0) + 1);
        }

        PsiMethod modeMethod = null;
        int maxCount = 0;
        for (Map.Entry<PsiMethod, Integer> entry : methodCount.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                modeMethod = entry.getKey();
            }
        }

        return modeMethod;
    }
}
