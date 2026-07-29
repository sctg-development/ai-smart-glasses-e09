package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class x76<T> extends m1<T, T> {
    public final p1d<? extends T> c;

    public static final class a<T> implements u76<T> {
        public final oof<? super T> a;
        public final p1d<? extends T> b;
        public boolean d = true;
        public final wof c = new wof(false);

        public a(oof<? super T> actual, p1d<? extends T> other) {
            this.a = actual;
            this.b = other;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (!this.d) {
                this.a.onComplete();
            } else {
                this.d = false;
                this.b.subscribe(this);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                this.d = false;
            }
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            this.c.setSubscription(s);
        }
    }

    public x76(vw5<T> source, p1d<? extends T> other) {
        super(source);
        this.c = other;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        a aVar = new a(s, this.c);
        s.onSubscribe(aVar.c);
        this.b.subscribe((u76) aVar);
    }
}
