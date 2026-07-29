package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class mch {
    public static String g = "VelocityMatrix";
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;

    public void applyTransform(float f, float f2, int i, int i2, float[] fArr) {
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = (f - 0.5f) * 2.0f;
        float f6 = (f2 - 0.5f) * 2.0f;
        float f7 = f3 + this.c;
        float f8 = f4 + this.d;
        float f9 = f7 + (this.a * f5);
        float f10 = f8 + (this.b * f6);
        float radians = (float) Math.toRadians(this.f);
        float radians2 = (float) Math.toRadians(this.e);
        double d = radians;
        double d2 = i2 * f6;
        float fSin = f9 + (((float) ((((double) ((-i) * f5)) * Math.sin(d)) - (Math.cos(d) * d2))) * radians2);
        float fCos = f10 + (radians2 * ((float) ((((double) (i * f5)) * Math.cos(d)) - (d2 * Math.sin(d)))));
        fArr[0] = fSin;
        fArr[1] = fCos;
    }

    public void clear() {
        this.e = 0.0f;
        this.d = 0.0f;
        this.c = 0.0f;
        this.b = 0.0f;
        this.a = 0.0f;
    }

    public void setRotationVelocity(acf acfVar, float f) {
        if (acfVar != null) {
            this.e = acfVar.getSlope(f);
            this.f = acfVar.get(f);
        }
    }

    public void setScaleVelocity(acf acfVar, acf acfVar2, float f) {
        if (acfVar != null) {
            this.a = acfVar.getSlope(f);
        }
        if (acfVar2 != null) {
            this.b = acfVar2.getSlope(f);
        }
    }

    public void setTranslationVelocity(acf acfVar, acf acfVar2, float f) {
        if (acfVar != null) {
            this.c = acfVar.getSlope(f);
        }
        if (acfVar2 != null) {
            this.d = acfVar2.getSlope(f);
        }
    }

    public void setRotationVelocity(rd8 rd8Var, float f) {
        if (rd8Var != null) {
            this.e = rd8Var.getSlope(f);
        }
    }

    public void setScaleVelocity(rd8 rd8Var, rd8 rd8Var2, float f) {
        if (rd8Var != null) {
            this.a = rd8Var.getSlope(f);
        }
        if (rd8Var2 != null) {
            this.b = rd8Var2.getSlope(f);
        }
    }

    public void setTranslationVelocity(rd8 rd8Var, rd8 rd8Var2, float f) {
        if (rd8Var != null) {
            this.c = rd8Var.getSlope(f);
        }
        if (rd8Var2 != null) {
            this.d = rd8Var2.getSlope(f);
        }
    }
}
