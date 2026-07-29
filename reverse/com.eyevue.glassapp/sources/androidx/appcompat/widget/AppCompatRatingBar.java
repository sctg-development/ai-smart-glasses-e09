package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import androidx.appcompat.R;
import defpackage.c8g;
import defpackage.kya;
import defpackage.l1b;
import defpackage.p20;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatRatingBar extends RatingBar {
    public final p20 a;

    public AppCompatRatingBar(@kya Context context) {
        this(context, null);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmapA = this.a.a();
        if (bitmapA != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapA.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }

    public AppCompatRatingBar(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.ratingBarStyle);
    }

    public AppCompatRatingBar(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c8g.checkAppCompatTheme(this, getContext());
        p20 p20Var = new p20(this);
        this.a = p20Var;
        p20Var.b(attributeSet, i);
    }
}
