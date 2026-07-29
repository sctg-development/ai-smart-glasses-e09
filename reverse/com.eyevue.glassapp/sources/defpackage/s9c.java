package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPersistentCompositionLocalMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentCompositionLocalMap.kt\nandroidx/compose/runtime/internal/PersistentCompositionLocalMapKt\n+ 2 CompositionLocalMap.kt\nandroidx/compose/runtime/CompositionLocalMapKt\n*L\n1#1,85:1\n82#2:86\n*S KotlinDebug\n*F\n+ 1 PersistentCompositionLocalMap.kt\nandroidx/compose/runtime/internal/PersistentCompositionLocalMapKt\n*L\n84#1:86\n*E\n"})
public final class s9c {
    @dza
    public static final q9c persistentCompositionLocalHashMapOf() {
        return q9c.F.getEmpty();
    }

    @dza
    public static final r9c persistentCompositionLocalHashMapOf(@dza zvb<? extends qn2<Object>, ? extends pah<Object>>... zvbVarArr) {
        r9c.a aVarBuilder = q9c.F.getEmpty().builder();
        pg9.putAll(aVarBuilder, zvbVarArr);
        return aVarBuilder.build();
    }
}
