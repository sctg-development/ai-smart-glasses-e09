package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class j9g {

    @dza
    @cb8
    public final y03 a;

    @dza
    public final Object[] b;

    @dza
    public final h8g<Object>[] c;
    public int d;

    public j9g(@dza y03 y03Var, int i) {
        this.a = y03Var;
        this.b = new Object[i];
        this.c = new h8g[i];
    }

    public final void append(@dza h8g<?> h8gVar, @k1b Object obj) {
        Object[] objArr = this.b;
        int i = this.d;
        objArr[i] = obj;
        h8g<Object>[] h8gVarArr = this.c;
        this.d = i + 1;
        t08.checkNotNull(h8gVar, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        h8gVarArr[i] = h8gVar;
    }

    public final void restore(@dza y03 y03Var) {
        int length = this.c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            h8g<Object> h8gVar = this.c[length];
            t08.checkNotNull(h8gVar);
            h8gVar.restoreThreadContext(y03Var, this.b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }
}
