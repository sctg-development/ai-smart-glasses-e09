package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBackground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Background.kt\nandroidx/compose/foundation/BackgroundNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
public final class hm0 extends e.d implements th4, zgb {
    public long X;

    @k1b
    public qc1 Y;
    public float Z;

    @dza
    public lpe g1;
    public long h1;

    @k1b
    public ti8 i1;

    @k1b
    public vrb j1;

    @k1b
    public lpe k1;

    public static final class a extends ah8 implements dm6<u1h> {
        public final /* synthetic */ gdd.h<vrb> a;
        public final /* synthetic */ hm0 b;
        public final /* synthetic */ lv2 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(gdd.h<vrb> hVar, hm0 hm0Var, lv2 lv2Var) {
            super(0);
            this.a = hVar;
            this.b = hm0Var;
            this.c = lv2Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [T, vrb] */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.a = this.b.getShape().mo3047createOutlinePq9zytI(this.c.mo4389getSizeNHjbRc(), this.c.getLayoutDirection(), this.c);
        }
    }

    public /* synthetic */ hm0(long j, qc1 qc1Var, float f, lpe lpeVar, oo3 oo3Var) {
        this(j, qc1Var, f, lpeVar);
    }

    private final void drawOutline(lv2 lv2Var) {
        vrb outline = getOutline(lv2Var);
        if (!e92.m1585equalsimpl0(this.X, e92.b.m1620getUnspecified0d7_KjU())) {
            wrb.m5131drawOutlinewDX37Ww(lv2Var, outline, this.X, (60 & 4) != 0 ? 1.0f : 0.0f, (60 & 8) != 0 ? oj5.a : null, (60 & 16) != 0 ? null : null, (60 & 32) != 0 ? wh4.v.m5075getDefaultBlendMode0nO6VwU() : 0);
        }
        qc1 qc1Var = this.Y;
        if (qc1Var != null) {
            wrb.m5130drawOutlinehn5TExg$default(lv2Var, outline, qc1Var, this.Z, null, null, 0, 56, null);
        }
    }

    private final void drawRect(lv2 lv2Var) {
        if (!e92.m1585equalsimpl0(this.X, e92.b.m1620getUnspecified0d7_KjU())) {
            wh4.m5070drawRectnJ9OG0$default(lv2Var, this.X, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        qc1 qc1Var = this.Y;
        if (qc1Var != null) {
            wh4.m5069drawRectAsUm42w$default(lv2Var, qc1Var, 0L, 0L, this.Z, null, null, 0, 118, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, java.lang.Object, vrb] */
    private final vrb getOutline(lv2 lv2Var) {
        gdd.h hVar = new gdd.h();
        if (v3f.m4814equalsimpl0(lv2Var.mo4389getSizeNHjbRc(), this.h1) && lv2Var.getLayoutDirection() == this.i1 && t08.areEqual(this.k1, this.g1)) {
            ?? r1 = this.j1;
            t08.checkNotNull(r1);
            hVar.a = r1;
        } else {
            ahb.observeReads(this, new a(hVar, this, lv2Var));
        }
        this.j1 = (vrb) hVar.a;
        this.h1 = lv2Var.mo4389getSizeNHjbRc();
        this.i1 = lv2Var.getLayoutDirection();
        this.k1 = this.g1;
        T t = hVar.a;
        t08.checkNotNull(t);
        return (vrb) t;
    }

    @Override // defpackage.th4
    public void draw(@dza lv2 lv2Var) {
        if (this.g1 == zcd.getRectangleShape()) {
            drawRect(lv2Var);
        } else {
            drawOutline(lv2Var);
        }
        lv2Var.drawContent();
    }

    public final float getAlpha() {
        return this.Z;
    }

    @k1b
    public final qc1 getBrush() {
        return this.Y;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m2204getColor0d7_KjU() {
        return this.X;
    }

    @dza
    public final lpe getShape() {
        return this.g1;
    }

    @Override // defpackage.zgb
    public void onObservedReadsChanged() {
        this.h1 = v3f.b.m4826getUnspecifiedNHjbRc();
        this.i1 = null;
        this.j1 = null;
        this.k1 = null;
        uh4.invalidateDraw(this);
    }

    public final void setAlpha(float f) {
        this.Z = f;
    }

    public final void setBrush(@k1b qc1 qc1Var) {
        this.Y = qc1Var;
    }

    /* JADX INFO: renamed from: setColor-8_81llA, reason: not valid java name */
    public final void m2205setColor8_81llA(long j) {
        this.X = j;
    }

    public final void setShape(@dza lpe lpeVar) {
        this.g1 = lpeVar;
    }

    private hm0(long j, qc1 qc1Var, float f, lpe lpeVar) {
        this.X = j;
        this.Y = qc1Var;
        this.Z = f;
        this.g1 = lpeVar;
        this.h1 = v3f.b.m4826getUnspecifiedNHjbRc();
    }
}
