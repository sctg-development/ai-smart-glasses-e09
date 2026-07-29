package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class f81 {
    public static final r98.a a = r98.a.of("ef");
    public static final r98.a b = r98.a.of("ty", "v");

    @l1b
    public static d81 a(r98 r98Var, s99 s99Var) throws IOException {
        d81 d81Var = null;
        while (r98Var.hasNext()) {
            if (r98Var.selectName(a) != 0) {
                r98Var.skipName();
                r98Var.skipValue();
            } else {
                r98Var.beginArray();
                while (r98Var.hasNext()) {
                    d81 d81VarMaybeParseInnerEffect = maybeParseInnerEffect(r98Var, s99Var);
                    if (d81VarMaybeParseInnerEffect != null) {
                        d81Var = d81VarMaybeParseInnerEffect;
                    }
                }
                r98Var.endArray();
            }
        }
        return d81Var;
    }

    @l1b
    private static d81 maybeParseInnerEffect(r98 r98Var, s99 s99Var) throws IOException {
        r98Var.beginObject();
        d81 d81Var = null;
        while (true) {
            boolean z = false;
            while (true) {
                if (!r98Var.hasNext()) {
                    r98Var.endObject();
                    return d81Var;
                }
                int iSelectName = r98Var.selectName(b);
                if (iSelectName != 0) {
                    if (iSelectName != 1) {
                        r98Var.skipName();
                        r98Var.skipValue();
                    } else if (z) {
                        d81Var = new d81(kx.parseFloat(r98Var, s99Var));
                    } else {
                        r98Var.skipValue();
                    }
                } else if (r98Var.nextInt() == 0) {
                    z = true;
                }
            }
        }
    }
}
