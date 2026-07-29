package defpackage;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class di5 {

    @dza
    public final File a;

    @dza
    public final List<File> b;

    /* JADX WARN: Multi-variable type inference failed */
    public di5(@dza File file, @dza List<? extends File> list) {
        t08.checkNotNullParameter(file, "root");
        t08.checkNotNullParameter(list, "segments");
        this.a = file;
        this.b = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ di5 copy$kotlin_stdlib$default(di5 di5Var, File file, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            file = di5Var.a;
        }
        if ((i & 2) != 0) {
            list = di5Var.b;
        }
        return di5Var.copy$kotlin_stdlib(file, list);
    }

    @dza
    public final File component1() {
        return this.a;
    }

    @dza
    public final List<File> component2() {
        return this.b;
    }

    @dza
    public final di5 copy$kotlin_stdlib(@dza File file, @dza List<? extends File> list) {
        t08.checkNotNullParameter(file, "root");
        t08.checkNotNullParameter(list, "segments");
        return new di5(file, list);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof di5)) {
            return false;
        }
        di5 di5Var = (di5) obj;
        return t08.areEqual(this.a, di5Var.a) && t08.areEqual(this.b, di5Var.b);
    }

    @dza
    public final File getRoot() {
        return this.a;
    }

    @dza
    public final String getRootName() {
        String path = this.a.getPath();
        t08.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    @dza
    public final List<File> getSegments() {
        return this.b;
    }

    public final int getSize() {
        return this.b.size();
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final boolean isRooted() {
        String path = this.a.getPath();
        t08.checkNotNullExpressionValue(path, "getPath(...)");
        return path.length() > 0;
    }

    @dza
    public final File subPath(int i, int i2) {
        if (i < 0 || i > i2 || i2 > getSize()) {
            throw new IllegalArgumentException();
        }
        List<File> listSubList = this.b.subList(i, i2);
        String str = File.separator;
        t08.checkNotNullExpressionValue(str, "separator");
        return new File(d92.joinToString$default(listSubList, str, null, null, 0, null, null, 62, null));
    }

    @dza
    public String toString() {
        return "FilePathComponents(root=" + this.a + ", segments=" + this.b + ')';
    }
}
