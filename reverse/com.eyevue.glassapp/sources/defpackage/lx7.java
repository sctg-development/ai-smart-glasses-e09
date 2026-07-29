package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public final class lx7 {

    public enum a {
        BLOCKING(o02.g.BLOCKING),
        ASYNC(o02.g.ASYNC),
        FUTURE(o02.g.FUTURE);

        public final o02.g a;

        a(o02.g gVar) {
            this.a = gVar;
        }

        public static a of(o02.g gVar) {
            for (a aVar : values()) {
                if (aVar.a == gVar) {
                    return aVar;
                }
            }
            throw new AssertionError("Unknown StubType: " + gVar.name());
        }
    }

    public static a getStubType(bm1 bm1Var) {
        return a.of((o02.g) bm1Var.getOption(o02.c));
    }

    public static bm1.c<o02.g> getStubTypeOption() {
        return o02.c;
    }

    public static bm1 setStubType(bm1 bm1Var, a aVar) {
        return bm1Var.withOption(o02.c, aVar.a);
    }
}
