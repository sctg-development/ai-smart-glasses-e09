package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes6.dex */
public final class ju9<T, R> extends c4b<R> {
    public final fr9<T> a;
    public final im6<? super T, ? extends Stream<? extends R>> b;

    public static final class a<T, R> extends nt0<R> implements yv9<T>, l1f<T> {
        private static final long serialVersionUID = 7363336003027148283L;
        public boolean C;
        public final wgb<? super R> a;
        public final im6<? super T, ? extends Stream<? extends R>> b;
        public o84 c;
        public volatile Iterator<? extends R> d;
        public AutoCloseable e;
        public boolean f;
        public volatile boolean m;

        public a(wgb<? super R> downstream, im6<? super T, ? extends Stream<? extends R>> mapper) {
            this.a = downstream;
            this.b = mapper;
        }

        public void a(AutoCloseable c) {
            if (c != null) {
                try {
                    c.close();
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    dxd.onError(th);
                }
            }
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            wgb<? super R> wgbVar = this.a;
            Iterator<? extends R> it = this.d;
            int iAddAndGet = 1;
            while (true) {
                if (this.m) {
                    clear();
                } else if (this.C) {
                    wgbVar.onNext(null);
                    wgbVar.onComplete();
                } else {
                    try {
                        R next = it.next();
                        if (!this.m) {
                            wgbVar.onNext(next);
                            if (!this.m) {
                                try {
                                    boolean zHasNext = it.hasNext();
                                    if (!this.m && !zHasNext) {
                                        wgbVar.onComplete();
                                        this.m = true;
                                    }
                                } catch (Throwable th) {
                                    fz4.throwIfFatal(th);
                                    wgbVar.onError(th);
                                    this.m = true;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        wgbVar.onError(th2);
                        this.m = true;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // defpackage.exe
        public void clear() {
            this.d = null;
            AutoCloseable autoCloseable = this.e;
            this.e = null;
            a(autoCloseable);
        }

        @Override // defpackage.o84
        public void dispose() {
            this.m = true;
            this.c.dispose();
            if (this.C) {
                return;
            }
            b();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.m;
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            Iterator<? extends R> it = this.d;
            if (it == null) {
                return true;
            }
            if (!this.f || it.hasNext()) {
                return false;
            }
            clear();
            return true;
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(@iya Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(@iya o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(@iya T t) {
            try {
                Stream<? extends R> streamApply = this.b.apply(t);
                Objects.requireNonNull(streamApply, "The mapper returned a null Stream");
                Stream<? extends R> stream = streamApply;
                Iterator<? extends R> it = stream.iterator();
                if (!it.hasNext()) {
                    this.a.onComplete();
                    a(stream);
                } else {
                    this.d = it;
                    this.e = stream;
                    b();
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.exe
        @h1b
        public R poll() throws Throwable {
            Iterator<? extends R> it = this.d;
            if (it == null) {
                return null;
            }
            if (!this.f) {
                this.f = true;
            } else if (!it.hasNext()) {
                clear();
                return null;
            }
            return it.next();
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            if ((mode & 2) == 0) {
                return 0;
            }
            this.C = true;
            return 2;
        }
    }

    public ju9(fr9<T> source, im6<? super T, ? extends Stream<? extends R>> mapper) {
        this.a = source;
        this.b = mapper;
    }

    @Override // defpackage.c4b
    public void subscribeActual(@iya wgb<? super R> s) {
        this.a.subscribe(new a(s, this.b));
    }
}
