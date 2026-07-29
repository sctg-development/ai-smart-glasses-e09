package defpackage;

import android.util.SparseArray;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/* JADX INFO: loaded from: classes5.dex */
@SuppressFBWarnings({"BC"})
public class qx8 implements px8.a, ux8.b<b> {
    public a a;

    public interface a {
        void blockEnd(@kya rf4 rf4Var, int i, l41 l41Var, @kya fbf fbfVar);

        void infoReady(@kya rf4 rf4Var, @kya kb1 kb1Var, boolean z, @kya b bVar);

        void progress(@kya rf4 rf4Var, long j, @kya fbf fbfVar);

        void progressBlock(@kya rf4 rf4Var, int i, long j, @kya fbf fbfVar);

        void taskEnd(@kya rf4 rf4Var, @kya pt4 pt4Var, @l1b Exception exc, @kya fbf fbfVar);
    }

    public static class b extends px8.c {
        public fbf e;
        public SparseArray<fbf> f;

        public b(int i) {
            super(i);
        }

        public fbf getBlockSpeed(int i) {
            return this.f.get(i);
        }

        public fbf getTaskSpeed() {
            return this.e;
        }

        @Override // px8.c, ux8.a
        public void onInfoValid(@kya kb1 kb1Var) {
            super.onInfoValid(kb1Var);
            this.e = new fbf();
            this.f = new SparseArray<>();
            int blockCount = kb1Var.getBlockCount();
            for (int i = 0; i < blockCount; i++) {
                this.f.put(i, new fbf());
            }
        }
    }

    @Override // px8.a
    public boolean dispatchBlockEnd(rf4 rf4Var, int i, px8.c cVar) {
        b bVar = (b) cVar;
        bVar.f.get(i).endTask();
        a aVar = this.a;
        if (aVar == null) {
            return true;
        }
        aVar.blockEnd(rf4Var, i, cVar.b.getBlock(i), bVar.getBlockSpeed(i));
        return true;
    }

    @Override // px8.a
    public boolean dispatchFetchProgress(@kya rf4 rf4Var, int i, long j, @kya px8.c cVar) {
        b bVar = (b) cVar;
        bVar.f.get(i).downloading(j);
        bVar.e.downloading(j);
        a aVar = this.a;
        if (aVar == null) {
            return true;
        }
        aVar.progressBlock(rf4Var, i, cVar.d.get(i).longValue(), bVar.getBlockSpeed(i));
        this.a.progress(rf4Var, cVar.c, bVar.e);
        return true;
    }

    @Override // px8.a
    public boolean dispatchInfoReady(rf4 rf4Var, @kya kb1 kb1Var, boolean z, @kya px8.c cVar) {
        a aVar = this.a;
        if (aVar == null) {
            return true;
        }
        aVar.infoReady(rf4Var, kb1Var, z, (b) cVar);
        return true;
    }

    @Override // px8.a
    public boolean dispatchTaskEnd(rf4 rf4Var, pt4 pt4Var, @l1b Exception exc, @kya px8.c cVar) {
        fbf fbfVar = ((b) cVar).e;
        if (fbfVar != null) {
            fbfVar.endTask();
        } else {
            fbfVar = new fbf();
        }
        a aVar = this.a;
        if (aVar == null) {
            return true;
        }
        aVar.taskEnd(rf4Var, pt4Var, exc, fbfVar);
        return true;
    }

    public void setCallback(a aVar) {
        this.a = aVar;
    }

    @Override // ux8.b
    public b create(int i) {
        return new b(i);
    }
}
