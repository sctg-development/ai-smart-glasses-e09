package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class k12 implements ld5<String[][]> {
    public final c0d<Integer> a;
    public final c0d<Integer> b;
    public final c0d<Boolean> c;

    public k12(c0d<Integer> c0dVar, c0d<Integer> c0dVar2, c0d<Boolean> c0dVar3) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
    }

    public static k12 create(c0d<Integer> c0dVar, c0d<Integer> c0dVar2, c0d<Boolean> c0dVar3) {
        return new k12(c0dVar, c0dVar2, c0dVar3);
    }

    public static String[][] provideRecommendedScanRuntimePermissionNames(int i, int i2, boolean z) {
        return (String[][]) ypc.checkNotNullFromProvides(p02.d.z(i, i2, z));
    }

    @Override // defpackage.c0d
    public String[][] get() {
        return provideRecommendedScanRuntimePermissionNames(this.a.get().intValue(), this.b.get().intValue(), this.c.get().booleanValue());
    }
}
