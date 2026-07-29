package defpackage;

import java.nio.file.FileSystemException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class hz4 {
    public final int a;
    public int b;

    @dza
    public final List<Exception> c;

    @k1b
    public Path d;

    public hz4() {
        this(0, 1, null);
    }

    public final void collect(@dza Exception exc) {
        t08.checkNotNullParameter(exc, "exception");
        this.b++;
        if (this.c.size() < this.a) {
            if (this.d != null) {
                Throwable thInitCause = new FileSystemException(String.valueOf(this.d)).initCause(exc);
                t08.checkNotNull(thInitCause, "null cannot be cast to non-null type java.nio.file.FileSystemException");
                exc = (FileSystemException) thInitCause;
            }
            this.c.add(exc);
        }
    }

    public final void enterEntry(@dza Path path) {
        t08.checkNotNullParameter(path, "name");
        Path path2 = this.d;
        this.d = path2 != null ? path2.resolve(path) : null;
    }

    public final void exitEntry(@dza Path path) {
        t08.checkNotNullParameter(path, "name");
        Path path2 = this.d;
        if (!t08.areEqual(path, path2 != null ? path2.getFileName() : null)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Path path3 = this.d;
        this.d = path3 != null ? path3.getParent() : null;
    }

    @dza
    public final List<Exception> getCollectedExceptions() {
        return this.c;
    }

    @k1b
    public final Path getPath() {
        return this.d;
    }

    public final int getTotalExceptions() {
        return this.b;
    }

    public final void setPath(@k1b Path path) {
        this.d = path;
    }

    public hz4(int i) {
        this.a = i;
        this.c = new ArrayList();
    }

    public /* synthetic */ hz4(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 64 : i);
    }
}
