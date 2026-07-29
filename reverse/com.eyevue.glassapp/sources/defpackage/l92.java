package defpackage;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class l92 {
    public static final l92 h = new b().setColorSpace(1).setColorRange(2).setColorTransfer(3).build();
    public static final l92 i = new b().setColorSpace(1).setColorRange(1).setColorTransfer(2).build();
    public static final String j = x8h.intToStringMaxRadix(0);
    public static final String k = x8h.intToStringMaxRadix(1);
    public static final String l = x8h.intToStringMaxRadix(2);
    public static final String m = x8h.intToStringMaxRadix(3);
    public static final String n = x8h.intToStringMaxRadix(4);
    public static final String o = x8h.intToStringMaxRadix(5);
    public final int a;
    public final int b;
    public final int c;

    @l1b
    public final byte[] d;
    public final int e;
    public final int f;
    public int g;

    public static final class b {
        public int a;
        public int b;
        public int c;

        @l1b
        public byte[] d;
        public int e;
        public int f;

        public l92 build() {
            return new l92(this.a, this.b, this.c, this.d, this.e, this.f);
        }

        @vn1
        public b setChromaBitdepth(int i) {
            this.f = i;
            return this;
        }

        @vn1
        public b setColorRange(int i) {
            this.b = i;
            return this;
        }

        @vn1
        public b setColorSpace(int i) {
            this.a = i;
            return this;
        }

        @vn1
        public b setColorTransfer(int i) {
            this.c = i;
            return this;
        }

        @vn1
        public b setHdrStaticInfo(@l1b byte[] bArr) {
            this.d = bArr;
            return this;
        }

        @vn1
        public b setLumaBitdepth(int i) {
            this.e = i;
            return this;
        }

        public b() {
            this.a = -1;
            this.b = -1;
            this.c = -1;
            this.e = -1;
            this.f = -1;
        }

        private b(l92 l92Var) {
            this.a = l92Var.a;
            this.b = l92Var.b;
            this.c = l92Var.c;
            this.d = l92Var.d;
            this.e = l92Var.e;
            this.f = l92Var.f;
        }
    }

    private static String chromaBitdepthToString(int i2) {
        if (i2 == -1) {
            return "NA";
        }
        return i2 + "bit Chroma";
    }

    private static String colorRangeToString(int i2) {
        if (i2 == -1) {
            return "Unset color range";
        }
        if (i2 == 1) {
            return "Full range";
        }
        if (i2 == 2) {
            return "Limited range";
        }
        return "Undefined color range " + i2;
    }

    public static int colorSpaceToIsoColorPrimaries(int i2) {
        if (i2 != 2) {
            return i2 != 6 ? 1 : 9;
        }
        return 5;
    }

    public static int colorSpaceToIsoMatrixCoefficients(int i2) {
        if (i2 != 2) {
            return i2 != 6 ? 1 : 9;
        }
        return 6;
    }

    private static String colorSpaceToString(int i2) {
        if (i2 == -1) {
            return "Unset color space";
        }
        if (i2 == 6) {
            return "BT2020";
        }
        if (i2 == 1) {
            return "BT709";
        }
        if (i2 == 2) {
            return "BT601";
        }
        return "Undefined color space " + i2;
    }

    public static int colorTransferToIsoTransferCharacteristics(int i2) {
        if (i2 == 1) {
            return 8;
        }
        if (i2 == 2) {
            return 13;
        }
        if (i2 == 6) {
            return 16;
        }
        if (i2 != 7) {
            return i2 != 10 ? 1 : 4;
        }
        return 18;
    }

    private static String colorTransferToString(int i2) {
        if (i2 == -1) {
            return "Unset color transfer";
        }
        if (i2 == 10) {
            return "Gamma 2.2";
        }
        if (i2 == 1) {
            return "Linear";
        }
        if (i2 == 2) {
            return "sRGB";
        }
        if (i2 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i2 == 6) {
            return "ST2084 PQ";
        }
        if (i2 == 7) {
            return "HLG";
        }
        return "Undefined color transfer " + i2;
    }

    public static l92 fromBundle(Bundle bundle) {
        return new l92(bundle.getInt(j, -1), bundle.getInt(k, -1), bundle.getInt(l, -1), bundle.getByteArray(m), bundle.getInt(n, -1), bundle.getInt(o, -1));
    }

    @tu4(expression = {"#1"}, result = false)
    public static boolean isEquivalentToAssumedSdrDefault(@l1b l92 l92Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (l92Var == null) {
            return true;
        }
        int i6 = l92Var.a;
        return (i6 == -1 || i6 == 1 || i6 == 2) && ((i2 = l92Var.b) == -1 || i2 == 2) && (((i3 = l92Var.c) == -1 || i3 == 3) && l92Var.d == null && (((i4 = l92Var.f) == -1 || i4 == 8) && ((i5 = l92Var.e) == -1 || i5 == 8)));
    }

    public static boolean isTransferHdr(@l1b l92 l92Var) {
        int i2;
        return l92Var != null && ((i2 = l92Var.c) == 7 || i2 == 6);
    }

    @r1d
    public static int isoColorPrimariesToColorSpace(int i2) {
        if (i2 == 1) {
            return 1;
        }
        if (i2 != 9) {
            return (i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) ? 2 : -1;
        }
        return 6;
    }

    @r1d
    public static int isoTransferCharacteristicsToColorTransfer(int i2) {
        if (i2 == 1) {
            return 3;
        }
        if (i2 == 4) {
            return 10;
        }
        if (i2 == 13) {
            return 2;
        }
        if (i2 == 16) {
            return 6;
        }
        if (i2 != 18) {
            return (i2 == 6 || i2 == 7) ? 3 : -1;
        }
        return 7;
    }

    private static String lumaBitdepthToString(int i2) {
        if (i2 == -1) {
            return "NA";
        }
        return i2 + "bit Luma";
    }

    public b buildUpon() {
        return new b();
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l92.class != obj.getClass()) {
            return false;
        }
        l92 l92Var = (l92) obj;
        return this.a == l92Var.a && this.b == l92Var.b && this.c == l92Var.c && Arrays.equals(this.d, l92Var.d) && this.e == l92Var.e && this.f == l92Var.f;
    }

    public int hashCode() {
        if (this.g == 0) {
            this.g = ((((((((((527 + this.a) * 31) + this.b) * 31) + this.c) * 31) + Arrays.hashCode(this.d)) * 31) + this.e) * 31) + this.f;
        }
        return this.g;
    }

    public boolean isBitdepthValid() {
        return (this.e == -1 || this.f == -1) ? false : true;
    }

    public boolean isDataSpaceValid() {
        return (this.a == -1 || this.b == -1 || this.c == -1) ? false : true;
    }

    public boolean isValid() {
        return isBitdepthValid() || isDataSpaceValid();
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(j, this.a);
        bundle.putInt(k, this.b);
        bundle.putInt(l, this.c);
        bundle.putByteArray(m, this.d);
        bundle.putInt(n, this.e);
        bundle.putInt(o, this.f);
        return bundle;
    }

    public String toLogString() {
        String str;
        String invariant = isDataSpaceValid() ? x8h.formatInvariant("%s/%s/%s", colorSpaceToString(this.a), colorRangeToString(this.b), colorTransferToString(this.c)) : "NA/NA/NA";
        if (isBitdepthValid()) {
            str = this.e + rc4.b + this.f;
        } else {
            str = "NA/NA";
        }
        return invariant + rc4.b + str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(colorSpaceToString(this.a));
        sb.append(", ");
        sb.append(colorRangeToString(this.b));
        sb.append(", ");
        sb.append(colorTransferToString(this.c));
        sb.append(", ");
        sb.append(this.d != null);
        sb.append(", ");
        sb.append(lumaBitdepthToString(this.e));
        sb.append(", ");
        sb.append(chromaBitdepthToString(this.f));
        sb.append(wja.d);
        return sb.toString();
    }

    private l92(int i2, int i3, int i4, @l1b byte[] bArr, int i5, int i6) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = bArr;
        this.e = i5;
        this.f = i6;
    }
}
