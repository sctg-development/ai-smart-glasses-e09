package defpackage;

import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@smd(29)
public final class bx6 extends zw6 {
    public static final int f = 8;

    @dza
    public final CharSequence d;

    @dza
    public final TextPaint e;

    public bx6(@dza CharSequence charSequence, @dza TextPaint textPaint) {
        this.d = charSequence;
        this.e = textPaint;
    }

    @Override // defpackage.zw6
    public int next(int i) {
        TextPaint textPaint = this.e;
        CharSequence charSequence = this.d;
        return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
    }

    @Override // defpackage.zw6
    public int previous(int i) {
        TextPaint textPaint = this.e;
        CharSequence charSequence = this.d;
        return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
    }
}
