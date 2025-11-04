package com.contextAdaptiveSystem.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.intellij.psi.PsiMethod;

public class Fixation {
    @JsonProperty("FixID")
    private double fixID;

    @JsonProperty("Fixation X")
    private double fixationX;

    @JsonProperty("Fixation Y")
    private double fixationY;

    @JsonProperty("Fixation Start")
    private double fixationStart;

    @JsonProperty("Fixation End")
    private double fixationEnd;

    @JsonProperty("Fixation Duration")
    private double fixationDuration;

    private PsiMethod method;


    // Getters and Setters

    public PsiMethod getMethod() {
        return method;
    }

    public void setMethod(PsiMethod method) {
        this.method = method;
    }

    public double getFixID() {
        return fixID;
    }

    public void setFixID(double fixID) {
        this.fixID = fixID;
    }

    public double getFixationX() {
        return fixationX;
    }

    public void setFixationX(double fixationX) {
        this.fixationX = fixationX;
    }

    public double getFixationY() {
        return fixationY;
    }

    public void setFixationY(double fixationY) {
        this.fixationY = fixationY;
    }

    public double getFixationStart() {
        return fixationStart;
    }

    public void setFixationStart(double fixationStart) {
        this.fixationStart = fixationStart;
    }

    public double getFixationEnd() {
        return fixationEnd;
    }

    public void setFixationEnd(double fixationEnd) {
        this.fixationEnd = fixationEnd;
    }

    public double getFixationDuration() {
        return fixationDuration;
    }

    public void setFixationDuration(double fixationDuration) {
        this.fixationDuration = fixationDuration;
    }
}
