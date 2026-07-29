package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public interface ya9 extends Closeable {
    @kya
    InputStream bodyByteStream() throws IOException;

    @l1b
    String contentType();

    @l1b
    String error();

    boolean isSuccessful();
}
