package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes5.dex */
public class fdd {
    public static final int a = 10;
    public static final int b = 307;
    public static final int c = 308;

    @kya
    public static String getRedirectedUrl(ge4.a aVar, int i) throws IOException {
        String responseHeaderField = aVar.getResponseHeaderField("Location");
        if (responseHeaderField != null) {
            return responseHeaderField;
        }
        throw new ProtocolException("Response code is " + i + " but can't find Location field");
    }

    public static boolean isRedirect(int i) {
        return i == 301 || i == 302 || i == 303 || i == 300 || i == 307 || i == 308;
    }
}
