package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class qa3 {
    public static final String i = "TransitionLayout";
    public boolean a;
    public String b;
    public b c;
    public int d;
    public float e;
    public String f;
    public boolean g;
    public int h;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.REFERENCE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.BOOLEAN_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.STRING_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.COLOR_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.COLOR_DRAWABLE_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.INT_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[b.FLOAT_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[b.DIMENSION_TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public enum b {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    public qa3(String str, b bVar) {
        this.a = false;
        this.b = str;
        this.c = bVar;
    }

    private static int clamp(int i2) {
        int i3 = (i2 & (~(i2 >> 31))) - 255;
        return (i3 & (i3 >> 31)) + 255;
    }

    public static int hsvToRgb(float f, float f2, float f3) {
        float f4 = f * 6.0f;
        int i2 = (int) f4;
        float f5 = f4 - i2;
        float f6 = f3 * 255.0f;
        int i3 = (int) (((1.0f - f2) * f6) + 0.5f);
        int i4 = (int) (((1.0f - (f5 * f2)) * f6) + 0.5f);
        int i5 = (int) (((1.0f - ((1.0f - f5) * f2)) * f6) + 0.5f);
        int i6 = (int) (f6 + 0.5f);
        if (i2 == 0) {
            return ((i6 << 16) + (i5 << 8) + i3) | (-16777216);
        }
        if (i2 == 1) {
            return ((i4 << 16) + (i6 << 8) + i3) | (-16777216);
        }
        if (i2 == 2) {
            return ((i3 << 16) + (i6 << 8) + i5) | (-16777216);
        }
        if (i2 == 3) {
            return ((i3 << 16) + (i4 << 8) + i6) | (-16777216);
        }
        if (i2 == 4) {
            return ((i5 << 16) + (i3 << 8) + i6) | (-16777216);
        }
        if (i2 != 5) {
            return 0;
        }
        return ((i6 << 16) + (i3 << 8) + i4) | (-16777216);
    }

    public boolean diff(qa3 qa3Var) {
        b bVar;
        if (qa3Var == null || (bVar = this.c) != qa3Var.c) {
            return false;
        }
        switch (a.a[bVar.ordinal()]) {
            case 1:
            case 6:
                return this.d == qa3Var.d;
            case 2:
                return this.g == qa3Var.g;
            case 3:
                return this.d == qa3Var.d;
            case 4:
            case 5:
                return this.h == qa3Var.h;
            case 7:
                return this.e == qa3Var.e;
            case 8:
                return this.e == qa3Var.e;
            default:
                return false;
        }
    }

    public b getType() {
        return this.c;
    }

    public float getValueToInterpolate() {
        switch (a.a[this.c.ordinal()]) {
            case 2:
                return this.g ? 1.0f : 0.0f;
            case 3:
                throw new RuntimeException("Cannot interpolate String");
            case 4:
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                return this.d;
            case 7:
                return this.e;
            case 8:
                return this.e;
            default:
                return Float.NaN;
        }
    }

    public void getValuesToInterpolate(float[] fArr) {
        switch (a.a[this.c.ordinal()]) {
            case 2:
                fArr[0] = this.g ? 1.0f : 0.0f;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int i2 = this.h;
                int i3 = (i2 >> 24) & 255;
                float fPow = (float) Math.pow(((i2 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i2 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i2 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i3 / 255.0f;
                return;
            case 6:
                fArr[0] = this.d;
                return;
            case 7:
                fArr[0] = this.e;
                return;
            case 8:
                fArr[0] = this.e;
                return;
            default:
                return;
        }
    }

    public boolean isContinuous() {
        int i2 = a.a[this.c.ordinal()];
        return (i2 == 1 || i2 == 2 || i2 == 3) ? false : true;
    }

    public int numberOfInterpolatedValues() {
        int i2 = a.a[this.c.ordinal()];
        return (i2 == 4 || i2 == 5) ? 4 : 1;
    }

    public void setColorValue(int i2) {
        this.h = i2;
    }

    public void setFloatValue(float f) {
        this.e = f;
    }

    public void setIntValue(int i2) {
        this.d = i2;
    }

    public void setStringValue(String str) {
        this.f = str;
    }

    public void setValue(float[] fArr) {
        switch (a.a[this.c.ordinal()]) {
            case 1:
            case 6:
                this.d = (int) fArr[0];
                return;
            case 2:
                this.g = ((double) fArr[0]) > 0.5d;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int iHsvToRgb = hsvToRgb(fArr[0], fArr[1], fArr[2]);
                this.h = iHsvToRgb;
                this.h = (clamp((int) (fArr[3] * 255.0f)) << 24) | (iHsvToRgb & 16777215);
                return;
            case 7:
                this.e = fArr[0];
                return;
            case 8:
                this.e = fArr[0];
                return;
            default:
                return;
        }
    }

    public qa3(String str, b bVar, Object obj, boolean z) {
        this.b = str;
        this.c = bVar;
        this.a = z;
        setValue(obj);
    }

    public void setValue(Object obj) {
        switch (a.a[this.c.ordinal()]) {
            case 1:
            case 6:
                this.d = ((Integer) obj).intValue();
                break;
            case 2:
                this.g = ((Boolean) obj).booleanValue();
                break;
            case 3:
                this.f = (String) obj;
                break;
            case 4:
            case 5:
                this.h = ((Integer) obj).intValue();
                break;
            case 7:
                this.e = ((Float) obj).floatValue();
                break;
            case 8:
                this.e = ((Float) obj).floatValue();
                break;
        }
    }

    public qa3(qa3 qa3Var, Object obj) {
        this.a = false;
        this.b = qa3Var.b;
        this.c = qa3Var.c;
        setValue(obj);
    }
}
