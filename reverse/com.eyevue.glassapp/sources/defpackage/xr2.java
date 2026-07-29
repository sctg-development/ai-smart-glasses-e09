package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@m2d({"bleshadow.javax.inject.Named"})
@ee3
@h8e
public final class xr2 implements ld5<Integer> {

    public static final class a {
        public static final xr2 a = new xr2();

        private a() {
        }
    }

    public static xr2 create() {
        return a.a;
    }

    public static int gattWriteMtuOverhead() {
        return wr2.k();
    }

    @Override // defpackage.c0d
    public Integer get() {
        return Integer.valueOf(gattWriteMtuOverhead());
    }
}
