package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class s39 implements ld5<p39> {
    public final c0d<c4b<Boolean>> a;

    public s39(c0d<c4b<Boolean>> c0dVar) {
        this.a = c0dVar;
    }

    public static s39 create(c0d<c4b<Boolean>> c0dVar) {
        return new s39(c0dVar);
    }

    public static p39 newInstance(c4b<Boolean> c4bVar) {
        return new p39(c4bVar);
    }

    @Override // defpackage.c0d
    public p39 get() {
        return newInstance(this.a.get());
    }
}
