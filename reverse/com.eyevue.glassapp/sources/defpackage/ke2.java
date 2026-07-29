package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class ke2 extends he2 {
    public final zh2[] a;
    public final Iterable<? extends zh2> b;

    public static final class a implements mh2 {
        public final AtomicBoolean a;
        public final wm2 b;
        public final mh2 c;
        public o84 d;

        public a(AtomicBoolean once, wm2 set, mh2 observer) {
            this.a = once;
            this.b = set;
            this.c = observer;
        }

        @Override // defpackage.mh2
        public void onComplete() {
            if (this.a.compareAndSet(false, true)) {
                this.b.delete(this.d);
                this.b.dispose();
                this.c.onComplete();
            }
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            if (!this.a.compareAndSet(false, true)) {
                dxd.onError(e);
                return;
            }
            this.b.delete(this.d);
            this.b.dispose();
            this.c.onError(e);
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            this.d = d;
            this.b.add(d);
        }
    }

    public ke2(zh2[] sources, Iterable<? extends zh2> sourcesIterable) {
        this.a = sources;
        this.b = sourcesIterable;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        int length;
        zh2[] zh2VarArr = this.a;
        if (zh2VarArr == null) {
            zh2VarArr = new zh2[8];
            try {
                length = 0;
                for (zh2 zh2Var : this.b) {
                    if (zh2Var == null) {
                        ur4.error(new NullPointerException("One of the sources is null"), observer);
                        return;
                    }
                    if (length == zh2VarArr.length) {
                        zh2[] zh2VarArr2 = new zh2[(length >> 2) + length];
                        System.arraycopy(zh2VarArr, 0, zh2VarArr2, 0, length);
                        zh2VarArr = zh2VarArr2;
                    }
                    int i = length + 1;
                    zh2VarArr[length] = zh2Var;
                    length = i;
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                ur4.error(th, observer);
                return;
            }
        } else {
            length = zh2VarArr.length;
        }
        wm2 wm2Var = new wm2();
        observer.onSubscribe(wm2Var);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        for (int i2 = 0; i2 < length; i2++) {
            zh2 zh2Var2 = zh2VarArr[i2];
            if (wm2Var.isDisposed()) {
                return;
            }
            if (zh2Var2 == null) {
                Throwable nullPointerException = new NullPointerException("One of the sources is null");
                if (!atomicBoolean.compareAndSet(false, true)) {
                    dxd.onError(nullPointerException);
                    return;
                } else {
                    wm2Var.dispose();
                    observer.onError(nullPointerException);
                    return;
                }
            }
            zh2Var2.subscribe(new a(atomicBoolean, wm2Var, observer));
        }
        if (length == 0) {
            observer.onComplete();
        }
    }
}
