package com.watchfun.voicenotes.bean;

/* JADX INFO: loaded from: classes6.dex */
public class UpdateNoteTitleReq {
    private String id;
    private String title;

    public UpdateNoteTitleReq(String str, String str2) {
        this.id = str;
        this.title = str2;
    }

    public String getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
