package com.eyevue.common.bean.ai;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ImageCommandBean {
    private List<String> base64Images;
    private String command;
    private boolean isVisualQuestionIncluded;
    private String language;
    private String query;

    public ImageCommandBean(String command, String query, List<String> base64Images, boolean isVisualQuestionIncluded, String language) {
        this.command = command;
        this.query = query;
        this.base64Images = base64Images;
        this.isVisualQuestionIncluded = isVisualQuestionIncluded;
        this.language = language;
    }

    public List<String> getBase64Images() {
        return this.base64Images;
    }

    public String getCommand() {
        return this.command;
    }

    public String getLanguage() {
        return this.language;
    }

    public boolean isVisualQuestionIncluded() {
        return this.isVisualQuestionIncluded;
    }

    public void setBase64Images(List<String> base64Images) {
        this.base64Images = base64Images;
    }

    public void setCommand(String command) {
        this.command = command;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public void setVisualQuestionIncluded(boolean visualQuestionIncluded) {
        this.isVisualQuestionIncluded = visualQuestionIncluded;
    }

    public String toString() {
        return "ImageCommandBean{query='" + this.query + "', isVisualQuestionIncluded=" + this.isVisualQuestionIncluded + ", command='" + this.command + "', base64Images=" + this.base64Images + '}';
    }
}
