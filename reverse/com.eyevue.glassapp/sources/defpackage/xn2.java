package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nCompositionLocalMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompositionLocalMap.kt\nandroidx/compose/runtime/CompositionLocalMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class xn2 {
    public static final <T> boolean contains(@dza r9c r9cVar, @dza qn2<T> qn2Var) {
        t08.checkNotNull(qn2Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        return r9cVar.containsKey(qn2Var);
    }

    @dza
    public static final r9c mutate(@dza r9c r9cVar, @dza gm6<? super Map<qn2<Object>, pah<Object>>, u1h> gm6Var) {
        r9c.a aVarBuilder = r9cVar.builder();
        gm6Var.invoke(aVarBuilder);
        return aVarBuilder.build();
    }

    public static final <T> T read(@dza r9c r9cVar, @dza qn2<T> qn2Var) {
        t08.checkNotNull(qn2Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        pah defaultValueHolder$runtime_release = r9cVar.get((Object) qn2Var);
        if (defaultValueHolder$runtime_release == null) {
            defaultValueHolder$runtime_release = qn2Var.getDefaultValueHolder$runtime_release();
        }
        return (T) defaultValueHolder$runtime_release.readValue(r9cVar);
    }

    @dza
    public static final r9c updateCompositionMap(@dza yzc<?>[] yzcVarArr, @dza r9c r9cVar, @dza r9c r9cVar2) {
        q9c.a aVarBuilder = s9c.persistentCompositionLocalHashMapOf().builder();
        for (yzc<?> yzcVar : yzcVarArr) {
            qn2<?> compositionLocal = yzcVar.getCompositionLocal();
            t08.checkNotNull(compositionLocal, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            uzc uzcVar = (uzc) compositionLocal;
            if (yzcVar.getCanOverride() || !contains(r9cVar, uzcVar)) {
                pah pahVar = (pah) r9cVar2.get((Object) uzcVar);
                t08.checkNotNull(yzcVar, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
                aVarBuilder.put(uzcVar, uzcVar.updatedStateOf$runtime_release(yzcVar, pahVar));
            }
        }
        return aVarBuilder.build();
    }

    public static /* synthetic */ r9c updateCompositionMap$default(yzc[] yzcVarArr, r9c r9cVar, r9c r9cVar2, int i, Object obj) {
        if ((i & 4) != 0) {
            r9cVar2 = s9c.persistentCompositionLocalHashMapOf();
        }
        return updateCompositionMap(yzcVarArr, r9cVar, r9cVar2);
    }
}
