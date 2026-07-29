package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public abstract class vf4 {
    public static final vf4 a = new a();
    public static final vf4 b = new b();
    public static final vf4 c = new e();
    public static final vf4 d = new c();
    public static final vf4 e;
    public static final vf4 f;
    public static final vf4 g;
    public static final ypb<vf4> h;
    public static final boolean i;

    public static class a extends vf4 {
        @Override // defpackage.vf4
        public g getSampleSizeRounding(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        @Override // defpackage.vf4
        public float getScaleFactor(int i, int i2, int i3, int i4) {
            int iMin = Math.min(i2 / i4, i / i3);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
    }

    public static class b extends vf4 {
        @Override // defpackage.vf4
        public g getSampleSizeRounding(int i, int i2, int i3, int i4) {
            return g.MEMORY;
        }

        @Override // defpackage.vf4
        public float getScaleFactor(int i, int i2, int i3, int i4) {
            int iCeil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }
    }

    public static class c extends vf4 {
        @Override // defpackage.vf4
        public g getSampleSizeRounding(int i, int i2, int i3, int i4) {
            return getScaleFactor(i, i2, i3, i4) == 1.0f ? g.QUALITY : vf4.c.getSampleSizeRounding(i, i2, i3, i4);
        }

        @Override // defpackage.vf4
        public float getScaleFactor(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, vf4.c.getScaleFactor(i, i2, i3, i4));
        }
    }

    public static class d extends vf4 {
        @Override // defpackage.vf4
        public g getSampleSizeRounding(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        @Override // defpackage.vf4
        public float getScaleFactor(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }
    }

    public static class e extends vf4 {
        @Override // defpackage.vf4
        public g getSampleSizeRounding(int i, int i2, int i3, int i4) {
            return vf4.i ? g.QUALITY : g.MEMORY;
        }

        @Override // defpackage.vf4
        public float getScaleFactor(int i, int i2, int i3, int i4) {
            if (vf4.i) {
                return Math.min(i3 / i, i4 / i2);
            }
            int iMax = Math.max(i2 / i4, i / i3);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }
    }

    public static class f extends vf4 {
        @Override // defpackage.vf4
        public g getSampleSizeRounding(int i, int i2, int i3, int i4) {
            return g.QUALITY;
        }

        @Override // defpackage.vf4
        public float getScaleFactor(int i, int i2, int i3, int i4) {
            return 1.0f;
        }
    }

    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        e = dVar;
        f = new f();
        g = dVar;
        h = ypb.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        i = true;
    }

    public abstract g getSampleSizeRounding(int i2, int i3, int i4, int i5);

    public abstract float getScaleFactor(int i2, int i3, int i4, int i5);
}
