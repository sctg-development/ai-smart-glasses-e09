package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class j4e implements vah<i4e> {
    public static final j4e a = new j4e();

    private j4e() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.vah
    public i4e parse(r98 r98Var, float f) throws IOException {
        boolean z = r98Var.peek() == r98.b.BEGIN_ARRAY;
        if (z) {
            r98Var.beginArray();
        }
        float fNextDouble = (float) r98Var.nextDouble();
        float fNextDouble2 = (float) r98Var.nextDouble();
        while (r98Var.hasNext()) {
            r98Var.skipValue();
        }
        if (z) {
            r98Var.endArray();
        }
        return new i4e((fNextDouble / 100.0f) * f, (fNextDouble2 / 100.0f) * f);
    }
}
