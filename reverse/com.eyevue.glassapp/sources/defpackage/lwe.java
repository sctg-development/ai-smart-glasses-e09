package defpackage;

import android.graphics.PointF;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public class lwe implements q8e {
    public PointF a;
    public q8e b;
    public boolean c = true;

    @Override // defpackage.q8e
    public boolean canLoadMore(View view) {
        q8e q8eVar = this.b;
        return q8eVar != null ? q8eVar.canLoadMore(view) : p5f.canLoadMore(view, this.a, this.c);
    }

    @Override // defpackage.q8e
    public boolean canRefresh(View view) {
        q8e q8eVar = this.b;
        return q8eVar != null ? q8eVar.canRefresh(view) : p5f.canRefresh(view, this.a);
    }
}
