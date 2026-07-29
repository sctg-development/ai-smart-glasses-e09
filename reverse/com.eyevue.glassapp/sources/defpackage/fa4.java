package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes5.dex */
public final class fa4 extends View {
    public static final int b = 1;
    public int a;

    public fa4(Context context) {
        this(context, 1);
    }

    public void setBgColor(int i) {
        setBackgroundColor(i);
    }

    public fa4(Context context, int i) {
        this(context, i, 1);
    }

    public fa4(Context context, int i, int i2) {
        super(context);
        this.a = i;
        setBackgroundColor(lx1.k);
        if (this.a == 1) {
            setLayoutParams(new LinearLayout.LayoutParams(i2, -1));
        } else {
            setLayoutParams(new LinearLayout.LayoutParams(-1, i2));
        }
    }
}
