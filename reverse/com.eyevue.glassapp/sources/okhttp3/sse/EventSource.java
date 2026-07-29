package okhttp3.sse;

import defpackage.dza;
import okhttp3.Request;

/* JADX INFO: loaded from: classes7.dex */
public interface EventSource {

    public interface Factory {
        @dza
        EventSource newEventSource(@dza Request request, @dza EventSourceListener eventSourceListener);
    }

    void cancel();

    @dza
    Request request();
}
