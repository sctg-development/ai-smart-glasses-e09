package defpackage;

import java.io.UnsupportedEncodingException;
import okio.ByteString;
import org.apache.commons.compress.utils.CharsetNames;

/* JADX INFO: loaded from: classes6.dex */
public final class m83 {
    private m83() {
    }

    public static String basic(String str, String str2) {
        try {
            return "Basic " + ByteString.of((str + j9h.c + str2).getBytes(CharsetNames.ISO_8859_1)).base64();
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }
}
