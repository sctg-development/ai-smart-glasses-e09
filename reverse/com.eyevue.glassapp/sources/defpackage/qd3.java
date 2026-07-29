package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class qd3 {
    public static final String g = "TransitionLayout";
    public String a;
    public int b;
    public int c;
    public float d;
    public String e;
    public boolean f;

    public qd3(qd3 qd3Var) {
        this.c = Integer.MIN_VALUE;
        this.d = Float.NaN;
        this.e = null;
        this.a = qd3Var.a;
        this.b = qd3Var.b;
        this.c = qd3Var.c;
        this.d = qd3Var.d;
        this.e = qd3Var.e;
        this.f = qd3Var.f;
    }

    private static int clamp(int i) {
        int i2 = (i & (~(i >> 31))) - 255;
        return (i2 & (i2 >> 31)) + 255;
    }

    public static String colorString(int i) {
        String str = "00000000" + Integer.toHexString(i);
        return "#" + str.substring(str.length() - 8);
    }

    public static int hsvToRgb(float f, float f2, float f3) {
        float f4 = f * 6.0f;
        int i = (int) f4;
        float f5 = f4 - i;
        float f6 = f3 * 255.0f;
        int i2 = (int) (((1.0f - f2) * f6) + 0.5f);
        int i3 = (int) (((1.0f - (f5 * f2)) * f6) + 0.5f);
        int i4 = (int) (((1.0f - ((1.0f - f5) * f2)) * f6) + 0.5f);
        int i5 = (int) (f6 + 0.5f);
        if (i == 0) {
            return ((i5 << 16) + (i4 << 8) + i2) | (-16777216);
        }
        if (i == 1) {
            return ((i3 << 16) + (i5 << 8) + i2) | (-16777216);
        }
        if (i == 2) {
            return ((i2 << 16) + (i5 << 8) + i4) | (-16777216);
        }
        if (i == 3) {
            return ((i2 << 16) + (i3 << 8) + i5) | (-16777216);
        }
        if (i == 4) {
            return ((i4 << 16) + (i2 << 8) + i5) | (-16777216);
        }
        if (i != 5) {
            return 0;
        }
        return ((i5 << 16) + (i2 << 8) + i3) | (-16777216);
    }

    public static int rgbaTocColor(float f, float f2, float f3, float f4) {
        int iClamp = clamp((int) (f * 255.0f));
        int iClamp2 = clamp((int) (f2 * 255.0f));
        return (iClamp << 16) | (clamp((int) (f4 * 255.0f)) << 24) | (iClamp2 << 8) | clamp((int) (f3 * 255.0f));
    }

    public void applyToWidget(xja xjaVar) {
        int i = this.b;
        switch (i) {
            case 900:
            case 902:
            case svg.b.p /* 906 */:
                xjaVar.setCustomAttribute(this.a, i, this.c);
                break;
            case 901:
            case svg.b.o /* 905 */:
                xjaVar.setCustomAttribute(this.a, i, this.d);
                break;
            case svg.b.m /* 903 */:
                xjaVar.setCustomAttribute(this.a, i, this.e);
                break;
            case svg.b.n /* 904 */:
                xjaVar.setCustomAttribute(this.a, i, this.f);
                break;
        }
    }

    public qd3 copy() {
        return new qd3(this);
    }

    public boolean diff(qd3 qd3Var) {
        int i;
        if (qd3Var == null || (i = this.b) != qd3Var.b) {
            return false;
        }
        switch (i) {
            case 900:
            case svg.b.p /* 906 */:
                return this.c == qd3Var.c;
            case 901:
                return this.d == qd3Var.d;
            case 902:
                return this.c == qd3Var.c;
            case svg.b.m /* 903 */:
                return this.c == qd3Var.c;
            case svg.b.n /* 904 */:
                return this.f == qd3Var.f;
            case svg.b.o /* 905 */:
                return this.d == qd3Var.d;
            default:
                return false;
        }
    }

    public boolean getBooleanValue() {
        return this.f;
    }

    public int getColorValue() {
        return this.c;
    }

    public float getFloatValue() {
        return this.d;
    }

    public int getIntegerValue() {
        return this.c;
    }

    public int getInterpolatedColor(float[] fArr) {
        return (clamp((int) (fArr[3] * 255.0f)) << 24) | (clamp((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (clamp((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | clamp((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
    }

    public String getName() {
        return this.a;
    }

    public String getStringValue() {
        return this.e;
    }

    public int getType() {
        return this.b;
    }

    public float getValueToInterpolate() {
        switch (this.b) {
            case 900:
                return this.c;
            case 901:
                return this.d;
            case 902:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case svg.b.m /* 903 */:
                throw new RuntimeException("Cannot interpolate String");
            case svg.b.n /* 904 */:
                return this.f ? 1.0f : 0.0f;
            case svg.b.o /* 905 */:
                return this.d;
            default:
                return Float.NaN;
        }
    }

    public void getValuesToInterpolate(float[] fArr) {
        switch (this.b) {
            case 900:
                fArr[0] = this.c;
                return;
            case 901:
                fArr[0] = this.d;
                return;
            case 902:
                int i = this.c;
                int i2 = (i >> 24) & 255;
                float fPow = (float) Math.pow(((i >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i2 / 255.0f;
                return;
            case svg.b.m /* 903 */:
                throw new RuntimeException("Cannot interpolate String");
            case svg.b.n /* 904 */:
                fArr[0] = this.f ? 1.0f : 0.0f;
                return;
            case svg.b.o /* 905 */:
                fArr[0] = this.d;
                return;
            default:
                return;
        }
    }

    public boolean isContinuous() {
        int i = this.b;
        return (i == 903 || i == 904 || i == 906) ? false : true;
    }

    public int numberOfInterpolatedValues() {
        return this.b != 902 ? 1 : 4;
    }

    public void setBooleanValue(boolean z) {
        this.f = z;
    }

    public void setFloatValue(float f) {
        this.d = f;
    }

    public void setIntValue(int i) {
        this.c = i;
    }

    public void setInterpolatedValue(xja xjaVar, float[] fArr) {
        int i = this.b;
        switch (i) {
            case 900:
                xjaVar.setCustomAttribute(this.a, i, (int) fArr[0]);
                return;
            case 901:
            case svg.b.o /* 905 */:
                xjaVar.setCustomAttribute(this.a, i, fArr[0]);
                return;
            case 902:
                xjaVar.setCustomAttribute(this.a, this.b, (clamp((int) (fArr[3] * 255.0f)) << 24) | (clamp((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (clamp((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | clamp((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f)));
                return;
            case svg.b.m /* 903 */:
            case svg.b.p /* 906 */:
                throw new RuntimeException("unable to interpolate " + this.a);
            case svg.b.n /* 904 */:
                xjaVar.setCustomAttribute(this.a, i, fArr[0] > 0.5f);
                return;
            default:
                return;
        }
    }

    public void setStringValue(String str) {
        this.e = str;
    }

    public void setValue(float[] fArr) {
        switch (this.b) {
            case 900:
            case svg.b.p /* 906 */:
                this.c = (int) fArr[0];
                return;
            case 901:
            case svg.b.o /* 905 */:
                this.d = fArr[0];
                return;
            case 902:
                this.c = ((Math.round(fArr[3] * 255.0f) & 255) << 24) | ((Math.round(((float) Math.pow(fArr[0], 0.5d)) * 255.0f) & 255) << 16) | ((Math.round(((float) Math.pow(fArr[1], 0.5d)) * 255.0f) & 255) << 8) | (Math.round(((float) Math.pow(fArr[2], 0.5d)) * 255.0f) & 255);
                return;
            case svg.b.m /* 903 */:
                throw new RuntimeException("Cannot interpolate String");
            case svg.b.n /* 904 */:
                this.f = ((double) fArr[0]) > 0.5d;
                return;
            default:
                return;
        }
    }

    public String toString() {
        String str = this.a + ':';
        switch (this.b) {
            case 900:
                return str + this.c;
            case 901:
                return str + this.d;
            case 902:
                return str + colorString(this.c);
            case svg.b.m /* 903 */:
                return str + this.e;
            case svg.b.n /* 904 */:
                return str + Boolean.valueOf(this.f);
            case svg.b.o /* 905 */:
                return str + this.d;
            default:
                return str + "????";
        }
    }

    public qd3(String str, int i, String str2) {
        this.c = Integer.MIN_VALUE;
        this.d = Float.NaN;
        this.a = str;
        this.b = i;
        this.e = str2;
    }

    public void setValue(Object obj) {
        switch (this.b) {
            case 900:
            case svg.b.p /* 906 */:
                this.c = ((Integer) obj).intValue();
                break;
            case 901:
                this.d = ((Float) obj).floatValue();
                break;
            case 902:
                this.c = ((Integer) obj).intValue();
                break;
            case svg.b.m /* 903 */:
                this.e = (String) obj;
                break;
            case svg.b.n /* 904 */:
                this.f = ((Boolean) obj).booleanValue();
                break;
            case svg.b.o /* 905 */:
                this.d = ((Float) obj).floatValue();
                break;
        }
    }

    public qd3(String str, int i, int i2) {
        this.c = Integer.MIN_VALUE;
        this.d = Float.NaN;
        this.e = null;
        this.a = str;
        this.b = i;
        if (i == 901) {
            this.d = i2;
        } else {
            this.c = i2;
        }
    }

    public qd3(String str, int i, float f) {
        this.c = Integer.MIN_VALUE;
        this.e = null;
        this.a = str;
        this.b = i;
        this.d = f;
    }

    public qd3(String str, int i, boolean z) {
        this.c = Integer.MIN_VALUE;
        this.d = Float.NaN;
        this.e = null;
        this.a = str;
        this.b = i;
        this.f = z;
    }

    public qd3(String str, int i) {
        this.c = Integer.MIN_VALUE;
        this.d = Float.NaN;
        this.e = null;
        this.a = str;
        this.b = i;
    }

    public qd3(String str, int i, Object obj) {
        this.c = Integer.MIN_VALUE;
        this.d = Float.NaN;
        this.e = null;
        this.a = str;
        this.b = i;
        setValue(obj);
    }

    public qd3(qd3 qd3Var, Object obj) {
        this.c = Integer.MIN_VALUE;
        this.d = Float.NaN;
        this.e = null;
        this.a = qd3Var.a;
        this.b = qd3Var.b;
        setValue(obj);
    }
}
