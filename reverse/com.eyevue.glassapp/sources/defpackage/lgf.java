package defpackage;

import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
@smd(33)
public final class lgf {

    @dza
    public static final lgf a = new lgf();

    private lgf() {
    }

    @lb8
    @la4
    public static final boolean isFallbackLineSpacingEnabled(@dza StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    @lb8
    @la4
    public static final void setLineBreakConfig(@dza StaticLayout.Builder builder, int i, int i2) {
        builder.setLineBreakConfig(kgf.a().setLineBreakStyle(i).setLineBreakWordStyle(i2).build());
    }
}
