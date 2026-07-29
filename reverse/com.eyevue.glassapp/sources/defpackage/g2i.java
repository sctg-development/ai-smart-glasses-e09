package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class g2i implements f2i {
    public static final g2i b = new g2i(null);
    public final Object a;

    private g2i(Object obj) {
        this.a = obj;
    }

    public static f2i b(Object obj) {
        if (obj != null) {
            return new g2i(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // defpackage.i2i
    public final Object a() {
        return this.a;
    }
}
