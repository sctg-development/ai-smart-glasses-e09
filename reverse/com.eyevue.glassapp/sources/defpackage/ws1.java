package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class ws1 {

    @dza
    public static final String a = "Channel was closed";

    @o1d
    public static final void cancelConsumed(@dza bad<?> badVar, @k1b Throwable th) {
        ys1.cancelConsumed(badVar, th);
    }

    @qz3(level = uz3.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @ehb
    public static final <E, R> R consume(@dza dc1<E> dc1Var, @dza gm6<? super bad<? extends E>, ? extends R> gm6Var) {
        return (R) ct1.consume(dc1Var, gm6Var);
    }

    @qz3(level = uz3.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @k1b
    public static final <E> Object consumeEach(@dza dc1<E> dc1Var, @dza gm6<? super E, u1h> gm6Var, @dza uy2<? super u1h> uy2Var) {
        return ct1.consumeEach(dc1Var, gm6Var, uy2Var);
    }

    @dza
    @o1d
    public static final gm6<Throwable, u1h> consumes(@dza bad<?> badVar) {
        return ct1.consumes(badVar);
    }

    @dza
    @o1d
    public static final gm6<Throwable, u1h> consumesAll(@dza bad<?>... badVarArr) {
        return ct1.consumesAll(badVarArr);
    }

    @dza
    @o1d
    public static final <E, K> bad<E> distinctBy(@dza bad<? extends E> badVar, @dza y03 y03Var, @dza wm6<? super E, ? super uy2<? super K>, ? extends Object> wm6Var) {
        return ct1.distinctBy(badVar, y03Var, wm6Var);
    }

    @dza
    @o1d
    public static final <E> bad<E> filter(@dza bad<? extends E> badVar, @dza y03 y03Var, @dza wm6<? super E, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
        return ct1.filter(badVar, y03Var, wm6Var);
    }

    @dza
    @o1d
    public static final <E> bad<E> filterNotNull(@dza bad<? extends E> badVar) {
        return ct1.filterNotNull(badVar);
    }

    @dza
    @o1d
    public static final <E, R> bad<R> map(@dza bad<? extends E> badVar, @dza y03 y03Var, @dza wm6<? super E, ? super uy2<? super R>, ? extends Object> wm6Var) {
        return ct1.map(badVar, y03Var, wm6Var);
    }

    @dza
    @o1d
    public static final <E, R> bad<R> mapIndexed(@dza bad<? extends E> badVar, @dza y03 y03Var, @dza an6<? super Integer, ? super E, ? super uy2<? super R>, ? extends Object> an6Var) {
        return ct1.mapIndexed(badVar, y03Var, an6Var);
    }

    @k1b
    @o1d
    public static final <E, C extends pfe<? super E>> Object toChannel(@dza bad<? extends E> badVar, @dza C c, @dza uy2<? super C> uy2Var) {
        return ct1.toChannel(badVar, c, uy2Var);
    }

    @k1b
    @o1d
    public static final <E, C extends Collection<? super E>> Object toCollection(@dza bad<? extends E> badVar, @dza C c, @dza uy2<? super C> uy2Var) {
        return ct1.toCollection(badVar, c, uy2Var);
    }

    @k1b
    public static final <E> Object toList(@dza bad<? extends E> badVar, @dza uy2<? super List<? extends E>> uy2Var) {
        return ys1.toList(badVar, uy2Var);
    }

    @k1b
    @o1d
    public static final <E> Object toMutableSet(@dza bad<? extends E> badVar, @dza uy2<? super Set<E>> uy2Var) {
        return ct1.toMutableSet(badVar, uy2Var);
    }

    @dza
    public static final <E> Object trySendBlocking(@dza pfe<? super E> pfeVar, E e) {
        return xs1.trySendBlocking(pfeVar, e);
    }

    public static final <E, R> R consume(@dza bad<? extends E> badVar, @dza gm6<? super bad<? extends E>, ? extends R> gm6Var) {
        return (R) ys1.consume(badVar, gm6Var);
    }

    @k1b
    public static final <E> Object consumeEach(@dza bad<? extends E> badVar, @dza gm6<? super E, u1h> gm6Var, @dza uy2<? super u1h> uy2Var) {
        return ys1.consumeEach(badVar, gm6Var, uy2Var);
    }

    @k1b
    @o1d
    public static final <K, V, M extends Map<? super K, ? super V>> Object toMap(@dza bad<? extends zvb<? extends K, ? extends V>> badVar, @dza M m, @dza uy2<? super M> uy2Var) {
        return ct1.toMap(badVar, m, uy2Var);
    }

    @dza
    @o1d
    public static final <E, R, V> bad<V> zip(@dza bad<? extends E> badVar, @dza bad<? extends R> badVar2, @dza y03 y03Var, @dza wm6<? super E, ? super R, ? extends V> wm6Var) {
        return ct1.zip(badVar, badVar2, y03Var, wm6Var);
    }
}
