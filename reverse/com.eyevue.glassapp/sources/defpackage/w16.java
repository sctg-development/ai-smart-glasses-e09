package defpackage;

import java.util.concurrent.CompletionStage;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes6.dex */
public final class w16<T> extends vw5<T> {
    public final CompletionStage<T> b;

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

    public static final class b<T> extends kw3<T> implements BiConsumer<T, Throwable> {
        private static final long serialVersionUID = 4665335664328839859L;
        public final a<T> L;

        public b(oof<? super T> downstream, a<T> whenReference) {
            super(downstream);
            this.L = whenReference;
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.L.set(null);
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

    public w16(CompletionStage<T> stage) {
        this.b = stage;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        a aVar = new a();
        b bVar = new b(s, aVar);
        aVar.lazySet(bVar);
        s.onSubscribe(bVar);
        this.b.whenComplete(aVar);
    }
}
