package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class bgc {

    @dza
    @cb8
    public static final agc a = new k48();

    @nxe(version = "1.2")
    @o1d
    public static final boolean apiVersionIsAtLeast(int i, int i2, int i3) {
        return fg8.m.isAtLeast(i, i2, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    private static final /* synthetic */ <T> T castToBaseType(Object obj) throws ClassNotFoundException {
        try {
            t08.reifiedOperationMarker(1, "T");
            return obj;
        } catch (ClassCastException e) {
            ClassLoader classLoader = obj.getClass().getClassLoader();
            t08.reifiedOperationMarker(4, "T");
            ClassLoader classLoader2 = Object.class.getClassLoader();
            if (t08.areEqual(classLoader, classLoader2)) {
                throw e;
            }
            throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader + ", base type classloader: " + classLoader2, e);
        }
    }
}
