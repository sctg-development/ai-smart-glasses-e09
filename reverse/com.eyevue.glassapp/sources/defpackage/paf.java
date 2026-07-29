package defpackage;

import android.text.Spanned;

/* JADX INFO: loaded from: classes.dex */
public final class paf {
    public static final boolean hasSpan(@dza Spanned spanned, @dza Class<?> cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public static final boolean hasSpan(@dza Spanned spanned, @dza Class<?> cls, int i, int i2) {
        return spanned.nextSpanTransition(i - 1, i2, cls) != i2;
    }
}
