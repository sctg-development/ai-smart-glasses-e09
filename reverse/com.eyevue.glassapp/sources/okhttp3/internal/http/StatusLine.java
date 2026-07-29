package okhttp3.internal.http;

import defpackage.ax4;
import defpackage.cb8;
import defpackage.dza;
import defpackage.oo3;
import defpackage.t08;
import defpackage.ulf;
import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.Protocol;
import okhttp3.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class StatusLine {

    @dza
    public static final Companion Companion = new Companion(null);
    public static final int HTTP_CONTINUE = 100;
    public static final int HTTP_MISDIRECTED_REQUEST = 421;
    public static final int HTTP_PERM_REDIRECT = 308;
    public static final int HTTP_TEMP_REDIRECT = 307;

    @cb8
    public final int code;

    @dza
    @cb8
    public final String message;

    @dza
    @cb8
    public final Protocol protocol;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @dza
        public final StatusLine get(@dza Response response) {
            t08.checkNotNullParameter(response, "response");
            return new StatusLine(response.protocol(), response.code(), response.message());
        }

        @dza
        public final StatusLine parse(@dza String str) throws IOException {
            Protocol protocol;
            int i;
            String strSubstring;
            t08.checkNotNullParameter(str, "statusLine");
            if (ulf.startsWith$default(str, "HTTP/1.", false, 2, null)) {
                i = 9;
                if (str.length() < 9 || str.charAt(8) != ' ') {
                    throw new ProtocolException(t08.stringPlus("Unexpected status line: ", str));
                }
                int iCharAt = str.charAt(7) - '0';
                if (iCharAt == 0) {
                    protocol = Protocol.HTTP_1_0;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException(t08.stringPlus("Unexpected status line: ", str));
                    }
                    protocol = Protocol.HTTP_1_1;
                }
            } else {
                if (!ulf.startsWith$default(str, "ICY ", false, 2, null)) {
                    throw new ProtocolException(t08.stringPlus("Unexpected status line: ", str));
                }
                protocol = Protocol.HTTP_1_0;
                i = 4;
            }
            int i2 = i + 3;
            if (str.length() < i2) {
                throw new ProtocolException(t08.stringPlus("Unexpected status line: ", str));
            }
            try {
                String strSubstring2 = str.substring(i, i2);
                t08.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                int i3 = Integer.parseInt(strSubstring2);
                if (str.length() <= i2) {
                    strSubstring = "";
                } else {
                    if (str.charAt(i2) != ' ') {
                        throw new ProtocolException(t08.stringPlus("Unexpected status line: ", str));
                    }
                    strSubstring = str.substring(i + 4);
                    t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                }
                return new StatusLine(protocol, i3, strSubstring);
            } catch (NumberFormatException unused) {
                throw new ProtocolException(t08.stringPlus("Unexpected status line: ", str));
            }
        }

        private Companion() {
        }
    }

    public StatusLine(@dza Protocol protocol, int i, @dza String str) {
        t08.checkNotNullParameter(protocol, "protocol");
        t08.checkNotNullParameter(str, ax4.h);
        this.protocol = protocol;
        this.code = i;
        this.message = str;
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.protocol == Protocol.HTTP_1_0) {
            sb.append("HTTP/1.0");
        } else {
            sb.append("HTTP/1.1");
        }
        sb.append(' ');
        sb.append(this.code);
        sb.append(' ');
        sb.append(this.message);
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
