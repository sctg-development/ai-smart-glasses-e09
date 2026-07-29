package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public class mgh extends zhh implements qgh {
    public mgh(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }

    public static mgh c(ViewGroup viewGroup) {
        return (mgh) zhh.a(viewGroup);
    }

    @Override // defpackage.qgh
    public void add(@kya View view) {
        this.a.add(view);
    }

    @Override // defpackage.qgh
    public void remove(@kya View view) {
        this.a.remove(view);
    }
}
