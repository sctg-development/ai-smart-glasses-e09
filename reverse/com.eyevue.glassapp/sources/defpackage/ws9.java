package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ws9<T> extends gr9<T> {
    public final ow9<T> a;
    public final j8 b;

    public final class a implements zv9<T> {
        public final zv9<? super T> a;

        public a(zv9<? super T> zv9Var) {
            this.a = zv9Var;
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            try {
                ws9.this.b.run();
                this.a.onComplete();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            try {
                ws9.this.b.run();
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                th = new zm2(th, th2);
            }
            this.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.onSubscribe(p84Var);
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            try {
                ws9.this.b.run();
                this.a.onSuccess(t);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public ws9(ow9<T> ow9Var, j8 j8Var) {
        this.a = ow9Var;
        this.b = j8Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var));
    }
}
