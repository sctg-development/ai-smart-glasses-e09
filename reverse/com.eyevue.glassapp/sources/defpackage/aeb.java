package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class aeb<T, U> extends w3<T, T> {
    public final deb<U> b;

    public final class a implements wgb<U> {
        public final s50 a;
        public final b<T> b;
        public final oie<T> c;
        public o84 d;

        public a(s50 frc, b<T> sus, oie<T> serial) {
            this.a = frc;
            this.b = sus;
            this.c = serial;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.b.d = true;
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.dispose();
            this.c.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(U t) {
            this.d.dispose();
            this.b.d = true;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.setResource(1, d);
            }
        }
    }

    public static final class b<T> implements wgb<T> {
        public final wgb<? super T> a;
        public final s50 b;
        public o84 c;
        public volatile boolean d;
        public boolean e;

        public b(wgb<? super T> actual, s50 frc) {
            this.a = actual;
            this.b = frc;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.b.dispose();
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.b.dispose();
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.e) {
                this.a.onNext(t);
            } else if (this.d) {
                this.e = true;
                this.a.onNext(t);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.b.setResource(0, d);
            }
        }
    }

    public aeb(deb<T> source, deb<U> other) {
        super(source);
        this.b = other;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> child) {
        oie oieVar = new oie(child);
        s50 s50Var = new s50(2);
        oieVar.onSubscribe(s50Var);
        b bVar = new b(oieVar, s50Var);
        this.b.subscribe(new a(s50Var, bVar, oieVar));
        this.a.subscribe(bVar);
    }
}
