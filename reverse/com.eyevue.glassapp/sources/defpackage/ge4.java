package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface ge4 {
    public static final int a = 0;

    public interface a {
        InputStream getInputStream() throws IOException;

        String getRedirectLocation();

        int getResponseCode() throws IOException;

        @l1b
        String getResponseHeaderField(String str);

        @l1b
        Map<String, List<String>> getResponseHeaderFields();
    }

    public interface b {
        ge4 create(String str) throws IOException;
    }

    void addHeader(String str, String str2);

    a execute() throws IOException;

    Map<String, List<String>> getRequestProperties();

    String getRequestProperty(String str);

    void release();

    boolean setRequestMethod(@kya String str) throws ProtocolException;
}
