package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class ox8 implements sx8, ux8.b<b> {
    public final ux8<b> a;
    public a b;

    public interface a {
        void connected(@kya rf4 rf4Var, @nu7(from = 0) int i, @nu7(from = 0) long j, @nu7(from = 0) long j2);

        void progress(@kya rf4 rf4Var, @nu7(from = 0) long j, @nu7(from = 0) long j2);

        void retry(@kya rf4 rf4Var, @kya spd spdVar);

        void taskEnd(@kya rf4 rf4Var, @kya pt4 pt4Var, @l1b Exception exc, @kya b bVar);

        void taskStart(@kya rf4 rf4Var, @kya b bVar);
    }

    public static class b implements ux8.a {
        public final int a;
        public Boolean b;
        public Boolean c;
        public volatile Boolean d;
        public int e;
        public long f;
        public final AtomicLong g = new AtomicLong();

        public b(int i) {
            this.a = i;
        }

        @Override // ux8.a
        public int getId() {
            return this.a;
        }

        public long getTotalLength() {
            return this.f;
        }

        @Override // ux8.a
        public void onInfoValid(@kya kb1 kb1Var) {
            this.e = kb1Var.getBlockCount();
            this.f = kb1Var.getTotalLength();
            this.g.set(kb1Var.getTotalOffset());
            if (this.b == null) {
                this.b = Boolean.FALSE;
            }
            if (this.c == null) {
                this.c = Boolean.valueOf(this.g.get() > 0);
            }
            if (this.d == null) {
                this.d = Boolean.TRUE;
            }
        }
    }

    public ox8() {
        this.a = new ux8<>(this);
    }

    public void connectEnd(rf4 rf4Var) {
        b bVar = (b) this.a.b(rf4Var, rf4Var.getInfo());
        if (bVar == null) {
            return;
        }
        if (bVar.c.booleanValue() && bVar.d.booleanValue()) {
            bVar.d = Boolean.FALSE;
        }
        a aVar = this.b;
        if (aVar != null) {
            aVar.connected(rf4Var, bVar.e, bVar.g.get(), bVar.f);
        }
    }

    public void downloadFromBeginning(rf4 rf4Var, @kya kb1 kb1Var, spd spdVar) {
        a aVar;
        b bVar = (b) this.a.b(rf4Var, kb1Var);
        if (bVar == null) {
            return;
        }
        bVar.onInfoValid(kb1Var);
        if (bVar.b.booleanValue() && (aVar = this.b) != null) {
            aVar.retry(rf4Var, spdVar);
        }
        Boolean bool = Boolean.TRUE;
        bVar.b = bool;
        bVar.c = Boolean.FALSE;
        bVar.d = bool;
    }

    public void downloadFromBreakpoint(rf4 rf4Var, @kya kb1 kb1Var) {
        b bVar = (b) this.a.b(rf4Var, kb1Var);
        if (bVar == null) {
            return;
        }
        bVar.onInfoValid(kb1Var);
        Boolean bool = Boolean.TRUE;
        bVar.b = bool;
        bVar.c = bool;
        bVar.d = bool;
    }

    public void fetchProgress(rf4 rf4Var, long j) {
        b bVar = (b) this.a.b(rf4Var, rf4Var.getInfo());
        if (bVar == null) {
            return;
        }
        bVar.g.addAndGet(j);
        a aVar = this.b;
        if (aVar != null) {
            aVar.progress(rf4Var, bVar.g.get(), bVar.f);
        }
    }

    @Override // defpackage.sx8
    public boolean isAlwaysRecoverAssistModel() {
        return this.a.isAlwaysRecoverAssistModel();
    }

    @Override // defpackage.sx8
    public void setAlwaysRecoverAssistModel(boolean z) {
        this.a.setAlwaysRecoverAssistModel(z);
    }

    @Override // defpackage.sx8
    public void setAlwaysRecoverAssistModelIfNotSet(boolean z) {
        this.a.setAlwaysRecoverAssistModelIfNotSet(z);
    }

    public void setCallback(@kya a aVar) {
        this.b = aVar;
    }

    public void taskEnd(rf4 rf4Var, pt4 pt4Var, @l1b Exception exc) {
        b bVar = (b) this.a.c(rf4Var, rf4Var.getInfo());
        a aVar = this.b;
        if (aVar != null) {
            aVar.taskEnd(rf4Var, pt4Var, exc, bVar);
        }
    }

    public void taskStart(rf4 rf4Var) {
        b bVar = (b) this.a.a(rf4Var, null);
        a aVar = this.b;
        if (aVar != null) {
            aVar.taskStart(rf4Var, bVar);
        }
    }

    @Override // ux8.b
    public b create(int i) {
        return new b(i);
    }

    public ox8(ux8<b> ux8Var) {
        this.a = ux8Var;
    }
}
