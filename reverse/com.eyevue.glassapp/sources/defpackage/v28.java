package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class v28 extends u24<Object> {
    public final Class<?> a;
    public final Class<?> b;

    public v28(Class<?> cls) {
        this.a = cls;
        this.b = matchableClass(cls);
    }

    @kd5
    public static <T> oi9<T> any(Class<T> cls) {
        return new v28(cls);
    }

    @kd5
    public static <T> oi9<T> instanceOf(Class<?> cls) {
        return new v28(cls);
    }

    private static Class<?> matchableClass(Class<?> cls) {
        if (Boolean.TYPE.equals(cls)) {
            return Boolean.class;
        }
        if (Byte.TYPE.equals(cls)) {
            return Byte.class;
        }
        if (Character.TYPE.equals(cls)) {
            return Character.class;
        }
        if (Double.TYPE.equals(cls)) {
            return Double.class;
        }
        if (Float.TYPE.equals(cls)) {
            return Float.class;
        }
        if (Integer.TYPE.equals(cls)) {
            return Integer.class;
        }
        if (Long.TYPE.equals(cls)) {
            return Long.class;
        }
        return Short.TYPE.equals(cls) ? Short.class : cls;
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendText("an instance of ").appendText(this.a.getName());
    }

    @Override // defpackage.u24
    public boolean matches(Object obj, i04 i04Var) {
        if (obj == null) {
            i04Var.appendText("null");
            return false;
        }
        if (this.b.isInstance(obj)) {
            return true;
        }
        i04Var.appendValue(obj).appendText(" is a " + obj.getClass().getName());
        return false;
    }
}
