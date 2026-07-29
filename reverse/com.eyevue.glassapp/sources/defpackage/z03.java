package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class z03 {
    /* JADX WARN: Multi-variable type inference failed */
    @l65
    @nxe(version = "1.3")
    @k1b
    public static final <E extends y03.b> E getPolymorphicElement(@dza y03.b bVar, @dza y03.c<E> cVar) {
        E e;
        t08.checkNotNullParameter(bVar, "<this>");
        t08.checkNotNullParameter(cVar, "key");
        if (!(cVar instanceof y0)) {
            if (bVar.getKey() == cVar) {
                return bVar;
            }
            return null;
        }
        y0 y0Var = (y0) cVar;
        if (!y0Var.isSubKey$kotlin_stdlib(bVar.getKey()) || (e = (E) y0Var.tryCast$kotlin_stdlib(bVar)) == null) {
            return null;
        }
        return e;
    }

    @l65
    @dza
    @nxe(version = "1.3")
    public static final y03 minusPolymorphicKey(@dza y03.b bVar, @dza y03.c<?> cVar) {
        t08.checkNotNullParameter(bVar, "<this>");
        t08.checkNotNullParameter(cVar, "key");
        if (!(cVar instanceof y0)) {
            return bVar.getKey() == cVar ? tr4.a : bVar;
        }
        y0 y0Var = (y0) cVar;
        return (!y0Var.isSubKey$kotlin_stdlib(bVar.getKey()) || y0Var.tryCast$kotlin_stdlib(bVar) == null) ? bVar : tr4.a;
    }
}
