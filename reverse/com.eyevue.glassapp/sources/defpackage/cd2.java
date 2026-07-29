package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@noh(markerClass = {o65.class})
@nxe(version = "1.9")
public interface cd2 extends xag, Comparable<cd2> {

    public static final class a {
        public static int compareTo(@dza cd2 cd2Var, @dza cd2 cd2Var2) {
            t08.checkNotNullParameter(cd2Var2, "other");
            return dl4.m1358compareToLRDsOJo(cd2Var.mo1018minusUwyO8pc(cd2Var2), dl4.b.m1450getZEROUwyO8pc());
        }

        public static boolean hasNotPassedNow(@dza cd2 cd2Var) {
            return xag.a.hasNotPassedNow(cd2Var);
        }

        public static boolean hasPassedNow(@dza cd2 cd2Var) {
            return xag.a.hasPassedNow(cd2Var);
        }

        @dza
        /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
        public static cd2 m1020minusLRDsOJo(@dza cd2 cd2Var, long j) {
            return cd2Var.mo1019plusLRDsOJo(dl4.m1403unaryMinusUwyO8pc(j));
        }
    }

    int compareTo(@dza cd2 cd2Var);

    boolean equals(@k1b Object obj);

    int hashCode();

    @Override // defpackage.xag
    @dza
    /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
    cd2 mo1017minusLRDsOJo(long j);

    /* JADX INFO: renamed from: minus-UwyO8pc, reason: not valid java name */
    long mo1018minusUwyO8pc(@dza cd2 cd2Var);

    @Override // defpackage.xag
    @dza
    /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
    cd2 mo1019plusLRDsOJo(long j);
}
