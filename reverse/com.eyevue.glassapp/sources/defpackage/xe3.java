package defpackage;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class xe3 implements md8 {
    public final md8 c;
    public final md8 d;

    public xe3(md8 md8Var, md8 md8Var2) {
        this.c = md8Var;
        this.d = md8Var2;
    }

    public md8 a() {
        return this.c;
    }

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        if (!(obj instanceof xe3)) {
            return false;
        }
        xe3 xe3Var = (xe3) obj;
        return this.c.equals(xe3Var.c) && this.d.equals(xe3Var.d);
    }

    @Override // defpackage.md8
    public int hashCode() {
        return (this.c.hashCode() * 31) + this.d.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.c + ", signature=" + this.d + '}';
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        this.c.updateDiskCacheKey(messageDigest);
        this.d.updateDiskCacheKey(messageDigest);
    }
}
