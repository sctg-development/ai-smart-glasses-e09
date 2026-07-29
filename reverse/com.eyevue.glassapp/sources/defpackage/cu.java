package defpackage;

import android.graphics.ComposePathEffect;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.PathDashPathEffect;
import android.graphics.PathEffect;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidPathEffect.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPathEffect.android.kt\nandroidx/compose/ui/graphics/AndroidPathEffect_androidKt\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n*L\n1#1,67:1\n38#2,5:68\n*S KotlinDebug\n*F\n+ 1 AndroidPathEffect.android.kt\nandroidx/compose/ui/graphics/AndroidPathEffect_androidKt\n*L\n53#1:68,5\n*E\n"})
public final class cu {
    @dza
    public static final b2c actualChainPathEffect(@dza b2c b2cVar, @dza b2c b2cVar2) {
        t08.checkNotNull(b2cVar, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        PathEffect nativePathEffect = ((bu) b2cVar).getNativePathEffect();
        t08.checkNotNull(b2cVar2, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        return new bu(new ComposePathEffect(nativePathEffect, ((bu) b2cVar2).getNativePathEffect()));
    }

    @dza
    public static final b2c actualCornerPathEffect(float f) {
        return new bu(new CornerPathEffect(f));
    }

    @dza
    public static final b2c actualDashPathEffect(@dza float[] fArr, float f) {
        return new bu(new DashPathEffect(fArr, f));
    }

    @dza
    /* JADX INFO: renamed from: actualStampedPathEffect-7aD1DOk, reason: not valid java name */
    public static final b2c m1091actualStampedPathEffect7aD1DOk(@dza w1c w1cVar, float f, float f2, int i) {
        if (w1cVar instanceof au) {
            return new bu(new PathDashPathEffect(((au) w1cVar).getInternalPath(), f, f2, m1092toAndroidPathDashPathEffectStyleoQv6xUo(i)));
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @dza
    public static final PathEffect asAndroidPathEffect(@dza b2c b2cVar) {
        t08.checkNotNull(b2cVar, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        return ((bu) b2cVar).getNativePathEffect();
    }

    @dza
    /* JADX INFO: renamed from: toAndroidPathDashPathEffectStyle-oQv6xUo, reason: not valid java name */
    public static final PathDashPathEffect.Style m1092toAndroidPathDashPathEffectStyleoQv6xUo(int i) {
        qdf.a aVar = qdf.b;
        if (qdf.m3954equalsimpl0(i, aVar.m3958getMorphYpspkwk())) {
            return PathDashPathEffect.Style.MORPH;
        }
        if (qdf.m3954equalsimpl0(i, aVar.m3959getRotateYpspkwk())) {
            return PathDashPathEffect.Style.ROTATE;
        }
        return qdf.m3954equalsimpl0(i, aVar.m3960getTranslateYpspkwk()) ? PathDashPathEffect.Style.TRANSLATE : PathDashPathEffect.Style.TRANSLATE;
    }

    @dza
    public static final b2c toComposePathEffect(@dza PathEffect pathEffect) {
        return new bu(pathEffect);
    }
}
