package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class ms2 implements wfb<jwd, jwd> {
    public final AtomicReference<c4b<jwd>> a = new AtomicReference<>();

    public class a implements k8 {
        public a() {
        }

        @Override // defpackage.k8
        public void run() {
            ms2.this.a.set(null);
        }
    }

    @Override // defpackage.wfb
    /* JADX INFO: renamed from: apply */
    public deb<jwd> apply2(c4b<jwd> c4bVar) {
        synchronized (this.a) {
            try {
                c4b<jwd> c4bVar2 = this.a.get();
                if (c4bVar2 != null) {
                    return c4bVar2;
                }
                c4b<jwd> c4bVarRefCount = c4bVar.doFinally(new a()).replay(1).refCount();
                this.a.set(c4bVarRefCount);
                return c4bVarRefCount;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
