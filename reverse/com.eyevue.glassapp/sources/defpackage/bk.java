package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class bk {
    public static final String g = "processing";
    public static final String h = "done";
    public static final String i = "error";
    public static final String j = "content";
    public static final String k = "reasoning";
    public static final String l = "error";
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;

    public String getContent() {
        return this.c;
    }

    public String getContentType() {
        return this.e;
    }

    public String getId() {
        return this.a;
    }

    public String getRole() {
        return this.b;
    }

    public String getStatus() {
        return this.d;
    }

    public String getType() {
        return this.f;
    }

    public void setContent(String str) {
        this.c = str;
    }

    public void setContentType(String str) {
        this.e = str;
    }

    public void setId(String str) {
        this.a = str;
    }

    public void setRole(String str) {
        this.b = str;
    }

    public void setStatus(String str) {
        this.d = str;
    }

    public void setType(String str) {
        this.f = str;
    }
}
