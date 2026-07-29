package okio;

import defpackage.dza;
import defpackage.k1b;
import defpackage.p02;
import defpackage.t08;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
final class SocketAsyncTimeout extends AsyncTimeout {

    @dza
    private final Socket socket;

    public SocketAsyncTimeout(@dza Socket socket) {
        t08.checkNotNullParameter(socket, "socket");
        this.socket = socket;
    }

    @Override // okio.AsyncTimeout
    @dza
    public IOException newTimeoutException(@k1b IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException(p02.g.b);
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // okio.AsyncTimeout
    public void timedOut() {
        try {
            this.socket.close();
        } catch (AssertionError e) {
            if (!Okio.isAndroidGetsocknameError(e)) {
                throw e;
            }
            Okio__JvmOkioKt.logger.log(Level.WARNING, "Failed to close timed out socket " + this.socket, (Throwable) e);
        } catch (Exception e2) {
            Okio__JvmOkioKt.logger.log(Level.WARNING, "Failed to close timed out socket " + this.socket, (Throwable) e2);
        }
    }
}
