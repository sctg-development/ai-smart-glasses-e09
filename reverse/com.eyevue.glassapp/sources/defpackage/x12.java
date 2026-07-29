package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class x12 implements ld5<w12> {
    public final c0d<e6e> a;

    public x12(c0d<e6e> c0dVar) {
        this.a = c0dVar;
    }

    public static x12 create(c0d<e6e> c0dVar) {
        return new x12(c0dVar);
    }

    public static w12 newInstance(e6e e6eVar) {
        return new w12(e6eVar);
    }

    @Override // defpackage.c0d
    public w12 get() {
        return newInstance(this.a.get());
    }
}
