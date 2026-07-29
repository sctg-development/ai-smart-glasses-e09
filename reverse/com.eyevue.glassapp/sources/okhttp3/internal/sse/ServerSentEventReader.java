package okhttp3.internal.sse;

import defpackage.dza;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.t08;
import defpackage.wg9;
import java.io.IOException;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;

/* JADX INFO: loaded from: classes7.dex */
public final class ServerSentEventReader {

    @dza
    private static final ByteString CRLF;

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private static final Options options;

    @dza
    private final Callback callback;

    @k1b
    private String lastId;

    @dza
    private final BufferedSource source;

    public interface Callback {
        void onEvent(@k1b String str, @k1b String str2, @dza String str3);

        void onRetryChange(long j);
    }

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void readData(BufferedSource bufferedSource, Buffer buffer) throws IOException {
            buffer.writeByte(10);
            bufferedSource.readFully(buffer, bufferedSource.indexOfElement(ServerSentEventReader.CRLF));
            bufferedSource.select(getOptions());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long readRetryMs(BufferedSource bufferedSource) throws IOException {
            return Util.toLongOrDefault(bufferedSource.readUtf8LineStrict(), -1L);
        }

        @dza
        public final Options getOptions() {
            return ServerSentEventReader.options;
        }

        private Companion() {
        }
    }

    static {
        Options.Companion companion = Options.Companion;
        ByteString.Companion companion2 = ByteString.Companion;
        options = companion.of(companion2.encodeUtf8("\r\n"), companion2.encodeUtf8(wg9.d), companion2.encodeUtf8("\n"), companion2.encodeUtf8("data: "), companion2.encodeUtf8("data:"), companion2.encodeUtf8("data\r\n"), companion2.encodeUtf8("data\r"), companion2.encodeUtf8("data\n"), companion2.encodeUtf8("id: "), companion2.encodeUtf8("id:"), companion2.encodeUtf8("id\r\n"), companion2.encodeUtf8("id\r"), companion2.encodeUtf8("id\n"), companion2.encodeUtf8("event: "), companion2.encodeUtf8("event:"), companion2.encodeUtf8("event\r\n"), companion2.encodeUtf8("event\r"), companion2.encodeUtf8("event\n"), companion2.encodeUtf8("retry: "), companion2.encodeUtf8("retry:"));
        CRLF = companion2.encodeUtf8("\r\n");
    }

    public ServerSentEventReader(@dza BufferedSource bufferedSource, @dza Callback callback) {
        t08.checkNotNullParameter(bufferedSource, "source");
        t08.checkNotNullParameter(callback, "callback");
        this.source = bufferedSource;
        this.callback = callback;
    }

    private final void completeEvent(String str, String str2, Buffer buffer) throws IOException {
        if (buffer.size() != 0) {
            this.lastId = str;
            buffer.skip(1L);
            this.callback.onEvent(str, str2, buffer.readUtf8());
        }
    }

    public final boolean processNextEvent() throws IOException {
        String utf8LineStrict = this.lastId;
        Buffer buffer = new Buffer();
        while (true) {
            String utf8LineStrict2 = null;
            while (true) {
                BufferedSource bufferedSource = this.source;
                Options options2 = options;
                int iSelect = bufferedSource.select(options2);
                if (iSelect >= 0 && iSelect < 3) {
                    completeEvent(utf8LineStrict, utf8LineStrict2, buffer);
                    return true;
                }
                if (3 <= iSelect && iSelect < 5) {
                    Companion.readData(this.source, buffer);
                } else if (5 <= iSelect && iSelect < 8) {
                    buffer.writeByte(10);
                } else if (8 <= iSelect && iSelect < 10) {
                    utf8LineStrict = this.source.readUtf8LineStrict();
                    if (utf8LineStrict.length() <= 0) {
                        utf8LineStrict = null;
                    }
                } else if (10 <= iSelect && iSelect < 13) {
                    utf8LineStrict = null;
                } else if (13 <= iSelect && iSelect < 15) {
                    utf8LineStrict2 = this.source.readUtf8LineStrict();
                    if (utf8LineStrict2.length() <= 0) {
                        break;
                    }
                } else {
                    if (15 <= iSelect && iSelect < 18) {
                        break;
                    }
                    if (18 <= iSelect && iSelect < 20) {
                        long retryMs = Companion.readRetryMs(this.source);
                        if (retryMs != -1) {
                            this.callback.onRetryChange(retryMs);
                        }
                    } else {
                        if (iSelect != -1) {
                            throw new AssertionError();
                        }
                        long jIndexOfElement = this.source.indexOfElement(CRLF);
                        if (jIndexOfElement == -1) {
                            return false;
                        }
                        this.source.skip(jIndexOfElement);
                        this.source.select(options2);
                    }
                }
            }
        }
    }
}
