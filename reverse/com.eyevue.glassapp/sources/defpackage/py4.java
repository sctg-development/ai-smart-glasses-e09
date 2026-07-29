package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@f8e
@k2d({"javax.inject.Named"})
@ce3
public final class py4 implements id5<Integer> {

    public static final class a {
        public static final py4 a = new py4();

        private a() {
        }
    }

    public static py4 create() {
        return a.a;
    }

    public static int schemaVersion() {
        return my4.e();
    }

    @Override // defpackage.b0d
    public Integer get() {
        return Integer.valueOf(schemaVersion());
    }
}
