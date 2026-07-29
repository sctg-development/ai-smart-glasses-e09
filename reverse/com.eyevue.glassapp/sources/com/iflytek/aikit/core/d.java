package com.iflytek.aikit.core;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public String a;
    public String b;
    public String c;
    public String d;
    public String h;
    public float e = -1.0f;
    public int f = -1;
    public int g = -1;
    public a.C0267a i = a.builder();

    private d() {
    }

    public static d builder() {
        return new d();
    }

    public d auditing(String str) {
        this.c = str;
        return this;
    }

    public d chatID(String str) {
        this.d = str;
        return this;
    }

    public d domain(String str) {
        this.b = str;
        return this;
    }

    public String getAuditing() {
        return this.c;
    }

    public String getChatID() {
        return this.d;
    }

    public String getDomain() {
        return this.b;
    }

    public int getMaxToken() {
        return this.g;
    }

    public long getParamListHandle() {
        return this.i.build().getHandle();
    }

    public float getTemperature() {
        return this.e;
    }

    public int getTopK() {
        return this.f;
    }

    public String getUid() {
        return this.a;
    }

    public String getUrl() {
        return this.h;
    }

    public d maxToken(int i) {
        this.g = i;
        return this;
    }

    public d param(String str, double d) {
        this.i.param(str, d);
        return this;
    }

    public d temperature(float f) {
        this.e = f;
        return this;
    }

    public d topK(int i) {
        this.f = i;
        return this;
    }

    public d uid(String str) {
        this.a = str;
        return this;
    }

    public d url(String str) {
        this.h = str;
        return this;
    }

    public d param(String str, int i) {
        this.i.param(str, i);
        return this;
    }

    public d param(String str, String str2) {
        this.i.param(str, str2);
        return this;
    }

    public d param(String str, boolean z) {
        this.i.param(str, z);
        return this;
    }
}
