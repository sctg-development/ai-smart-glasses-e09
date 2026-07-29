package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class zbb extends c4b<Long> {
    public final long a;
    public final long b;

    public static final class a extends nt0<Long> {
        private static final long serialVersionUID = 396518478098735504L;
        public final wgb<? super Long> a;
        public final long b;
        public long c;
        public boolean d;

        public a(wgb<? super Long> actual, long start, long end) {
            this.a = actual;
            this.c = start;
            this.b = end;
        }

        @Override // defpackage.exe
        public void clear() {
            this.c = this.b;
            lazySet(1);
        }

        @Override // defpackage.o84
        public void dispose() {
            set(1);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() != 0;
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return this.c == this.b;
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            if ((mode & 1) == 0) {
                return 0;
            }
            this.d = true;
            return 1;
        }

        public void run() {
            if (this.d) {
                return;
            }
            wgb<? super Long> wgbVar = this.a;
            long j = this.b;
            for (long j2 = this.c; j2 != j && get() == 0; j2++) {
                wgbVar.onNext(Long.valueOf(j2));
            }
            if (get() == 0) {
                lazySet(1);
                wgbVar.onComplete();
            }
        }

        @Override // defpackage.exe
        @h1b
        public Long poll() {
            long j = this.c;
            if (j != this.b) {
                this.c = 1 + j;
                return Long.valueOf(j);
            }
            lazySet(1);
            return null;
        }
    }

    public zbb(long start, long count) {
        this.a = start;
        this.b = count;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super Long> o) {
        long j = this.a;
        a aVar = new a(o, j, j + this.b);
        o.onSubscribe(aVar);
        aVar.run();
    }
}
