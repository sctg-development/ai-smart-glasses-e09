package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class ft5 implements vah<Float> {
    public static final ft5 a = new ft5();

    private ft5() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.vah
    public Float parse(r98 r98Var, float f) throws IOException {
        return Float.valueOf(ha8.d(r98Var) * f);
    }
}
