package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class dy9 implements ada.a {
    public static final String e = "com.android.capture.fps";
    public static final String f = "auxiliary.tracks.offset";
    public static final String g = "auxiliary.tracks.length";
    public static final String h = "auxiliary.tracks.map";
    public static final String i = "auxiliary.tracks.interleaved";
    public static final byte j = 0;
    public static final byte k = 1;
    public static final int l = 0;
    public static final int m = 0;
    public static final int n = 1;
    public static final int o = 23;
    public static final int p = 67;
    public static final int q = 75;
    public static final int r = 78;
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public dy9(String str, byte[] bArr, int i2) {
        this(str, bArr, 0, i2);
    }

    private static String getFormattedValueForAuxiliaryTracksMap(List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("track types = ");
        g78.on(g2.g).appendTo(sb, (Iterable<? extends Object>) list);
        return sb.toString();
    }

    private static void validateData(String str, byte[] bArr, int i2) {
        byte b;
        str.hashCode();
        boolean z = false;
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                r80.checkArgument(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                r80.checkArgument(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                r80.checkArgument(z);
                break;
            case "auxiliary.tracks.map":
                r80.checkArgument(i2 == 0);
                break;
        }
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dy9.class != obj.getClass()) {
            return false;
        }
        dy9 dy9Var = (dy9) obj;
        return this.a.equals(dy9Var.a) && Arrays.equals(this.b, dy9Var.b) && this.c == dy9Var.c && this.d == dy9Var.d;
    }

    public List<Integer> getAuxiliaryTrackTypesFromMap() {
        r80.checkState(this.a.equals(h), "Metadata is not an auxiliary tracks map");
        byte b = this.b[1];
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < b; i2++) {
            arrayList.add(Integer.valueOf(this.b[i2 + 2]));
        }
        return arrayList;
    }

    public int hashCode() {
        return ((((((527 + this.a.hashCode()) * 31) + Arrays.hashCode(this.b)) * 31) + this.c) * 31) + this.d;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    public String toString() {
        String formattedValueForAuxiliaryTracksMap;
        int i2 = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                formattedValueForAuxiliaryTracksMap = x8h.fromUtf8Bytes(this.b);
            } else if (i2 == 23) {
                formattedValueForAuxiliaryTracksMap = String.valueOf(Float.intBitsToFloat(y08.fromByteArray(this.b)));
            } else if (i2 == 67) {
                formattedValueForAuxiliaryTracksMap = String.valueOf(y08.fromByteArray(this.b));
            } else if (i2 == 75) {
                formattedValueForAuxiliaryTracksMap = String.valueOf(Byte.toUnsignedInt(this.b[0]));
            } else if (i2 != 78) {
                formattedValueForAuxiliaryTracksMap = x8h.toHexString(this.b);
            } else {
                formattedValueForAuxiliaryTracksMap = String.valueOf(new o0c(this.b).readUnsignedLongToLong());
            }
        } else if (this.a.equals(h)) {
            formattedValueForAuxiliaryTracksMap = getFormattedValueForAuxiliaryTracksMap(getAuxiliaryTrackTypesFromMap());
        } else {
            formattedValueForAuxiliaryTracksMap = x8h.toHexString(this.b);
        }
        return "mdta: key=" + this.a + ", value=" + formattedValueForAuxiliaryTracksMap;
    }

    public dy9(String str, byte[] bArr, int i2, int i3) {
        validateData(str, bArr, i3);
        this.a = str;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }
}
