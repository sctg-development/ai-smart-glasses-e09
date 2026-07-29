package okhttp3;

import defpackage.dza;
import defpackage.k1b;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public interface Connection {
    @k1b
    Handshake handshake();

    @dza
    Protocol protocol();

    @dza
    Route route();

    @dza
    Socket socket();
}
