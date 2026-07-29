package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class jv7 implements vah<Integer> {
    public static final jv7 a = new jv7();

    private jv7() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.vah
    public Integer parse(r98 r98Var, float f) throws IOException {
        return Integer.valueOf(Math.round(ha8.d(r98Var) * f));
    }
}
