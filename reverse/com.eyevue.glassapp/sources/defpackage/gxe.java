package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class gxe<T> implements jnd<T> {
    public final T a;

    public gxe(@kya T t) {
        this.a = (T) zpc.checkNotNull(t);
    }

    @Override // defpackage.jnd
    @kya
    public final T get() {
        return this.a;
    }

    @Override // defpackage.jnd
    @kya
    public Class<T> getResourceClass() {
        return (Class<T>) this.a.getClass();
    }

    @Override // defpackage.jnd
    public final int getSize() {
        return 1;
    }

    @Override // defpackage.jnd
    public void recycle() {
    }
}
