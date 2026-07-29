package defpackage;

import java.nio.file.FileSystemException;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes7.dex */
public final class jf7 extends FileSystemException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf7(@dza Path path, @k1b Path path2, @k1b String str) {
        super(path.toString(), path2 != null ? path2.toString() : null, str);
        t08.checkNotNullParameter(path, "file");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jf7(@dza Path path) {
        this(path, null, null);
        t08.checkNotNullParameter(path, "file");
    }
}
