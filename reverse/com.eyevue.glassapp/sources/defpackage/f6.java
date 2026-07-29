package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class f6 extends ClickableSpan {

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static final String d = "ACCESSIBILITY_CLICKABLE_SPAN_ID";
    public final int a;
    public final i7 b;
    public final int c;

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public f6(int i, @kya i7 i7Var, int i2) {
        this.a = i;
        this.b = i7Var;
        this.c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@kya View view) {
        Bundle bundle = new Bundle();
        bundle.putInt(d, this.a);
        this.b.performAction(this.c, bundle);
    }
}
