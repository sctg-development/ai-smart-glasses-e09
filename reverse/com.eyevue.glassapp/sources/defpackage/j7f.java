package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class j7f {
    @dza
    @rk2
    public static final <T extends R, R> bff<R> collectAsState(@dza iu5<? extends T> iu5Var, R r, @k1b y03 y03Var, @k1b jm2 jm2Var, int i, int i2) {
        return m7f.collectAsState(iu5Var, r, y03Var, jm2Var, i, i2);
    }

    @dza
    public static final pqa<a04> derivedStateObservers() {
        return k7f.derivedStateObservers();
    }

    @dff
    @dza
    public static final <T> bff<T> derivedStateOf(@dza dm6<? extends T> dm6Var) {
        return k7f.derivedStateOf(dm6Var);
    }

    public static final <T> T getValue(@dza bff<? extends T> bffVar, @k1b Object obj, @dza pc8<?> pc8Var) {
        return (T) o7f.getValue(bffVar, obj, pc8Var);
    }

    @dff
    @dza
    public static final <T> p7f<T> mutableStateListOf() {
        return o7f.mutableStateListOf();
    }

    @dff
    @dza
    public static final <K, V> r7f<K, V> mutableStateMapOf() {
        return o7f.mutableStateMapOf();
    }

    @dff
    @dza
    public static final <T> jqa<T> mutableStateOf(T t, @dza h7f<T> h7fVar) {
        return o7f.mutableStateOf(t, h7fVar);
    }

    @dza
    public static final <T> h7f<T> neverEqualPolicy() {
        return n7f.neverEqualPolicy();
    }

    public static final <R> void observeDerivedStateRecalculations(@dza a04 a04Var, @dza dm6<? extends R> dm6Var) {
        k7f.observeDerivedStateRecalculations(a04Var, dm6Var);
    }

    @dza
    @rk2
    public static final <T> bff<T> produceState(T t, @dza wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        return l7f.produceState(t, wm6Var, jm2Var, i);
    }

    @dza
    public static final <T> h7f<T> referentialEqualityPolicy() {
        return n7f.referentialEqualityPolicy();
    }

    @dza
    @rk2
    public static final <T> bff<T> rememberUpdatedState(T t, @k1b jm2 jm2Var, int i) {
        return o7f.rememberUpdatedState(t, jm2Var, i);
    }

    public static final <T> void setValue(@dza jqa<T> jqaVar, @k1b Object obj, @dza pc8<?> pc8Var, T t) {
        o7f.setValue(jqaVar, obj, pc8Var, t);
    }

    @dza
    public static final <T> iu5<T> snapshotFlow(@dza dm6<? extends T> dm6Var) {
        return m7f.snapshotFlow(dm6Var);
    }

    @dza
    public static final <T> h7f<T> structuralEqualityPolicy() {
        return n7f.structuralEqualityPolicy();
    }

    @dza
    public static final <T> p7f<T> toMutableStateList(@dza Collection<? extends T> collection) {
        return o7f.toMutableStateList(collection);
    }

    @dza
    public static final <K, V> r7f<K, V> toMutableStateMap(@dza Iterable<? extends zvb<? extends K, ? extends V>> iterable) {
        return o7f.toMutableStateMap(iterable);
    }

    @dza
    @rk2
    public static final <T> bff<T> collectAsState(@dza eff<? extends T> effVar, @k1b y03 y03Var, @k1b jm2 jm2Var, int i, int i2) {
        return m7f.collectAsState(effVar, y03Var, jm2Var, i, i2);
    }

    @dff
    @dza
    public static final <T> bff<T> derivedStateOf(@dza h7f<T> h7fVar, @dza dm6<? extends T> dm6Var) {
        return k7f.derivedStateOf(h7fVar, dm6Var);
    }

    @dff
    @dza
    public static final <T> p7f<T> mutableStateListOf(@dza T... tArr) {
        return o7f.mutableStateListOf(tArr);
    }

    @dff
    @dza
    public static final <K, V> r7f<K, V> mutableStateMapOf(@dza zvb<? extends K, ? extends V>... zvbVarArr) {
        return o7f.mutableStateMapOf(zvbVarArr);
    }

    @dza
    @rk2
    public static final <T> bff<T> produceState(T t, @k1b Object obj, @dza wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        return l7f.produceState(t, obj, wm6Var, jm2Var, i);
    }

    @dza
    @rk2
    public static final <T> bff<T> produceState(T t, @k1b Object obj, @k1b Object obj2, @dza wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        return l7f.produceState(t, obj, obj2, wm6Var, jm2Var, i);
    }

    @dza
    @rk2
    public static final <T> bff<T> produceState(T t, @k1b Object obj, @k1b Object obj2, @k1b Object obj3, @dza wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        return l7f.produceState(t, obj, obj2, obj3, wm6Var, jm2Var, i);
    }

    @dza
    @rk2
    public static final <T> bff<T> produceState(T t, @dza Object[] objArr, @dza wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        return l7f.produceState((Object) t, objArr, (wm6) wm6Var, jm2Var, i);
    }
}
