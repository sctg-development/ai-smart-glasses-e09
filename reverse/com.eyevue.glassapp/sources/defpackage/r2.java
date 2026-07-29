package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@noh(markerClass = {o65.class})
@nxe(version = "1.9")
public abstract class r2 implements nbg.c {

    @dza
    public final nl4 b;

    @dza
    public final kk8 c;

    @p9f({"SMAP\nTimeSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n+ 2 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,202:1\n80#2:203\n*S KotlinDebug\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n*L\n67#1:203\n*E\n"})
    public static final class a implements cd2 {
        public final long a;

        @dza
        public final r2 b;
        public final long c;

        public /* synthetic */ a(long j, r2 r2Var, long j2, oo3 oo3Var) {
            this(j, r2Var, j2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.Comparable
        public int compareTo(@dza cd2 cd2Var) {
            return cd2.a.compareTo(this, cd2Var);
        }

        @Override // defpackage.xag
        /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
        public long mo1517elapsedNowUwyO8pc() {
            return dl4.m1387minusLRDsOJo(m89.saturatingOriginsDiff(this.b.adjustedRead(), this.a, this.b.b()), this.c);
        }

        @Override // defpackage.cd2
        public boolean equals(@k1b Object obj) {
            return (obj instanceof a) && t08.areEqual(this.b, ((a) obj).b) && dl4.m1364equalsimpl0(mo1018minusUwyO8pc((cd2) obj), dl4.b.m1450getZEROUwyO8pc());
        }

        @Override // defpackage.xag
        public boolean hasNotPassedNow() {
            return cd2.a.hasNotPassedNow(this);
        }

        @Override // defpackage.xag
        public boolean hasPassedNow() {
            return cd2.a.hasPassedNow(this);
        }

        @Override // defpackage.cd2
        public int hashCode() {
            return (dl4.m1380hashCodeimpl(this.c) * 37) + Long.hashCode(this.a);
        }

        @Override // defpackage.xag
        @dza
        /* JADX INFO: renamed from: minus-LRDsOJo */
        public cd2 mo1017minusLRDsOJo(long j) {
            return cd2.a.m1020minusLRDsOJo(this, j);
        }

        @Override // defpackage.cd2
        /* JADX INFO: renamed from: minus-UwyO8pc */
        public long mo1018minusUwyO8pc(@dza cd2 cd2Var) {
            t08.checkNotNullParameter(cd2Var, "other");
            if (cd2Var instanceof a) {
                a aVar = (a) cd2Var;
                if (t08.areEqual(this.b, aVar.b)) {
                    return dl4.m1388plusLRDsOJo(m89.saturatingOriginsDiff(this.a, aVar.a, this.b.b()), dl4.m1387minusLRDsOJo(this.c, aVar.c));
                }
            }
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + this + " and " + cd2Var);
        }

        @dza
        public String toString() {
            return "LongTimeMark(" + this.a + ql4.shortName(this.b.b()) + " + " + ((Object) dl4.m1399toStringimpl(this.c)) + ", " + this.b + ')';
        }

        private a(long j, r2 r2Var, long j2) {
            t08.checkNotNullParameter(r2Var, "timeSource");
            this.a = j;
            this.b = r2Var;
            this.c = j2;
        }

        @Override // defpackage.xag
        @dza
        /* JADX INFO: renamed from: plus-LRDsOJo */
        public cd2 mo1019plusLRDsOJo(long j) {
            nl4 nl4VarB = this.b.b();
            if (dl4.m1384isInfiniteimpl(j)) {
                return new a(m89.m3224saturatingAddNuflL3o(this.a, nl4VarB, j), this.b, dl4.b.m1450getZEROUwyO8pc(), null);
            }
            long jM1402truncateToUwyO8pc$kotlin_stdlib = dl4.m1402truncateToUwyO8pc$kotlin_stdlib(j, nl4VarB);
            long jM1388plusLRDsOJo = dl4.m1388plusLRDsOJo(dl4.m1387minusLRDsOJo(j, jM1402truncateToUwyO8pc$kotlin_stdlib), this.c);
            long jM3224saturatingAddNuflL3o = m89.m3224saturatingAddNuflL3o(this.a, nl4VarB, jM1402truncateToUwyO8pc$kotlin_stdlib);
            long jM1402truncateToUwyO8pc$kotlin_stdlib2 = dl4.m1402truncateToUwyO8pc$kotlin_stdlib(jM1388plusLRDsOJo, nl4VarB);
            long jM3224saturatingAddNuflL3o2 = m89.m3224saturatingAddNuflL3o(jM3224saturatingAddNuflL3o, nl4VarB, jM1402truncateToUwyO8pc$kotlin_stdlib2);
            long jM1387minusLRDsOJo = dl4.m1387minusLRDsOJo(jM1388plusLRDsOJo, jM1402truncateToUwyO8pc$kotlin_stdlib2);
            long jM1372getInWholeNanosecondsimpl = dl4.m1372getInWholeNanosecondsimpl(jM1387minusLRDsOJo);
            if (jM3224saturatingAddNuflL3o2 != 0 && jM1372getInWholeNanosecondsimpl != 0 && (jM3224saturatingAddNuflL3o2 ^ jM1372getInWholeNanosecondsimpl) < 0) {
                long duration = hl4.toDuration(fq9.getSign(jM1372getInWholeNanosecondsimpl), nl4VarB);
                jM3224saturatingAddNuflL3o2 = m89.m3224saturatingAddNuflL3o(jM3224saturatingAddNuflL3o2, nl4VarB, duration);
                jM1387minusLRDsOJo = dl4.m1387minusLRDsOJo(jM1387minusLRDsOJo, duration);
            }
            if ((1 | (jM3224saturatingAddNuflL3o2 - 1)) == Long.MAX_VALUE) {
                jM1387minusLRDsOJo = dl4.b.m1450getZEROUwyO8pc();
            }
            return new a(jM3224saturatingAddNuflL3o2, this.b, jM1387minusLRDsOJo, null);
        }
    }

    public r2(@dza nl4 nl4Var) {
        t08.checkNotNullParameter(nl4Var, "unit");
        this.b = nl4Var;
        this.c = mm8.lazy(new dm6() { // from class: q2
            @Override // defpackage.dm6
            public final Object invoke() {
                return Long.valueOf(this.a.c());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long adjustedRead() {
        return c() - getZero();
    }

    private final long getZero() {
        return ((Number) this.c.getValue()).longValue();
    }

    @dza
    public final nl4 b() {
        return this.b;
    }

    public abstract long c();

    @Override // defpackage.nbg
    @dza
    public cd2 markNow() {
        return new a(adjustedRead(), this, dl4.b.m1450getZEROUwyO8pc(), null);
    }
}
