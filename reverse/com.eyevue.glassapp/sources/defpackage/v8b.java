package defpackage;

import java.util.concurrent.CompletionStage;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes6.dex */
public final class v8b<T> extends c4b<T> {
    public final CompletionStage<T> a;

    public static final class a<T> extends AtomicReference<BiConsumer<T, Throwable>> implements BiConsumer<T, Throwable> {
        private static final long serialVersionUID = 45838553147237545L;

        @Override // java.util.function.BiConsumer
        public void accept(T t, Throwable u) {
            BiConsumer<T, Throwable> biConsumer = get();
            if (biConsumer != null) {
                biConsumer.accept(t, u);
            }
        }
    }

    public static final class b<T> extends ew3<T> implements BiConsumer<T, Throwable> {
        private static final long serialVersionUID = 4665335664328839859L;
        public final a<T> C;

        public b(wgb<? super T> downstream, a<T> whenReference) {
            super(downstream);
            this.C = whenReference;
        }

        @Override // defpackage.ew3, defpackage.o84
        public void dispose() {
            super.dispose();
            this.C.set(null);
        }

        @Override // java.util.function.BiConsumer
        public void accept(T item, Throwable error) {
            if (error != null) {
                this.a.onError(error);
            } else if (item != null) {
                complete(item);
            } else {
                this.a.onError(new NullPointerException("The CompletionStage terminated with null."));
            }
        }
    }

    public v8b(CompletionStage<T> stage) {
        this.a = stage;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        a aVar = new a();
        b bVar = new b(observer, aVar);
        aVar.lazySet(bVar);
        observer.onSubscribe(bVar);
        this.a.whenComplete(aVar);
    }
}
