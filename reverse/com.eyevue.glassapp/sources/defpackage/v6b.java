package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class v6b<T, U> extends c4b<T> {
    public final deb<? extends T> a;
    public final deb<U> b;

    public final class a implements wgb<U> {
        public final che a;
        public final wgb<? super T> b;
        public boolean c;

        /* JADX INFO: renamed from: v6b$a$a, reason: collision with other inner class name */
        public final class C0733a implements wgb<T> {
            public C0733a() {
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onComplete() {
                a.this.b.onComplete();
            }

            @Override // defpackage.wgb
            public void onError(Throwable e) {
                a.this.b.onError(e);
            }

            @Override // defpackage.wgb
            public void onNext(T value) {
                a.this.b.onNext(value);
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onSubscribe(o84 d) {
                a.this.a.update(d);
            }
        }

        public a(che serial, wgb<? super T> child) {
            this.a = serial;
            this.b = child;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            v6b.this.a.subscribe(new C0733a());
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            if (this.c) {
                dxd.onError(e);
            } else {
                this.c = true;
                this.b.onError(e);
            }
        }

        @Override // defpackage.wgb
        public void onNext(U t) {
            onComplete();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            this.a.update(d);
        }
    }

    public v6b(deb<? extends T> main, deb<U> other) {
        this.a = main;
        this.b = other;
    }

    @Override // defpackage.c4b
    public void subscribeActual(final wgb<? super T> child) {
        che cheVar = new che();
        child.onSubscribe(cheVar);
        this.b.subscribe(new a(cheVar, child));
    }
}
