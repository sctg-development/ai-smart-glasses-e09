package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class wbb extends Observable<Integer> {
    public final int a;
    public final long b;

    public static final class a extends ot0<Integer> {
        private static final long serialVersionUID = 396518478098735504L;
        public final vgb<? super Integer> a;
        public final long b;
        public long c;
        public boolean d;

        public a(vgb<? super Integer> vgbVar, long j, long j2) {
            this.a = vgbVar;
            this.c = j;
            this.b = j2;
        }

        @Override // defpackage.fxe
        public void clear() {
            this.c = this.b;
            lazySet(1);
        }

        @Override // defpackage.p84
        public void dispose() {
            set(1);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() != 0;
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return this.c == this.b;
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.d = true;
            return 1;
        }

        public void run() {
            if (this.d) {
                return;
            }
            vgb<? super Integer> vgbVar = this.a;
            long j = this.b;
            for (long j2 = this.c; j2 != j && get() == 0; j2++) {
                vgbVar.onNext(Integer.valueOf((int) j2));
            }
            if (get() == 0) {
                lazySet(1);
                vgbVar.onComplete();
            }
        }

        @Override // defpackage.fxe
        @g1b
        public Integer poll() throws Exception {
            long j = this.c;
            if (j != this.b) {
                this.c = 1 + j;
                return Integer.valueOf((int) j);
            }
            lazySet(1);
            return null;
        }
    }

    public wbb(int i, int i2) {
        this.a = i;
        this.b = ((long) i) + ((long) i2);
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Integer> vgbVar) {
        a aVar = new a(vgbVar, this.a, this.b);
        vgbVar.onSubscribe(aVar);
        aVar.run();
    }
}
