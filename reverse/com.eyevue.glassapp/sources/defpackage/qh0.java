package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import androidx.transition.c;
import androidx.transition.i;
import androidx.transition.v;

/* JADX INFO: loaded from: classes3.dex */
public class qh0 extends v {
    public qh0() {
        init();
    }

    private void init() {
        setOrdering(1);
        addTransition(new i(2)).addTransition(new c()).addTransition(new i(1));
    }

    public qh0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }
}
