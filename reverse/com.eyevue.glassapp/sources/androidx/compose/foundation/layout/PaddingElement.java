package androidx.compose.foundation.layout;

import defpackage.bub;
import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.u1h;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingElement\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,484:1\n148#2:485\n148#2:486\n148#2:487\n148#2:488\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingElement\n*L\n344#1:485\n345#1:486\n346#1:487\n347#1:488\n*E\n"})
final class PaddingElement extends gha<bub> {

    @dza
    public final gm6<ms7, u1h> C;
    public float c;
    public float d;
    public float e;
    public float f;
    public boolean m;

    public /* synthetic */ PaddingElement(float f, float f2, float f3, float f4, boolean z, gm6 gm6Var, oo3 oo3Var) {
        this(f, f2, f3, f4, z, gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && yf4.m5431equalsimpl0(this.c, paddingElement.c) && yf4.m5431equalsimpl0(this.d, paddingElement.d) && yf4.m5431equalsimpl0(this.e, paddingElement.e) && yf4.m5431equalsimpl0(this.f, paddingElement.f) && this.m == paddingElement.m;
    }

    /* JADX INFO: renamed from: getBottom-D9Ej5fM, reason: not valid java name */
    public final float m326getBottomD9Ej5fM() {
        return this.f;
    }

    /* JADX INFO: renamed from: getEnd-D9Ej5fM, reason: not valid java name */
    public final float m327getEndD9Ej5fM() {
        return this.e;
    }

    @dza
    public final gm6<ms7, u1h> getInspectorInfo() {
        return this.C;
    }

    public final boolean getRtlAware() {
        return this.m;
    }

    /* JADX INFO: renamed from: getStart-D9Ej5fM, reason: not valid java name */
    public final float m328getStartD9Ej5fM() {
        return this.c;
    }

    /* JADX INFO: renamed from: getTop-D9Ej5fM, reason: not valid java name */
    public final float m329getTopD9Ej5fM() {
        return this.d;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((((((yf4.m5432hashCodeimpl(this.c) * 31) + yf4.m5432hashCodeimpl(this.d)) * 31) + yf4.m5432hashCodeimpl(this.e)) * 31) + yf4.m5432hashCodeimpl(this.f)) * 31) + Boolean.hashCode(this.m);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        this.C.invoke(ms7Var);
    }

    /* JADX INFO: renamed from: setBottom-0680j_4, reason: not valid java name */
    public final void m330setBottom0680j_4(float f) {
        this.f = f;
    }

    /* JADX INFO: renamed from: setEnd-0680j_4, reason: not valid java name */
    public final void m331setEnd0680j_4(float f) {
        this.e = f;
    }

    public final void setRtlAware(boolean z) {
        this.m = z;
    }

    /* JADX INFO: renamed from: setStart-0680j_4, reason: not valid java name */
    public final void m332setStart0680j_4(float f) {
        this.c = f;
    }

    /* JADX INFO: renamed from: setTop-0680j_4, reason: not valid java name */
    public final void m333setTop0680j_4(float f) {
        this.d = f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private PaddingElement(float f, float f2, float f3, float f4, boolean z, gm6<? super ms7, u1h> gm6Var) {
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.m = z;
        this.C = gm6Var;
        if (f >= 0.0f || yf4.m5431equalsimpl0(f, yf4.b.m5446getUnspecifiedD9Ej5fM())) {
            float f5 = this.d;
            if (f5 >= 0.0f || yf4.m5431equalsimpl0(f5, yf4.b.m5446getUnspecifiedD9Ej5fM())) {
                float f6 = this.e;
                if (f6 >= 0.0f || yf4.m5431equalsimpl0(f6, yf4.b.m5446getUnspecifiedD9Ej5fM())) {
                    float f7 = this.f;
                    if (f7 >= 0.0f || yf4.m5431equalsimpl0(f7, yf4.b.m5446getUnspecifiedD9Ej5fM())) {
                        return;
                    }
                }
            }
        }
        throw new IllegalArgumentException("Padding must be non-negative");
    }

    @Override // defpackage.gha
    @dza
    public bub create() {
        return new bub(this.c, this.d, this.e, this.f, this.m, null);
    }

    @Override // defpackage.gha
    public void update(@dza bub bubVar) {
        bubVar.m949setStart0680j_4(this.c);
        bubVar.m950setTop0680j_4(this.d);
        bubVar.m948setEnd0680j_4(this.e);
        bubVar.m947setBottom0680j_4(this.f);
        bubVar.setRtlAware(this.m);
    }

    public /* synthetic */ PaddingElement(float f, float f2, float f3, float f4, boolean z, gm6 gm6Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? yf4.m5426constructorimpl(0) : f, (i & 2) != 0 ? yf4.m5426constructorimpl(0) : f2, (i & 4) != 0 ? yf4.m5426constructorimpl(0) : f3, (i & 8) != 0 ? yf4.m5426constructorimpl(0) : f4, z, gm6Var, null);
    }
}
