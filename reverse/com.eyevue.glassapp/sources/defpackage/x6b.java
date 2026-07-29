package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class x6b<T, R> extends w3<T, R> {
    public final im6<? super T, ? extends oza<R>> b;

    public static final class a<T, R> implements wgb<T>, o84 {
        public final wgb<? super R> a;
        public final im6<? super T, ? extends oza<R>> b;
        public boolean c;
        public o84 d;

        public a(wgb<? super R> downstream, im6<? super T, ? extends oza<R>> selector) {
            this.a = downstream;
            this.b = selector;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.c) {
                dxd.onError(t);
            } else {
                this.c = true;
                this.a.onError(t);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wgb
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
                    this.d.dispose();
                    onError(ozaVar2.getError());
                } else if (!ozaVar2.isOnComplete()) {
                    this.a.onNext(ozaVar2.getValue());
                } else {
                    this.d.dispose();
                    onComplete();
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.d.dispose();
                onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public x6b(deb<T> source, im6<? super T, ? extends oza<R>> selector) {
        super(source);
        this.b = selector;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
