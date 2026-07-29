package okio;

import defpackage.dm6;
import defpackage.dza;
import defpackage.t08;
import defpackage.tu1;
import defpackage.wp7;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes7.dex */
public final class _JvmPlatformKt {
    @dza
    public static final byte[] asUtf8ToByteArray(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(tu1.b);
        t08.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @dza
    public static final ReentrantLock newLock() {
        return new ReentrantLock();
    }

    @dza
    public static final String toUtf8String(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return new String(bArr, tu1.b);
    }

    public static final <T> T withLock(@dza ReentrantLock reentrantLock, @dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(reentrantLock, "<this>");
        t08.checkNotNullParameter(dm6Var, "action");
        reentrantLock.lock();
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            reentrantLock.unlock();
            wp7.finallyEnd(1);
        }
    }
}
