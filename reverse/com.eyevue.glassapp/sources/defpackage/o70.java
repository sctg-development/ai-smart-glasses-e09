package defpackage;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
public class o70 {
    @dza
    public static final <T> T[] arrayOfNulls(@dza T[] tArr, int i) {
        t08.checkNotNullParameter(tArr, "reference");
        Object objNewInstance = Array.newInstance(tArr.getClass().getComponentType(), i);
        t08.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        return (T[]) ((Object[]) objNewInstance);
    }

    @fb8(name = "contentDeepHashCode")
    @nxe(version = "1.3")
    @o1d
    public static final <T> int contentDeepHashCode(@k1b T[] tArr) {
        return Arrays.deepHashCode(tArr);
    }

    @nxe(version = "1.3")
    public static final void copyOfRangeToIndexCheck(int i, int i2) {
        if (i <= i2) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i2 + ").");
    }

    public static final /* synthetic */ <T> T[] orEmpty(T[] tArr) {
        if (tArr != null) {
            return tArr;
        }
        t08.reifiedOperationMarker(0, "T");
        return (T[]) new Object[0];
    }

    @bq7
    private static final String toString(byte[] bArr, Charset charset) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new String(bArr, charset);
    }

    public static final /* synthetic */ <T> T[] toTypedArray(Collection<? extends T> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.reifiedOperationMarker(0, "T?");
        return (T[]) collection.toArray(new Object[0]);
    }
}
