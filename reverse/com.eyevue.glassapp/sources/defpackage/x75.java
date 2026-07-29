package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public final class x75 {
    public static final t75<?> a = new w75();
    public static final t75<?> b = loadSchemaForFullRuntime();

    public static t75<?> a() {
        t75<?> t75Var = b;
        if (t75Var != null) {
            return t75Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    public static t75<?> b() {
        return a;
    }

    private static t75<?> loadSchemaForFullRuntime() {
        try {
            return (t75) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
