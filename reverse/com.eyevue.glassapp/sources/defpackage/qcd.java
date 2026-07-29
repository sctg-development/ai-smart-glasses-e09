package defpackage;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class qcd implements TypeEvaluator<Rect> {
    public final Rect a;

    public qcd(@kya Rect rect) {
        this.a = rect;
    }

    @Override // android.animation.TypeEvaluator
    public Rect evaluate(float f, @kya Rect rect, @kya Rect rect2) {
        int i = rect.left;
        int i2 = i + ((int) ((rect2.left - i) * f));
        int i3 = rect.top;
        int i4 = i3 + ((int) ((rect2.top - i3) * f));
        int i5 = rect.right;
        int i6 = i5 + ((int) ((rect2.right - i5) * f));
        int i7 = rect.bottom;
        this.a.set(i2, i4, i6, i7 + ((int) ((rect2.bottom - i7) * f)));
        return this.a;
    }
}
