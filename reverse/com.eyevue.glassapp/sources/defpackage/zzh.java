package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17
@lp4
public class zzh {
    public static final char a = 0;
    public static final char b = 31;
    public static final fx4 c;
    public static final fx4 d;
    public static final fx4 e;

    static {
        gx4.b bVarBuilder = gx4.builder();
        bVarBuilder.setSafeRange((char) 0, (char) 65533);
        bVarBuilder.setUnsafeReplacement(iq7.b);
        for (char c2 = 0; c2 <= 31; c2 = (char) (c2 + 1)) {
            if (c2 != '\t' && c2 != '\n' && c2 != '\r') {
                bVarBuilder.addEscape(c2, iq7.b);
            }
        }
        bVarBuilder.addEscape('&', "&amp;");
        bVarBuilder.addEscape('<', "&lt;");
        bVarBuilder.addEscape('>', "&gt;");
        d = bVarBuilder.build();
        bVarBuilder.addEscape('\'', "&apos;");
        bVarBuilder.addEscape('\"', "&quot;");
        c = bVarBuilder.build();
        bVarBuilder.addEscape('\t', "&#x9;");
        bVarBuilder.addEscape('\n', "&#xA;");
        bVarBuilder.addEscape('\r', "&#xD;");
        e = bVarBuilder.build();
    }

    private zzh() {
    }

    public static fx4 xmlAttributeEscaper() {
        return e;
    }

    public static fx4 xmlContentEscaper() {
        return d;
    }
}
