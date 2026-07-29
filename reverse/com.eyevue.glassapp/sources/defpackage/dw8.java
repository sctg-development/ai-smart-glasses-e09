package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class dw8 {
    public static final bw8 a = loadSchemaForFullRuntime();
    public static final bw8 b = new cw8();

    private dw8() {
    }

    public static bw8 a() {
        return a;
    }

    public static bw8 b() {
        return b;
    }

    private static bw8 loadSchemaForFullRuntime() {
        if (ezc.d) {
            return null;
        }
        try {
            return (bw8) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
