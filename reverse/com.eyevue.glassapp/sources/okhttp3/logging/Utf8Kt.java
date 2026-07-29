package okhttp3.logging;

import defpackage.dza;
import defpackage.t08;
import defpackage.y6d;
import java.io.EOFException;
import okio.Buffer;

/* JADX INFO: loaded from: classes7.dex */
public final class Utf8Kt {
    public static final boolean isProbablyUtf8(@dza Buffer buffer) {
        t08.checkNotNullParameter(buffer, "<this>");
        try {
            Buffer buffer2 = new Buffer();
            buffer.copyTo(buffer2, 0L, y6d.coerceAtMost(buffer.size(), 64L));
            int i = 0;
            while (i < 16) {
                i++;
                if (buffer2.exhausted()) {
                    return true;
                }
                int utf8CodePoint = buffer2.readUtf8CodePoint();
                if (Character.isISOControl(utf8CodePoint) && !Character.isWhitespace(utf8CodePoint)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
