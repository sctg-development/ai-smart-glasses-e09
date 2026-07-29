package androidx.compose.foundation.layout;

import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.qj5;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class FillCrossAxisSizeElement extends gha<qj5> {
    public static final int d = 0;
    public final float c;

    public FillCrossAxisSizeElement(float f) {
        this.c = f;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        qj5 qj5Var = obj instanceof qj5 ? (qj5) obj : null;
        return qj5Var != null && this.c == qj5Var.getFraction();
    }

    public final float getFraction() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return Float.hashCode(this.c) * 31;
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("fraction");
        ms7Var.setValue(Float.valueOf(this.c));
        ms7Var.getProperties().set("fraction", Float.valueOf(this.c));
    }

    @Override // defpackage.gha
    @dza
    public qj5 create() {
        return new qj5(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza qj5 qj5Var) {
        qj5Var.setFraction(this.c);
    }
}
