package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class p75 {
    public static final String a = "androidx.datastore.preferences.protobuf.ExtensionRegistry";
    public static final Class<?> b = b();

    public static boolean a(q75 registry) {
        Class<?> cls;
        return (ezc.d || (cls = b) == null || !cls.isAssignableFrom(registry.getClass())) ? false : true;
    }

    public static Class<?> b() {
        try {
            return Class.forName(a);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static q75 create() {
        q75 q75VarInvokeSubclassFactory = invokeSubclassFactory("newInstance");
        return q75VarInvokeSubclassFactory != null ? q75VarInvokeSubclassFactory : new q75();
    }

    public static q75 createEmpty() {
        q75 q75VarInvokeSubclassFactory = invokeSubclassFactory("getEmptyRegistry");
        return q75VarInvokeSubclassFactory != null ? q75VarInvokeSubclassFactory : q75.e;
    }

    private static final q75 invokeSubclassFactory(String methodName) {
        Class<?> cls = b;
        if (cls == null) {
            return null;
        }
        try {
            return (q75) cls.getDeclaredMethod(methodName, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }
}
