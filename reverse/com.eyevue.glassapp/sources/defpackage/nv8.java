package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class nv8 extends tm1<kab.a, kab, b> {
    public static final int C = 0;
    public static final int F = 1;
    public static final int H = 2;
    public static final int L = 3;
    public static final int M = 4;
    public static final wmc.c<b> m = new wmc.c<>(10);
    public static final tm1.a<kab.a, kab, b> N = new a();

    public class a extends tm1.a<kab.a, kab, b> {
        @Override // tm1.a
        public void onNotifyCallback(kab.a aVar, kab kabVar, int i, b bVar) {
            if (i == 1) {
                aVar.onItemRangeChanged(kabVar, bVar.a, bVar.b);
                return;
            }
            if (i == 2) {
                aVar.onItemRangeInserted(kabVar, bVar.a, bVar.b);
                return;
            }
            if (i == 3) {
                aVar.onItemRangeMoved(kabVar, bVar.a, bVar.c, bVar.b);
            } else if (i != 4) {
                aVar.onChanged(kabVar);
            } else {
                aVar.onItemRangeRemoved(kabVar, bVar.a, bVar.b);
            }
        }
    }

    public static class b {
        public int a;
        public int b;
        public int c;
    }

    public nv8() {
        super(N);
    }

    private static b acquire(int i, int i2, int i3) {
        b bVarAcquire = m.acquire();
        if (bVarAcquire == null) {
            bVarAcquire = new b();
        }
        bVarAcquire.a = i;
        bVarAcquire.c = i2;
        bVarAcquire.b = i3;
        return bVarAcquire;
    }

    public void notifyChanged(@kya kab kabVar) {
        notifyCallbacks(kabVar, 0, (b) null);
    }

    public void notifyInserted(@kya kab kabVar, int i, int i2) {
        notifyCallbacks(kabVar, 2, acquire(i, 0, i2));
    }

    public void notifyMoved(@kya kab kabVar, int i, int i2, int i3) {
        notifyCallbacks(kabVar, 3, acquire(i, i2, i3));
    }

    public void notifyRemoved(@kya kab kabVar, int i, int i2) {
        notifyCallbacks(kabVar, 4, acquire(i, 0, i2));
    }

    @Override // defpackage.tm1
    public synchronized void notifyCallbacks(@kya kab kabVar, int i, b bVar) {
        super.notifyCallbacks(kabVar, i, bVar);
        if (bVar != null) {
            m.release(bVar);
        }
    }

    public void notifyChanged(@kya kab kabVar, int i, int i2) {
        notifyCallbacks(kabVar, 1, acquire(i, 0, i2));
    }
}
