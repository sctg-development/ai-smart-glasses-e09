package defpackage;

import java.io.Flushable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public final class qa6 {
    public static final Logger a = Logger.getLogger(qa6.class.getName());

    private qa6() {
    }

    public static void flush(Flushable flushable, boolean swallowIOException) throws IOException {
        try {
            flushable.flush();
        } catch (IOException e) {
            if (!swallowIOException) {
                throw e;
            }
            a.log(Level.WARNING, "IOException thrown while flushing Flushable.", (Throwable) e);
        }
    }

    @sy0
    public static void flushQuietly(Flushable flushable) {
        try {
            flush(flushable, true);
        } catch (IOException e) {
            a.log(Level.SEVERE, "IOException should not have been thrown.", (Throwable) e);
        }
    }
}
