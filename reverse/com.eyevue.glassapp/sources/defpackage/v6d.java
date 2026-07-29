package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class v6d {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public v6d(@l1b String str, long j, long j2) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    @l1b
    public v6d attemptMerge(@l1b v6d v6dVar, String str) {
        String strResolveUriString = resolveUriString(str);
        if (v6dVar != null && strResolveUriString.equals(v6dVar.resolveUriString(str))) {
            long j = this.b;
            if (j != -1) {
                long j2 = this.a;
                if (j2 + j == v6dVar.a) {
                    long j3 = v6dVar.b;
                    return new v6d(strResolveUriString, j2, j3 != -1 ? j + j3 : -1L);
                }
            }
            long j4 = v6dVar.b;
            if (j4 != -1) {
                long j5 = v6dVar.a;
                if (j5 + j4 == this.a) {
                    return new v6d(strResolveUriString, j5, j != -1 ? j4 + j : -1L);
                }
            }
        }
        return null;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v6d.class != obj.getClass()) {
            return false;
        }
        v6d v6dVar = (v6d) obj;
        return this.a == v6dVar.a && this.b == v6dVar.b && this.c.equals(v6dVar.c);
    }

    public int hashCode() {
        if (this.d == 0) {
            this.d = ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31) + this.c.hashCode();
        }
        return this.d;
    }

    public Uri resolveUri(String str) {
        return k6h.resolveToUri(str, this.c);
    }

    public String resolveUriString(String str) {
        return k6h.resolve(str, this.c);
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.c + ", start=" + this.a + ", length=" + this.b + wja.d;
    }
}
