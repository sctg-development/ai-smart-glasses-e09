package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class vz5<T, R> extends m1<T, R> {
    public final im6<? super T, ? extends oza<R>> c;

    public static final class a<T, R> implements u76<T>, vof {
        public final oof<? super R> a;
        public final im6<? super T, ? extends oza<R>> b;
        public boolean c;
        public vof d;

        public a(oof<? super R> downstream, im6<? super T, ? extends oza<R>> selector) {
            this.a = downstream;
            this.b = selector;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.d.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.c) {
                dxd.onError(t);
            } else {
                this.c = true;
                this.a.onError(t);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.oof
        public void onNext(T item) {
            if (this.c) {
                if (item instanceof oza) {
                    oza ozaVar = (oza) item;
                    if (ozaVar.isOnError()) {
                        dxd.onError(ozaVar.getError());
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                oza<R> ozaVarApply = this.b.apply(item);
                Objects.requireNonNull(ozaVarApply, "The selector returned a null Notification");
                oza<R> ozaVar2 = ozaVarApply;
                if (ozaVar2.isOnError()) {
                    this.d.cancel();
                    onError(ozaVar2.getError());
                } else if (!ozaVar2.isOnComplete()) {
                    this.a.onNext(ozaVar2.getValue());
                } else {
                    this.d.cancel();
                    onComplete();
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.d.cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.d, s)) {
                this.d = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.d.request(n);
        }
    }

    public vz5(vw5<T> source, im6<? super T, ? extends oza<R>> selector) {
        super(source);
        this.c = selector;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> subscriber) {
        this.b.subscribe((u76) new a(subscriber, this.c));
    }
}
