package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapshotState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,313:1\n1#2:314\n1223#3,6:315\n*S KotlinDebug\n*F\n+ 1 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n310#1:315,6\n*E\n"})
public final /* synthetic */ class o7f {
    public static final <T> T getValue(@dza bff<? extends T> bffVar, @k1b Object obj, @dza pc8<?> pc8Var) {
        return bffVar.getValue();
    }

    @dff
    @dza
    public static final <T> p7f<T> mutableStateListOf() {
        return new p7f<>();
    }

    @dff
    @dza
    public static final <K, V> r7f<K, V> mutableStateMapOf() {
        return new r7f<>();
    }

    @dff
    @dza
    public static final <T> jqa<T> mutableStateOf(T t, @dza h7f<T> h7fVar) {
        return de.createSnapshotMutableState(t, h7fVar);
    }

    public static /* synthetic */ jqa mutableStateOf$default(Object obj, h7f h7fVar, int i, Object obj2) {
        if ((i & 2) != 0) {
            h7fVar = j7f.structuralEqualityPolicy();
        }
        return j7f.mutableStateOf(obj, h7fVar);
    }

    @dza
    @rk2
    public static final <T> bff<T> rememberUpdatedState(T t, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1058319986, i, -1, "androidx.compose.runtime.rememberUpdatedState (SnapshotState.kt:309)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        if (objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = mutableStateOf$default(t, null, 2, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        jqa jqaVar = (jqa) objRememberedValue;
        jqaVar.setValue(t);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return jqaVar;
    }

    public static final <T> void setValue(@dza jqa<T> jqaVar, @k1b Object obj, @dza pc8<?> pc8Var, T t) {
        jqaVar.setValue(t);
    }

    @dza
    public static final <T> p7f<T> toMutableStateList(@dza Collection<? extends T> collection) {
        p7f<T> p7fVar = new p7f<>();
        p7fVar.addAll(collection);
        return p7fVar;
    }

    @dza
    public static final <K, V> r7f<K, V> toMutableStateMap(@dza Iterable<? extends zvb<? extends K, ? extends V>> iterable) {
        r7f<K, V> r7fVar = new r7f<>();
        r7fVar.putAll(pg9.toMap(iterable));
        return r7fVar;
    }

    @dff
    @dza
    public static final <T> p7f<T> mutableStateListOf(@dza T... tArr) {
        p7f<T> p7fVar = new p7f<>();
        p7fVar.addAll(a80.toList(tArr));
        return p7fVar;
    }

    @dff
    @dza
    public static final <K, V> r7f<K, V> mutableStateMapOf(@dza zvb<? extends K, ? extends V>... zvbVarArr) {
        r7f<K, V> r7fVar = new r7f<>();
        r7fVar.putAll(pg9.toMap(zvbVarArr));
        return r7fVar;
    }
}
