package okhttp3.sse;

import defpackage.dza;
import defpackage.k1b;
import defpackage.t08;
import okhttp3.Response;

/* JADX INFO: loaded from: classes7.dex */
public abstract class EventSourceListener {
    public void onClosed(@dza EventSource eventSource) {
        t08.checkNotNullParameter(eventSource, "eventSource");
    }

    public void onEvent(@dza EventSource eventSource, @k1b String str, @k1b String str2, @dza String str3) {
        t08.checkNotNullParameter(eventSource, "eventSource");
        t08.checkNotNullParameter(str3, "data");
    }

    public void onFailure(@dza EventSource eventSource, @k1b Throwable th, @k1b Response response) {
        t08.checkNotNullParameter(eventSource, "eventSource");
    }

    public void onOpen(@dza EventSource eventSource, @dza Response response) {
        t08.checkNotNullParameter(eventSource, "eventSource");
        t08.checkNotNullParameter(response, "response");
    }
}
