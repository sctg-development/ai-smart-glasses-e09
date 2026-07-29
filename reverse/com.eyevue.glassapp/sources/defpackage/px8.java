package defpackage;

import android.util.SparseArray;
import px8.c;

/* JADX INFO: loaded from: classes5.dex */
public class px8<T extends c> implements sx8 {
    public b a;
    public a b;
    public final ux8<T> c;

    public interface a {
        boolean dispatchBlockEnd(rf4 rf4Var, int i, c cVar);

        boolean dispatchFetchProgress(@kya rf4 rf4Var, int i, long j, @kya c cVar);

        boolean dispatchInfoReady(rf4 rf4Var, @kya kb1 kb1Var, boolean z, @kya c cVar);

        boolean dispatchTaskEnd(rf4 rf4Var, pt4 pt4Var, @l1b Exception exc, @kya c cVar);
    }

    public interface b {
        void blockEnd(rf4 rf4Var, int i, l41 l41Var);

        void infoReady(rf4 rf4Var, @kya kb1 kb1Var, boolean z, @kya c cVar);

        void progress(rf4 rf4Var, long j);

        void progressBlock(rf4 rf4Var, int i, long j);

        void taskEnd(rf4 rf4Var, pt4 pt4Var, @l1b Exception exc, @kya c cVar);
    }

    public static class c implements ux8.a {
        public final int a;
        public kb1 b;
        public long c;
        public SparseArray<Long> d;

        public c(int i) {
            this.a = i;
        }

        public SparseArray<Long> a() {
            return this.d;
        }

        public SparseArray<Long> cloneBlockCurrentOffsetMap() {
            return this.d.clone();
        }

        public long getBlockCurrentOffset(int i) {
            return this.d.get(i).longValue();
        }

        public long getCurrentOffset() {
            return this.c;
        }

        @Override // ux8.a
        public int getId() {
            return this.a;
        }

        public kb1 getInfo() {
            return this.b;
        }

        @Override // ux8.a
        public void onInfoValid(@kya kb1 kb1Var) {
            this.b = kb1Var;
            this.c = kb1Var.getTotalOffset();
            SparseArray<Long> sparseArray = new SparseArray<>();
            int blockCount = kb1Var.getBlockCount();
            for (int i = 0; i < blockCount; i++) {
                sparseArray.put(i, Long.valueOf(kb1Var.getBlock(i).getCurrentOffset()));
            }
            this.d = sparseArray;
        }
    }

    public px8(ux8<T> ux8Var) {
        this.c = ux8Var;
    }

    public void fetchEnd(rf4 rf4Var, int i) {
        b bVar;
        c cVar = (c) this.c.b(rf4Var, rf4Var.getInfo());
        if (cVar == null) {
            return;
        }
        a aVar = this.b;
        if ((aVar == null || !aVar.dispatchBlockEnd(rf4Var, i, cVar)) && (bVar = this.a) != null) {
            bVar.blockEnd(rf4Var, i, cVar.b.getBlock(i));
        }
    }

    public void fetchProgress(rf4 rf4Var, int i, long j) {
        b bVar;
        c cVar = (c) this.c.b(rf4Var, rf4Var.getInfo());
        if (cVar == null) {
            return;
        }
        long jLongValue = cVar.d.get(i).longValue() + j;
        cVar.d.put(i, Long.valueOf(jLongValue));
        cVar.c += j;
        a aVar = this.b;
        if ((aVar == null || !aVar.dispatchFetchProgress(rf4Var, i, j, cVar)) && (bVar = this.a) != null) {
            bVar.progressBlock(rf4Var, i, jLongValue);
            this.a.progress(rf4Var, cVar.c);
        }
    }

    public a getAssistExtend() {
        return this.b;
    }

    public void infoReady(rf4 rf4Var, kb1 kb1Var, boolean z) {
        b bVar;
        c cVar = (c) this.c.a(rf4Var, kb1Var);
        a aVar = this.b;
        if ((aVar == null || !aVar.dispatchInfoReady(rf4Var, kb1Var, z, cVar)) && (bVar = this.a) != null) {
            bVar.infoReady(rf4Var, kb1Var, z, cVar);
        }
    }

    @Override // defpackage.sx8
    public boolean isAlwaysRecoverAssistModel() {
        return this.c.isAlwaysRecoverAssistModel();
    }

    @Override // defpackage.sx8
    public void setAlwaysRecoverAssistModel(boolean z) {
        this.c.setAlwaysRecoverAssistModel(z);
    }

    @Override // defpackage.sx8
    public void setAlwaysRecoverAssistModelIfNotSet(boolean z) {
        this.c.setAlwaysRecoverAssistModelIfNotSet(z);
    }

    public void setAssistExtend(@kya a aVar) {
        this.b = aVar;
    }

    public void setCallback(@kya b bVar) {
        this.a = bVar;
    }

    public synchronized void taskEnd(rf4 rf4Var, pt4 pt4Var, @l1b Exception exc) {
        c cVar = (c) this.c.c(rf4Var, rf4Var.getInfo());
        a aVar = this.b;
        if (aVar == null || !aVar.dispatchTaskEnd(rf4Var, pt4Var, exc, cVar)) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.taskEnd(rf4Var, pt4Var, exc, cVar);
            }
        }
    }

    public px8(ux8.b<T> bVar) {
        this.c = new ux8<>(bVar);
    }
}
