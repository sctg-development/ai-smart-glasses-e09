package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class zka {
    public static final int a = 4096;
    public static final int b = 40000;
    public static final String[] c = {hfa.L, hfa.M, hfa.K};
    public static final int[] d = {44100, 48000, oxc.h};
    public static final int[] e = {oxc.h, 64000, 96000, oxc.i, 160000, sk4.f, 224000, j.i, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] f = {oxc.h, 48000, 56000, 64000, x5.a, 96000, 112000, oxc.i, 144000, 160000, 176000, sk4.f, 224000, j.i};
    public static final int[] g = {oxc.h, 48000, 56000, 64000, x5.a, 96000, 112000, oxc.i, 160000, sk4.f, 224000, j.i, 320000, 384000};
    public static final int[] h = {oxc.h, 40000, 48000, 56000, 64000, x5.a, 96000, 112000, oxc.i, 160000, sk4.f, 224000, j.i, 320000};
    public static final int[] i = {8000, 16000, 24000, oxc.h, 40000, 48000, 56000, 64000, x5.a, 96000, 112000, oxc.i, 144000, 160000};
    public static final int j = 384;
    public static final int k = 1152;
    public static final int l = 1152;
    public static final int m = 576;

    public static final class a {
        public int a;

        @l1b
        public String b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;

        public a() {
        }

        public boolean setForHeaderData(int i) {
            int i2;
            int i3;
            int i4;
            int i5;
            if (!zka.isMagicPresent(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
                return false;
            }
            this.a = i2;
            this.b = zka.c[3 - i3];
            int i6 = zka.d[i5];
            this.d = i6;
            if (i2 == 2) {
                this.d = i6 / 2;
            } else if (i2 == 0) {
                this.d = i6 / 4;
            }
            int i7 = (i >>> 9) & 1;
            this.g = zka.getFrameSizeInSamples(i2, i3);
            if (i3 == 3) {
                int i8 = i2 == 3 ? zka.e[i4 - 1] : zka.f[i4 - 1];
                this.f = i8;
                this.c = (((i8 * 12) / this.d) + i7) * 4;
            } else {
                if (i2 == 3) {
                    int i9 = i3 == 2 ? zka.g[i4 - 1] : zka.h[i4 - 1];
                    this.f = i9;
                    this.c = ((i9 * 144) / this.d) + i7;
                } else {
                    int i10 = zka.i[i4 - 1];
                    this.f = i10;
                    this.c = (((i3 == 1 ? 72 : 144) * i10) / this.d) + i7;
                }
            }
            this.e = ((i >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }

        public a(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
        }
    }

    private zka() {
    }

    public static int getFrameSize(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (!isMagicPresent(i2) || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i8 = d[i6];
        if (i3 == 2) {
            i8 /= 2;
        } else if (i3 == 0) {
            i8 /= 4;
        }
        int i9 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? e[i5 - 1] : f[i5 - 1]) * 12) / i8) + i9) * 4;
        }
        if (i3 == 3) {
            i7 = i4 == 2 ? g[i5 - 1] : h[i5 - 1];
        } else {
            i7 = i[i5 - 1];
        }
        if (i3 == 3) {
            return ((i7 * 144) / i8) + i9;
        }
        return (((i4 == 1 ? 72 : 144) * i7) / i8) + i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getFrameSizeInSamples(int i2, int i3) {
        if (i3 == 1) {
            if (i2 == 3) {
                return 1152;
            }
            return m;
        }
        if (i3 == 2) {
            return 1152;
        }
        if (i3 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isMagicPresent(int i2) {
        return (i2 & (-2097152)) == -2097152;
    }

    public static int parseMpegAudioFrameSampleCount(int i2) {
        int i3;
        int i4;
        if (!isMagicPresent(i2) || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0) {
            return -1;
        }
        int i5 = (i2 >>> 12) & 15;
        int i6 = (i2 >>> 10) & 3;
        if (i5 == 0 || i5 == 15 || i6 == 3) {
            return -1;
        }
        return getFrameSizeInSamples(i3, i4);
    }
}
