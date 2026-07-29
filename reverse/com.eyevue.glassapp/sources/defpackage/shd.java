package defpackage;

import android.graphics.RenderEffect;

/* JADX INFO: loaded from: classes.dex */
@smd(31)
public final class shd {

    @dza
    public static final shd a = new shd();

    private shd() {
    }

    @la4
    @dza
    /* JADX INFO: renamed from: createBlurEffect-8A-3gB4, reason: not valid java name */
    public final RenderEffect m4340createBlurEffect8A3gB4(@k1b mhd mhdVar, float f, float f2, int i) {
        return mhdVar == null ? RenderEffect.createBlurEffect(f, f2, pv.m3880toAndroidTileMode0vamqd0(i)) : RenderEffect.createBlurEffect(f, f2, mhdVar.asAndroidRenderEffect(), pv.m3880toAndroidTileMode0vamqd0(i));
    }

    @la4
    @dza
    /* JADX INFO: renamed from: createOffsetEffect-Uv8p0NA, reason: not valid java name */
    public final RenderEffect m4341createOffsetEffectUv8p0NA(@k1b mhd mhdVar, long j) {
        return mhdVar == null ? RenderEffect.createOffsetEffect(kib.m2899getXimpl(j), kib.m2900getYimpl(j)) : RenderEffect.createOffsetEffect(kib.m2899getXimpl(j), kib.m2900getYimpl(j), mhdVar.asAndroidRenderEffect());
    }
}
