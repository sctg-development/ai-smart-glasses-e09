package defpackage;

import android.graphics.Typeface;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@qz3(message = "This path for preloading loading fonts is not supported.")
public final class ws implements rv {
    public static final int c = 8;

    @dza
    public final lc6 a;

    @dza
    public final Typeface b;

    public ws(@dza rq6 rq6Var) {
        this.a = rq6Var;
        Typeface typefaceCreate = Typeface.create(rq6Var.getName(), 0);
        t08.checkNotNull(typefaceCreate);
        this.b = typefaceCreate;
    }

    /* JADX INFO: renamed from: buildStyledTypeface-FO1MlWM, reason: not valid java name */
    private final Typeface m5133buildStyledTypefaceFO1MlWM(rd6 rd6Var, int i) {
        return Build.VERSION.SDK_INT < 28 ? Typeface.create(this.b, vs.m4922getAndroidTypefaceStyleFO1MlWM(rd6Var, i)) : hwg.a.create(this.b, rd6Var.getWeight(), nd6.m3390equalsimpl0(i, nd6.b.m3396getItalic_LCdwA()));
    }

    @Override // defpackage.tvg
    @dza
    public lc6 getFontFamily() {
        return this.a;
    }

    @Override // defpackage.rv
    @dza
    /* JADX INFO: renamed from: getNativeTypeface-PYhJU0U */
    public Typeface mo3800getNativeTypefacePYhJU0U(@dza rd6 rd6Var, int i, int i2) {
        return m5133buildStyledTypefaceFO1MlWM(rd6Var, i);
    }
}
