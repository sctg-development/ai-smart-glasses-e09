package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class lmc {
    @uy7
    @dza
    public static final <T> t04<T> findPolymorphicSerializer(@dza c4<T> c4Var, @dza vm2 vm2Var, @k1b String str) {
        t08.checkNotNullParameter(c4Var, "<this>");
        t08.checkNotNullParameter(vm2Var, "decoder");
        t04<T> t04VarFindPolymorphicSerializerOrNull = c4Var.findPolymorphicSerializerOrNull(vm2Var, str);
        if (t04VarFindPolymorphicSerializerOrNull != null) {
            return t04VarFindPolymorphicSerializerOrNull;
        }
        d4.throwSubtypeNotRegistered(str, (wb8<?>) c4Var.getBaseClass());
        throw new bg8();
    }

    @uy7
    @dza
    public static final <T> gie<T> findPolymorphicSerializer(@dza c4<T> c4Var, @dza et4 et4Var, @dza T t) {
        t08.checkNotNullParameter(c4Var, "<this>");
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(t, "value");
        gie<T> gieVarFindPolymorphicSerializerOrNull = c4Var.findPolymorphicSerializerOrNull(et4Var, t);
        if (gieVarFindPolymorphicSerializerOrNull != null) {
            return gieVarFindPolymorphicSerializerOrNull;
        }
        d4.throwSubtypeNotRegistered((wb8<?>) sdd.getOrCreateKotlinClass(t.getClass()), (wb8<?>) c4Var.getBaseClass());
        throw new bg8();
    }
}
