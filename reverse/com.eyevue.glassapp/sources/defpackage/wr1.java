package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class wr1 {
    public static final int e = 0;

    @dza
    public final om a;

    @dza
    public final gm6<xu7, xu7> b;

    @dza
    public final dl5<xu7> c;
    public final boolean d;

    public static final class a extends ah8 implements gm6<xu7, xu7> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ xu7 invoke(xu7 xu7Var) {
            return xu7.m5240boximpl(m5128invokemzRDjE0(xu7Var.m5252unboximpl()));
        }

        /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
        public final long m5128invokemzRDjE0(long j) {
            return yu7.IntSize(0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public wr1(@dza om omVar, @dza gm6<? super xu7, xu7> gm6Var, @dza dl5<xu7> dl5Var, boolean z) {
        this.a = omVar;
        this.b = gm6Var;
        this.c = dl5Var;
        this.d = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ wr1 copy$default(wr1 wr1Var, om omVar, gm6 gm6Var, dl5 dl5Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            omVar = wr1Var.a;
        }
        if ((i & 2) != 0) {
            gm6Var = wr1Var.b;
        }
        if ((i & 4) != 0) {
            dl5Var = wr1Var.c;
        }
        if ((i & 8) != 0) {
            z = wr1Var.d;
        }
        return wr1Var.copy(omVar, gm6Var, dl5Var, z);
    }

    @dza
    public final om component1() {
        return this.a;
    }

    @dza
    public final gm6<xu7, xu7> component2() {
        return this.b;
    }

    @dza
    public final dl5<xu7> component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    @dza
    public final wr1 copy(@dza om omVar, @dza gm6<? super xu7, xu7> gm6Var, @dza dl5<xu7> dl5Var, boolean z) {
        return new wr1(omVar, gm6Var, dl5Var, z);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wr1)) {
            return false;
        }
        wr1 wr1Var = (wr1) obj;
        return t08.areEqual(this.a, wr1Var.a) && t08.areEqual(this.b, wr1Var.b) && t08.areEqual(this.c, wr1Var.c) && this.d == wr1Var.d;
    }

    @dza
    public final om getAlignment() {
        return this.a;
    }

    @dza
    public final dl5<xu7> getAnimationSpec() {
        return this.c;
    }

    public final boolean getClip() {
        return this.d;
    }

    @dza
    public final gm6<xu7, xu7> getSize() {
        return this.b;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Boolean.hashCode(this.d);
    }

    @dza
    public String toString() {
        return "ChangeSize(alignment=" + this.a + ", size=" + this.b + ", animationSpec=" + this.c + ", clip=" + this.d + ')';
    }

    public /* synthetic */ wr1(om omVar, gm6 gm6Var, dl5 dl5Var, boolean z, int i, oo3 oo3Var) {
        this(omVar, (i & 2) != 0 ? a.a : gm6Var, dl5Var, (i & 8) != 0 ? true : z);
    }
}
