package okhttp3;

import defpackage.dza;
import defpackage.k1b;
import defpackage.t08;
import okio.ByteString;

/* JADX INFO: loaded from: classes7.dex */
public abstract class WebSocketListener {
    public void onClosed(@dza WebSocket webSocket, int i, @dza String str) {
        t08.checkNotNullParameter(webSocket, "webSocket");
        t08.checkNotNullParameter(str, "reason");
    }

    public void onClosing(@dza WebSocket webSocket, int i, @dza String str) {
        t08.checkNotNullParameter(webSocket, "webSocket");
        t08.checkNotNullParameter(str, "reason");
    }

    public void onFailure(@dza WebSocket webSocket, @dza Throwable th, @k1b Response response) {
        t08.checkNotNullParameter(webSocket, "webSocket");
        t08.checkNotNullParameter(th, "t");
    }

    public void onMessage(@dza WebSocket webSocket, @dza String str) {
        t08.checkNotNullParameter(webSocket, "webSocket");
        t08.checkNotNullParameter(str, "text");
    }

    public void onOpen(@dza WebSocket webSocket, @dza Response response) {
        t08.checkNotNullParameter(webSocket, "webSocket");
        t08.checkNotNullParameter(response, "response");
    }

    public void onMessage(@dza WebSocket webSocket, @dza ByteString byteString) {
        t08.checkNotNullParameter(webSocket, "webSocket");
        t08.checkNotNullParameter(byteString, "bytes");
    }
}
