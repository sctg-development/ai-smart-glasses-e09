package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public final class my7 {

    @ex7
    public static final Charset a = Charset.forName("US-ASCII");

    @ex7
    public static final dp0 b = bda.g;

    @ex7
    public interface a<T> extends bda.m<T> {
    }

    @ex7
    public static int headerCount(bda bdaVar) {
        return bdaVar.g();
    }

    @ex7
    public static <T> bda.i<T> keyOf(String str, a<T> aVar) {
        boolean z = false;
        if (str != null && !str.isEmpty() && str.charAt(0) == ':') {
            z = true;
        }
        return bda.i.d(str, z, aVar);
    }

    @ex7
    public static bda newMetadata(byte[]... bArr) {
        return new bda(bArr);
    }

    @ex7
    public static bda newMetadataWithParsedValues(int i, Object[] objArr) {
        return new bda(i, objArr);
    }

    @ex7
    public static <T> Object parsedValue(bda.h<T> hVar, T t) {
        return new bda.k(hVar, t);
    }

    @ex7
    public static byte[][] serialize(bda bdaVar) {
        return bdaVar.h();
    }

    @ex7
    public static Object[] serializePartial(bda bdaVar) {
        return bdaVar.i();
    }

    @ex7
    public static bda newMetadata(int i, byte[]... bArr) {
        return new bda(i, bArr);
    }

    @ex7
    public static <T> bda.i<T> keyOf(String str, bda.e<T> eVar) {
        boolean z = false;
        if (str != null && !str.isEmpty() && str.charAt(0) == ':') {
            z = true;
        }
        return bda.i.c(str, z, eVar);
    }
}
