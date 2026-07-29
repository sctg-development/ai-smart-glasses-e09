package defpackage;

import android.util.Pair;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class qua {

    @kya
    public final lua a;

    @kya
    public final ib9 b;

    public qua(@kya lua luaVar, @kya ib9 ib9Var) {
        this.a = luaVar;
        this.b = ib9Var;
    }

    @l1b
    @ayh
    private s99 fetchFromCache(@kya String str, @l1b String str2) {
        Pair<vh5, InputStream> pairA;
        if (str2 == null || (pairA = this.a.a(str)) == null) {
            return null;
        }
        vh5 vh5Var = (vh5) pairA.first;
        InputStream inputStream = (InputStream) pairA.second;
        ob9<s99> ob9VarFromZipStreamSync = vh5Var == vh5.ZIP ? fa9.fromZipStreamSync(new ZipInputStream(inputStream), str) : fa9.fromJsonInputStreamSync(inputStream, str);
        if (ob9VarFromZipStreamSync.getValue() != null) {
            return ob9VarFromZipStreamSync.getValue();
        }
        return null;
    }

    @kya
    @ayh
    private ob9<s99> fetchFromNetwork(@kya String str, @l1b String str2) {
        v59.debug("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                ya9 ya9VarFetchSync = this.b.fetchSync(str);
                if (!ya9VarFetchSync.isSuccessful()) {
                    ob9<s99> ob9Var = new ob9<>(new IllegalArgumentException(ya9VarFetchSync.error()));
                    try {
                        ya9VarFetchSync.close();
                    } catch (IOException e) {
                        v59.warning("LottieFetchResult close failed ", e);
                    }
                    return ob9Var;
                }
                ob9<s99> ob9VarFromInputStream = fromInputStream(str, ya9VarFetchSync.bodyByteStream(), ya9VarFetchSync.contentType(), str2);
                StringBuilder sb = new StringBuilder();
                sb.append("Completed fetch from network. Success: ");
                sb.append(ob9VarFromInputStream.getValue() != null);
                v59.debug(sb.toString());
                try {
                    ya9VarFetchSync.close();
                } catch (IOException e2) {
                    v59.warning("LottieFetchResult close failed ", e2);
                }
                return ob9VarFromInputStream;
            } catch (Exception e3) {
                ob9<s99> ob9Var2 = new ob9<>(e3);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e4) {
                        v59.warning("LottieFetchResult close failed ", e4);
                    }
                }
                return ob9Var2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e5) {
                    v59.warning("LottieFetchResult close failed ", e5);
                }
            }
            throw th;
        }
    }

    @kya
    private ob9<s99> fromInputStream(@kya String str, @kya InputStream inputStream, @l1b String str2, @l1b String str3) throws IOException {
        vh5 vh5Var;
        ob9<s99> ob9VarFromZipStream;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            v59.debug("Handling zip response.");
            vh5Var = vh5.ZIP;
            ob9VarFromZipStream = fromZipStream(str, inputStream, str3);
        } else {
            v59.debug("Received json response.");
            vh5Var = vh5.JSON;
            ob9VarFromZipStream = fromJsonStream(str, inputStream, str3);
        }
        if (str3 != null && ob9VarFromZipStream.getValue() != null) {
            this.a.b(str, vh5Var);
        }
        return ob9VarFromZipStream;
    }

    @kya
    private ob9<s99> fromJsonStream(@kya String str, @kya InputStream inputStream, @l1b String str2) throws IOException {
        return str2 == null ? fa9.fromJsonInputStreamSync(inputStream, null) : fa9.fromJsonInputStreamSync(new FileInputStream(this.a.c(str, inputStream, vh5.JSON).getAbsolutePath()), str);
    }

    @kya
    private ob9<s99> fromZipStream(@kya String str, @kya InputStream inputStream, @l1b String str2) throws IOException {
        return str2 == null ? fa9.fromZipStreamSync(new ZipInputStream(inputStream), null) : fa9.fromZipStreamSync(new ZipInputStream(new FileInputStream(this.a.c(str, inputStream, vh5.ZIP))), str);
    }

    @kya
    @ayh
    public ob9<s99> fetchSync(@kya String str, @l1b String str2) {
        s99 s99VarFetchFromCache = fetchFromCache(str, str2);
        if (s99VarFetchFromCache != null) {
            return new ob9<>(s99VarFetchFromCache);
        }
        v59.debug("Animation for " + str + " not found in cache. Fetching from network.");
        return fetchFromNetwork(str, str2);
    }
}
