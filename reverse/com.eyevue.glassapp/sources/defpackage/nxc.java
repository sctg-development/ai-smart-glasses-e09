package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
public final class nxc {
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 2;
    public static final int i = 3;
    public final b a;
    public final b b;
    public final int c;
    public final boolean d;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public static final class b {
        public final c[] a;

        public b(c... cVarArr) {
            this.a = cVarArr;
        }

        public c getSubMesh(int i) {
            return this.a[i];
        }

        public int getSubMeshCount() {
            return this.a.length;
        }
    }

    public static final class c {
        public static final int e = 0;
        public final int a;
        public final int b;
        public final float[] c;
        public final float[] d;

        public c(int i, float[] fArr, float[] fArr2, int i2) {
            this.a = i;
            r80.checkArgument(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.c = fArr;
            this.d = fArr2;
            this.b = i2;
        }

        public int getVertexCount() {
            return this.c.length / 3;
        }
    }

    public nxc(b bVar, int i2) {
        this(bVar, bVar, i2);
    }

    public static nxc createEquirectangular(int i2) {
        return createEquirectangular(50.0f, 36, 72, 180.0f, 360.0f, i2);
    }

    public nxc(b bVar, b bVar2, int i2) {
        this.a = bVar;
        this.b = bVar2;
        this.c = i2;
        this.d = bVar == bVar2;
    }

    public static nxc createEquirectangular(float f2, int i2, int i3, float f3, float f4, int i4) {
        int i5;
        int i6;
        int i7;
        float[] fArr;
        int i8;
        int i9 = i2;
        int i10 = i3;
        r80.checkArgument(f2 > 0.0f);
        r80.checkArgument(i9 >= 1);
        r80.checkArgument(i10 >= 1);
        r80.checkArgument(f3 > 0.0f && f3 <= 180.0f);
        r80.checkArgument(f4 > 0.0f && f4 <= 360.0f);
        float radians = (float) Math.toRadians(f3);
        float radians2 = (float) Math.toRadians(f4);
        float f5 = radians / i9;
        float f6 = radians2 / i10;
        int i11 = i10 + 1;
        int i12 = ((i11 * 2) + 2) * i9;
        float[] fArr2 = new float[i12 * 3];
        float[] fArr3 = new float[i12 * 2];
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < i9) {
            float f7 = radians / 2.0f;
            float f8 = (i13 * f5) - f7;
            int i16 = i13 + 1;
            float f9 = (i16 * f5) - f7;
            int i17 = 0;
            while (i17 < i11) {
                float f10 = f8;
                int i18 = i16;
                int i19 = 2;
                int i20 = 0;
                while (i20 < i19) {
                    float f11 = i17 * f6;
                    float f12 = f6;
                    int i21 = i17;
                    double d = f2;
                    float f13 = f5;
                    double d2 = (f11 + 3.1415927f) - (radians2 / 2.0f);
                    int i22 = i20;
                    double d3 = i20 == 0 ? f10 : f9;
                    float[] fArr4 = fArr3;
                    float f14 = f9;
                    fArr2[i14] = -((float) (Math.sin(d2) * d * Math.cos(d3)));
                    float f15 = radians;
                    float f16 = radians2;
                    fArr2[i14 + 1] = (float) (d * Math.sin(d3));
                    int i23 = i14 + 3;
                    fArr2[i14 + 2] = (float) (d * Math.cos(d2) * Math.cos(d3));
                    fArr4[i15] = f11 / f16;
                    int i24 = i15 + 2;
                    fArr4[i15 + 1] = ((i13 + i22) * f13) / f15;
                    if (i21 == 0 && i22 == 0) {
                        i5 = i3;
                        i6 = i21;
                        i7 = i22;
                    } else {
                        i5 = i3;
                        i6 = i21;
                        i7 = i22;
                        if (i6 != i5 || i7 != 1) {
                            fArr = fArr4;
                            i8 = 2;
                            i15 = i24;
                            i14 = i23;
                        }
                        i20 = i7 + 1;
                        i10 = i5;
                        i17 = i6;
                        fArr3 = fArr;
                        radians = f15;
                        i11 = i11;
                        f6 = f12;
                        radians2 = f16;
                        f9 = f14;
                        i19 = i8;
                        f5 = f13;
                    }
                    System.arraycopy(fArr2, i14, fArr2, i23, 3);
                    i14 += 6;
                    fArr = fArr4;
                    i8 = 2;
                    System.arraycopy(fArr, i15, fArr, i24, 2);
                    i15 += 4;
                    i20 = i7 + 1;
                    i10 = i5;
                    i17 = i6;
                    fArr3 = fArr;
                    radians = f15;
                    i11 = i11;
                    f6 = f12;
                    radians2 = f16;
                    f9 = f14;
                    i19 = i8;
                    f5 = f13;
                }
                float f17 = radians2;
                int i25 = i17;
                int i26 = i10;
                int i27 = i25 + 1;
                i16 = i18;
                f5 = f5;
                radians2 = f17;
                f9 = f9;
                f8 = f10;
                i10 = i26;
                i17 = i27;
            }
            i9 = i2;
            i13 = i16;
        }
        return new nxc(new b(new c(0, fArr2, fArr3, 1)), i4);
    }
}
