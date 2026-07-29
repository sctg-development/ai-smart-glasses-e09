package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public final class jh5 extends ni5 {
    public /* synthetic */ jh5(File file, File file2, String str, int i, oo3 oo3Var) {
        this(file, (i & 2) != 0 ? null : file2, (i & 4) != 0 ? null : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh5(@dza File file, @k1b File file2, @k1b String str) {
        super(file, file2, str);
        t08.checkNotNullParameter(file, "file");
    }
}
