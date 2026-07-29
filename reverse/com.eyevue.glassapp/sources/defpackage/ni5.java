package defpackage;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class ni5 extends IOException {

    @dza
    public final File a;

    @k1b
    public final File b;

    @k1b
    public final String c;

    public /* synthetic */ ni5(File file, File file2, String str, int i, oo3 oo3Var) {
        this(file, (i & 2) != 0 ? null : file2, (i & 4) != 0 ? null : str);
    }

    @dza
    public final File getFile() {
        return this.a;
    }

    @k1b
    public final File getOther() {
        return this.b;
    }

    @k1b
    public final String getReason() {
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni5(@dza File file, @k1b File file2, @k1b String str) {
        super(oz4.constructMessage(file, file2, str));
        t08.checkNotNullParameter(file, "file");
        this.a = file;
        this.b = file2;
        this.c = str;
    }
}
