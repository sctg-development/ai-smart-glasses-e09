package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface yvc<E> extends r13, pfe<E> {

    public static final class a {
        @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @bkd(expression = "trySend(element).isSuccess", imports = {}))
        public static <E> boolean offer(@dza yvc<? super E> yvcVar, E e) {
            return pfe.a.offer(yvcVar, e);
        }
    }

    @dza
    pfe<E> getChannel();
}
