package defpackage;

import android.graphics.BlendModeColorFilter;

/* JADX INFO: loaded from: classes.dex */
@smd(29)
public final class b41 {

    @dza
    public static final b41 a = new b41();

    private b41() {
    }

    @la4
    @dza
    /* JADX INFO: renamed from: BlendModeColorFilter-xETnrds, reason: not valid java name */
    public final BlendModeColorFilter m857BlendModeColorFilterxETnrds(long j, int i) {
        a41.a();
        return z31.a(p92.m3839toArgb8_81llA(j), xp.m5231toAndroidBlendModes9anfk8(i));
    }

    @la4
    @dza
    public final v31 createBlendModeColorFilter(@dza BlendModeColorFilter blendModeColorFilter) {
        return new v31(p92.Color(blendModeColorFilter.getColor()), xp.toComposeBlendMode(blendModeColorFilter.getMode()), blendModeColorFilter, null);
    }
}
