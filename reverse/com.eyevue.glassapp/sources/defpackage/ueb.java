package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes6.dex */
public final class ueb<T> extends x3<T, T> {
    public final int b;

    public static final class a<T> extends ArrayDeque<T> implements vgb<T>, p84 {
        private static final long serialVersionUID = 7240042530241604978L;
        public final vgb<? super T> a;
        public final int b;
        public p84 c;
        public volatile boolean d;

        public a(vgb<? super T> vgbVar, int i) {
            this.a = vgbVar;
            this.b = i;
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.c.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            vgb<? super T> vgbVar = this.a;
            while (!this.d) {
                T tPoll = poll();
                if (tPoll == null) {
                    if (this.d) {
                        return;
                    }
                    vgbVar.onComplete();
                    return;
                }
                vgbVar.onNext(tPoll);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.b == size()) {
                poll();
            }
            offer(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public ueb(eeb<T> eebVar, int i) {
        super(eebVar);
        this.b = i;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
