package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@ehb
public interface ce<E> extends r13, bad<E> {

    public static final class a {
        @dza
        public static <E> ice<E> getOnReceiveOrNull(@dza ce<E> ceVar) {
            return bad.a.getOnReceiveOrNull(ceVar);
        }

        @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @bkd(expression = "tryReceive().getOrNull()", imports = {}))
        @k1b
        public static <E> E poll(@dza ce<E> ceVar) {
            return (E) bad.a.poll(ceVar);
        }

        @qz3(level = uz3.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @bkd(expression = "receiveCatching().getOrNull()", imports = {}))
        @zb9
        @k1b
        public static <E> Object receiveOrNull(@dza ce<E> ceVar, @dza uy2<? super E> uy2Var) {
            return bad.a.receiveOrNull(ceVar, uy2Var);
        }
    }

    @dza
    zr1<E> getChannel();
}
