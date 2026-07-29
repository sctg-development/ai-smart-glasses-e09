package okio;

import defpackage.dza;
import defpackage.fb8;
import defpackage.gb8;
import defpackage.gm6;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.OpenOption;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes7.dex */
public final class Okio {
    @dza
    public static final Sink appendingSink(@dza File file) throws FileNotFoundException {
        return Okio__JvmOkioKt.appendingSink(file);
    }

    @dza
    public static final FileSystem asResourceFileSystem(@dza ClassLoader classLoader) {
        return Okio__JvmOkioKt.asResourceFileSystem(classLoader);
    }

    @fb8(name = "blackhole")
    @dza
    public static final Sink blackhole() {
        return Okio__OkioKt.blackhole();
    }

    @dza
    public static final BufferedSink buffer(@dza Sink sink) {
        return Okio__OkioKt.buffer(sink);
    }

    @dza
    public static final CipherSink cipherSink(@dza Sink sink, @dza Cipher cipher) {
        return Okio__JvmOkioKt.cipherSink(sink, cipher);
    }

    @dza
    public static final CipherSource cipherSource(@dza Source source, @dza Cipher cipher) {
        return Okio__JvmOkioKt.cipherSource(source, cipher);
    }

    @dza
    public static final HashingSink hashingSink(@dza Sink sink, @dza MessageDigest messageDigest) {
        return Okio__JvmOkioKt.hashingSink(sink, messageDigest);
    }

    @dza
    public static final HashingSource hashingSource(@dza Source source, @dza MessageDigest messageDigest) {
        return Okio__JvmOkioKt.hashingSource(source, messageDigest);
    }

    public static final boolean isAndroidGetsocknameError(@dza AssertionError assertionError) {
        return Okio__JvmOkioKt.isAndroidGetsocknameError(assertionError);
    }

    @dza
    public static final FileSystem openZip(@dza FileSystem fileSystem, @dza Path path) throws IOException {
        return Okio__JvmOkioKt.openZip(fileSystem, path);
    }

    @gb8
    @dza
    public static final Sink sink(@dza File file) throws FileNotFoundException {
        return Okio__JvmOkioKt.sink(file);
    }

    @dza
    public static final Source source(@dza File file) throws FileNotFoundException {
        return Okio__JvmOkioKt.source(file);
    }

    public static final <T extends Closeable, R> R use(T t, @dza gm6<? super T, ? extends R> gm6Var) {
        return (R) Okio__OkioKt.use(t, gm6Var);
    }

    @dza
    public static final BufferedSource buffer(@dza Source source) {
        return Okio__OkioKt.buffer(source);
    }

    @dza
    public static final HashingSink hashingSink(@dza Sink sink, @dza Mac mac) {
        return Okio__JvmOkioKt.hashingSink(sink, mac);
    }

    @dza
    public static final HashingSource hashingSource(@dza Source source, @dza Mac mac) {
        return Okio__JvmOkioKt.hashingSource(source, mac);
    }

    @gb8
    @dza
    public static final Sink sink(@dza File file, boolean z) throws FileNotFoundException {
        return Okio__JvmOkioKt.sink(file, z);
    }

    @dza
    public static final Source source(@dza InputStream inputStream) {
        return Okio__JvmOkioKt.source(inputStream);
    }

    @dza
    public static final Sink sink(@dza OutputStream outputStream) {
        return Okio__JvmOkioKt.sink(outputStream);
    }

    @dza
    public static final Source source(@dza Socket socket) throws IOException {
        return Okio__JvmOkioKt.source(socket);
    }

    @dza
    public static final Sink sink(@dza Socket socket) throws IOException {
        return Okio__JvmOkioKt.sink(socket);
    }

    @dza
    public static final Source source(@dza java.nio.file.Path path, @dza OpenOption... openOptionArr) throws IOException {
        return Okio__JvmOkioKt.source(path, openOptionArr);
    }

    @dza
    public static final Sink sink(@dza java.nio.file.Path path, @dza OpenOption... openOptionArr) throws IOException {
        return Okio__JvmOkioKt.sink(path, openOptionArr);
    }
}
