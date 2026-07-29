package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class d0i implements ada.a {
    public final byte[] a;

    public d0i(byte[] bArr) {
        this.a = bArr;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d0i.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((d0i) obj).a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public String toString() {
        return "XMP: " + x8h.toHexString(this.a);
    }
}
