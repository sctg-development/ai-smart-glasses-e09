package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nAlignment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAlignment\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,273:1\n26#2:274\n*S KotlinDebug\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAlignment\n*L\n174#1:274\n*E\n"})
public final class kz0 implements om {
    public static final int d = 0;
    public final float b;
    public final float c;

    @p9f({"SMAP\nAlignment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAlignment$Horizontal\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,273:1\n26#2:274\n*S KotlinDebug\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAlignment$Horizontal\n*L\n194#1:274\n*E\n"})
    @bk7
    public static final class a implements om.b {
        public static final int b = 0;
        public final float a;

        public a(float f) {
            this.a = f;
        }

        public static /* synthetic */ a copy$default(a aVar, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = aVar.a;
            }
            return aVar.copy(f);
        }

        @Override // om.b
        public int align(int i, int i2, @dza ti8 ti8Var) {
            return Math.round(((i2 - i) / 2.0f) * (1 + (ti8Var == ti8.Ltr ? this.a : (-1) * this.a)));
        }

        public final float component1() {
            return this.a;
        }

        @dza
        public final a copy(float f) {
            return new a(f);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Float.compare(this.a, ((a) obj).a) == 0;
        }

        public final float getBias() {
            return this.a;
        }

        public int hashCode() {
            return Float.hashCode(this.a);
        }

        @dza
        public String toString() {
            return "Horizontal(bias=" + this.a + ')';
        }
    }

    @p9f({"SMAP\nAlignment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAlignment$Vertical\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,273:1\n26#2:274\n*S KotlinDebug\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAlignment$Vertical\n*L\n213#1:274\n*E\n"})
    @bk7
    public static final class b implements om.c {
        public static final int b = 0;
        public final float a;

        public b(float f) {
            this.a = f;
        }

        public static /* synthetic */ b copy$default(b bVar, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = bVar.a;
            }
            return bVar.copy(f);
        }

        @Override // om.c
        public int align(int i, int i2) {
            return Math.round(((i2 - i) / 2.0f) * (1 + this.a));
        }

        public final float component1() {
            return this.a;
        }

        @dza
        public final b copy(float f) {
            return new b(f);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Float.compare(this.a, ((b) obj).a) == 0;
        }

        public final float getBias() {
            return this.a;
        }

        public int hashCode() {
            return Float.hashCode(this.a);
        }

        @dza
        public String toString() {
            return "Vertical(bias=" + this.a + ')';
        }
    }

    public kz0(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    public static /* synthetic */ kz0 copy$default(kz0 kz0Var, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = kz0Var.b;
        }
        if ((i & 2) != 0) {
            f2 = kz0Var.c;
        }
        return kz0Var.copy(f, f2);
    }

    @Override // defpackage.om
    /* JADX INFO: renamed from: align-KFBX0sM */
    public long mo2526alignKFBX0sM(long j, long j2, @dza ti8 ti8Var) {
        float fM5248getWidthimpl = (xu7.m5248getWidthimpl(j2) - xu7.m5248getWidthimpl(j)) / 2.0f;
        float fM5247getHeightimpl = (xu7.m5247getHeightimpl(j2) - xu7.m5247getHeightimpl(j)) / 2.0f;
        float f = 1;
        return hu7.IntOffset(Math.round(fM5248getWidthimpl * ((ti8Var == ti8.Ltr ? this.b : (-1) * this.b) + f)), Math.round(fM5247getHeightimpl * (f + this.c)));
    }

    public final float component1() {
        return this.b;
    }

    public final float component2() {
        return this.c;
    }

    @dza
    public final kz0 copy(float f, float f2) {
        return new kz0(f, f2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kz0)) {
            return false;
        }
        kz0 kz0Var = (kz0) obj;
        return Float.compare(this.b, kz0Var.b) == 0 && Float.compare(this.c, kz0Var.c) == 0;
    }

    public final float getHorizontalBias() {
        return this.b;
    }

    public final float getVerticalBias() {
        return this.c;
    }

    public int hashCode() {
        return (Float.hashCode(this.b) * 31) + Float.hashCode(this.c);
    }

    @dza
    public String toString() {
        return "BiasAlignment(horizontalBias=" + this.b + ", verticalBias=" + this.c + ')';
    }
}
