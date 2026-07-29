package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes6.dex */
public final class m8b<T, R> extends c4b<R> {
    public final c4b<T> a;
    public final im6<? super T, ? extends Stream<? extends R>> b;

    public static final class a<T, R> extends AtomicInteger implements wgb<T>, o84 {
        private static final long serialVersionUID = -5127032662980523968L;
        public final wgb<? super R> a;
        public final im6<? super T, ? extends Stream<? extends R>> b;
        public o84 c;
        public volatile boolean d;
        public boolean e;

        public a(wgb<? super R> downstream, im6<? super T, ? extends Stream<? extends R>> mapper) {
            this.a = downstream;
            this.b = mapper;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d = true;
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(@iya Throwable e) {
            if (this.e) {
                dxd.onError(e);
            } else {
                this.e = true;
                this.a.onError(e);
            }
        }

        @Override // defpackage.wgb
        public void onNext(@iya T t) {
            if (this.e) {
                return;
            }
            try {
                Stream<? extends R> streamApply = this.b.apply(t);
                Objects.requireNonNull(streamApply, "The mapper returned a null Stream");
                Stream<? extends R> stream = streamApply;
                try {
                    for (R r : stream) {
                        if (this.d) {
                            this.e = true;
                            break;
                        }
                        Objects.requireNonNull(r, "The Stream's Iterator.next returned a null value");
                        if (this.d) {
                            this.e = true;
                            break;
                        }
                        this.a.onNext(r);
                        if (this.d) {
                            this.e = true;
                            break;
                        }
                    }
                    stream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            stream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                fz4.throwIfFatal(th4);
                this.c.dispose();
                onError(th4);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(@iya o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public m8b(c4b<T> source, im6<? super T, ? extends Stream<? extends R>> mapper) {
        this.a = source;
        this.b = mapper;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> wgbVar) {
        Stream<? extends R> stream;
        c4b<T> c4bVar = this.a;
        if (!(c4bVar instanceof sqf)) {
            c4bVar.subscribe(new a(wgbVar, this.b));
            return;
        }
        try {
            Object obj = ((sqf) c4bVar).get();
            if (obj != null) {
                Stream<? extends R> streamApply = this.b.apply(obj);
                Objects.requireNonNull(streamApply, "The mapper returned a null Stream");
                stream = streamApply;
            } else {
                stream = null;
            }
            if (stream != null) {
                d9b.subscribeStream(wgbVar, stream);
            } else {
                ur4.complete(wgbVar);
            }
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, wgbVar);
        }
    }
}
