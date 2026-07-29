package okhttp3.internal.http1;

import defpackage.dza;
import defpackage.oo3;
import defpackage.t08;
import java.io.IOException;
import okhttp3.Headers;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes7.dex */
public final class HeadersReader {

    @dza
    public static final Companion Companion = new Companion(null);
    private static final int HEADER_LIMIT = 262144;
    private long headerLimit;

    @dza
    private final BufferedSource source;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        private Companion() {
        }
    }

    public HeadersReader(@dza BufferedSource bufferedSource) {
        t08.checkNotNullParameter(bufferedSource, "source");
        this.source = bufferedSource;
        this.headerLimit = 262144L;
    }

    @dza
    public final BufferedSource getSource() {
        return this.source;
    }

    @dza
    public final Headers readHeaders() throws IOException {
        Headers.Builder builder = new Headers.Builder();
        while (true) {
            String line = readLine();
            if (line.length() == 0) {
                return builder.build();
            }
            builder.addLenient$okhttp(line);
        }
    }

    @dza
    public final String readLine() throws IOException {
        String utf8LineStrict = this.source.readUtf8LineStrict(this.headerLimit);
        this.headerLimit -= (long) utf8LineStrict.length();
        return utf8LineStrict;
    }
}
