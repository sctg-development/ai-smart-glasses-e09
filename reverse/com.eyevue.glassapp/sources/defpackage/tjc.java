package defpackage;

import android.graphics.PointF;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class tjc implements vah<PointF> {
    public static final tjc a = new tjc();

    private tjc() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.vah
    public PointF parse(r98 r98Var, float f) throws IOException {
        r98.b bVarPeek = r98Var.peek();
        if (bVarPeek == r98.b.BEGIN_ARRAY) {
            return ha8.b(r98Var, f);
        }
        if (bVarPeek == r98.b.BEGIN_OBJECT) {
            return ha8.b(r98Var, f);
        }
        if (bVarPeek == r98.b.NUMBER) {
            PointF pointF = new PointF(((float) r98Var.nextDouble()) * f, ((float) r98Var.nextDouble()) * f);
            while (r98Var.hasNext()) {
                r98Var.skipValue();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarPeek);
    }
}
