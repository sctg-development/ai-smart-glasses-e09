package androidx.compose.foundation;

import com.arthenica.ffmpegkit.StreamInformation;
import defpackage.ddf;
import defpackage.dza;
import defpackage.e92;
import defpackage.gha;
import defpackage.k1b;
import defpackage.lpe;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.p8f;
import defpackage.qc1;
import defpackage.t08;
import defpackage.t91;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class BorderModifierNodeElement extends gha<t91> {
    public static final int f = 0;
    public final float c;

    @dza
    public final qc1 d;

    @dza
    public final lpe e;

    public /* synthetic */ BorderModifierNodeElement(float f2, qc1 qc1Var, lpe lpeVar, oo3 oo3Var) {
        this(f2, qc1Var, lpeVar);
    }

    /* JADX INFO: renamed from: copy-8Feqmps$default, reason: not valid java name */
    public static /* synthetic */ BorderModifierNodeElement m242copy8Feqmps$default(BorderModifierNodeElement borderModifierNodeElement, float f2, qc1 qc1Var, lpe lpeVar, int i, Object obj) {
        if ((i & 1) != 0) {
            f2 = borderModifierNodeElement.c;
        }
        if ((i & 2) != 0) {
            qc1Var = borderModifierNodeElement.d;
        }
        if ((i & 4) != 0) {
            lpeVar = borderModifierNodeElement.e;
        }
        return borderModifierNodeElement.m244copy8Feqmps(f2, qc1Var, lpeVar);
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    public final float m243component1D9Ej5fM() {
        return this.c;
    }

    @dza
    public final qc1 component2() {
        return this.d;
    }

    @dza
    public final lpe component3() {
        return this.e;
    }

    @dza
    /* JADX INFO: renamed from: copy-8Feqmps, reason: not valid java name */
    public final BorderModifierNodeElement m244copy8Feqmps(float f2, @dza qc1 qc1Var, @dza lpe lpeVar) {
        return new BorderModifierNodeElement(f2, qc1Var, lpeVar, null);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return yf4.m5431equalsimpl0(this.c, borderModifierNodeElement.c) && t08.areEqual(this.d, borderModifierNodeElement.d) && t08.areEqual(this.e, borderModifierNodeElement.e);
    }

    @dza
    public final qc1 getBrush() {
        return this.d;
    }

    @dza
    public final lpe getShape() {
        return this.e;
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public final float m245getWidthD9Ej5fM() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((yf4.m5432hashCodeimpl(this.c) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("border");
        ms7Var.getProperties().set(StreamInformation.KEY_WIDTH, yf4.m5424boximpl(this.c));
        if (this.d instanceof p8f) {
            ms7Var.getProperties().set("color", e92.m1574boximpl(((p8f) this.d).m3828getValue0d7_KjU()));
            ms7Var.setValue(e92.m1574boximpl(((p8f) this.d).m3828getValue0d7_KjU()));
        } else {
            ms7Var.getProperties().set("brush", this.d);
        }
        ms7Var.getProperties().set("shape", this.e);
    }

    @dza
    public String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) yf4.m5437toStringimpl(this.c)) + ", brush=" + this.d + ", shape=" + this.e + ')';
    }

    private BorderModifierNodeElement(float f2, qc1 qc1Var, lpe lpeVar) {
        this.c = f2;
        this.d = qc1Var;
        this.e = lpeVar;
    }

    @Override // defpackage.gha
    @dza
    public t91 create() {
        return new t91(this.c, this.d, this.e, null);
    }

    @Override // defpackage.gha
    public void update(@dza t91 t91Var) {
        t91Var.m4485setWidth0680j_4(this.c);
        t91Var.setBrush(this.d);
        t91Var.setShape(this.e);
    }
}
