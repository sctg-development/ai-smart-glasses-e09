package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes6.dex */
public final class veb<T> extends w3<T, T> {
    public final int b;

    public static final class a<T> extends ArrayDeque<T> implements wgb<T>, o84 {
        private static final long serialVersionUID = 7240042530241604978L;
        public final wgb<? super T> a;
        public final int b;
        public o84 c;
        public volatile boolean d;

        public a(wgb<? super T> actual, int count) {
            this.a = actual;
            this.b = count;
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            wgb<? super T> wgbVar = this.a;
            while (!this.d) {
                T tPoll = poll();
                if (tPoll == null) {
                    wgbVar.onComplete();
                    return;
                }
                wgbVar.onNext(tPoll);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.b == size()) {
                poll();
            }
            offer(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public veb(deb<T> source, int count) {
        super(source);
        this.b = count;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        this.a.subscribe(new a(t, this.b));
    }
}
