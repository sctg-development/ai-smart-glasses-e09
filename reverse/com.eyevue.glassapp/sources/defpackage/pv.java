package defpackage;

import android.graphics.Shader;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class pv {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Shader.TileMode.values().length];
            try {
                iArr[Shader.TileMode.CLAMP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Shader.TileMode.MIRROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Shader.TileMode.REPEAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: isSupported-0vamqd0, reason: not valid java name */
    public static final boolean m3879isSupported0vamqd0(int i) {
        return Build.VERSION.SDK_INT >= 31 || !mag.m3257equalsimpl0(i, mag.b.m3262getDecal3opZhB0());
    }

    @dza
    /* JADX INFO: renamed from: toAndroidTileMode-0vamqd0, reason: not valid java name */
    public static final Shader.TileMode m3880toAndroidTileMode0vamqd0(int i) {
        mag.a aVar = mag.b;
        if (mag.m3257equalsimpl0(i, aVar.m3261getClamp3opZhB0())) {
            return Shader.TileMode.CLAMP;
        }
        if (mag.m3257equalsimpl0(i, aVar.m3264getRepeated3opZhB0())) {
            return Shader.TileMode.REPEAT;
        }
        if (mag.m3257equalsimpl0(i, aVar.m3263getMirror3opZhB0())) {
            return Shader.TileMode.MIRROR;
        }
        if (mag.m3257equalsimpl0(i, aVar.m3262getDecal3opZhB0()) && Build.VERSION.SDK_INT >= 31) {
            return nag.a.getFrameworkTileModeDecal();
        }
        return Shader.TileMode.CLAMP;
    }

    public static final int toComposeTileMode(@dza Shader.TileMode tileMode) {
        int i = a.a[tileMode.ordinal()];
        if (i == 1) {
            return mag.b.m3261getClamp3opZhB0();
        }
        if (i == 2) {
            return mag.b.m3263getMirror3opZhB0();
        }
        if (i != 3) {
            return (Build.VERSION.SDK_INT < 31 || tileMode != Shader.TileMode.DECAL) ? mag.b.m3261getClamp3opZhB0() : nag.a.m3365getComposeTileModeDecal3opZhB0();
        }
        return mag.b.m3264getRepeated3opZhB0();
    }
}
