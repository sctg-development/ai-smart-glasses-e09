package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@f8e
@k2d({"com.google.android.datatransport.runtime.time.WallTime"})
@ce3
public final class zag implements id5<t22> {

    public static final class a {
        public static final zag a = new zag();

        private a() {
        }
    }

    public static zag create() {
        return a.a;
    }

    public static t22 eventClock() {
        return (t22) aqc.checkNotNullFromProvides(yag.a());
    }

    @Override // defpackage.b0d
    public t22 get() {
        return eventClock();
    }
}
