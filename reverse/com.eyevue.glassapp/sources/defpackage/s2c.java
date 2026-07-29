package defpackage;

import java.nio.file.Path;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class s2c {

    @dza
    public final Path a;

    @k1b
    public final Object b;

    @k1b
    public final s2c c;

    @k1b
    public Iterator<s2c> d;

    public s2c(@dza Path path, @k1b Object obj, @k1b s2c s2cVar) {
        t08.checkNotNullParameter(path, "path");
        this.a = path;
        this.b = obj;
        this.c = s2cVar;
    }

    @k1b
    public final Iterator<s2c> getContentIterator() {
        return this.d;
    }

    @k1b
    public final Object getKey() {
        return this.b;
    }

    @k1b
    public final s2c getParent() {
        return this.c;
    }

    @dza
    public final Path getPath() {
        return this.a;
    }

    public final void setContentIterator(@k1b Iterator<s2c> it) {
        this.d = it;
    }
}
