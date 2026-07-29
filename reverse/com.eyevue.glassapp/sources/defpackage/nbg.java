package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@noh(markerClass = {o65.class})
@nxe(version = "1.9")
public interface nbg {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        private a() {
        }
    }

    public static final class b implements c {

        @dza
        public static final b b = new b();

        @db8
        @noh(markerClass = {o65.class})
        @nxe(version = "1.9")
        public static final class a implements cd2 {
            public final long a;

            private /* synthetic */ a(long j) {
                this.a = j;
            }

            /* JADX INFO: renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ a m3367boximpl(long j) {
                return new a(j);
            }

            /* JADX INFO: renamed from: compareTo-6eNON_k, reason: not valid java name */
            public static final int m3368compareTo6eNON_k(long j, long j2) {
                return dl4.m1358compareToLRDsOJo(m3377minus6eNON_k(j, j2), dl4.b.m1450getZEROUwyO8pc());
            }

            /* JADX INFO: renamed from: compareTo-impl, reason: not valid java name */
            public static int m3369compareToimpl(long j, @dza cd2 cd2Var) {
                t08.checkNotNullParameter(cd2Var, "other");
                return m3367boximpl(j).compareTo(cd2Var);
            }

            /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
            public static long m3370constructorimpl(long j) {
                return j;
            }

            /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
            public static boolean m3372equalsimpl(long j, Object obj) {
                return (obj instanceof a) && j == ((a) obj).m3384unboximpl();
            }

            /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m3373equalsimpl0(long j, long j2) {
                return j == j2;
            }

            /* JADX INFO: renamed from: hasNotPassedNow-impl, reason: not valid java name */
            public static boolean m3374hasNotPassedNowimpl(long j) {
                return dl4.m1385isNegativeimpl(m3371elapsedNowUwyO8pc(j));
            }

            /* JADX INFO: renamed from: hasPassedNow-impl, reason: not valid java name */
            public static boolean m3375hasPassedNowimpl(long j) {
                return !dl4.m1385isNegativeimpl(m3371elapsedNowUwyO8pc(j));
            }

            /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
            public static int m3376hashCodeimpl(long j) {
                return Long.hashCode(j);
            }

            /* JADX INFO: renamed from: minus-6eNON_k, reason: not valid java name */
            public static final long m3377minus6eNON_k(long j, long j2) {
                return jia.b.m2471differenceBetweenfRLX17w(j, j2);
            }

            /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
            public static String m3381toStringimpl(long j) {
                return "ValueTimeMark(reading=" + j + ')';
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.Comparable
            public int compareTo(@dza cd2 cd2Var) {
                return cd2.a.compareTo(this, cd2Var);
            }

            @Override // defpackage.xag
            /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
            public long mo1517elapsedNowUwyO8pc() {
                return m3371elapsedNowUwyO8pc(this.a);
            }

            @Override // defpackage.cd2
            public boolean equals(Object obj) {
                return m3372equalsimpl(this.a, obj);
            }

            @Override // defpackage.xag
            public boolean hasNotPassedNow() {
                return m3374hasNotPassedNowimpl(this.a);
            }

            @Override // defpackage.xag
            public boolean hasPassedNow() {
                return m3375hasPassedNowimpl(this.a);
            }

            @Override // defpackage.cd2
            public int hashCode() {
                return m3376hashCodeimpl(this.a);
            }

            @Override // defpackage.cd2, defpackage.xag
            /* JADX INFO: renamed from: minus-LRDsOJo */
            public /* bridge */ /* synthetic */ cd2 mo1017minusLRDsOJo(long j) {
                return m3367boximpl(m3382minusLRDsOJo(j));
            }

            @Override // defpackage.cd2
            /* JADX INFO: renamed from: minus-UwyO8pc */
            public long mo1018minusUwyO8pc(@dza cd2 cd2Var) {
                t08.checkNotNullParameter(cd2Var, "other");
                return m3379minusUwyO8pc(this.a, cd2Var);
            }

            @Override // defpackage.cd2, defpackage.xag
            /* JADX INFO: renamed from: plus-LRDsOJo */
            public /* bridge */ /* synthetic */ cd2 mo1019plusLRDsOJo(long j) {
                return m3367boximpl(m3383plusLRDsOJo(j));
            }

            public String toString() {
                return m3381toStringimpl(this.a);
            }

            /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ long m3384unboximpl() {
                return this.a;
            }

            /* JADX INFO: renamed from: elapsedNow-UwyO8pc, reason: not valid java name */
            public static long m3371elapsedNowUwyO8pc(long j) {
                return jia.b.m2472elapsedFrom6eNON_k(j);
            }

            /* JADX INFO: renamed from: minus-UwyO8pc, reason: not valid java name */
            public static long m3379minusUwyO8pc(long j, @dza cd2 cd2Var) {
                t08.checkNotNullParameter(cd2Var, "other");
                if (cd2Var instanceof a) {
                    return m3377minus6eNON_k(j, ((a) cd2Var).m3384unboximpl());
                }
                throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) m3381toStringimpl(j)) + " and " + cd2Var);
            }

            @Override // defpackage.xag
            /* JADX INFO: renamed from: minus-LRDsOJo */
            public /* bridge */ /* synthetic */ xag mo1017minusLRDsOJo(long j) {
                return m3367boximpl(m3382minusLRDsOJo(j));
            }

            @Override // defpackage.xag
            /* JADX INFO: renamed from: plus-LRDsOJo */
            public /* bridge */ /* synthetic */ xag mo1019plusLRDsOJo(long j) {
                return m3367boximpl(m3383plusLRDsOJo(j));
            }

            /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
            public long m3382minusLRDsOJo(long j) {
                return m3378minusLRDsOJo(this.a, j);
            }

            /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
            public long m3383plusLRDsOJo(long j) {
                return m3380plusLRDsOJo(this.a, j);
            }

            /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
            public static long m3378minusLRDsOJo(long j, long j2) {
                return jia.b.m2470adjustReading6QKq23U(j, dl4.m1403unaryMinusUwyO8pc(j2));
            }

            /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
            public static long m3380plusLRDsOJo(long j, long j2) {
                return jia.b.m2470adjustReading6QKq23U(j, j2);
            }
        }

        private b() {
        }

        @Override // nbg.c, defpackage.nbg
        public /* bridge */ /* synthetic */ cd2 markNow() {
            return a.m3367boximpl(m3366markNowz9LOYto());
        }

        /* JADX INFO: renamed from: markNow-z9LOYto, reason: not valid java name */
        public long m3366markNowz9LOYto() {
            return jia.b.m2473markNowz9LOYto();
        }

        @dza
        public String toString() {
            return jia.b.toString();
        }

        @Override // defpackage.nbg
        public /* bridge */ /* synthetic */ xag markNow() {
            return a.m3367boximpl(m3366markNowz9LOYto());
        }
    }

    @noh(markerClass = {o65.class})
    @nxe(version = "1.9")
    public interface c extends nbg {
        @Override // defpackage.nbg
        @dza
        cd2 markNow();
    }

    @dza
    xag markNow();
}
