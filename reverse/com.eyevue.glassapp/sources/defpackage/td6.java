package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@smd(31)
public final class td6 {

    @dza
    public static final td6 a = new td6();
    public static final int b = 0;

    private td6() {
    }

    @la4
    @smd(31)
    public final int fontWeightAdjustment(@dza Context context) {
        return context.getResources().getConfiguration().fontWeightAdjustment;
    }
}
