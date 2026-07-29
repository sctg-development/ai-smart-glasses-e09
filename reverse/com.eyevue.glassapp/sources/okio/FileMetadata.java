package okio;

import defpackage.d92;
import defpackage.dza;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.pg9;
import defpackage.t08;
import defpackage.wb8;
import defpackage.wja;
import defpackage.xb8;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class FileMetadata {

    @k1b
    private final Long createdAtMillis;

    @dza
    private final Map<wb8<?>, Object> extras;
    private final boolean isDirectory;
    private final boolean isRegularFile;

    @k1b
    private final Long lastAccessedAtMillis;

    @k1b
    private final Long lastModifiedAtMillis;

    @k1b
    private final Long size;

    @k1b
    private final Path symlinkTarget;

    public FileMetadata() {
        this(false, false, null, null, null, null, null, null, 255, null);
    }

    @dza
    public final FileMetadata copy(boolean z, boolean z2, @k1b Path path, @k1b Long l, @k1b Long l2, @k1b Long l3, @k1b Long l4, @dza Map<wb8<?>, ? extends Object> map) {
        t08.checkNotNullParameter(map, "extras");
        return new FileMetadata(z, z2, path, l, l2, l3, l4, map);
    }

    @k1b
    public final <T> T extra(@dza wb8<? extends T> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "type");
        Object obj = this.extras.get(wb8Var);
        if (obj == null) {
            return null;
        }
        return (T) xb8.cast(wb8Var, obj);
    }

    @k1b
    public final Long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    @dza
    public final Map<wb8<?>, Object> getExtras() {
        return this.extras;
    }

    @k1b
    public final Long getLastAccessedAtMillis() {
        return this.lastAccessedAtMillis;
    }

    @k1b
    public final Long getLastModifiedAtMillis() {
        return this.lastModifiedAtMillis;
    }

    @k1b
    public final Long getSize() {
        return this.size;
    }

    @k1b
    public final Path getSymlinkTarget() {
        return this.symlinkTarget;
    }

    public final boolean isDirectory() {
        return this.isDirectory;
    }

    public final boolean isRegularFile() {
        return this.isRegularFile;
    }

    @dza
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.isRegularFile) {
            arrayList.add("isRegularFile");
        }
        if (this.isDirectory) {
            arrayList.add("isDirectory");
        }
        if (this.size != null) {
            arrayList.add("byteCount=" + this.size);
        }
        if (this.createdAtMillis != null) {
            arrayList.add("createdAt=" + this.createdAtMillis);
        }
        if (this.lastModifiedAtMillis != null) {
            arrayList.add("lastModifiedAt=" + this.lastModifiedAtMillis);
        }
        if (this.lastAccessedAtMillis != null) {
            arrayList.add("lastAccessedAt=" + this.lastAccessedAtMillis);
        }
        if (!this.extras.isEmpty()) {
            arrayList.add("extras=" + this.extras);
        }
        return d92.joinToString$default(arrayList, ", ", "FileMetadata(", wja.d, 0, null, null, 56, null);
    }

    public FileMetadata(boolean z, boolean z2, @k1b Path path, @k1b Long l, @k1b Long l2, @k1b Long l3, @k1b Long l4, @dza Map<wb8<?>, ? extends Object> map) {
        t08.checkNotNullParameter(map, "extras");
        this.isRegularFile = z;
        this.isDirectory = z2;
        this.symlinkTarget = path;
        this.size = l;
        this.createdAtMillis = l2;
        this.lastModifiedAtMillis = l3;
        this.lastAccessedAtMillis = l4;
        this.extras = pg9.toMap(map);
    }

    public /* synthetic */ FileMetadata(boolean z, boolean z2, Path path, Long l, Long l2, Long l3, Long l4, Map map, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? false : z, (i & 2) == 0 ? z2 : false, (i & 4) != 0 ? null : path, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : l2, (i & 32) != 0 ? null : l3, (i & 64) == 0 ? l4 : null, (i & 128) != 0 ? pg9.emptyMap() : map);
    }
}
