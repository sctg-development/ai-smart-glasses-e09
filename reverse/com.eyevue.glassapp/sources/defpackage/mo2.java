package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1704")
public interface mo2 {
    OutputStream compress(OutputStream outputStream) throws IOException;

    String getMessageEncoding();
}
