package com.iflytek.aikit.core;

import defpackage.j9h;
import defpackage.qqh;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public String a;
    public boolean b;

    /* JADX INFO: renamed from: com.iflytek.aikit.core.b$b, reason: collision with other inner class name */
    public static class C0268b {
        public String a;
        public boolean b = false;
        public int c = 0;

        public b build() {
            return new b(this);
        }

        public C0268b port(int i) {
            this.c = i;
            return this;
        }

        public C0268b ssl(boolean z) {
            this.b = z;
            return this;
        }

        public C0268b url(String str) {
            this.a = str;
            return this;
        }
    }

    private b(C0268b c0268b) {
        this.a = c0268b.a;
        this.b = c0268b.b;
    }

    public static C0268b builder() {
        return new C0268b();
    }

    public String a() {
        return this.a;
    }

    public boolean isSsl() {
        return this.b;
    }

    public String toJson(String str) throws MalformedURLException {
        URL url = new URL(this.a);
        StringBuilder sb = new StringBuilder("{");
        String str2 = String.format("{\"host\":\"%s\",\"path\":\"%s\",\"ssl\":%s,\"port\":%d}", url.getHost(), url.getPath(), url.getProtocol().equals("https") ? "true" : "false", Integer.valueOf(url.getPort() > 0 ? url.getPort() : url.getDefaultPort()));
        sb.append("\"");
        sb.append(str);
        sb.append("\"");
        sb.append(j9h.c);
        sb.append(str2);
        sb.append(qqh.e);
        return sb.toString();
    }
}
