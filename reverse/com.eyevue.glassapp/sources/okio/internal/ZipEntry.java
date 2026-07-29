package okio.internal;

import defpackage.dza;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.t08;
import java.util.ArrayList;
import java.util.List;
import okio.Path;

/* JADX INFO: loaded from: classes7.dex */
public final class ZipEntry {

    @dza
    private final Path canonicalPath;

    @dza
    private final List<Path> children;

    @dza
    private final String comment;
    private final long compressedSize;
    private final int compressionMethod;
    private final long crc;
    private final boolean isDirectory;

    @k1b
    private final Long lastModifiedAtMillis;
    private final long offset;
    private final long size;

    public ZipEntry(@dza Path path, boolean z, @dza String str, long j, long j2, long j3, int i, @k1b Long l, long j4) {
        t08.checkNotNullParameter(path, "canonicalPath");
        t08.checkNotNullParameter(str, "comment");
        this.canonicalPath = path;
        this.isDirectory = z;
        this.comment = str;
        this.crc = j;
        this.compressedSize = j2;
        this.size = j3;
        this.compressionMethod = i;
        this.lastModifiedAtMillis = l;
        this.offset = j4;
        this.children = new ArrayList();
    }

    @dza
    public final Path getCanonicalPath() {
        return this.canonicalPath;
    }

    @dza
    public final List<Path> getChildren() {
        return this.children;
    }

    @dza
    public final String getComment() {
        return this.comment;
    }

    public final long getCompressedSize() {
        return this.compressedSize;
    }

    public final int getCompressionMethod() {
        return this.compressionMethod;
    }

    public final long getCrc() {
        return this.crc;
    }

    @k1b
    public final Long getLastModifiedAtMillis() {
        return this.lastModifiedAtMillis;
    }

    public final long getOffset() {
        return this.offset;
    }

    public final long getSize() {
        return this.size;
    }

    public final boolean isDirectory() {
        return this.isDirectory;
    }

    public /* synthetic */ ZipEntry(Path path, boolean z, String str, long j, long j2, long j3, int i, Long l, long j4, int i2, oo3 oo3Var) {
        this(path, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? -1L : j, (i2 & 16) != 0 ? -1L : j2, (i2 & 32) != 0 ? -1L : j3, (i2 & 64) != 0 ? -1 : i, (i2 & 128) != 0 ? null : l, (i2 & 256) == 0 ? j4 : -1L);
    }
}
