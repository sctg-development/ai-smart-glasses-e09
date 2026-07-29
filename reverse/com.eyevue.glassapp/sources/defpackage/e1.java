package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@qz3(message = "Using AbstractDoubleTimeSource is no longer recommended, use AbstractLongTimeSource instead.")
@nxe(version = "1.3")
@o65
public abstract class e1 implements nbg.c {

    @dza
    public final nl4 b;

    public static final class a implements cd2 {
        public final double a;

        @dza
        public final e1 b;
        public final long c;

        public /* synthetic */ a(double d, e1 e1Var, long j, oo3 oo3Var) {
            this(d, e1Var, j);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.Comparable
        public int compareTo(@dza cd2 cd2Var) {
            return cd2.a.compareTo(this, cd2Var);
        }

        @Override // defpackage.xag
        /* JADX INFO: renamed from: elapsedNow-UwyO8pc, reason: not valid java name */
        public long mo1517elapsedNowUwyO8pc() {
            return dl4.m1387minusLRDsOJo(hl4.toDuration(this.b.b() - this.a, this.b.a()), this.c);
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
            return dl4.m1380hashCodeimpl(dl4.m1388plusLRDsOJo(hl4.toDuration(this.a, this.b.a()), this.c));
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
                    if (dl4.m1364equalsimpl0(this.c, aVar.c) && dl4.m1384isInfiniteimpl(this.c)) {
                        return dl4.b.m1450getZEROUwyO8pc();
                    }
                    long jM1387minusLRDsOJo = dl4.m1387minusLRDsOJo(this.c, aVar.c);
                    long duration = hl4.toDuration(this.a - aVar.a, this.b.a());
                    return dl4.m1364equalsimpl0(duration, dl4.m1403unaryMinusUwyO8pc(jM1387minusLRDsOJo)) ? dl4.b.m1450getZEROUwyO8pc() : dl4.m1388plusLRDsOJo(duration, jM1387minusLRDsOJo);
                }
            }
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + this + " and " + cd2Var);
        }

        @dza
        public String toString() {
            return "DoubleTimeMark(" + this.a + ql4.shortName(this.b.a()) + " + " + ((Object) dl4.m1399toStringimpl(this.c)) + ", " + this.b + ')';
        }

        private a(double d, e1 e1Var, long j) {
            t08.checkNotNullParameter(e1Var, "timeSource");
            this.a = d;
            this.b = e1Var;
            this.c = j;
        }

        @Override // defpackage.xag
        @dza
        /* JADX INFO: renamed from: plus-LRDsOJo */
        public cd2 mo1019plusLRDsOJo(long j) {
            return new a(this.a, this.b, dl4.m1388plusLRDsOJo(this.c, j), null);
        }
    }

    public e1(@dza nl4 nl4Var) {
        t08.checkNotNullParameter(nl4Var, "unit");
        this.b = nl4Var;
    }

    @dza
    public final nl4 a() {
        return this.b;
    }

    public abstract double b();

    @Override // defpackage.nbg
    @dza
    public cd2 markNow() {
        return new a(b(), this, dl4.b.m1450getZEROUwyO8pc(), null);
    }
}
