package defpackage;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class qfc {
    private qfc() {
    }

    public static <T> T[] a(Object[] objArr, int i, int i2, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i, i2, tArr.getClass());
    }

    public static <E extends Enum<E>> Class<E> b(E e) {
        return e.getDeclaringClass();
    }

    public static <T> T[] c(T[] tArr, int i) {
        if (tArr.length != 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 0);
        }
        return (T[]) Arrays.copyOf(tArr, i);
    }

    public static <K, V> Map<K, V> d(int expectedSize) {
        return vc2.createWithExpectedSize(expectedSize);
    }

    public static <E> Set<E> e(int expectedSize) {
        return wc2.createWithExpectedSize(expectedSize);
    }

    public static <K, V> Map<K, V> f(int expectedSize) {
        return yc2.createWithExpectedSize(expectedSize);
    }

    public static <E> Set<E> g(int expectedSize) {
        return zc2.createWithExpectedSize(expectedSize);
    }

    public static <E> Set<E> h() {
        return wc2.create();
    }

    public static <K, V> Map<K, V> i() {
        return vc2.create();
    }

    public static <K, V> Map<K, V> j(int expectedSize) {
        return lg9.newLinkedHashMapWithExpectedSize(expectedSize);
    }

    public static int k(int exponent) {
        return exponent;
    }

    public static int l(int iterations) {
        return iterations;
    }

    @i48
    public static yf9 m(yf9 mapMaker) {
        return mapMaker.weakKeys();
    }
}
