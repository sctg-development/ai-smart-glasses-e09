package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class e2i implements i2i {
    public static final Object c = new Object();
    public volatile i2i a;
    public volatile Object b = c;

    private e2i(i2i i2iVar) {
        this.a = i2iVar;
    }

    public static i2i b(i2i i2iVar) {
        return i2iVar instanceof e2i ? i2iVar : new e2i(i2iVar);
    }

    @Override // defpackage.i2i
    public final Object a() {
        Object objA = this.b;
        Object obj = c;
        if (objA == obj) {
            synchronized (this) {
                try {
                    objA = this.b;
                    if (objA == obj) {
                        objA = this.a.a();
                        Object obj2 = this.b;
                        if (obj2 != obj && obj2 != objA) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + objA + ". This is likely due to a circular dependency.");
                        }
                        this.b = objA;
                        this.a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return objA;
    }
}
