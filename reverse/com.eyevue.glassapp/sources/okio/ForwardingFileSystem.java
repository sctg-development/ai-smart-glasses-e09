package okio;

import defpackage.ah8;
import defpackage.dza;
import defpackage.fb8;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.p9f;
import defpackage.sdd;
import defpackage.t08;
import defpackage.uq9;
import defpackage.x82;
import defpackage.xge;
import defpackage.yfe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nForwardingFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForwardingFileSystem.kt\nokio/ForwardingFileSystem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,243:1\n1620#2,3:244\n1620#2,3:247\n*S KotlinDebug\n*F\n+ 1 ForwardingFileSystem.kt\nokio/ForwardingFileSystem\n*L\n166#1:244,3\n174#1:247,3\n*E\n"})
public abstract class ForwardingFileSystem extends FileSystem {

    @dza
    private final FileSystem delegate;

    /* JADX INFO: renamed from: okio.ForwardingFileSystem$listRecursively$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ah8 implements gm6<Path, Path> {
        public AnonymousClass1() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Path invoke(@dza Path path) {
            t08.checkNotNullParameter(path, "it");
            return ForwardingFileSystem.this.onPathResult(path, "listRecursively");
        }
    }

    public ForwardingFileSystem(@dza FileSystem fileSystem) {
        t08.checkNotNullParameter(fileSystem, "delegate");
        this.delegate = fileSystem;
    }

    @Override // okio.FileSystem
    @dza
    public Sink appendingSink(@dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "file");
        return this.delegate.appendingSink(onPathParameter(path, "appendingSink", "file"), z);
    }

    @Override // okio.FileSystem
    public void atomicMove(@dza Path path, @dza Path path2) throws IOException {
        t08.checkNotNullParameter(path, "source");
        t08.checkNotNullParameter(path2, "target");
        this.delegate.atomicMove(onPathParameter(path, "atomicMove", "source"), onPathParameter(path2, "atomicMove", "target"));
    }

    @Override // okio.FileSystem
    @dza
    public Path canonicalize(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "path");
        return onPathResult(this.delegate.canonicalize(onPathParameter(path, "canonicalize", "path")), "canonicalize");
    }

    @Override // okio.FileSystem
    public void createDirectory(@dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "dir");
        this.delegate.createDirectory(onPathParameter(path, "createDirectory", "dir"), z);
    }

    @Override // okio.FileSystem
    public void createSymlink(@dza Path path, @dza Path path2) throws IOException {
        t08.checkNotNullParameter(path, "source");
        t08.checkNotNullParameter(path2, "target");
        this.delegate.createSymlink(onPathParameter(path, "createSymlink", "source"), onPathParameter(path2, "createSymlink", "target"));
    }

    @fb8(name = "delegate")
    @dza
    public final FileSystem delegate() {
        return this.delegate;
    }

    @Override // okio.FileSystem
    public void delete(@dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "path");
        this.delegate.delete(onPathParameter(path, "delete", "path"), z);
    }

    @Override // okio.FileSystem
    @dza
    public List<Path> list(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "dir");
        List<Path> list = this.delegate.list(onPathParameter(path, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(onPathResult((Path) it.next(), "list"));
        }
        x82.sort(arrayList);
        return arrayList;
    }

    @Override // okio.FileSystem
    @k1b
    public List<Path> listOrNull(@dza Path path) {
        t08.checkNotNullParameter(path, "dir");
        List<Path> listListOrNull = this.delegate.listOrNull(onPathParameter(path, "listOrNull", "dir"));
        if (listListOrNull == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listListOrNull.iterator();
        while (it.hasNext()) {
            arrayList.add(onPathResult((Path) it.next(), "listOrNull"));
        }
        x82.sort(arrayList);
        return arrayList;
    }

    @Override // okio.FileSystem
    @dza
    public yfe<Path> listRecursively(@dza Path path, boolean z) {
        t08.checkNotNullParameter(path, "dir");
        return xge.map(this.delegate.listRecursively(onPathParameter(path, "listRecursively", "dir"), z), new AnonymousClass1());
    }

    @Override // okio.FileSystem
    @k1b
    public FileMetadata metadataOrNull(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "path");
        FileMetadata fileMetadataMetadataOrNull = this.delegate.metadataOrNull(onPathParameter(path, "metadataOrNull", "path"));
        if (fileMetadataMetadataOrNull == null) {
            return null;
        }
        return fileMetadataMetadataOrNull.getSymlinkTarget() == null ? fileMetadataMetadataOrNull : fileMetadataMetadataOrNull.copy((uq9.B1 & 1) != 0 ? fileMetadataMetadataOrNull.isRegularFile : false, (uq9.B1 & 2) != 0 ? fileMetadataMetadataOrNull.isDirectory : false, (uq9.B1 & 4) != 0 ? fileMetadataMetadataOrNull.symlinkTarget : onPathResult(fileMetadataMetadataOrNull.getSymlinkTarget(), "metadataOrNull"), (uq9.B1 & 8) != 0 ? fileMetadataMetadataOrNull.size : null, (uq9.B1 & 16) != 0 ? fileMetadataMetadataOrNull.createdAtMillis : null, (uq9.B1 & 32) != 0 ? fileMetadataMetadataOrNull.lastModifiedAtMillis : null, (uq9.B1 & 64) != 0 ? fileMetadataMetadataOrNull.lastAccessedAtMillis : null, (uq9.B1 & 128) != 0 ? fileMetadataMetadataOrNull.extras : null);
    }

    @dza
    public Path onPathParameter(@dza Path path, @dza String str, @dza String str2) {
        t08.checkNotNullParameter(path, "path");
        t08.checkNotNullParameter(str, "functionName");
        t08.checkNotNullParameter(str2, "parameterName");
        return path;
    }

    @dza
    public Path onPathResult(@dza Path path, @dza String str) {
        t08.checkNotNullParameter(path, "path");
        t08.checkNotNullParameter(str, "functionName");
        return path;
    }

    @Override // okio.FileSystem
    @dza
    public FileHandle openReadOnly(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "file");
        return this.delegate.openReadOnly(onPathParameter(path, "openReadOnly", "file"));
    }

    @Override // okio.FileSystem
    @dza
    public FileHandle openReadWrite(@dza Path path, boolean z, boolean z2) throws IOException {
        t08.checkNotNullParameter(path, "file");
        return this.delegate.openReadWrite(onPathParameter(path, "openReadWrite", "file"), z, z2);
    }

    @Override // okio.FileSystem
    @dza
    public Sink sink(@dza Path path, boolean z) throws IOException {
        t08.checkNotNullParameter(path, "file");
        return this.delegate.sink(onPathParameter(path, "sink", "file"), z);
    }

    @Override // okio.FileSystem
    @dza
    public Source source(@dza Path path) throws IOException {
        t08.checkNotNullParameter(path, "file");
        return this.delegate.source(onPathParameter(path, "source", "file"));
    }

    @dza
    public String toString() {
        return sdd.getOrCreateKotlinClass(getClass()).getSimpleName() + '(' + this.delegate + ')';
    }
}
