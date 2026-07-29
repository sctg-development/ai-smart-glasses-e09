package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class jb7 extends IOException {
    public static final int b = -1;
    private static final long serialVersionUID = 1;
    public final int a;

    public jb7(int i) {
        this("Http request failed", i);
    }

    public int getStatusCode() {
        return this.a;
    }

    @Deprecated
    public jb7(String str) {
        this(str, -1);
    }

    public jb7(String str, int i) {
        this(str, i, null);
    }

    public jb7(String str, int i, @l1b Throwable th) {
        super(str + ", status code: " + i, th);
        this.a = i;
    }
}
