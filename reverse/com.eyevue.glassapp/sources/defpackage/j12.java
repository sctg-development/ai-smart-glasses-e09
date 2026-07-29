package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class j12 implements ld5<String[][]> {
    public final c0d<Integer> a;
    public final c0d<Integer> b;

    public j12(c0d<Integer> c0dVar, c0d<Integer> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static j12 create(c0d<Integer> c0dVar, c0d<Integer> c0dVar2) {
        return new j12(c0dVar, c0dVar2);
    }

    public static String[][] provideRecommendedConnectRuntimePermissionNames(int i, int i2) {
        return (String[][]) ypc.checkNotNullFromProvides(p02.d.y(i, i2));
    }

    @Override // defpackage.c0d
    public String[][] get() {
        return provideRecommendedConnectRuntimePermissionNames(this.a.get().intValue(), this.b.get().intValue());
    }
}
