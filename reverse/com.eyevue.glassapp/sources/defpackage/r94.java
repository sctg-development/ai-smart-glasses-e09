package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class r94 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> extends n94<T> {
        public final /* synthetic */ mze b;

        public a(mze mzeVar) {
            this.b = mzeVar;
        }

        @Override // defpackage.l1f
        public void onError(Throwable th) {
            this.b.tryOnError(th);
        }

        @Override // defpackage.l1f
        public void onSuccess(T t) {
            this.b.onSuccess(t);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> extends i94<T> {
        public final /* synthetic */ s7b b;

        public b(s7b s7bVar) {
            this.b = s7bVar;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.b.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable th) {
            this.b.tryOnError(th);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.b.onNext(t);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class c<T> extends n94<T> {
        public final /* synthetic */ s7b b;

        public c(s7b s7bVar) {
            this.b = s7bVar;
        }

        @Override // defpackage.l1f
        public void onError(Throwable th) {
            this.b.tryOnError(th);
        }

        @Override // defpackage.l1f
        public void onSuccess(T t) {
            this.b.onNext(t);
            this.b.onComplete();
        }
    }

    private r94() {
    }

    public static <T> i94<T> disposableObserverFromEmitter(s7b<T> s7bVar) {
        return new b(s7bVar);
    }

    public static <T> n94<T> disposableSingleObserverFromEmitter(mze<T> mzeVar) {
        return new a(mzeVar);
    }

    public static <T> n94<T> disposableSingleObserverFromEmitter(s7b<T> s7bVar) {
        return new c(s7bVar);
    }
}
