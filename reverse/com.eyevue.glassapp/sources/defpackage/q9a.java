package defpackage;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public class q9a implements md8 {

    @kya
    public final String c;
    public final long d;
    public final int e;

    public q9a(@l1b String str, long j, int i) {
        this.c = str == null ? "" : str;
        this.d = j;
        this.e = i;
    }

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        q9a q9aVar = (q9a) obj;
        return this.d == q9aVar.d && this.e == q9aVar.e && this.c.equals(q9aVar.c);
    }

    @Override // defpackage.md8
    public int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        long j = this.d;
        return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.e;
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update(ByteBuffer.allocate(12).putLong(this.d).putInt(this.e).array());
        messageDigest.update(this.c.getBytes(md8.b));
    }
}
