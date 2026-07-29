package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public interface lj6 {
    void close();

    void dispose();

    void flush();

    boolean isClosed();

    lj6 setCompressor(mo2 mo2Var);

    void setMaxOutboundMessageSize(int i);

    lj6 setMessageCompression(boolean z);

    void writePayload(InputStream inputStream);
}
