package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@g17
@i48
@vp4
public final class zv3 {
    public static final Double a = Double.valueOf(0.0d);
    public static final Float b = Float.valueOf(0.0f);

    private zv3() {
    }

    @tv1
    public static <T> T defaultValue(Class<T> cls) {
        bqc.checkNotNull(cls);
        if (!cls.isPrimitive()) {
            return null;
        }
        if (cls == Boolean.TYPE) {
            return (T) Boolean.FALSE;
        }
        if (cls == Character.TYPE) {
            return (T) (char) 0;
        }
        if (cls == Byte.TYPE) {
            return (T) (byte) 0;
        }
        if (cls == Short.TYPE) {
            return (T) (short) 0;
        }
        if (cls == Integer.TYPE) {
            return (T) 0;
        }
        if (cls == Long.TYPE) {
            return (T) 0L;
        }
        if (cls == Float.TYPE) {
            return (T) b;
        }
        if (cls == Double.TYPE) {
            return (T) a;
        }
        return null;
    }
}
