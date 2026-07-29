package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class p1g extends CharacterStyle {
    public static final int c = 0;
    public final boolean a;
    public final boolean b;

    public p1g(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean isStrikethroughText() {
        return this.b;
    }

    public final boolean isUnderlineText() {
        return this.a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@dza TextPaint textPaint) {
        textPaint.setUnderlineText(this.a);
        textPaint.setStrikeThruText(this.b);
    }
}
