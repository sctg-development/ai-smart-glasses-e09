package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public final class rf9 {
    public static final nf9 a = loadSchemaForFullRuntime();
    public static final nf9 b = new pf9();

    public static nf9 a() {
        return a;
    }

    public static nf9 b() {
        return b;
    }

    private static nf9 loadSchemaForFullRuntime() {
        try {
            return (nf9) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
