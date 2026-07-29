package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class e3b {
    public static final hz0<Object, Object> a = new a();

    public static final class a implements hz0<Object, Object> {
        @Override // defpackage.hz0
        public boolean test(Object o1, Object o2) {
            return Objects.equals(o1, o2);
        }
    }

    private e3b() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> hz0<T, T> equalsPredicate() {
        return (hz0<T, T>) a;
    }

    public static int verifyPositive(int value, String paramName) {
        if (value > 0) {
            return value;
        }
        throw new IllegalArgumentException(paramName + " > 0 required but it was " + value);
    }

    public static long verifyPositive(long value, String paramName) {
        if (value > 0) {
            return value;
        }
        throw new IllegalArgumentException(paramName + " > 0 required but it was " + value);
    }
}
