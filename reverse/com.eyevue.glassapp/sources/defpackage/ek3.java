package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class ek3 {
    @k1b
    public static final <T> T decodeIfNullable(@dza vj3 vj3Var, @dza t04<? extends T> t04Var, @dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(vj3Var, "<this>");
        t08.checkNotNullParameter(t04Var, "deserializer");
        t08.checkNotNullParameter(dm6Var, "block");
        return (t04Var.getDescriptor().isNullable() || vj3Var.decodeNotNullMark()) ? dm6Var.invoke() : (T) vj3Var.decodeNull();
    }

    public static final <T> T decodeStructure(@dza vj3 vj3Var, @dza hhe hheVar, @dza gm6<? super vm2, ? extends T> gm6Var) {
        t08.checkNotNullParameter(vj3Var, "<this>");
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(gm6Var, "block");
        vm2 vm2VarBeginStructure = vj3Var.beginStructure(hheVar);
        T tInvoke = gm6Var.invoke(vm2VarBeginStructure);
        vm2VarBeginStructure.endStructure(hheVar);
        return tInvoke;
    }
}
