package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nAlignment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAbsoluteAlignment\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,273:1\n26#2:274\n*S KotlinDebug\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAbsoluteAlignment\n*L\n246#1:274\n*E\n"})
public final class jz0 implements om {
    public static final int d = 0;
    public final float b;
    public final float c;

    @p9f({"SMAP\nAlignment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAbsoluteAlignment$Horizontal\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,273:1\n26#2:274\n*S KotlinDebug\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAbsoluteAlignment$Horizontal\n*L\n269#1:274\n*E\n"})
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
            return Math.round(((i2 - i) / 2.0f) * (1 + this.a));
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

    public jz0(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    public static /* synthetic */ jz0 copy$default(jz0 jz0Var, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = jz0Var.b;
        }
        if ((i & 2) != 0) {
            f2 = jz0Var.c;
        }
        return jz0Var.copy(f, f2);
    }

    @Override // defpackage.om
    /* JADX INFO: renamed from: align-KFBX0sM, reason: not valid java name */
    public long mo2526alignKFBX0sM(long j, long j2, @dza ti8 ti8Var) {
        long jIntSize = yu7.IntSize(xu7.m5248getWidthimpl(j2) - xu7.m5248getWidthimpl(j), xu7.m5247getHeightimpl(j2) - xu7.m5247getHeightimpl(j));
        float f = 1;
        return hu7.IntOffset(Math.round((xu7.m5248getWidthimpl(jIntSize) / 2.0f) * (this.b + f)), Math.round((xu7.m5247getHeightimpl(jIntSize) / 2.0f) * (f + this.c)));
    }

    public final float component1() {
        return this.b;
    }

    public final float component2() {
        return this.c;
    }

    @dza
    public final jz0 copy(float f, float f2) {
        return new jz0(f, f2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jz0)) {
            return false;
        }
        jz0 jz0Var = (jz0) obj;
        return Float.compare(this.b, jz0Var.b) == 0 && Float.compare(this.c, jz0Var.c) == 0;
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
        return "BiasAbsoluteAlignment(horizontalBias=" + this.b + ", verticalBias=" + this.c + ')';
    }
}
