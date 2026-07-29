package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class n46<T> extends n1<T, T> {

    public static final class a<T> extends AtomicInteger implements v76<T>, vof {
        private static final long serialVersionUID = 163080509307634843L;
        public final oof<? super T> a;
        public vof b;
        public volatile boolean c;
        public Throwable d;
        public volatile boolean e;
        public final AtomicLong f = new AtomicLong();
        public final AtomicReference<T> m = new AtomicReference<>();

        public a(oof<? super T> oofVar) {
            this.a = oofVar;
        }

        public boolean a(boolean z, boolean z2, oof<?> oofVar, AtomicReference<T> atomicReference) {
            if (this.e) {
                atomicReference.lazySet(null);
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.d;
            if (th != null) {
                atomicReference.lazySet(null);
                oofVar.onError(th);
                return true;
            }
            if (!z2) {
                return false;
            }
            oofVar.onComplete();
            return true;
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super T> oofVar = this.a;
            AtomicLong atomicLong = this.f;
            AtomicReference<T> atomicReference = this.m;
            int iAddAndGet = 1;
            do {
                long j = 0;
                while (true) {
                    if (j == atomicLong.get()) {
                        break;
                    }
                    boolean z = this.c;
                    T andSet = atomicReference.getAndSet(null);
                    boolean z2 = andSet == null;
                    if (a(z, z2, oofVar, atomicReference)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    oofVar.onNext(andSet);
                    j++;
                }
                if (j == atomicLong.get()) {
                    if (a(this.c, atomicReference.get() == null, oofVar, atomicReference)) {
                        return;
                    }
                }
                if (j != 0) {
                    xm0.produced(atomicLong, j);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.b.cancel();
            if (getAndIncrement() == 0) {
                this.m.lazySet(null);
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.c = true;
            b();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.d = th;
            this.c = true;
            b();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.m.lazySet(t);
            b();
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.b, vofVar)) {
                this.b = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.f, j);
                b();
            }
        }
    }

    public n46(ww5<T> ww5Var) {
        super(ww5Var);
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar));
    }
}
