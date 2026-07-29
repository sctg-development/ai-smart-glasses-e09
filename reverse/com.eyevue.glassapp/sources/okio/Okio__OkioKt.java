package okio;

import defpackage.dza;
import defpackage.fb8;
import defpackage.gm6;
import defpackage.rz4;
import defpackage.t08;
import defpackage.wp7;
import java.io.Closeable;

/* JADX INFO: loaded from: classes7.dex */
final /* synthetic */ class Okio__OkioKt {
    @fb8(name = "blackhole")
    @dza
    public static final Sink blackhole() {
        return new BlackholeSink();
    }

    @dza
    public static final BufferedSource buffer(@dza Source source) {
        t08.checkNotNullParameter(source, "<this>");
        return new RealBufferedSource(source);
    }

    public static final <T extends Closeable, R> R use(T t, @dza gm6<? super T, ? extends R> gm6Var) throws Throwable {
        R rInvoke;
        t08.checkNotNullParameter(gm6Var, "block");
        Throwable th = null;
        try {
            rInvoke = gm6Var.invoke(t);
            wp7.finallyStart(1);
            if (t != null) {
                try {
                    t.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            wp7.finallyEnd(1);
        } catch (Throwable th3) {
            wp7.finallyStart(1);
            if (t != null) {
                try {
                    t.close();
                } catch (Throwable th4) {
                    rz4.addSuppressed(th3, th4);
                }
            }
            wp7.finallyEnd(1);
            th = th3;
            rInvoke = null;
        }
        if (th != null) {
            throw th;
        }
        t08.checkNotNull(rInvoke);
        return rInvoke;
    }

    @dza
    public static final BufferedSink buffer(@dza Sink sink) {
        t08.checkNotNullParameter(sink, "<this>");
        return new RealBufferedSink(sink);
    }
}
