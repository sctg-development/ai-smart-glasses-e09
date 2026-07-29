package okhttp3.internal.sse;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.dza;
import defpackage.g32;
import defpackage.k1b;
import defpackage.t08;
import defpackage.u1h;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.EventListener;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;

/* JADX INFO: loaded from: classes7.dex */
public final class RealEventSource implements EventSource, ServerSentEventReader.Callback, Callback {
    private RealCall call;

    @dza
    private final EventSourceListener listener;

    @dza
    private final Request request;

    public RealEventSource(@dza Request request, @dza EventSourceListener eventSourceListener) {
        t08.checkNotNullParameter(request, "request");
        t08.checkNotNullParameter(eventSourceListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.request = request;
        this.listener = eventSourceListener;
    }

    private final boolean isEventStream(ResponseBody responseBody) {
        MediaType mediaTypeContentType = responseBody.contentType();
        return mediaTypeContentType != null && t08.areEqual(mediaTypeContentType.type(), "text") && t08.areEqual(mediaTypeContentType.subtype(), "event-stream");
    }

    @Override // okhttp3.sse.EventSource
    public void cancel() {
        RealCall realCall = this.call;
        if (realCall == null) {
            t08.throwUninitializedPropertyAccessException(NotificationCompat.CATEGORY_CALL);
            realCall = null;
        }
        realCall.cancel();
    }

    public final void connect(@dza OkHttpClient okHttpClient) {
        t08.checkNotNullParameter(okHttpClient, "client");
        RealCall realCall = (RealCall) okHttpClient.newBuilder().eventListener(EventListener.NONE).build().newCall(this.request);
        this.call = realCall;
        if (realCall == null) {
            t08.throwUninitializedPropertyAccessException(NotificationCompat.CATEGORY_CALL);
            realCall = null;
        }
        realCall.enqueue(this);
    }

    @Override // okhttp3.internal.sse.ServerSentEventReader.Callback
    public void onEvent(@k1b String str, @k1b String str2, @dza String str3) {
        t08.checkNotNullParameter(str3, "data");
        this.listener.onEvent(this, str, str2, str3);
    }

    @Override // okhttp3.Callback
    public void onFailure(@dza Call call, @dza IOException iOException) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(iOException, "e");
        this.listener.onFailure(this, iOException, null);
    }

    @Override // okhttp3.Callback
    public void onResponse(@dza Call call, @dza Response response) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(response, "response");
        processResponse(response);
    }

    @Override // okhttp3.internal.sse.ServerSentEventReader.Callback
    public void onRetryChange(long j) {
    }

    public final void processResponse(@dza Response response) {
        t08.checkNotNullParameter(response, "response");
        try {
            if (!response.isSuccessful()) {
                this.listener.onFailure(this, null, response);
                g32.closeFinally(response, null);
                return;
            }
            ResponseBody responseBodyBody = response.body();
            t08.checkNotNull(responseBodyBody);
            if (!isEventStream(responseBodyBody)) {
                this.listener.onFailure(this, new IllegalStateException(t08.stringPlus("Invalid content-type: ", responseBodyBody.contentType())), response);
                g32.closeFinally(response, null);
                return;
            }
            RealCall realCall = this.call;
            if (realCall == null) {
                t08.throwUninitializedPropertyAccessException(NotificationCompat.CATEGORY_CALL);
                realCall = null;
            }
            realCall.timeoutEarlyExit();
            Response responseBuild = response.newBuilder().body(Util.EMPTY_RESPONSE).build();
            ServerSentEventReader serverSentEventReader = new ServerSentEventReader(responseBodyBody.source(), this);
            try {
                this.listener.onOpen(this, responseBuild);
                do {
                } while (serverSentEventReader.processNextEvent());
                this.listener.onClosed(this);
                u1h u1hVar = u1h.a;
                g32.closeFinally(response, null);
            } catch (Exception e) {
                this.listener.onFailure(this, e, responseBuild);
                g32.closeFinally(response, null);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(response, th);
                throw th2;
            }
        }
    }

    @Override // okhttp3.sse.EventSource
    @dza
    public Request request() {
        return this.request;
    }
}
