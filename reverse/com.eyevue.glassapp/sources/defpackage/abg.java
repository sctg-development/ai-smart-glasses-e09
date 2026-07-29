package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@f8e
@k2d({"com.google.android.datatransport.runtime.time.Monotonic"})
@ce3
public final class abg implements id5<t22> {

    public static final class a {
        public static final abg a = new abg();

        private a() {
        }
    }

    public static abg create() {
        return a.a;
    }

    public static t22 uptimeClock() {
        return (t22) aqc.checkNotNullFromProvides(yag.b());
    }

    @Override // defpackage.b0d
    public t22 get() {
        return uptimeClock();
    }
}
