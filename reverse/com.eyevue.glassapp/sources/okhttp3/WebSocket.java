package okhttp3;

import defpackage.dza;
import defpackage.k1b;
import okio.ByteString;

/* JADX INFO: loaded from: classes7.dex */
public interface WebSocket {

    public interface Factory {
        @dza
        WebSocket newWebSocket(@dza Request request, @dza WebSocketListener webSocketListener);
    }

    void cancel();

    boolean close(int i, @k1b String str);

    long queueSize();

    @dza
    Request request();

    boolean send(@dza String str);

    boolean send(@dza ByteString byteString);
}
