package defpackage;

import android.net.LocalSocketAddress;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes6.dex */
public class pzg extends SocketFactory {
    public final LocalSocketAddress a;

    public pzg(String str, LocalSocketAddress.Namespace namespace) {
        this.a = new LocalSocketAddress(str, namespace);
    }

    private Socket create() {
        return new ozg(this.a);
    }

    private Socket createAndConnect() throws IOException {
        Socket socketCreate = create();
        socketCreate.connect(new InetSocketAddress(0));
        return socketCreate;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() throws IOException {
        return create();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) throws IOException {
        return createAndConnect();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
        return createAndConnect();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) throws IOException {
        return createAndConnect();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
        return createAndConnect();
    }
}
