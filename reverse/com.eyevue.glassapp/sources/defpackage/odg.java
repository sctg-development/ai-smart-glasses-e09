package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.Arrays;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class odg implements o27 {
    public final nfc a = new nfc();
    public final SSLSocketFactory b;
    public final ns2 c;

    public odg(cdf.a aVar) {
        this.b = aVar.getFactory();
        this.c = aVar.getConnectionSpec();
    }

    @Override // defpackage.o27
    public o27.a handshake(Socket socket, cc0 cc0Var) throws IOException {
        o27.a aVarHandshake = this.a.handshake(socket, cc0Var);
        Socket socketCreateSocket = this.b.createSocket(aVarHandshake.a, (String) null, -1, true);
        if (!(socketCreateSocket instanceof SSLSocket)) {
            throw new IOException("SocketFactory " + this.b + " did not produce an SSLSocket: " + socketCreateSocket.getClass());
        }
        SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
        sSLSocket.setUseClientMode(false);
        this.c.apply(sSLSocket, false);
        nzc nzcVar = nzc.HTTP_2;
        String strNegotiate = hjb.get().negotiate(sSLSocket, null, this.c.supportsTlsExtensions() ? Arrays.asList(nzcVar) : null);
        if (nzcVar.toString().equals(strNegotiate)) {
            return new o27.a(socketCreateSocket, aVarHandshake.b.toBuilder().set(qz6.a, jbe.PRIVACY_AND_INTEGRITY).set(pz6.c, sSLSocket.getSession()).build(), new kx7.f(new kx7.n(sSLSocket.getSession())));
        }
        throw new IOException("Expected NPN/ALPN " + nzcVar + ": " + strNegotiate);
    }
}
