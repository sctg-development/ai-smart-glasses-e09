package defpackage;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class tv implements rv {
    public static final int c = 8;

    @dza
    public final Typeface a;

    @k1b
    public final lc6 b;

    public tv(@dza Typeface typeface) {
        this.a = typeface;
    }

    @Override // defpackage.tvg
    @k1b
    public lc6 getFontFamily() {
        return this.b;
    }

    @Override // defpackage.rv
    @dza
    /* JADX INFO: renamed from: getNativeTypeface-PYhJU0U */
    public Typeface mo3800getNativeTypefacePYhJU0U(@dza rd6 rd6Var, int i, int i2) {
        return this.a;
    }

    @dza
    public final Typeface getTypeface() {
        return this.a;
    }
}
