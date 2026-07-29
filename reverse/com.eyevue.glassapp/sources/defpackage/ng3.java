package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class ng3 extends IOException {

    @f4h
    @Deprecated
    public static final int b = 2008;
    public final int a;

    @f4h
    public ng3(int i) {
        this.a = i;
    }

    @f4h
    public static boolean isCausedByPositionOutOfRange(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof ng3) && ((ng3) cause).a == 2008) {
                return true;
            }
        }
        return false;
    }

    @f4h
    public ng3(@l1b Throwable th, int i) {
        super(th);
        this.a = i;
    }

    @f4h
    public ng3(@l1b String str, int i) {
        super(str);
        this.a = i;
    }

    @f4h
    public ng3(@l1b String str, @l1b Throwable th, int i) {
        super(str, th);
        this.a = i;
    }
}
