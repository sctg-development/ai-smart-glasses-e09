package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@f8e
@k2d
@ce3
public final class qy4 implements id5<ly4> {

    public static final class a {
        public static final qy4 a = new qy4();

        private a() {
        }
    }

    public static qy4 create() {
        return a.a;
    }

    public static ly4 storeConfig() {
        return (ly4) aqc.checkNotNullFromProvides(my4.f());
    }

    @Override // defpackage.b0d
    public ly4 get() {
        return storeConfig();
    }
}
