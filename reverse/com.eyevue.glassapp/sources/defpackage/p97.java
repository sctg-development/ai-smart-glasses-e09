package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17
@sp4
public final class p97 {
    public static final fx4 a = gx4.builder().addEscape('\"', "&quot;").addEscape('\'', "&#39;").addEscape('&', "&amp;").addEscape('<', "&lt;").addEscape('>', "&gt;").build();

    private p97() {
    }

    public static fx4 htmlEscaper() {
        return a;
    }
}
