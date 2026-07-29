package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import okio.Buffer;

/* JADX INFO: loaded from: classes6.dex */
public interface gj6 extends Closeable {
    void ackSettings(aoe aoeVar) throws IOException;

    void connectionPreface() throws IOException;

    void data(boolean z, int i, Buffer buffer, int i2) throws IOException;

    void flush() throws IOException;

    void goAway(int i, rw4 rw4Var, byte[] bArr) throws IOException;

    void headers(int i, List<w57> list) throws IOException;

    int maxDataLength();

    void ping(boolean z, int i, int i2) throws IOException;

    void pushPromise(int i, int i2, List<w57> list) throws IOException;

    void rstStream(int i, rw4 rw4Var) throws IOException;

    void settings(aoe aoeVar) throws IOException;

    void synReply(boolean z, int i, List<w57> list) throws IOException;

    void synStream(boolean z, boolean z2, int i, int i2, List<w57> list) throws IOException;

    void windowUpdate(int i, long j) throws IOException;
}
