package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class jeb<T> extends w3<T, T> {
    public final deb<? extends T> b;

    public static final class a<T> implements wgb<T> {
        public final wgb<? super T> a;
        public final deb<? extends T> b;
        public boolean d = true;
        public final che c = new che();

        public a(wgb<? super T> actual, deb<? extends T> other) {
            this.a = actual;
            this.b = other;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (!this.d) {
                this.a.onComplete();
            } else {
                this.d = false;
                this.b.subscribe(this);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.d) {
                this.d = false;
            }
            this.a.onNext(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            this.c.update(d);
        }
    }

    public jeb(deb<T> source, deb<? extends T> other) {
        super(source);
        this.b = other;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        a aVar = new a(t, this.b);
        t.onSubscribe(aVar.c);
        this.a.subscribe(aVar);
    }
}
