package defpackage;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes6.dex */
public final class nfc implements o27 {
    @Override // defpackage.o27
    public o27.a handshake(Socket socket, cc0 cc0Var) throws IOException {
        return new o27.a(socket, cc0Var.toBuilder().set(pz6.b, socket.getLocalSocketAddress()).set(pz6.a, socket.getRemoteSocketAddress()).set(qz6.a, jbe.NONE).build(), null);
    }
}
