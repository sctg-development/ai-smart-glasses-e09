package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class yva {
    public static final uva a = loadSchemaForFullRuntime();
    public static final uva b = new wva();

    private yva() {
    }

    public static uva a() {
        return a;
    }

    public static uva b() {
        return b;
    }

    private static uva loadSchemaForFullRuntime() {
        if (ezc.d) {
            return null;
        }
        try {
            return (uva) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
