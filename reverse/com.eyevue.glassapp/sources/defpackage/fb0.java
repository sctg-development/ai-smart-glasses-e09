package defpackage;

import android.util.AtomicFile;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAtomicFile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtomicFile.kt\nandroidx/core/util/AtomicFileKt\n*L\n1#1,76:1\n30#1,13:77\n*S KotlinDebug\n*F\n+ 1 AtomicFile.kt\nandroidx/core/util/AtomicFileKt\n*L\n48#1:77,13\n*E\n"})
public final class fb0 {
    @dza
    public static final byte[] readBytes(@dza AtomicFile atomicFile) {
        return atomicFile.readFully();
    }

    @dza
    public static final String readText(@dza AtomicFile atomicFile, @dza Charset charset) {
        return new String(atomicFile.readFully(), charset);
    }

    public static /* synthetic */ String readText$default(AtomicFile atomicFile, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        return readText(atomicFile, charset);
    }

    public static final void tryWrite(@dza AtomicFile atomicFile, @dza gm6<? super FileOutputStream, u1h> gm6Var) throws IOException {
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            gm6Var.invoke(fileOutputStreamStartWrite);
            wp7.finallyStart(1);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } finally {
            wp7.finallyStart(1);
            atomicFile.failWrite(fileOutputStreamStartWrite);
            wp7.finallyEnd(1);
        }
    }

    public static final void writeBytes(@dza AtomicFile atomicFile, @dza byte[] bArr) throws IOException {
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            fileOutputStreamStartWrite.write(bArr);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Throwable th) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw th;
        }
    }

    public static final void writeText(@dza AtomicFile atomicFile, @dza String str, @dza Charset charset) throws IOException {
        byte[] bytes = str.getBytes(charset);
        t08.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        writeBytes(atomicFile, bytes);
    }

    public static /* synthetic */ void writeText$default(AtomicFile atomicFile, String str, Charset charset, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = tu1.b;
        }
        writeText(atomicFile, str, charset);
    }
}
