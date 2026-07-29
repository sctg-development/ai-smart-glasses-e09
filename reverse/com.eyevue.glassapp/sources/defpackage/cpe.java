package defpackage;

import android.graphics.Shader;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class cpe {
    @dza
    /* JADX INFO: renamed from: ImageShader-F49vj9s, reason: not valid java name */
    public static final Shader m1076ImageShaderF49vj9s(@dza uf7 uf7Var, int i, int i2) {
        return cv.m1103ActualImageShaderF49vj9s(uf7Var, i, i2);
    }

    /* JADX INFO: renamed from: ImageShader-F49vj9s$default, reason: not valid java name */
    public static /* synthetic */ Shader m1077ImageShaderF49vj9s$default(uf7 uf7Var, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = mag.b.m3261getClamp3opZhB0();
        }
        if ((i3 & 4) != 0) {
            i2 = mag.b.m3261getClamp3opZhB0();
        }
        return m1076ImageShaderF49vj9s(uf7Var, i, i2);
    }

    @dza
    /* JADX INFO: renamed from: LinearGradientShader-VjE6UOU, reason: not valid java name */
    public static final Shader m1078LinearGradientShaderVjE6UOU(long j, long j2, @dza List<e92> list, @k1b List<Float> list2, int i) {
        return cv.m1104ActualLinearGradientShaderVjE6UOU(j, j2, list, list2, i);
    }

    /* JADX INFO: renamed from: LinearGradientShader-VjE6UOU$default, reason: not valid java name */
    public static /* synthetic */ Shader m1079LinearGradientShaderVjE6UOU$default(long j, long j2, List list, List list2, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            list2 = null;
        }
        List list3 = list2;
        if ((i2 & 16) != 0) {
            i = mag.b.m3261getClamp3opZhB0();
        }
        return m1078LinearGradientShaderVjE6UOU(j, j2, list, list3, i);
    }

    @dza
    /* JADX INFO: renamed from: RadialGradientShader-8uybcMk, reason: not valid java name */
    public static final Shader m1080RadialGradientShader8uybcMk(long j, float f, @dza List<e92> list, @k1b List<Float> list2, int i) {
        return cv.m1105ActualRadialGradientShader8uybcMk(j, f, list, list2, i);
    }

    /* JADX INFO: renamed from: RadialGradientShader-8uybcMk$default, reason: not valid java name */
    public static /* synthetic */ Shader m1081RadialGradientShader8uybcMk$default(long j, float f, List list, List list2, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            list2 = null;
        }
        List list3 = list2;
        if ((i2 & 16) != 0) {
            i = mag.b.m3261getClamp3opZhB0();
        }
        return m1080RadialGradientShader8uybcMk(j, f, list, list3, i);
    }

    @dza
    /* JADX INFO: renamed from: SweepGradientShader-9KIMszo, reason: not valid java name */
    public static final Shader m1082SweepGradientShader9KIMszo(long j, @dza List<e92> list, @k1b List<Float> list2) {
        return cv.m1106ActualSweepGradientShader9KIMszo(j, list, list2);
    }

    /* JADX INFO: renamed from: SweepGradientShader-9KIMszo$default, reason: not valid java name */
    public static /* synthetic */ Shader m1083SweepGradientShader9KIMszo$default(long j, List list, List list2, int i, Object obj) {
        if ((i & 4) != 0) {
            list2 = null;
        }
        return m1082SweepGradientShader9KIMszo(j, list, list2);
    }
}
