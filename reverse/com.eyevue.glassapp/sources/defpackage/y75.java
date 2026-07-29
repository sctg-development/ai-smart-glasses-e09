package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class y75 {
    public static final u75<?> a = new v75();
    public static final u75<?> b = loadSchemaForFullRuntime();

    private y75() {
    }

    public static u75<?> a() {
        u75<?> u75Var = b;
        if (u75Var != null) {
            return u75Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    public static u75<?> b() {
        return a;
    }

    private static u75<?> loadSchemaForFullRuntime() {
        if (ezc.d) {
            return null;
        }
        try {
            return (u75) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
