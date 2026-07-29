package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public interface fif {
    void flush();

    boolean isReady();

    void optimizeForDirectExecutor();

    void request(int i);

    void setCompressor(mo2 mo2Var);

    void setMessageCompression(boolean z);

    void writeMessage(InputStream inputStream);
}
