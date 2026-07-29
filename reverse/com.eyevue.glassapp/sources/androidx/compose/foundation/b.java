package androidx.compose.foundation;

import androidx.compose.foundation.b;
import defpackage.cz3;
import defpackage.dza;
import defpackage.edf;
import defpackage.my;
import defpackage.nef;
import defpackage.nn4;
import defpackage.ny;
import defpackage.p9f;
import defpackage.stg;
import defpackage.th9;
import defpackage.vh9;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBasicMarquee.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicMarquee.kt\nandroidx/compose/foundation/BasicMarqueeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,507:1\n1#2:508\n*E\n"})
public final class b {
    @dza
    /* JADX INFO: renamed from: MarqueeSpacing-0680j_4, reason: not valid java name */
    public static final vh9 m252MarqueeSpacing0680j_4(final float f) {
        return new vh9() { // from class: vt0
            @Override // defpackage.vh9
            public final int calculateSpacing(cz3 cz3Var, int i, int i2) {
                return b.MarqueeSpacing_0680j_4$lambda$1(f, cz3Var, i, i2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MarqueeSpacing_0680j_4$lambda$1(float f, cz3 cz3Var, int i, int i2) {
        return cz3Var.mo642roundToPx0680j_4(f);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: basicMarquee-1Mj1MLw, reason: not valid java name */
    public static final androidx.compose.ui.e m254basicMarquee1Mj1MLw(@dza androidx.compose.ui.e eVar, int i, int i2, int i3, int i4, @dza vh9 vh9Var, float f) {
        return eVar.then(new MarqueeModifierElement(i, i2, i3, i4, vh9Var, f, null));
    }

    /* JADX INFO: renamed from: basicMarquee-1Mj1MLw$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m255basicMarquee1Mj1MLw$default(androidx.compose.ui.e eVar, int i, int i2, int i3, int i4, vh9 vh9Var, float f, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = th9.a.getIterations();
        }
        if ((i5 & 2) != 0) {
            i2 = h.b.m315getImmediatelyZbEOnfQ();
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            i3 = th9.a.getRepeatDelayMillis();
        }
        int i7 = i3;
        if ((i5 & 8) != 0) {
            i4 = h.m311equalsimpl0(i6, h.b.m315getImmediatelyZbEOnfQ()) ? i7 : 0;
        }
        int i8 = i4;
        if ((i5 & 16) != 0) {
            vh9Var = th9.a.getSpacing();
        }
        vh9 vh9Var2 = vh9Var;
        if ((i5 & 32) != 0) {
            f = th9.a.m4495getVelocityD9Ej5fM();
        }
        return m254basicMarquee1Mj1MLw(eVar, i, i6, i7, i8, vh9Var2, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createMarqueeAnimationSpec-Z4HSEVQ, reason: not valid java name */
    public static final my<Float> m256createMarqueeAnimationSpecZ4HSEVQ(int i, float f, int i2, int i3, float f2, cz3 cz3Var) {
        stg<Float> stgVarVelocityBasedTween = velocityBasedTween(Math.abs(cz3Var.mo648toPx0680j_4(f2)), f, i3);
        long jM3408constructorimpl$default = nef.m3408constructorimpl$default((-i3) + i2, 0, 2, null);
        return i == Integer.MAX_VALUE ? ny.m3521infiniteRepeatable9IiC70o$default(stgVarVelocityBasedTween, null, jM3408constructorimpl$default, 2, null) : ny.m3523repeatable91I0pcU$default(i, stgVarVelocityBasedTween, null, jM3408constructorimpl$default, 4, null);
    }

    private static final stg<Float> velocityBasedTween(float f, float f2, int i) {
        return ny.tween((int) Math.ceil(f2 / (f / 1000.0f)), i, nn4.getLinearEasing());
    }
}
