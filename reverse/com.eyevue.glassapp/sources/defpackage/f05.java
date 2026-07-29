package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@f8e("javax.inject.Singleton")
@k2d
@ce3
public final class f05 implements id5<Executor> {

    public static final class a {
        public static final f05 a = new f05();

        private a() {
        }
    }

    public static f05 create() {
        return a.a;
    }

    public static Executor executor() {
        return (Executor) aqc.checkNotNullFromProvides(e05.a());
    }

    @Override // defpackage.b0d
    public Executor get() {
        return executor();
    }
}
