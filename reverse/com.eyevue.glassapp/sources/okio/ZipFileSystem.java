package okio;

import defpackage.d92;
import defpackage.dza;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.rc4;
import defpackage.rz4;
import defpackage.t08;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import okio.internal.FixedLengthSource;
import okio.internal.ZipEntry;
import okio.internal.ZipFilesKt;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nZipFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipFileSystem.kt\nokio/ZipFileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,174:1\n52#2,21:175\n52#2,21:196\n*S KotlinDebug\n*F\n+ 1 ZipFileSystem.kt\nokio/ZipFileSystem\n*L\n102#1:175,21\n131#1:196,21\n*E\n"})
public final class ZipFileSystem extends FileSystem {

    @dza
    private static final Companion Companion = new Companion(null);

    @dza
    @Deprecated
    private static final Path ROOT = Path.Companion.get$default(Path.Companion, rc4.b, false, 1, (Object) null);

    @k1b
    private final String comment;

    @dza
    private final Map<Path, ZipEntry> entries;

    @dza
    private final FileSystem fileSystem;

    @dza
    private final Path zipPath;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @dza
        public final Path getROOT() {
            return ZipFileSystem.ROOT;
        }

        private Companion() {
        }
    }

    public ZipFileSystem(@dza Path path, @dza FileSystem fileSystem, @dza Map<Path, ZipEntry> map, @k1b String str) {
        t08.checkNotNullParameter(path, "zipPath");
        t08.checkNotNullParameter(fileSystem, "fileSystem");
        t08.checkNotNullParameter(map, "entries");
        this.zipPath = path;
        this.fileSystem = fileSystem;
        this.entries = map;
        this.comment = str;
    }

    private final Path canonicalizeInternal(Path path) {
        return ROOT.resolve(path, true);
    }

    @Override // okio.FileSystem
    @dza
    public Sink appendingSink(@dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public void atomicMove(@dza Path path, @dza Path path2) throws IOException {
        t08.checkNotNullParameter(path, "source");
        t08.checkNotNullParameter(path2, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    @dza
    public Path canonicalize(@dza Path path) throws FileNotFoundException {
        t08.checkNotNullParameter(path, "path");
        Path pathCanonicalizeInternal = canonicalizeInternal(path);
        if (this.entries.containsKey(pathCanonicalizeInternal)) {
            return pathCanonicalizeInternal;
        }
        throw new FileNotFoundException(String.valueOf(path));
    }

    @Override // okio.FileSystem
    public void createDirectory(@dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public void createSymlink(@dza Path path, @dza Path path2) throws IOException {
        t08.checkNotNullParameter(path, "source");
        t08.checkNotNullParameter(path2, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    public void delete(@dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    @dza
    public List<Path> list(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "dir");
        List<Path> list = list(path, true);
        t08.checkNotNull(list);
        return list;
    }

    @Override // okio.FileSystem
    @k1b
    public List<Path> listOrNull(@dza Path path) {
        t08.checkNotNullParameter(path, "dir");
        return list(path, false);
    }

    @Override // okio.FileSystem
    @k1b
    public FileMetadata metadataOrNull(@dza Path path) throws Throwable {
        BufferedSource bufferedSourceBuffer;
        t08.checkNotNullParameter(path, "path");
        ZipEntry zipEntry = this.entries.get(canonicalizeInternal(path));
        Throwable th = null;
        if (zipEntry == null) {
            return null;
        }
        FileMetadata fileMetadata = new FileMetadata(!zipEntry.isDirectory(), zipEntry.isDirectory(), null, zipEntry.isDirectory() ? null : Long.valueOf(zipEntry.getSize()), null, zipEntry.getLastModifiedAtMillis(), null, null, 128, null);
        if (zipEntry.getOffset() == -1) {
            return fileMetadata;
        }
        FileHandle fileHandleOpenReadOnly = this.fileSystem.openReadOnly(this.zipPath);
        try {
            bufferedSourceBuffer = Okio.buffer(fileHandleOpenReadOnly.source(zipEntry.getOffset()));
            if (fileHandleOpenReadOnly != null) {
                try {
                    fileHandleOpenReadOnly.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (fileHandleOpenReadOnly != null) {
                try {
                    fileHandleOpenReadOnly.close();
                } catch (Throwable th4) {
                    rz4.addSuppressed(th3, th4);
                }
            }
            th = th3;
            bufferedSourceBuffer = null;
        }
        if (th != null) {
            throw th;
        }
        t08.checkNotNull(bufferedSourceBuffer);
        return ZipFilesKt.readLocalHeader(bufferedSourceBuffer, fileMetadata);
    }

    @Override // okio.FileSystem
    @dza
    public FileHandle openReadOnly(@dza Path path) {
        t08.checkNotNullParameter(path, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // okio.FileSystem
    @dza
    public FileHandle openReadWrite(@dza Path path, boolean z, boolean z2) throws IOException {
        t08.checkNotNullParameter(path, "file");
        throw new IOException("zip entries are not writable");
    }

    @Override // okio.FileSystem
    @dza
    public Sink sink(@dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.FileSystem
    @dza
    public Source source(@dza Path path) throws Throwable {
        BufferedSource bufferedSourceBuffer;
        t08.checkNotNullParameter(path, "file");
        ZipEntry zipEntry = this.entries.get(canonicalizeInternal(path));
        if (zipEntry == null) {
            throw new FileNotFoundException("no such file: " + path);
        }
        FileHandle fileHandleOpenReadOnly = this.fileSystem.openReadOnly(this.zipPath);
        Throwable th = null;
        try {
            bufferedSourceBuffer = Okio.buffer(fileHandleOpenReadOnly.source(zipEntry.getOffset()));
            if (fileHandleOpenReadOnly != null) {
                try {
                    fileHandleOpenReadOnly.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (fileHandleOpenReadOnly != null) {
                try {
                    fileHandleOpenReadOnly.close();
                } catch (Throwable th4) {
                    rz4.addSuppressed(th3, th4);
                }
            }
            bufferedSourceBuffer = null;
            th = th3;
        }
        if (th != null) {
            throw th;
        }
        t08.checkNotNull(bufferedSourceBuffer);
        ZipFilesKt.skipLocalHeader(bufferedSourceBuffer);
        return zipEntry.getCompressionMethod() == 0 ? new FixedLengthSource(bufferedSourceBuffer, zipEntry.getSize(), true) : new FixedLengthSource(new InflaterSource(new FixedLengthSource(bufferedSourceBuffer, zipEntry.getCompressedSize(), true), new Inflater(true)), zipEntry.getSize(), false);
    }

    private final List<Path> list(Path path, boolean z) throws IOException {
        ZipEntry zipEntry = this.entries.get(canonicalizeInternal(path));
        if (zipEntry != null) {
            return d92.toList(zipEntry.getChildren());
        }
        if (!z) {
            return null;
        }
        throw new IOException("not a directory: " + path);
    }
}
