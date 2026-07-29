package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@m2d({"bleshadow.javax.inject.Named"})
@ee3
@h8e
public final class yr2 implements ld5<Integer> {

    public static final class a {
        public static final yr2 a = new yr2();

        private a() {
        }
    }

    public static yr2 create() {
        return a.a;
    }

    public static int minimumMtu() {
        return wr2.l();
    }

    @Override // defpackage.c0d
    public Integer get() {
        return Integer.valueOf(minimumMtu());
    }
}
