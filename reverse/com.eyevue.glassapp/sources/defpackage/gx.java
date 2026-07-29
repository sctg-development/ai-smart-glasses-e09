package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class gx {
    public static final r98.a a = r98.a.of("a");
    public static final r98.a b = r98.a.of("fc", "sc", "sw", "t");

    private gx() {
    }

    public static fx parse(r98 r98Var, s99 s99Var) throws IOException {
        r98Var.beginObject();
        fx animatableTextProperties = null;
        while (r98Var.hasNext()) {
            if (r98Var.selectName(a) != 0) {
                r98Var.skipName();
                r98Var.skipValue();
            } else {
                animatableTextProperties = parseAnimatableTextProperties(r98Var, s99Var);
            }
        }
        r98Var.endObject();
        return animatableTextProperties == null ? new fx(null, null, null, null) : animatableTextProperties;
    }

    private static fx parseAnimatableTextProperties(r98 r98Var, s99 s99Var) throws IOException {
        r98Var.beginObject();
        tw twVarA = null;
        tw twVarA2 = null;
        uw uwVar = null;
        uw uwVar2 = null;
        while (r98Var.hasNext()) {
            int iSelectName = r98Var.selectName(b);
            if (iSelectName == 0) {
                twVarA = kx.a(r98Var, s99Var);
            } else if (iSelectName == 1) {
                twVarA2 = kx.a(r98Var, s99Var);
            } else if (iSelectName == 2) {
                uwVar = kx.parseFloat(r98Var, s99Var);
            } else if (iSelectName != 3) {
                r98Var.skipName();
                r98Var.skipValue();
            } else {
                uwVar2 = kx.parseFloat(r98Var, s99Var);
            }
        }
        r98Var.endObject();
        return new fx(twVarA, twVarA2, uwVar, uwVar2);
    }
}
