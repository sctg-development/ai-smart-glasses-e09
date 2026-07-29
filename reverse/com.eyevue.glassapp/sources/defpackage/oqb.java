package defpackage;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class oqb implements md8 {
    public final t60<ypb<?>, Object> c = new hl1();

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        if (obj instanceof oqb) {
            return this.c.equals(((oqb) obj).c);
        }
        return false;
    }

    @l1b
    public <T> T get(@kya ypb<T> ypbVar) {
        return this.c.containsKey(ypbVar) ? (T) this.c.get(ypbVar) : ypbVar.getDefaultValue();
    }

    @Override // defpackage.md8
    public int hashCode() {
        return this.c.hashCode();
    }

    public void putAll(@kya oqb oqbVar) {
        this.c.putAll((rte<? extends ypb<?>, ? extends Object>) oqbVar.c);
    }

    @kya
    public <T> oqb set(@kya ypb<T> ypbVar, @kya T t) {
        this.c.put(ypbVar, t);
        return this;
    }

    public String toString() {
        return "Options{values=" + this.c + '}';
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        for (int i = 0; i < this.c.size(); i++) {
            updateDiskCacheKey(this.c.keyAt(i), this.c.valueAt(i), messageDigest);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void updateDiskCacheKey(@kya ypb<T> ypbVar, @kya Object obj, @kya MessageDigest messageDigest) {
        ypbVar.update(obj, messageDigest);
    }
}
