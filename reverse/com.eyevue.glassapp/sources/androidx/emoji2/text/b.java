package androidx.emoji2.text;

import android.text.TextPaint;
import defpackage.c00;
import defpackage.fpd;
import defpackage.kya;
import defpackage.qvb;

/* JADX INFO: loaded from: classes3.dex */
@c00
@fpd({fpd.a.LIBRARY})
public class b implements c.f {
    public static final int b = 10;
    public static final ThreadLocal<StringBuilder> c = new ThreadLocal<>();
    public final TextPaint a;

    public b() {
        TextPaint textPaint = new TextPaint();
        this.a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    private static StringBuilder getStringBuilder() {
        ThreadLocal<StringBuilder> threadLocal = c;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return threadLocal.get();
    }

    @Override // androidx.emoji2.text.c.f
    public boolean hasGlyph(@kya CharSequence charSequence, int i, int i2, int i3) {
        StringBuilder stringBuilder = getStringBuilder();
        stringBuilder.setLength(0);
        while (i < i2) {
            stringBuilder.append(charSequence.charAt(i));
            i++;
        }
        return qvb.hasGlyph(this.a, stringBuilder.toString());
    }
}
