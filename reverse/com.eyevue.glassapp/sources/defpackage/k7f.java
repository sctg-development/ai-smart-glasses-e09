package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nDerivedState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,400:1\n1188#2:401\n460#3,11:402\n460#3,11:413\n48#3:424\n*S KotlinDebug\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n*L\n367#1:401\n373#1:402,11\n377#1:413,11\n397#1:424\n*E\n"})
public final /* synthetic */ class k7f {

    @dza
    public static final u7f<tu7> a = new u7f<>();

    @dza
    public static final u7f<pqa<a04>> b = new u7f<>();

    @dza
    public static final pqa<a04> derivedStateObservers() {
        u7f<pqa<a04>> u7fVar = b;
        pqa<a04> pqaVar = u7fVar.get();
        if (pqaVar != null) {
            return pqaVar;
        }
        pqa<a04> pqaVar2 = new pqa<>(new a04[0], 0);
        u7fVar.set(pqaVar2);
        return pqaVar2;
    }

    @dff
    @dza
    public static final <T> bff<T> derivedStateOf(@dza dm6<? extends T> dm6Var) {
        return new yz3(dm6Var, null);
    }

    private static final <R> R notifyObservers$SnapshotStateKt__DerivedStateKt(zz3<?> zz3Var, dm6<? extends R> dm6Var) {
        pqa<a04> pqaVarDerivedStateObservers = j7f.derivedStateObservers();
        int size = pqaVarDerivedStateObservers.getSize();
        int i = 0;
        if (size > 0) {
            a04[] content = pqaVarDerivedStateObservers.getContent();
            int i2 = 0;
            do {
                content[i2].start(zz3Var);
                i2++;
            } while (i2 < size);
        }
        try {
            R rInvoke = dm6Var.invoke();
            wp7.finallyStart(1);
            int size2 = pqaVarDerivedStateObservers.getSize();
            if (size2 > 0) {
                a04[] content2 = pqaVarDerivedStateObservers.getContent();
                do {
                    content2[i].done(zz3Var);
                    i++;
                } while (i < size2);
            }
            return rInvoke;
        } finally {
            wp7.finallyStart(1);
            int size3 = pqaVarDerivedStateObservers.getSize();
            if (size3 > 0) {
                a04[] content3 = pqaVarDerivedStateObservers.getContent();
                do {
                    content3[i].done(zz3Var);
                    i++;
                } while (i < size3);
            }
            wp7.finallyEnd(1);
        }
    }

    public static final <R> void observeDerivedStateRecalculations(@dza a04 a04Var, @dza dm6<? extends R> dm6Var) {
        pqa<a04> pqaVarDerivedStateObservers = j7f.derivedStateObservers();
        try {
            pqaVarDerivedStateObservers.add(a04Var);
            dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            pqaVarDerivedStateObservers.removeAt(pqaVarDerivedStateObservers.getSize() - 1);
            wp7.finallyEnd(1);
        }
    }

    private static final <T> T withCalculationNestedLevel$SnapshotStateKt__DerivedStateKt(gm6<? super tu7, ? extends T> gm6Var) {
        tu7 tu7Var = (tu7) a.get();
        if (tu7Var == null) {
            tu7Var = new tu7(0);
            a.set(tu7Var);
        }
        return gm6Var.invoke(tu7Var);
    }

    @dff
    @dza
    public static final <T> bff<T> derivedStateOf(@dza h7f<T> h7fVar, @dza dm6<? extends T> dm6Var) {
        return new yz3(dm6Var, h7fVar);
    }
}
