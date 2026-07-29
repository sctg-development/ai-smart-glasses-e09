package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class uif {
    public static final int n = 0;
    public static final int o = 1;
    public static final int p = 2;
    public static final int q = 3;
    public rgg b;
    public r85 c;
    public zib d;
    public long e;
    public long f;
    public long g;
    public int h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final xib a = new xib();
    public b j = new b();

    public static class b {
        public androidx.media3.common.a a;
        public zib b;
    }

    public static final class c implements zib {
        private c() {
        }

        @Override // defpackage.zib
        public lbe createSeekMap() {
            return new lbe.b(ij1.b);
        }

        @Override // defpackage.zib
        public long read(q85 q85Var) {
            return -1L;
        }

        @Override // defpackage.zib
        public void startSeek(long j) {
        }
    }

    @su4({"trackOutput", "extractorOutput"})
    private void assertInitialized() {
        r80.checkStateNotNull(this.b);
        x8h.castNonNull(this.c);
    }

    @tu4(expression = {"setupData.format"}, result = true)
    private boolean readHeaders(q85 q85Var) throws IOException {
        while (this.a.populate(q85Var)) {
            this.k = q85Var.getPosition() - this.f;
            if (!g(this.a.getPayload(), this.f, this.j)) {
                return true;
            }
            this.f = q85Var.getPosition();
        }
        this.h = 3;
        return false;
    }

    @wmd({"trackOutput"})
    private int readHeadersAndUpdateState(q85 q85Var) throws IOException {
        if (!readHeaders(q85Var)) {
            return -1;
        }
        androidx.media3.common.a aVar = this.j.a;
        this.i = aVar.H;
        if (!this.m) {
            this.b.format(aVar);
            this.m = true;
        }
        zib zibVar = this.j.b;
        if (zibVar != null) {
            this.d = zibVar;
        } else if (q85Var.getLength() == -1) {
            this.d = new c();
        } else {
            yib pageHeader = this.a.getPageHeader();
            this.d = new jr3(this, this.f, q85Var.getLength(), pageHeader.h + pageHeader.i, pageHeader.c, (pageHeader.b & 4) != 0);
        }
        this.h = 2;
        this.a.trimPayload();
        return 0;
    }

    @wmd({"trackOutput", "oggSeeker", "extractorOutput"})
    private int readPayload(q85 q85Var, jnc jncVar) throws IOException {
        long j = this.d.read(q85Var);
        if (j >= 0) {
            jncVar.a = j;
            return 1;
        }
        if (j < -1) {
            d(-(j + 2));
        }
        if (!this.l) {
            lbe lbeVar = (lbe) r80.checkStateNotNull(this.d.createSeekMap());
            this.c.seekMap(lbeVar);
            this.b.durationUs(lbeVar.getDurationUs());
            this.l = true;
        }
        if (this.k <= 0 && !this.a.populate(q85Var)) {
            this.h = 3;
            return -1;
        }
        this.k = 0L;
        o0c payload = this.a.getPayload();
        long jE = e(payload);
        if (jE >= 0) {
            long j2 = this.g;
            if (j2 + jE >= this.e) {
                long jA = a(j2);
                this.b.sampleData(payload, payload.limit());
                this.b.sampleMetadata(jA, 1, payload.limit(), 0, null);
                this.e = -1L;
            }
        }
        this.g += jE;
        return 0;
    }

    public long a(long j) {
        return (j * 1000000) / ((long) this.i);
    }

    public long b(long j) {
        return (((long) this.i) * j) / 1000000;
    }

    public void c(r85 r85Var, rgg rggVar) {
        this.c = r85Var;
        this.b = rggVar;
        h(true);
    }

    public void d(long j) {
        this.g = j;
    }

    public abstract long e(o0c o0cVar);

    public final int f(q85 q85Var, jnc jncVar) throws IOException {
        assertInitialized();
        int i = this.h;
        if (i == 0) {
            return readHeadersAndUpdateState(q85Var);
        }
        if (i == 1) {
            q85Var.skipFully((int) this.f);
            this.h = 2;
            return 0;
        }
        if (i == 2) {
            x8h.castNonNull(this.d);
            return readPayload(q85Var, jncVar);
        }
        if (i == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @tu4(expression = {"#3.format"}, result = false)
    public abstract boolean g(o0c o0cVar, long j, b bVar) throws IOException;

    public void h(boolean z) {
        if (z) {
            this.j = new b();
            this.f = 0L;
            this.h = 0;
        } else {
            this.h = 1;
        }
        this.e = -1L;
        this.g = 0L;
    }

    public final void i(long j, long j2) {
        this.a.reset();
        if (j == 0) {
            h(!this.l);
        } else if (this.h != 0) {
            this.e = b(j2);
            ((zib) x8h.castNonNull(this.d)).startSeek(this.e);
            this.h = 2;
        }
    }
}
