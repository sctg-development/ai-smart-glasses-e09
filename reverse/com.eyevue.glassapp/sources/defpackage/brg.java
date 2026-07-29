package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class brg {
    public static final b m = new b(jbg.a);
    public final jbg a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public c h;
    public long i;
    public long j;
    public final q79 k;
    public volatile long l;

    public static final class b {
        public final jbg a;

        @nkh
        public b(jbg jbgVar) {
            this.a = jbgVar;
        }

        public brg create() {
            return new brg(this.a);
        }
    }

    public interface c {
        d read();
    }

    public static final class d {
        public final long a;
        public final long b;

        public d(long j, long j2) {
            this.b = j;
            this.a = j2;
        }
    }

    public static b getDefaultFactory() {
        return m;
    }

    public kx7.o getStats() {
        c cVar = this.h;
        long j = cVar == null ? -1L : cVar.read().b;
        c cVar2 = this.h;
        return new kx7.o(this.b, this.c, this.d, this.e, this.f, this.i, this.k.value(), this.g, this.j, this.l, j, cVar2 != null ? cVar2.read().a : -1L);
    }

    public void reportKeepAliveSent() {
        this.g++;
    }

    public void reportLocalStreamStarted() {
        this.b++;
        this.c = this.a.currentTimeNanos();
    }

    public void reportMessageReceived() {
        this.k.add(1L);
        this.l = this.a.currentTimeNanos();
    }

    public void reportMessageSent(int i) {
        if (i == 0) {
            return;
        }
        this.i += (long) i;
        this.j = this.a.currentTimeNanos();
    }

    public void reportRemoteStreamStarted() {
        this.b++;
        this.d = this.a.currentTimeNanos();
    }

    public void reportStreamClosed(boolean z) {
        if (z) {
            this.e++;
        } else {
            this.f++;
        }
    }

    public void setFlowControlWindowReader(c cVar) {
        this.h = (c) bqc.checkNotNull(cVar);
    }

    public brg() {
        this.k = r79.create();
        this.a = jbg.a;
    }

    private brg(jbg jbgVar) {
        this.k = r79.create();
        this.a = jbgVar;
    }
}
