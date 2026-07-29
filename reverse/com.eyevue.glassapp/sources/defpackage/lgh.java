package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public class lgh extends aih implements pgh {
    public lgh(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }

    public static lgh b(ViewGroup viewGroup) {
        return (lgh) aih.a(viewGroup);
    }

    @Override // defpackage.pgh
    public void add(@kya View view) {
        this.a.add(view);
    }

    @Override // defpackage.pgh
    public void remove(@kya View view) {
        this.a.remove(view);
    }
}
