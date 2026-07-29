package defpackage;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes6.dex */
public interface o27 {

    public static final class a {
        public final Socket a;
        public final cc0 b;
        public final kx7.f c;

        public a(Socket socket, cc0 cc0Var, kx7.f fVar) {
            this.a = (Socket) bqc.checkNotNull(socket, "socket");
            this.b = (cc0) bqc.checkNotNull(cc0Var, "attributes");
            this.c = fVar;
        }
    }

    a handshake(Socket socket, cc0 cc0Var) throws IOException;
}
