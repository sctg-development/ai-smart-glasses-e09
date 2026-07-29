package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class wu implements ld5<vu> {
    public final c0d<Integer> a;

    public wu(c0d<Integer> c0dVar) {
        this.a = c0dVar;
    }

    public static wu create(c0d<Integer> c0dVar) {
        return new wu(c0dVar);
    }

    public static vu newInstance(int i) {
        return new vu(i);
    }

    @Override // defpackage.c0d
    public vu get() {
        return newInstance(this.a.get().intValue());
    }
}
