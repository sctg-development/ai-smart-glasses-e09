package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class j06<T> extends m1<T, T> {
    public final tu2<? super vof> c;
    public final o79 d;
    public final k8 e;

    public static final class a<T> implements u76<T>, vof {
        public final oof<? super T> a;
        public final tu2<? super vof> b;
        public final o79 c;
        public final k8 d;
        public vof e;

        public a(oof<? super T> actual, tu2<? super vof> onSubscribe, o79 onRequest, k8 onCancel) {
            this.a = actual;
            this.b = onSubscribe;
            this.d = onCancel;
            this.c = onRequest;
        }

        @Override // defpackage.vof
        public void cancel() {
            vof vofVar = this.e;
            bpf bpfVar = bpf.CANCELLED;
            if (vofVar != bpfVar) {
                this.e = bpfVar;
                try {
                    this.d.run();
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    dxd.onError(th);
                }
                vofVar.cancel();
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.e != bpf.CANCELLED) {
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.e != bpf.CANCELLED) {
                this.a.onError(t);
            } else {
                dxd.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            try {
                this.b.accept(s);
                if (bpf.validate(this.e, s)) {
                    this.e = s;
                    this.a.onSubscribe(this);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                s.cancel();
                this.e = bpf.CANCELLED;
                os4.error(th, this.a);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            try {
                this.c.accept(n);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
            this.e.request(n);
        }
    }

    public j06(vw5<T> source, tu2<? super vof> onSubscribe, o79 onRequest, k8 onCancel) {
        super(source);
        this.c = onSubscribe;
        this.d = onRequest;
        this.e = onCancel;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c, this.d, this.e));
    }
}
