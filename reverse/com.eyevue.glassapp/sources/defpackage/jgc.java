package defpackage;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPlatformMagnifier.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformMagnifier.android.kt\nandroidx/compose/foundation/PlatformMagnifierFactoryApi29Impl\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,202:1\n198#2:203\n*S KotlinDebug\n*F\n+ 1 PlatformMagnifier.android.kt\nandroidx/compose/foundation/PlatformMagnifierFactoryApi29Impl\n*L\n163#1:203\n*E\n"})
@smd(29)
@ddf(parameters = 1)
public final class jgc implements hgc {

    @dza
    public static final jgc b = new jgc();
    public static final boolean c = true;
    public static final int d = 0;

    @ddf(parameters = 1)
    @smd(29)
    public static final class a extends igc.a {
        public static final int c = 0;

        public a(@dza Magnifier magnifier) {
            super(magnifier);
        }

        @Override // igc.a, defpackage.ggc
        /* JADX INFO: renamed from: update-Wko1d7g */
        public void mo1958updateWko1d7g(long j, long j2, float f) {
            if (!Float.isNaN(f)) {
                getMagnifier().setZoom(f);
            }
            if (oib.m3586isSpecifiedk4lQ0M(j2)) {
                getMagnifier().show(kib.m2899getXimpl(j), kib.m2900getYimpl(j), kib.m2899getXimpl(j2), kib.m2900getYimpl(j2));
            } else {
                getMagnifier().show(kib.m2899getXimpl(j), kib.m2900getYimpl(j));
            }
        }
    }

    private jgc() {
    }

    @Override // defpackage.hgc
    public boolean getCanUpdateZoom() {
        return c;
    }

    @Override // defpackage.hgc
    @dza
    /* JADX INFO: renamed from: create-nHHXs2Y */
    public a mo2173createnHHXs2Y(@dza View view, boolean z, long j, float f, float f2, boolean z2, @dza cz3 cz3Var, float f3) {
        if (z) {
            return new a(new Magnifier(view));
        }
        long jMo649toSizeXkaWNTQ = cz3Var.mo649toSizeXkaWNTQ(j);
        float fMo648toPx0680j_4 = cz3Var.mo648toPx0680j_4(f);
        float fMo648toPx0680j_5 = cz3Var.mo648toPx0680j_4(f2);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jMo649toSizeXkaWNTQ != rp7.d) {
            builder.setSize(fq9.roundToInt(v3f.m4818getWidthimpl(jMo649toSizeXkaWNTQ)), fq9.roundToInt(v3f.m4815getHeightimpl(jMo649toSizeXkaWNTQ)));
        }
        if (!Float.isNaN(fMo648toPx0680j_4)) {
            builder.setCornerRadius(fMo648toPx0680j_4);
        }
        if (!Float.isNaN(fMo648toPx0680j_5)) {
            builder.setElevation(fMo648toPx0680j_5);
        }
        if (!Float.isNaN(f3)) {
            builder.setInitialZoom(f3);
        }
        builder.setClippingEnabled(z2);
        return new a(builder.build());
    }
}
