package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class sec implements ada.a {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public sec(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static sec fromPictureBlock(o0c o0cVar) {
        int i = o0cVar.readInt();
        String strNormalizeMimeType = hfa.normalizeMimeType(o0cVar.readString(o0cVar.readInt(), StandardCharsets.US_ASCII));
        String string = o0cVar.readString(o0cVar.readInt());
        int i2 = o0cVar.readInt();
        int i3 = o0cVar.readInt();
        int i4 = o0cVar.readInt();
        int i5 = o0cVar.readInt();
        int i6 = o0cVar.readInt();
        byte[] bArr = new byte[i6];
        o0cVar.readBytes(bArr, 0, i6);
        return new sec(i, strNormalizeMimeType, string, i2, i3, i4, i5, bArr);
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sec.class != obj.getClass()) {
            return false;
        }
        sec secVar = (sec) obj;
        return this.a == secVar.a && this.b.equals(secVar.b) && this.c.equals(secVar.c) && this.d == secVar.d && this.e == secVar.e && this.f == secVar.f && this.g == secVar.g && Arrays.equals(this.h, secVar.h);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + Arrays.hashCode(this.h);
    }

    @Override // ada.a
    public void populateMediaMetadata(q1a.b bVar) {
        bVar.maybeSetArtworkData(this.h, this.a);
    }

    public String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
