package defpackage;

import androidx.media3.common.a;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class dy4 implements ada.a {

    @mkh
    public static final String g = "https://aomedia.org/emsg/ID3";
    public static final String h = "https://developer.apple.com/streaming/emsg-id3";

    @mkh
    public static final String i = "urn:scte:scte35:2014:bin";
    public static final a j = new a.b().setSampleMimeType(hfa.y0).build();
    public static final a k = new a.b().setSampleMimeType(hfa.J0).build();
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    public dy4(String str, String str2, long j2, long j3, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j2;
        this.d = j3;
        this.e = bArr;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dy4.class != obj.getClass()) {
            return false;
        }
        dy4 dy4Var = (dy4) obj;
        return this.c == dy4Var.c && this.d == dy4Var.d && Objects.equals(this.a, dy4Var.a) && Objects.equals(this.b, dy4Var.b) && Arrays.equals(this.e, dy4Var.e);
    }

    @Override // ada.a
    @l1b
    public byte[] getWrappedMetadataBytes() {
        if (getWrappedMetadataFormat() != null) {
            return this.e;
        }
        return null;
    }

    @Override // ada.a
    @l1b
    public a getWrappedMetadataFormat() {
        String str = this.a;
        str.hashCode();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return k;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return j;
            default:
                return null;
        }
    }

    public int hashCode() {
        if (this.f == 0) {
            String str = this.a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.b;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j2 = this.c;
            int i2 = (((iHashCode + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.d;
            this.f = ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Arrays.hashCode(this.e);
        }
        return this.f;
    }

    public String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }
}
