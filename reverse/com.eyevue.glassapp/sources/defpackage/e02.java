package defpackage;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class e02 extends g6 {
    public final i7.a a;

    public e02(Context context, int i) {
        this.a = new i7.a(16, context.getString(i));
    }

    @Override // defpackage.g6
    public void onInitializeAccessibilityNodeInfo(View view, i7 i7Var) {
        super.onInitializeAccessibilityNodeInfo(view, i7Var);
        i7Var.addAction(this.a);
    }
}
