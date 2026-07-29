package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ir1 implements opf {
    public static final int h = 10;
    public static final int i = 2;
    public final ArrayDeque<b> a = new ArrayDeque<>();
    public final ArrayDeque<upf> b;
    public final ArrayDeque<b> c;

    @l1b
    public b d;
    public long e;
    public long f;
    public long g;

    public static final class b extends tpf implements Comparable<b> {
        public long Q;

        private b() {
        }

        @Override // java.lang.Comparable
        public int compareTo(b bVar) {
            if (isEndOfStream() != bVar.isEndOfStream()) {
                return isEndOfStream() ? 1 : -1;
            }
            long j = this.f - bVar.f;
            if (j == 0) {
                j = this.Q - bVar.Q;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    public static final class c extends upf {
        public bk3.a<c> m;

        public c(bk3.a<c> aVar) {
            this.m = aVar;
        }

        @Override // defpackage.bk3
        public final void release() {
            this.m.releaseOutputBuffer(this);
        }
    }

    public ir1() {
        for (int i2 = 0; i2 < 10; i2++) {
            this.a.add(new b());
        }
        this.b = new ArrayDeque<>();
        for (int i3 = 0; i3 < 2; i3++) {
            this.b.add(new c(new bk3.a() { // from class: hr1
                @Override // bk3.a
                public final void releaseOutputBuffer(bk3 bk3Var) {
                    this.a.f((ir1.c) bk3Var);
                }
            }));
        }
        this.c = new ArrayDeque<>();
        this.g = ij1.b;
    }

    private void releaseInputBuffer(b bVar) {
        bVar.clear();
        this.a.add(bVar);
    }

    public abstract npf a();

    public abstract void b(tpf tpfVar);

    @l1b
    public final upf c() {
        return this.b.pollFirst();
    }

    public final long d() {
        return this.e;
    }

    public abstract boolean e();

    public void f(upf upfVar) {
        upfVar.clear();
        this.b.add(upfVar);
    }

    @Override // defpackage.wj3
    public void flush() {
        this.f = 0L;
        this.e = 0L;
        while (!this.c.isEmpty()) {
            releaseInputBuffer((b) x8h.castNonNull(this.c.poll()));
        }
        b bVar = this.d;
        if (bVar != null) {
            releaseInputBuffer(bVar);
            this.d = null;
        }
    }

    @Override // defpackage.wj3
    public abstract String getName();

    @Override // defpackage.wj3
    public void release() {
    }

    @Override // defpackage.wj3
    public final void setOutputStartTimeUs(long j) {
        this.g = j;
    }

    @Override // defpackage.opf
    public void setPositionUs(long j) {
        this.e = j;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.wj3
    @l1b
    public tpf dequeueInputBuffer() throws ppf {
        r80.checkState(this.d == null);
        if (this.a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.a.pollFirst();
        this.d = bVarPollFirst;
        return bVarPollFirst;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.wj3
    @l1b
    public upf dequeueOutputBuffer() throws ppf {
        if (this.b.isEmpty()) {
            return null;
        }
        while (!this.c.isEmpty() && ((b) x8h.castNonNull(this.c.peek())).f <= this.e) {
            b bVar = (b) x8h.castNonNull(this.c.poll());
            if (bVar.isEndOfStream()) {
                upf upfVar = (upf) x8h.castNonNull(this.b.pollFirst());
                upfVar.addFlag(4);
                releaseInputBuffer(bVar);
                return upfVar;
            }
            b(bVar);
            if (e()) {
                npf npfVarA = a();
                upf upfVar2 = (upf) x8h.castNonNull(this.b.pollFirst());
                upfVar2.setContent(bVar.f, npfVarA, Long.MAX_VALUE);
                releaseInputBuffer(bVar);
                return upfVar2;
            }
            releaseInputBuffer(bVar);
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    @Override // defpackage.wj3
    public void queueInputBuffer(tpf tpfVar) throws ppf {
        r80.checkArgument(tpfVar == this.d);
        b bVar = (b) tpfVar;
        if (bVar.isEndOfStream()) {
            long j = this.f;
            this.f = 1 + j;
            bVar.Q = j;
            this.c.add(bVar);
        } else {
            long j2 = bVar.f;
            if (j2 != Long.MIN_VALUE) {
                long j3 = this.g;
                if (j3 == ij1.b || j2 >= j3) {
                    long j4 = this.f;
                    this.f = 1 + j4;
                    bVar.Q = j4;
                    this.c.add(bVar);
                } else {
                    releaseInputBuffer(bVar);
                }
            } else {
                long j5 = this.f;
                this.f = 1 + j5;
                bVar.Q = j5;
                this.c.add(bVar);
            }
        }
        this.d = null;
    }
}
