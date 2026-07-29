package okio;

import defpackage.dza;
import defpackage.gb8;
import defpackage.t08;
import defpackage.zlf;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import okio.internal.ResourceFileSystem;
import okio.internal.ZipFilesKt;

/* JADX INFO: loaded from: classes7.dex */
final /* synthetic */ class Okio__JvmOkioKt {
    private static final Logger logger = Logger.getLogger("okio.Okio");

    @dza
    public static final Sink appendingSink(@dza File file) throws FileNotFoundException {
        t08.checkNotNullParameter(file, "<this>");
        return Okio.sink(new FileOutputStream(file, true));
    }

    @dza
    public static final FileSystem asResourceFileSystem(@dza ClassLoader classLoader) {
        t08.checkNotNullParameter(classLoader, "<this>");
        return new ResourceFileSystem(classLoader, true);
    }

    @dza
    public static final CipherSink cipherSink(@dza Sink sink, @dza Cipher cipher) {
        t08.checkNotNullParameter(sink, "<this>");
        t08.checkNotNullParameter(cipher, "cipher");
        return new CipherSink(Okio.buffer(sink), cipher);
    }

    @dza
    public static final CipherSource cipherSource(@dza Source source, @dza Cipher cipher) {
        t08.checkNotNullParameter(source, "<this>");
        t08.checkNotNullParameter(cipher, "cipher");
        return new CipherSource(Okio.buffer(source), cipher);
    }

    @dza
    public static final HashingSink hashingSink(@dza Sink sink, @dza Mac mac) {
        t08.checkNotNullParameter(sink, "<this>");
        t08.checkNotNullParameter(mac, "mac");
        return new HashingSink(sink, mac);
    }

    @dza
    public static final HashingSource hashingSource(@dza Source source, @dza Mac mac) {
        t08.checkNotNullParameter(source, "<this>");
        t08.checkNotNullParameter(mac, "mac");
        return new HashingSource(source, mac);
    }

    public static final boolean isAndroidGetsocknameError(@dza AssertionError assertionError) {
        t08.checkNotNullParameter(assertionError, "<this>");
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? zlf.contains$default((CharSequence) message, (CharSequence) "getsockname failed", false, 2, (Object) null) : false;
    }

    @dza
    public static final FileSystem openZip(@dza FileSystem fileSystem, @dza Path path) throws IOException {
        t08.checkNotNullParameter(fileSystem, "<this>");
        t08.checkNotNullParameter(path, "zipPath");
        return ZipFilesKt.openZip$default(path, fileSystem, null, 4, null);
    }

    @gb8
    @dza
    public static final Sink sink(@dza File file) throws FileNotFoundException {
        t08.checkNotNullParameter(file, "<this>");
        return sink$default(file, false, 1, null);
    }

    public static /* synthetic */ Sink sink$default(File file, boolean z, int i, Object obj) throws FileNotFoundException {
        if ((i & 1) != 0) {
            z = false;
        }
        return Okio.sink(file, z);
    }

    @dza
    public static final Source source(@dza InputStream inputStream) {
        t08.checkNotNullParameter(inputStream, "<this>");
        return new InputStreamSource(inputStream, new Timeout());
    }

    @dza
    public static final HashingSink hashingSink(@dza Sink sink, @dza MessageDigest messageDigest) {
        t08.checkNotNullParameter(sink, "<this>");
        t08.checkNotNullParameter(messageDigest, "digest");
        return new HashingSink(sink, messageDigest);
    }

    @dza
    public static final HashingSource hashingSource(@dza Source source, @dza MessageDigest messageDigest) {
        t08.checkNotNullParameter(source, "<this>");
        t08.checkNotNullParameter(messageDigest, "digest");
        return new HashingSource(source, messageDigest);
    }

    @dza
    public static final Sink sink(@dza OutputStream outputStream) {
        t08.checkNotNullParameter(outputStream, "<this>");
        return new OutputStreamSink(outputStream, new Timeout());
    }

    @dza
    public static final Source source(@dza Socket socket) throws IOException {
        t08.checkNotNullParameter(socket, "<this>");
        SocketAsyncTimeout socketAsyncTimeout = new SocketAsyncTimeout(socket);
        InputStream inputStream = socket.getInputStream();
        t08.checkNotNullExpressionValue(inputStream, "getInputStream()");
        return socketAsyncTimeout.source(new InputStreamSource(inputStream, socketAsyncTimeout));
    }

    @dza
    public static final Sink sink(@dza Socket socket) throws IOException {
        t08.checkNotNullParameter(socket, "<this>");
        SocketAsyncTimeout socketAsyncTimeout = new SocketAsyncTimeout(socket);
        OutputStream outputStream = socket.getOutputStream();
        t08.checkNotNullExpressionValue(outputStream, "getOutputStream()");
        return socketAsyncTimeout.sink(new OutputStreamSink(outputStream, socketAsyncTimeout));
    }

    @dza
    public static final Source source(@dza File file) throws FileNotFoundException {
        t08.checkNotNullParameter(file, "<this>");
        return new InputStreamSource(new FileInputStream(file), Timeout.NONE);
    }

    @gb8
    @dza
    public static final Sink sink(@dza File file, boolean z) throws FileNotFoundException {
        t08.checkNotNullParameter(file, "<this>");
        return Okio.sink(new FileOutputStream(file, z));
    }

    @dza
    public static final Source source(@dza java.nio.file.Path path, @dza OpenOption... openOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(openOptionArr, "options");
        InputStream inputStreamNewInputStream = Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        t08.checkNotNullExpressionValue(inputStreamNewInputStream, "newInputStream(this, *options)");
        return Okio.source(inputStreamNewInputStream);
    }

    @dza
    public static final Sink sink(@dza java.nio.file.Path path, @dza OpenOption... openOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(openOptionArr, "options");
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        t08.checkNotNullExpressionValue(outputStreamNewOutputStream, "newOutputStream(this, *options)");
        return Okio.sink(outputStreamNewOutputStream);
    }
}
