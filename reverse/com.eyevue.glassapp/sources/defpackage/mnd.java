package defpackage;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class mnd implements md8 {
    public static final fc9<Class<?>, byte[]> k = new fc9<>(50);
    public final v60 c;
    public final md8 d;
    public final md8 e;
    public final int f;
    public final int g;
    public final Class<?> h;
    public final oqb i;
    public final lng<?> j;

    public mnd(v60 v60Var, md8 md8Var, md8 md8Var2, int i, int i2, lng<?> lngVar, Class<?> cls, oqb oqbVar) {
        this.c = v60Var;
        this.d = md8Var;
        this.e = md8Var2;
        this.f = i;
        this.g = i2;
        this.j = lngVar;
        this.h = cls;
        this.i = oqbVar;
    }

    private byte[] getResourceClassBytes() {
        fc9<Class<?>, byte[]> fc9Var = k;
        byte[] bArr = fc9Var.get(this.h);
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.h.getName().getBytes(md8.b);
        fc9Var.put(this.h, bytes);
        return bytes;
    }

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        if (!(obj instanceof mnd)) {
            return false;
        }
        mnd mndVar = (mnd) obj;
        return this.g == mndVar.g && this.f == mndVar.f && z8h.bothNullOrEqual(this.j, mndVar.j) && this.h.equals(mndVar.h) && this.d.equals(mndVar.d) && this.e.equals(mndVar.e) && this.i.equals(mndVar.i);
    }

    @Override // defpackage.md8
    public int hashCode() {
        int iHashCode = (((((this.d.hashCode() * 31) + this.e.hashCode()) * 31) + this.f) * 31) + this.g;
        lng<?> lngVar = this.j;
        if (lngVar != null) {
            iHashCode = (iHashCode * 31) + lngVar.hashCode();
        }
        return (((iHashCode * 31) + this.h.hashCode()) * 31) + this.i.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.d + ", signature=" + this.e + ", width=" + this.f + ", height=" + this.g + ", decodedResourceClass=" + this.h + ", transformation='" + this.j + "', options=" + this.i + '}';
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.c.getExact(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f).putInt(this.g).array();
        this.e.updateDiskCacheKey(messageDigest);
        this.d.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        lng<?> lngVar = this.j;
        if (lngVar != null) {
            lngVar.updateDiskCacheKey(messageDigest);
        }
        this.i.updateDiskCacheKey(messageDigest);
        messageDigest.update(getResourceClassBytes());
        this.c.put(bArr);
    }
}
