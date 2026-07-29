package defpackage;

import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes6.dex */
public class b67 {
    public static final w57 a;
    public static final w57 b;
    public static final w57 c;
    public static final w57 d;
    public static final w57 e;
    public static final w57 f;

    static {
        ByteString byteString = w57.g;
        a = new w57(byteString, "https");
        b = new w57(byteString, "http");
        ByteString byteString2 = w57.e;
        c = new w57(byteString2, "POST");
        d = new w57(byteString2, "GET");
        e = new w57(b07.j.name(), b07.o);
        f = new w57("te", b07.q);
    }

    private static List<w57> addMetadata(List<w57> list, bda bdaVar) {
        byte[][] http2Headers = pqg.toHttp2Headers(bdaVar);
        for (int i = 0; i < http2Headers.length; i += 2) {
            ByteString byteStringOf = ByteString.of(http2Headers[i]);
            if (byteStringOf.size() != 0 && byteStringOf.getByte(0) != 58) {
                list.add(new w57(byteStringOf, ByteString.of(http2Headers[i + 1])));
            }
        }
        return list;
    }

    public static List<w57> createHttpResponseHeaders(int i, String str, bda bdaVar) {
        ArrayList arrayList = new ArrayList(my7.headerCount(bdaVar) + 2);
        arrayList.add(new w57(w57.d, "" + i));
        arrayList.add(new w57(b07.j.name(), str));
        return addMetadata(arrayList, bdaVar);
    }

    public static List<w57> createRequestHeaders(bda bdaVar, String str, String str2, String str3, boolean z, boolean z2) {
        bqc.checkNotNull(bdaVar, "headers");
        bqc.checkNotNull(str, "defaultPath");
        bqc.checkNotNull(str2, "authority");
        stripNonApplicationHeaders(bdaVar);
        ArrayList arrayList = new ArrayList(my7.headerCount(bdaVar) + 7);
        if (z2) {
            arrayList.add(b);
        } else {
            arrayList.add(a);
        }
        if (z) {
            arrayList.add(d);
        } else {
            arrayList.add(c);
        }
        arrayList.add(new w57(w57.h, str2));
        arrayList.add(new w57(w57.f, str));
        arrayList.add(new w57(b07.l.name(), str3));
        arrayList.add(e);
        arrayList.add(f);
        return addMetadata(arrayList, bdaVar);
    }

    public static List<w57> createResponseHeaders(bda bdaVar) {
        stripNonApplicationHeaders(bdaVar);
        ArrayList arrayList = new ArrayList(my7.headerCount(bdaVar) + 2);
        arrayList.add(new w57(w57.d, "200"));
        arrayList.add(e);
        return addMetadata(arrayList, bdaVar);
    }

    public static List<w57> createResponseTrailers(bda bdaVar, boolean z) {
        if (!z) {
            return createResponseHeaders(bdaVar);
        }
        stripNonApplicationHeaders(bdaVar);
        return addMetadata(new ArrayList(my7.headerCount(bdaVar)), bdaVar);
    }

    private static void stripNonApplicationHeaders(bda bdaVar) {
        bdaVar.discardAll(b07.j);
        bdaVar.discardAll(b07.k);
        bdaVar.discardAll(b07.l);
    }
}
