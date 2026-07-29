package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class xbb extends c4b<Integer> {
    public final int a;
    public final long b;

    public static final class a extends nt0<Integer> {
        private static final long serialVersionUID = 396518478098735504L;
        public final wgb<? super Integer> a;
        public final long b;
        public long c;
        public boolean d;

        public a(wgb<? super Integer> actual, long start, long end) {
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
            wgb<? super Integer> wgbVar = this.a;
            long j = this.b;
            for (long j2 = this.c; j2 != j && get() == 0; j2++) {
                wgbVar.onNext(Integer.valueOf((int) j2));
            }
            if (get() == 0) {
                lazySet(1);
                wgbVar.onComplete();
            }
        }

        @Override // defpackage.exe
        @h1b
        public Integer poll() {
            long j = this.c;
            if (j != this.b) {
                this.c = 1 + j;
                return Integer.valueOf((int) j);
            }
            lazySet(1);
            return null;
        }
    }

    public xbb(int start, int count) {
        this.a = start;
        this.b = ((long) start) + ((long) count);
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super Integer> o) {
        a aVar = new a(o, this.a, this.b);
        o.onSubscribe(aVar);
        aVar.run();
    }
}
