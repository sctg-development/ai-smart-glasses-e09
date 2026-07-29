package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class v1i extends b9i {
    public final /* synthetic */ y1i C;
    public final /* synthetic */ IBinder m;

    public v1i(y1i y1iVar, IBinder iBinder) {
        this.C = y1iVar;
        this.m = iBinder;
    }

    @Override // defpackage.b9i
    public final void b() {
        this.C.a.n = (IInterface) this.C.a.i.a(this.m);
        z1i.r(this.C.a);
        this.C.a.g = false;
        Iterator it = this.C.a.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.C.a.d.clear();
    }
}
