package defpackage;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class h3b implements md8 {
    public final Object c;

    public h3b(@kya Object obj) {
        this.c = zpc.checkNotNull(obj);
    }

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        if (obj instanceof h3b) {
            return this.c.equals(((h3b) obj).c);
        }
        return false;
    }

    @Override // defpackage.md8
    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.c + '}';
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update(this.c.toString().getBytes(md8.b));
    }
}
