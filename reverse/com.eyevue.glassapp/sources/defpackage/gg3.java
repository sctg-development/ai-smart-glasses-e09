package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface gg3 {

    public interface a {
        gg3 createDataSink();
    }

    void close() throws IOException;

    void open(qg3 qg3Var) throws IOException;

    void write(byte[] bArr, int i, int i2) throws IOException;
}
