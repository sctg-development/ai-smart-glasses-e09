package defpackage;

import io.reactivex.Observable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class y8b<T> extends Observable<T> {
    public final Iterable<? extends T> a;

    public static final class a<T> extends yt0<T> {
        public final vgb<? super T> a;
        public final Iterator<? extends T> b;
        public volatile boolean c;
        public boolean d;
        public boolean e;
        public boolean f;

        public a(vgb<? super T> vgbVar, Iterator<? extends T> it) {
            this.a = vgbVar;
            this.b = it;
        }

        public void a() {
            while (!isDisposed()) {
                try {
                    this.a.onNext(d3b.requireNonNull(this.b.next(), "The iterator returned a null value"));
                    if (isDisposed()) {
                        return;
                    }
                    try {
                        if (!this.b.hasNext()) {
                            if (isDisposed()) {
                                return;
                            }
                            this.a.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.a.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    this.a.onError(th2);
                    return;
                }
            }
        }

        @Override // defpackage.fxe
        public void clear() {
            this.e = true;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c = true;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c;
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return this.e;
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() {
            if (this.e) {
                return null;
            }
            if (!this.f) {
                this.f = true;
            } else if (!this.b.hasNext()) {
                this.e = true;
                return null;
            }
            return (T) d3b.requireNonNull(this.b.next(), "The iterator returned a null value");
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.d = true;
            return 1;
        }
    }

    public y8b(Iterable<? extends T> iterable) {
        this.a = iterable;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        try {
            Iterator<? extends T> it = this.a.iterator();
            try {
                if (!it.hasNext()) {
                    vr4.complete(vgbVar);
                    return;
                }
                a aVar = new a(vgbVar, it);
                vgbVar.onSubscribe(aVar);
                if (aVar.d) {
                    return;
                }
                aVar.a();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                vr4.error(th, vgbVar);
            }
        } catch (Throwable th2) {
            ez4.throwIfFatal(th2);
            vr4.error(th2, vgbVar);
        }
    }
}
