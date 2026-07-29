package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class o75 {
    public static final String a = "com.google.protobuf.ExtensionRegistry";
    public static final Class<?> b = b();

    public static boolean a(r75 registry) {
        Class<?> cls = b;
        return cls != null && cls.isAssignableFrom(registry.getClass());
    }

    public static Class<?> b() {
        try {
            return Class.forName(a);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static r75 create() {
        r75 r75VarInvokeSubclassFactory = invokeSubclassFactory("newInstance");
        return r75VarInvokeSubclassFactory != null ? r75VarInvokeSubclassFactory : new r75();
    }

    public static r75 createEmpty() {
        r75 r75VarInvokeSubclassFactory = invokeSubclassFactory("getEmptyRegistry");
        return r75VarInvokeSubclassFactory != null ? r75VarInvokeSubclassFactory : r75.f;
    }

    private static final r75 invokeSubclassFactory(String methodName) {
        Class<?> cls = b;
        if (cls == null) {
            return null;
        }
        try {
            return (r75) cls.getDeclaredMethod(methodName, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }
}
