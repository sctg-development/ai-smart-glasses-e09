package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@noh(markerClass = {o65.class})
@nxe(version = "1.9")
public interface xag {

    public static final class a {
        public static boolean hasNotPassedNow(@dza xag xagVar) {
            return dl4.m1385isNegativeimpl(xagVar.mo1517elapsedNowUwyO8pc());
        }

        public static boolean hasPassedNow(@dza xag xagVar) {
            return !dl4.m1385isNegativeimpl(xagVar.mo1517elapsedNowUwyO8pc());
        }

        @dza
        /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
        public static xag m5183minusLRDsOJo(@dza xag xagVar, long j) {
            return xagVar.mo1019plusLRDsOJo(dl4.m1403unaryMinusUwyO8pc(j));
        }

        @dza
        /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
        public static xag m5184plusLRDsOJo(@dza xag xagVar, long j) {
            return new ph(xagVar, j, null);
        }
    }

    /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
    long mo1517elapsedNowUwyO8pc();

    boolean hasNotPassedNow();

    boolean hasPassedNow();

    @dza
    /* JADX INFO: renamed from: minus-LRDsOJo */
    xag mo1017minusLRDsOJo(long j);

    @dza
    /* JADX INFO: renamed from: plus-LRDsOJo */
    xag mo1019plusLRDsOJo(long j);
}
