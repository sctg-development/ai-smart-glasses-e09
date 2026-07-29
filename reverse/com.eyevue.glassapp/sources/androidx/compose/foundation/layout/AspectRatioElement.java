package androidx.compose.foundation.layout;

import defpackage.dza;
import defpackage.f80;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.p9f;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAspectRatio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioElement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,236:1\n1#2:237\n*E\n"})
final class AspectRatioElement extends gha<f80> {
    public final float c;
    public final boolean d;

    @dza
    public final gm6<ms7, u1h> e;

    /* JADX WARN: Multi-variable type inference failed */
    public AspectRatioElement(float f, boolean z, @dza gm6<? super ms7, u1h> gm6Var) {
        this.c = f;
        this.d = z;
        this.e = gm6Var;
        if (f > 0.0f) {
            return;
        }
        throw new IllegalArgumentException(("aspectRatio " + f + " must be > 0").toString());
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        AspectRatioElement aspectRatioElement = obj instanceof AspectRatioElement ? (AspectRatioElement) obj : null;
        if (aspectRatioElement == null) {
            return false;
        }
        return this.c == aspectRatioElement.c && this.d == ((AspectRatioElement) obj).d;
    }

    public final float getAspectRatio() {
        return this.c;
    }

    @dza
    public final gm6<ms7, u1h> getInspectorInfo() {
        return this.e;
    }

    public final boolean getMatchHeightConstraintsFirst() {
        return this.d;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (Float.hashCode(this.c) * 31) + Boolean.hashCode(this.d);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        this.e.invoke(ms7Var);
    }

    @Override // defpackage.gha
    @dza
    public f80 create() {
        return new f80(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza f80 f80Var) {
        f80Var.setAspectRatio(this.c);
        f80Var.setMatchHeightConstraintsFirst(this.d);
    }
}
