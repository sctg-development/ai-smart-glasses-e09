package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@fpd({fpd.a.LIBRARY_GROUP})
public final class kd6 implements id6 {

    @dza
    public static final a c = new a(null);
    public static final int d = 8;

    @dza
    public final float[] a;

    @dza
    public final float[] b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float lookupAndInterpolate(float f, float[] fArr, float[] fArr2) {
            float f2;
            float f3;
            float f4;
            float fConstrainedMap;
            float fAbs = Math.abs(f);
            float fSignum = Math.signum(f);
            int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
            if (iBinarySearch >= 0) {
                fConstrainedMap = fArr2[iBinarySearch];
            } else {
                int i = -(iBinarySearch + 1);
                int i2 = i - 1;
                float f5 = 0.0f;
                if (i2 >= fArr.length - 1) {
                    float f6 = fArr[fArr.length - 1];
                    float f7 = fArr2[fArr.length - 1];
                    if (f6 == 0.0f) {
                        return 0.0f;
                    }
                    return f * (f7 / f6);
                }
                if (i2 == -1) {
                    float f8 = fArr[0];
                    f4 = fArr2[0];
                    f3 = f8;
                    f2 = 0.0f;
                } else {
                    float f9 = fArr[i2];
                    float f10 = fArr[i];
                    f2 = fArr2[i2];
                    f5 = f9;
                    f3 = f10;
                    f4 = fArr2[i];
                }
                fConstrainedMap = kq9.a.constrainedMap(f2, f4, f5, f3, fAbs);
            }
            return fSignum * fConstrainedMap;
        }

        private a() {
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public kd6(@dza float[] fArr, @dza float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.a = fArr;
        this.b = fArr2;
    }

    @mkh
    public static /* synthetic */ void getMFromSpValues$annotations() {
    }

    @mkh
    public static /* synthetic */ void getMToDpValues$annotations() {
    }

    @Override // defpackage.id6
    public float convertDpToSp(float f) {
        return c.lookupAndInterpolate(f, this.b, this.a);
    }

    @Override // defpackage.id6
    public float convertSpToDp(float f) {
        return c.lookupAndInterpolate(f, this.a, this.b);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof kd6)) {
            return false;
        }
        kd6 kd6Var = (kd6) obj;
        return Arrays.equals(this.a, kd6Var.a) && Arrays.equals(this.b, kd6Var.b);
    }

    @dza
    public final float[] getMFromSpValues() {
        return this.a;
    }

    @dza
    public final float[] getMToDpValues() {
        return this.b;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.a) * 31) + Arrays.hashCode(this.b);
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.a);
        t08.checkNotNullExpressionValue(string, "toString(this)");
        sb.append(string);
        sb.append(", toDpValues=");
        String string2 = Arrays.toString(this.b);
        t08.checkNotNullExpressionValue(string2, "toString(this)");
        sb.append(string2);
        sb.append('}');
        return sb.toString();
    }
}
