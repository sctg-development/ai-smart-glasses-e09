package okio;

import defpackage.cb8;
import defpackage.dza;
import defpackage.fb8;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.rz4;
import defpackage.t08;
import defpackage.wp7;
import defpackage.yfe;
import java.io.IOException;
import java.util.List;
import okio.internal.ResourceFileSystem;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystem.kt\nokio/FileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,165:1\n52#2,21:166\n52#2,21:187\n*S KotlinDebug\n*F\n+ 1 FileSystem.kt\nokio/FileSystem\n*L\n67#1:166,21\n81#1:187,21\n*E\n"})
public abstract class FileSystem {

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    @cb8
    public static final FileSystem RESOURCES;

    @dza
    @cb8
    public static final FileSystem SYSTEM;

    @dza
    @cb8
    public static final Path SYSTEM_TEMPORARY_DIRECTORY;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @lb8
        @fb8(name = "get")
        @dza
        public final FileSystem get(@dza java.nio.file.FileSystem fileSystem) {
            t08.checkNotNullParameter(fileSystem, "<this>");
            return new NioFileSystemWrappingFileSystem(fileSystem);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: -write$default, reason: not valid java name */
    public static /* synthetic */ Object m3762write$default(FileSystem fileSystem, Path path, boolean z, gm6 gm6Var, int i, Object obj) throws Throwable {
        Object objInvoke;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        t08.checkNotNullParameter(path, "file");
        t08.checkNotNullParameter(gm6Var, "writerAction");
        BufferedSink bufferedSinkBuffer = Okio.buffer(fileSystem.sink(path, z));
        Throwable th = null;
        try {
            objInvoke = gm6Var.invoke(bufferedSinkBuffer);
            wp7.finallyStart(1);
            if (bufferedSinkBuffer != null) {
                try {
                    bufferedSinkBuffer.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            wp7.finallyEnd(1);
        } catch (Throwable th3) {
            wp7.finallyStart(1);
            if (bufferedSinkBuffer != null) {
                try {
                    bufferedSinkBuffer.close();
                } catch (Throwable th4) {
                    rz4.addSuppressed(th3, th4);
                }
            }
            wp7.finallyEnd(1);
            objInvoke = null;
            th = th3;
        }
        if (th != null) {
            throw th;
        }
        t08.checkNotNull(objInvoke);
        return objInvoke;
    }

    static {
        FileSystem jvmSystemFileSystem;
        try {
            Class.forName("java.nio.file.Files");
            jvmSystemFileSystem = new NioSystemFileSystem();
        } catch (ClassNotFoundException unused) {
            jvmSystemFileSystem = new JvmSystemFileSystem();
        }
        SYSTEM = jvmSystemFileSystem;
        Path.Companion companion = Path.Companion;
        String property = System.getProperty("java.io.tmpdir");
        t08.checkNotNullExpressionValue(property, "getProperty(\"java.io.tmpdir\")");
        SYSTEM_TEMPORARY_DIRECTORY = Path.Companion.get$default(companion, property, false, 1, (Object) null);
        ClassLoader classLoader = ResourceFileSystem.class.getClassLoader();
        t08.checkNotNullExpressionValue(classLoader, "ResourceFileSystem::class.java.classLoader");
        RESOURCES = new ResourceFileSystem(classLoader, false);
    }

    public static /* synthetic */ Sink appendingSink$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appendingSink");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return fileSystem.appendingSink(path, z);
    }

    public static /* synthetic */ void createDirectories$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectories");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        fileSystem.createDirectories(path, z);
    }

    public static /* synthetic */ void createDirectory$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectory");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        fileSystem.createDirectory(path, z);
    }

    public static /* synthetic */ void delete$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        fileSystem.delete(path, z);
    }

    public static /* synthetic */ void deleteRecursively$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteRecursively");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        fileSystem.deleteRecursively(path, z);
    }

    @lb8
    @fb8(name = "get")
    @dza
    public static final FileSystem get(@dza java.nio.file.FileSystem fileSystem) {
        return Companion.get(fileSystem);
    }

    public static /* synthetic */ yfe listRecursively$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listRecursively");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return fileSystem.listRecursively(path, z);
    }

    public static /* synthetic */ FileHandle openReadWrite$default(FileSystem fileSystem, Path path, boolean z, boolean z2, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openReadWrite");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return fileSystem.openReadWrite(path, z, z2);
    }

    public static /* synthetic */ Sink sink$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return fileSystem.sink(path, z);
    }

    @fb8(name = "-read")
    /* JADX INFO: renamed from: -read, reason: not valid java name */
    public final <T> T m3763read(@dza Path path, @dza gm6<? super BufferedSource, ? extends T> gm6Var) throws Throwable {
        T tInvoke;
        t08.checkNotNullParameter(path, "file");
        t08.checkNotNullParameter(gm6Var, "readerAction");
        BufferedSource bufferedSourceBuffer = Okio.buffer(source(path));
        Throwable th = null;
        try {
            tInvoke = gm6Var.invoke(bufferedSourceBuffer);
            wp7.finallyStart(1);
            if (bufferedSourceBuffer != null) {
                try {
                    bufferedSourceBuffer.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            wp7.finallyEnd(1);
        } catch (Throwable th3) {
            wp7.finallyStart(1);
            if (bufferedSourceBuffer != null) {
                try {
                    bufferedSourceBuffer.close();
                } catch (Throwable th4) {
                    rz4.addSuppressed(th3, th4);
                }
            }
            wp7.finallyEnd(1);
            th = th3;
            tInvoke = null;
        }
        if (th != null) {
            throw th;
        }
        t08.checkNotNull(tInvoke);
        return tInvoke;
    }

    @fb8(name = "-write")
    /* JADX INFO: renamed from: -write, reason: not valid java name */
    public final <T> T m3764write(@dza Path path, boolean z, @dza gm6<? super BufferedSink, ? extends T> gm6Var) throws Throwable {
        T tInvoke;
        t08.checkNotNullParameter(path, "file");
        t08.checkNotNullParameter(gm6Var, "writerAction");
        BufferedSink bufferedSinkBuffer = Okio.buffer(sink(path, z));
        Throwable th = null;
        try {
            tInvoke = gm6Var.invoke(bufferedSinkBuffer);
            wp7.finallyStart(1);
            if (bufferedSinkBuffer != null) {
                try {
                    bufferedSinkBuffer.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            wp7.finallyEnd(1);
        } catch (Throwable th3) {
            wp7.finallyStart(1);
            if (bufferedSinkBuffer != null) {
                try {
                    bufferedSinkBuffer.close();
                } catch (Throwable th4) {
                    rz4.addSuppressed(th3, th4);
                }
            }
            wp7.finallyEnd(1);
            th = th3;
            tInvoke = null;
        }
        if (th != null) {
            throw th;
        }
        t08.checkNotNull(tInvoke);
        return tInvoke;
    }

    @dza
    public final Sink appendingSink(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "file");
        return appendingSink(path, false);
    }

    @dza
    public abstract Sink appendingSink(@dza Path path, boolean z) throws IOException;

    public abstract void atomicMove(@dza Path path, @dza Path path2) throws IOException;

    @dza
    public abstract Path canonicalize(@dza Path path) throws IOException;

    public void copy(@dza Path path, @dza Path path2) throws IOException {
        t08.checkNotNullParameter(path, "source");
        t08.checkNotNullParameter(path2, "target");
        okio.internal.FileSystem.commonCopy(this, path, path2);
    }

    public final void createDirectories(@dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "dir");
        okio.internal.FileSystem.commonCreateDirectories(this, path, z);
    }

    public final void createDirectory(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "dir");
        createDirectory(path, false);
    }

    public abstract void createDirectory(@dza Path path, boolean z) throws IOException;

    public abstract void createSymlink(@dza Path path, @dza Path path2) throws IOException;

    public final void delete(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "path");
        delete(path, false);
    }

    public abstract void delete(@dza Path path, boolean z) throws IOException;

    public void deleteRecursively(@dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "fileOrDirectory");
        okio.internal.FileSystem.commonDeleteRecursively(this, path, z);
    }

    public final boolean exists(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "path");
        return okio.internal.FileSystem.commonExists(this, path);
    }

    @dza
    public abstract List<Path> list(@dza Path path) throws IOException;

    @k1b
    public abstract List<Path> listOrNull(@dza Path path);

    @dza
    public yfe<Path> listRecursively(@dza Path path, boolean z) {
        t08.checkNotNullParameter(path, "dir");
        return okio.internal.FileSystem.commonListRecursively(this, path, z);
    }

    @dza
    public final FileMetadata metadata(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "path");
        return okio.internal.FileSystem.commonMetadata(this, path);
    }

    @k1b
    public abstract FileMetadata metadataOrNull(@dza Path path) throws IOException;

    @dza
    public abstract FileHandle openReadOnly(@dza Path path) throws IOException;

    @dza
    public final FileHandle openReadWrite(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "file");
        return openReadWrite(path, false, false);
    }

    @dza
    public abstract FileHandle openReadWrite(@dza Path path, boolean z, boolean z2) throws IOException;

    @dza
    public final Sink sink(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "file");
        return sink(path, false);
    }

    @dza
    public abstract Sink sink(@dza Path path, boolean z) throws IOException;

    @dza
    public abstract Source source(@dza Path path) throws IOException;

    public final void createDirectories(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "dir");
        createDirectories(path, false);
    }

    public final void deleteRecursively(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "fileOrDirectory");
        deleteRecursively(path, false);
    }

    @dza
    public final yfe<Path> listRecursively(@dza Path path) {
        t08.checkNotNullParameter(path, "dir");
        return listRecursively(path, false);
    }
}
