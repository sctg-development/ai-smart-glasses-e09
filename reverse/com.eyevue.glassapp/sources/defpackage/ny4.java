package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@f8e
@k2d({"javax.inject.Named"})
@ce3
public final class ny4 implements id5<String> {

    public static final class a {
        public static final ny4 a = new ny4();

        private a() {
        }
    }

    public static ny4 create() {
        return a.a;
    }

    public static String dbName() {
        return (String) aqc.checkNotNullFromProvides(my4.b());
    }

    @Override // defpackage.b0d
    public String get() {
        return dbName();
    }
}
