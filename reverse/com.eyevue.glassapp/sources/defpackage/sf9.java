package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class sf9 {
    public static final of9 a = loadSchemaForFullRuntime();
    public static final of9 b = new qf9();

    private sf9() {
    }

    public static of9 a() {
        return a;
    }

    public static of9 b() {
        return b;
    }

    private static of9 loadSchemaForFullRuntime() {
        if (ezc.d) {
            return null;
        }
        try {
            return (of9) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
