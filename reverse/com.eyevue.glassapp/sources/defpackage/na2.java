package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nColorSpace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpace\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,802:1\n63#2,3:803\n*S KotlinDebug\n*F\n+ 1 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpace\n*L\n290#1:803,3\n*E\n"})
public abstract class na2 {

    @dza
    public static final a d = new a(null);
    public static final int e = -1;
    public static final int f = 63;

    @dza
    public final String a;
    public final long b;
    public final int c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ na2(String str, long j, int i, oo3 oo3Var) {
        this(str, j, i);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        na2 na2Var = (na2) obj;
        if (this.c == na2Var.c && t08.areEqual(this.a, na2Var.a)) {
            return u92.m4640equalsimpl0(this.b, na2Var.b);
        }
        return false;
    }

    @dza
    @x3f(min = 3)
    public final float[] fromXyz(float f2, float f3, float f4) {
        float[] fArr = new float[u92.m4641getComponentCountimpl(this.b)];
        fArr[0] = f2;
        fArr[1] = f3;
        fArr[2] = f4;
        return fromXyz(fArr);
    }

    @dza
    @x3f(min = 3)
    public abstract float[] fromXyz(@dza @x3f(min = 3) float[] fArr);

    @nu7(from = 1, to = 4)
    public final int getComponentCount() {
        return u92.m4641getComponentCountimpl(this.b);
    }

    public final int getId$ui_graphics_release() {
        return this.c;
    }

    public abstract float getMaxValue(@nu7(from = 0, to = 3) int i);

    public abstract float getMinValue(@nu7(from = 0, to = 3) int i);

    /* JADX INFO: renamed from: getModel-xdoWZVw, reason: not valid java name */
    public final long m3364getModelxdoWZVw() {
        return this.b;
    }

    @dza
    public final String getName() {
        return this.a;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + u92.m4642hashCodeimpl(this.b)) * 31) + this.c;
    }

    public boolean isSrgb() {
        return false;
    }

    public abstract boolean isWideGamut();

    @dza
    public String toString() {
        return this.a + " (id=" + this.c + ", model=" + ((Object) u92.m4643toStringimpl(this.b)) + ')';
    }

    public long toXy$ui_graphics_release(float f2, float f3, float f4) {
        float[] xyz = toXyz(f2, f3, f4);
        float f5 = xyz[0];
        float f6 = xyz[1];
        return (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
    }

    @dza
    @x3f(3)
    public final float[] toXyz(float f2, float f3, float f4) {
        return toXyz(new float[]{f2, f3, f4});
    }

    @dza
    @x3f(min = 3)
    public abstract float[] toXyz(@dza @x3f(min = 3) float[] fArr);

    public float toZ$ui_graphics_release(float f2, float f3, float f4) {
        return toXyz(f2, f3, f4)[2];
    }

    /* JADX INFO: renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public long mo1917xyzaToColorJlNiLsg$ui_graphics_release(float f2, float f3, float f4, float f5, @dza na2 na2Var) {
        float[] fArrFromXyz = fromXyz(f2, f3, f4);
        return p92.Color(fArrFromXyz[0], fArrFromXyz[1], fArrFromXyz[2], f5, na2Var);
    }

    public /* synthetic */ na2(String str, long j, oo3 oo3Var) {
        this(str, j);
    }

    private na2(String str, long j, int i) {
        this.a = str;
        this.b = j;
        this.c = i;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i < -1 || i > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    private na2(String str, long j) {
        this(str, j, -1, null);
    }
}
