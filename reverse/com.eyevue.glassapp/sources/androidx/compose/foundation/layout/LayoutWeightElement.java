package androidx.compose.foundation.layout;

import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.gk8;
import defpackage.k1b;
import defpackage.ms7;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class LayoutWeightElement extends gha<gk8> {
    public static final int e = 0;
    public final float c;
    public final boolean d;

    public LayoutWeightElement(float f, boolean z) {
        this.c = f;
        this.d = z;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
        if (layoutWeightElement == null) {
            return false;
        }
        return this.c == layoutWeightElement.c && this.d == layoutWeightElement.d;
    }

    public final boolean getFill() {
        return this.d;
    }

    public final float getWeight() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (Float.hashCode(this.c) * 31) + Boolean.hashCode(this.d);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("weight");
        ms7Var.setValue(Float.valueOf(this.c));
        ms7Var.getProperties().set("weight", Float.valueOf(this.c));
        ms7Var.getProperties().set("fill", Boolean.valueOf(this.d));
    }

    @Override // defpackage.gha
    @dza
    public gk8 create() {
        return new gk8(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza gk8 gk8Var) {
        gk8Var.setWeight(this.c);
        gk8Var.setFill(this.d);
    }
}
