package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jxf {
    public static final jxf A;
    public static final jxf B;
    public static final jxf C;
    public static final jxf D;
    public static final float e = 0.26f;
    public static final float f = 0.45f;
    public static final float g = 0.55f;
    public static final float h = 0.74f;
    public static final float i = 0.3f;
    public static final float j = 0.5f;
    public static final float k = 0.7f;
    public static final float l = 0.3f;
    public static final float m = 0.4f;
    public static final float n = 1.0f;
    public static final float o = 0.35f;
    public static final float p = 0.24f;
    public static final float q = 0.52f;
    public static final float r = 0.24f;
    public static final int s = 0;
    public static final int t = 1;
    public static final int u = 2;
    public static final int v = 0;
    public static final int w = 1;
    public static final int x = 2;
    public static final jxf y;
    public static final jxf z;
    public final float[] a;
    public final float[] b;
    public final float[] c;
    public boolean d;

    static {
        jxf jxfVar = new jxf();
        y = jxfVar;
        setDefaultLightLightnessValues(jxfVar);
        setDefaultVibrantSaturationValues(jxfVar);
        jxf jxfVar2 = new jxf();
        z = jxfVar2;
        setDefaultNormalLightnessValues(jxfVar2);
        setDefaultVibrantSaturationValues(jxfVar2);
        jxf jxfVar3 = new jxf();
        A = jxfVar3;
        setDefaultDarkLightnessValues(jxfVar3);
        setDefaultVibrantSaturationValues(jxfVar3);
        jxf jxfVar4 = new jxf();
        B = jxfVar4;
        setDefaultLightLightnessValues(jxfVar4);
        setDefaultMutedSaturationValues(jxfVar4);
        jxf jxfVar5 = new jxf();
        C = jxfVar5;
        setDefaultNormalLightnessValues(jxfVar5);
        setDefaultMutedSaturationValues(jxfVar5);
        jxf jxfVar6 = new jxf();
        D = jxfVar6;
        setDefaultDarkLightnessValues(jxfVar6);
        setDefaultMutedSaturationValues(jxfVar6);
    }

    public jxf() {
        float[] fArr = new float[3];
        this.a = fArr;
        float[] fArr2 = new float[3];
        this.b = fArr2;
        this.c = new float[3];
        this.d = true;
        setTargetDefaultValues(fArr);
        setTargetDefaultValues(fArr2);
        setDefaultWeights();
    }

    private static void setDefaultDarkLightnessValues(jxf jxfVar) {
        float[] fArr = jxfVar.b;
        fArr[1] = 0.26f;
        fArr[2] = 0.45f;
    }

    private static void setDefaultLightLightnessValues(jxf jxfVar) {
        float[] fArr = jxfVar.b;
        fArr[0] = 0.55f;
        fArr[1] = 0.74f;
    }

    private static void setDefaultMutedSaturationValues(jxf jxfVar) {
        float[] fArr = jxfVar.a;
        fArr[1] = 0.3f;
        fArr[2] = 0.4f;
    }

    private static void setDefaultNormalLightnessValues(jxf jxfVar) {
        float[] fArr = jxfVar.b;
        fArr[0] = 0.3f;
        fArr[1] = 0.5f;
        fArr[2] = 0.7f;
    }

    private static void setDefaultVibrantSaturationValues(jxf jxfVar) {
        float[] fArr = jxfVar.a;
        fArr[0] = 0.35f;
        fArr[1] = 1.0f;
    }

    private void setDefaultWeights() {
        float[] fArr = this.c;
        fArr[0] = 0.24f;
        fArr[1] = 0.52f;
        fArr[2] = 0.24f;
    }

    private static void setTargetDefaultValues(float[] fArr) {
        fArr[0] = 0.0f;
        fArr[1] = 0.5f;
        fArr[2] = 1.0f;
    }

    public void a() {
        int length = this.c.length;
        float f2 = 0.0f;
        for (int i2 = 0; i2 < length; i2++) {
            float f3 = this.c[i2];
            if (f3 > 0.0f) {
                f2 += f3;
            }
        }
        if (f2 != 0.0f) {
            int length2 = this.c.length;
            for (int i3 = 0; i3 < length2; i3++) {
                float[] fArr = this.c;
                float f4 = fArr[i3];
                if (f4 > 0.0f) {
                    fArr[i3] = f4 / f2;
                }
            }
        }
    }

    public float getLightnessWeight() {
        return this.c[1];
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getMaximumLightness() {
        return this.b[2];
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getMaximumSaturation() {
        return this.a[2];
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getMinimumLightness() {
        return this.b[0];
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getMinimumSaturation() {
        return this.a[0];
    }

    public float getPopulationWeight() {
        return this.c[2];
    }

    public float getSaturationWeight() {
        return this.c[0];
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getTargetLightness() {
        return this.b[1];
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getTargetSaturation() {
        return this.a[1];
    }

    public boolean isExclusive() {
        return this.d;
    }

    public static final class a {
        public final jxf a;

        public a() {
            this.a = new jxf();
        }

        @kya
        public jxf build() {
            return this.a;
        }

        @kya
        public a setExclusive(boolean z) {
            this.a.d = z;
            return this;
        }

        @kya
        public a setLightnessWeight(@it5(from = 0.0d) float f) {
            this.a.c[1] = f;
            return this;
        }

        @kya
        public a setMaximumLightness(@it5(from = 0.0d, to = 1.0d) float f) {
            this.a.b[2] = f;
            return this;
        }

        @kya
        public a setMaximumSaturation(@it5(from = 0.0d, to = 1.0d) float f) {
            this.a.a[2] = f;
            return this;
        }

        @kya
        public a setMinimumLightness(@it5(from = 0.0d, to = 1.0d) float f) {
            this.a.b[0] = f;
            return this;
        }

        @kya
        public a setMinimumSaturation(@it5(from = 0.0d, to = 1.0d) float f) {
            this.a.a[0] = f;
            return this;
        }

        @kya
        public a setPopulationWeight(@it5(from = 0.0d) float f) {
            this.a.c[2] = f;
            return this;
        }

        @kya
        public a setSaturationWeight(@it5(from = 0.0d) float f) {
            this.a.c[0] = f;
            return this;
        }

        @kya
        public a setTargetLightness(@it5(from = 0.0d, to = 1.0d) float f) {
            this.a.b[1] = f;
            return this;
        }

        @kya
        public a setTargetSaturation(@it5(from = 0.0d, to = 1.0d) float f) {
            this.a.a[1] = f;
            return this;
        }

        public a(@kya jxf jxfVar) {
            this.a = new jxf(jxfVar);
        }
    }

    public jxf(@kya jxf jxfVar) {
        float[] fArr = new float[3];
        this.a = fArr;
        float[] fArr2 = new float[3];
        this.b = fArr2;
        float[] fArr3 = new float[3];
        this.c = fArr3;
        this.d = true;
        System.arraycopy(jxfVar.a, 0, fArr, 0, fArr.length);
        System.arraycopy(jxfVar.b, 0, fArr2, 0, fArr2.length);
        System.arraycopy(jxfVar.c, 0, fArr3, 0, fArr3.length);
    }
}
