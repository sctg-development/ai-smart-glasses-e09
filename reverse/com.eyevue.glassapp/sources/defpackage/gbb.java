package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class gbb<T> extends w3<T, T> {
    public final im6<? super Throwable, ? extends deb<? extends T>> b;

    public static final class a<T> implements wgb<T> {
        public final wgb<? super T> a;
        public final im6<? super Throwable, ? extends deb<? extends T>> b;
        public final che c = new che();
        public boolean d;
        public boolean e;

        public a(wgb<? super T> actual, im6<? super Throwable, ? extends deb<? extends T>> nextSupplier) {
            this.a = actual;
            this.b = nextSupplier;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.d = true;
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.d) {
                if (this.e) {
                    dxd.onError(t);
                    return;
                } else {
                    this.a.onError(t);
                    return;
                }
            }
            this.d = true;
            try {
                deb<? extends T> debVarApply = this.b.apply(t);
                if (debVarApply != null) {
                    debVarApply.subscribe(this);
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(t);
                this.a.onError(nullPointerException);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(t, th));
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            this.a.onNext(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            this.c.replace(d);
        }
    }

    public gbb(deb<T> source, im6<? super Throwable, ? extends deb<? extends T>> nextSupplier) {
        super(source);
        this.b = nextSupplier;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        a aVar = new a(t, this.b);
        t.onSubscribe(aVar.c);
        this.a.subscribe(aVar);
    }
}
