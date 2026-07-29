package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public final class xva {
    public static final tva a = loadSchemaForFullRuntime();
    public static final tva b = new vva();

    public static tva a() {
        return a;
    }

    public static tva b() {
        return b;
    }

    private static tva loadSchemaForFullRuntime() {
        try {
            return (tva) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
