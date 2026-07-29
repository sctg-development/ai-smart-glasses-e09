package defpackage;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class cu4 implements md8 {
    public final Object c;
    public final int d;
    public final int e;
    public final Class<?> f;
    public final Class<?> g;
    public final md8 h;
    public final Map<Class<?>, lng<?>> i;
    public final oqb j;
    public int k;

    public cu4(Object obj, md8 md8Var, int i, int i2, Map<Class<?>, lng<?>> map, Class<?> cls, Class<?> cls2, oqb oqbVar) {
        this.c = zpc.checkNotNull(obj);
        this.h = (md8) zpc.checkNotNull(md8Var, "Signature must not be null");
        this.d = i;
        this.e = i2;
        this.i = (Map) zpc.checkNotNull(map);
        this.f = (Class) zpc.checkNotNull(cls, "Resource class must not be null");
        this.g = (Class) zpc.checkNotNull(cls2, "Transcode class must not be null");
        this.j = (oqb) zpc.checkNotNull(oqbVar);
    }

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        if (!(obj instanceof cu4)) {
            return false;
        }
        cu4 cu4Var = (cu4) obj;
        return this.c.equals(cu4Var.c) && this.h.equals(cu4Var.h) && this.e == cu4Var.e && this.d == cu4Var.d && this.i.equals(cu4Var.i) && this.f.equals(cu4Var.f) && this.g.equals(cu4Var.g) && this.j.equals(cu4Var.j);
    }

    @Override // defpackage.md8
    public int hashCode() {
        if (this.k == 0) {
            int iHashCode = this.c.hashCode();
            this.k = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.h.hashCode()) * 31) + this.d) * 31) + this.e;
            this.k = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.i.hashCode();
            this.k = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f.hashCode();
            this.k = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.g.hashCode();
            this.k = iHashCode5;
            this.k = (iHashCode5 * 31) + this.j.hashCode();
        }
        return this.k;
    }

    public String toString() {
        return "EngineKey{model=" + this.c + ", width=" + this.d + ", height=" + this.e + ", resourceClass=" + this.f + ", transcodeClass=" + this.g + ", signature=" + this.h + ", hashCode=" + this.k + ", transformations=" + this.i + ", options=" + this.j + '}';
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
