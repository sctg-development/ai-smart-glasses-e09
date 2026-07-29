package okio;

import defpackage.bkd;
import defpackage.dza;
import defpackage.qz3;
import defpackage.t08;
import defpackage.uz3;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.OpenOption;
import java.util.Arrays;

/* JADX INFO: renamed from: okio.-DeprecatedOkio, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
@qz3(message = "changed in Okio 2.x")
public final class DeprecatedOkio {

    @dza
    public static final DeprecatedOkio INSTANCE = new DeprecatedOkio();

    private DeprecatedOkio() {
    }

    @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "file.appendingSink()", imports = {"okio.appendingSink"}))
    @dza
    public final Sink appendingSink(@dza File file) {
        t08.checkNotNullParameter(file, "file");
        return Okio.appendingSink(file);
    }

    @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "blackholeSink()", imports = {"okio.blackholeSink"}))
    @dza
    public final Sink blackhole() {
        return Okio.blackhole();
    }

    @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "sink.buffer()", imports = {"okio.buffer"}))
    @dza
    public final BufferedSink buffer(@dza Sink sink) {
        t08.checkNotNullParameter(sink, "sink");
        return Okio.buffer(sink);
    }

    @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "file.sink()", imports = {"okio.sink"}))
    @dza
    public final Sink sink(@dza File file) {
        t08.checkNotNullParameter(file, "file");
        return Okio__JvmOkioKt.sink$default(file, false, 1, null);
    }

    @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "file.source()", imports = {"okio.source"}))
    @dza
    public final Source source(@dza File file) {
        t08.checkNotNullParameter(file, "file");
        return Okio.source(file);
    }

    @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "source.buffer()", imports = {"okio.buffer"}))
    @dza
    public final BufferedSource buffer(@dza Source source) {
        t08.checkNotNullParameter(source, "source");
        return Okio.buffer(source);
    }

    @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "outputStream.sink()", imports = {"okio.sink"}))
    @dza
    public final Sink sink(@dza OutputStream outputStream) {
        t08.checkNotNullParameter(outputStream, "outputStream");
        return Okio.sink(outputStream);
    }

    @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "inputStream.source()", imports = {"okio.source"}))
    @dza
    public final Source source(@dza InputStream inputStream) {
        t08.checkNotNullParameter(inputStream, "inputStream");
        return Okio.source(inputStream);
    }

    @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "path.sink(*options)", imports = {"okio.sink"}))
    @dza
    public final Sink sink(@dza java.nio.file.Path path, @dza OpenOption... openOptionArr) {
        t08.checkNotNullParameter(path, "path");
        t08.checkNotNullParameter(openOptionArr, "options");
        return Okio.sink(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
    }

    @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "path.source(*options)", imports = {"okio.source"}))
    @dza
    public final Source source(@dza java.nio.file.Path path, @dza OpenOption... openOptionArr) {
        t08.checkNotNullParameter(path, "path");
        t08.checkNotNullParameter(openOptionArr, "options");
        return Okio.source(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
    }

    @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "socket.sink()", imports = {"okio.sink"}))
    @dza
    public final Sink sink(@dza Socket socket) {
        t08.checkNotNullParameter(socket, "socket");
        return Okio.sink(socket);
    }

    @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "socket.source()", imports = {"okio.source"}))
    @dza
    public final Source source(@dza Socket socket) {
        t08.checkNotNullParameter(socket, "socket");
        return Okio.source(socket);
    }
}
