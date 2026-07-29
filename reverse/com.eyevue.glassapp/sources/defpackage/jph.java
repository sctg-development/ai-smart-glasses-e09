package defpackage;

import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.util.Collection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes7.dex */
public interface jph {
    void close();

    void close(int i);

    void close(int i, String str);

    void closeConnection(int i, String str);

    <T> T getAttachment();

    eg4 getDraft();

    InetSocketAddress getLocalSocketAddress();

    l9d getReadyState();

    InetSocketAddress getRemoteSocketAddress();

    String getResourceDescriptor();

    SSLSession getSSLSession() throws IllegalArgumentException;

    boolean hasBufferedData();

    boolean hasSSLSupport();

    boolean isClosed();

    boolean isClosing();

    boolean isFlushAndClose();

    boolean isOpen();

    void send(String str);

    void send(ByteBuffer byteBuffer);

    void send(byte[] bArr);

    void sendFragmentedFrame(qob qobVar, ByteBuffer byteBuffer, boolean z);

    void sendFrame(Collection<jj6> collection);

    void sendFrame(jj6 jj6Var);

    void sendPing();

    <T> void setAttachment(T t);
}
