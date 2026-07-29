package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface x3g {

    @dza
    public static final a a = a.a;

    @p9f({"SMAP\nTextForegroundStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextForegroundStyle.kt\nandroidx/compose/ui/text/style/TextForegroundStyle$Companion\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,149:1\n696#2:150\n*S KotlinDebug\n*F\n+ 1 TextForegroundStyle.kt\nandroidx/compose/ui/text/style/TextForegroundStyle$Companion\n*L\n77#1:150\n*E\n"})
    public static final class a {
        public static final /* synthetic */ a a = new a();

        private a() {
        }

        @dza
        public final x3g from(@k1b qc1 qc1Var, float f) {
            if (qc1Var == null) {
                return b.b;
            }
            if (qc1Var instanceof p8f) {
                return m5169from8_81llA(y1g.m5355modulateDxMtmZc(((p8f) qc1Var).m3828getValue0d7_KjU(), f));
            }
            if (qc1Var instanceof zoe) {
                return new tc1((zoe) qc1Var, f);
            }
            throw new ixa();
        }

        @dza
        /* JADX INFO: renamed from: from-8_81llA, reason: not valid java name */
        public final x3g m5169from8_81llA(long j) {
            return j != 16 ? new ya2(j, null) : b.b;
        }
    }

    @ddf(parameters = 1)
    public static final class b implements x3g {

        @dza
        public static final b b = new b();
        public static final int c = 0;

        private b() {
        }

        @Override // defpackage.x3g
        public float getAlpha() {
            return Float.NaN;
        }

        @Override // defpackage.x3g
        @k1b
        public qc1 getBrush() {
            return null;
        }

        @Override // defpackage.x3g
        /* JADX INFO: renamed from: getColor-0d7_KjU */
        public long mo4488getColor0d7_KjU() {
            return e92.b.m1620getUnspecified0d7_KjU();
        }
    }

    public static final class c extends ah8 implements dm6<Float> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Float invoke() {
            return Float.valueOf(x3g.this.getAlpha());
        }
    }

    public static final class d extends ah8 implements dm6<x3g> {
        public d() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final x3g invoke() {
            return x3g.this;
        }
    }

    float getAlpha();

    @k1b
    qc1 getBrush();

    /* JADX INFO: renamed from: getColor-0d7_KjU */
    long mo4488getColor0d7_KjU();

    @dza
    default x3g merge(@dza x3g x3gVar) {
        boolean z = x3gVar instanceof tc1;
        if (z && (this instanceof tc1)) {
            return new tc1(((tc1) x3gVar).getValue(), y1g.takeOrElse(x3gVar.getAlpha(), new c()));
        }
        if (!z || (this instanceof tc1)) {
            return (z || !(this instanceof tc1)) ? x3gVar.takeOrElse(new d()) : this;
        }
        return x3gVar;
    }

    @dza
    default x3g takeOrElse(@dza dm6<? extends x3g> dm6Var) {
        return !t08.areEqual(this, b.b) ? this : dm6Var.invoke();
    }
}
