package defpackage;

import y03.b;

/* JADX INFO: loaded from: classes7.dex */
@l65
@nxe(version = "1.3")
public abstract class y0<B extends y03.b, E extends B> implements y03.c<E> {

    @dza
    public final gm6<y03.b, E> a;

    @dza
    public final y03.c<?> b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [y03$c<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [gm6<? super y03$b, ? extends E extends B>, gm6<y03$b, E extends B>, java.lang.Object] */
    public y0(@dza y03.c<B> cVar, @dza gm6<? super y03.b, ? extends E> gm6Var) {
        t08.checkNotNullParameter(cVar, "baseKey");
        t08.checkNotNullParameter(gm6Var, "safeCast");
        this.a = gm6Var;
        this.b = cVar instanceof y0 ? (y03.c<B>) ((y0) cVar).b : cVar;
    }

    public final boolean isSubKey$kotlin_stdlib(@dza y03.c<?> cVar) {
        t08.checkNotNullParameter(cVar, "key");
        return cVar == this || this.b == cVar;
    }

    /* JADX WARN: Incorrect return type in method signature: (Ly03$b;)TE; */
    @k1b
    public final y03.b tryCast$kotlin_stdlib(@dza y03.b bVar) {
        t08.checkNotNullParameter(bVar, "element");
        return (y03.b) this.a.invoke(bVar);
    }
}
