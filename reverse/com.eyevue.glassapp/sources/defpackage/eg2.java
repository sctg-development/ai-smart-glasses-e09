package defpackage;

import java.util.concurrent.CompletionStage;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes6.dex */
public final class eg2<T> extends he2 {
    public final CompletionStage<T> a;

    public static final class a<T> implements o84, BiConsumer<T, Throwable> {
        public final mh2 a;
        public final w16.a<T> b;

        public a(mh2 downstream, w16.a<T> whenReference) {
            this.a = downstream;
            this.b = whenReference;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.b.set(null);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.get() == null;
        }

        @Override // java.util.function.BiConsumer
        public void accept(T item, Throwable error) {
            if (error != null) {
                this.a.onError(error);
            } else {
                this.a.onComplete();
            }
        }
    }

    public eg2(CompletionStage<T> stage) {
        this.a = stage;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        w16.a aVar = new w16.a();
        a aVar2 = new a(observer, aVar);
        aVar.lazySet(aVar2);
        observer.onSubscribe(aVar2);
        this.a.whenComplete(aVar);
    }
}
