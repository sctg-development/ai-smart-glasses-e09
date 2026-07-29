package defpackage;

import android.graphics.Typeface;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@qz3(message = "This path for preloading fonts is not supported")
public final class xr implements rv {
    public static final int b = 0;

    @dza
    public final lc6 a = lc6.b.getDefault();

    @Override // defpackage.tvg
    @dza
    public lc6 getFontFamily() {
        return this.a;
    }

    @Override // defpackage.rv
    @dza
    /* JADX INFO: renamed from: getNativeTypeface-PYhJU0U */
    public Typeface mo3800getNativeTypefacePYhJU0U(@dza rd6 rd6Var, int i, int i2) {
        return Build.VERSION.SDK_INT < 28 ? Typeface.defaultFromStyle(vs.m4922getAndroidTypefaceStyleFO1MlWM(rd6Var, i)) : hwg.a.create(Typeface.DEFAULT, rd6Var.getWeight(), nd6.m3390equalsimpl0(i, nd6.b.m3396getItalic_LCdwA()));
    }
}
