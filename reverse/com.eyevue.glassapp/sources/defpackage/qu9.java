package defpackage;

import java.util.concurrent.CompletionStage;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes6.dex */
public final class qu9<T> extends fr9<T> {
    public final CompletionStage<T> a;

    public static final class a<T> implements o84, BiConsumer<T, Throwable> {
        public final yv9<? super T> a;
        public final w16.a<T> b;

        public a(yv9<? super T> downstream, w16.a<T> whenReference) {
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
            } else if (item != null) {
                this.a.onSuccess(item);
            } else {
                this.a.onComplete();
            }
        }
    }

    public qu9(CompletionStage<T> stage) {
        this.a = stage;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        w16.a aVar = new w16.a();
        a aVar2 = new a(observer, aVar);
        aVar.lazySet(aVar2);
        observer.onSubscribe(aVar2);
        this.a.whenComplete(aVar);
    }
}
