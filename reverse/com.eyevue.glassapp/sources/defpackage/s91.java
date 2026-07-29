package defpackage;

import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class s91 {

    public static final class a extends ah8 implements gm6<lv2, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lv2 lv2Var) {
            invoke2(lv2Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lv2 lv2Var) {
            lv2Var.drawContent();
        }
    }

    public static final class b extends ah8 implements gm6<lv2, u1h> {
        public final /* synthetic */ qc1 a;
        public final /* synthetic */ long b;
        public final /* synthetic */ long c;
        public final /* synthetic */ fi4 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(qc1 qc1Var, long j, long j2, fi4 fi4Var) {
            super(1);
            this.a = qc1Var;
            this.b = j;
            this.c = j2;
            this.d = fi4Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lv2 lv2Var) {
            invoke2(lv2Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lv2 lv2Var) {
            lv2Var.drawContent();
            wh4.m5069drawRectAsUm42w$default(lv2Var, this.a, this.b, this.c, 0.0f, this.d, null, 0, 104, null);
        }
    }

    @dza
    @edf
    public static final e border(@dza e eVar, @dza u91 u91Var, @dza lpe lpeVar) {
        return m4311borderziNgDLE(eVar, u91Var.m4636getWidthD9Ej5fM(), u91Var.getBrush(), lpeVar);
    }

    public static /* synthetic */ e border$default(e eVar, u91 u91Var, lpe lpeVar, int i, Object obj) {
        if ((i & 2) != 0) {
            lpeVar = zcd.getRectangleShape();
        }
        return border(eVar, u91Var, lpeVar);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: border-xT4_qwU, reason: not valid java name */
    public static final e m4309borderxT4_qwU(@dza e eVar, float f, long j, @dza lpe lpeVar) {
        return m4311borderziNgDLE(eVar, f, new p8f(j, null), lpeVar);
    }

    /* JADX INFO: renamed from: border-xT4_qwU$default, reason: not valid java name */
    public static /* synthetic */ e m4310borderxT4_qwU$default(e eVar, float f, long j, lpe lpeVar, int i, Object obj) {
        if ((i & 4) != 0) {
            lpeVar = zcd.getRectangleShape();
        }
        return m4309borderxT4_qwU(eVar, f, j, lpeVar);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: border-ziNgDLE, reason: not valid java name */
    public static final e m4311borderziNgDLE(@dza e eVar, float f, @dza qc1 qc1Var, @dza lpe lpeVar) {
        return eVar.then(new BorderModifierNodeElement(f, qc1Var, lpeVar, null));
    }

    private static final dtd createInsetRoundedRect(float f, dtd dtdVar) {
        return new dtd(f, f, dtdVar.getWidth() - f, dtdVar.getHeight() - f, m4313shrinkKibmq7A(dtdVar.m1496getTopLeftCornerRadiuskKHJgLs(), f), m4313shrinkKibmq7A(dtdVar.m1497getTopRightCornerRadiuskKHJgLs(), f), m4313shrinkKibmq7A(dtdVar.m1495getBottomRightCornerRadiuskKHJgLs(), f), m4313shrinkKibmq7A(dtdVar.m1494getBottomLeftCornerRadiuskKHJgLs(), f), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w1c createRoundRectPath(w1c w1cVar, dtd dtdVar, float f, boolean z) {
        w1cVar.reset();
        w1c.addRoundRect$default(w1cVar, dtdVar, null, 2, null);
        if (!z) {
            w1c w1cVarPath = hu.Path();
            w1c.addRoundRect$default(w1cVarPath, createInsetRoundedRect(f, dtdVar), null, 2, null);
            w1cVar.mo782opN5in7k0(w1cVar, w1cVarPath, u2c.b.m4583getDifferenceb3I0S0c());
        }
        return w1cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final vh4 drawContentWithoutBorder(nk1 nk1Var) {
        return nk1Var.onDrawWithContent(a.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawRectBorder-NsqcLGU, reason: not valid java name */
    public static final vh4 m4312drawRectBorderNsqcLGU(nk1 nk1Var, qc1 qc1Var, long j, long j2, boolean z, float f) {
        return nk1Var.onDrawWithContent(new b(qc1Var, z ? kib.b.m2915getZeroF1C5BW0() : j, z ? nk1Var.m3422getSizeNHjbRc() : j2, z ? oj5.a : new rmf(f, 0.0f, 0, 0, null, 30, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: shrink-Kibmq7A, reason: not valid java name */
    public static final long m4313shrinkKibmq7A(long j, float f) {
        return p03.CornerRadius(Math.max(0.0f, o03.m3534getXimpl(j) - f), Math.max(0.0f, o03.m3535getYimpl(j) - f));
    }
}
