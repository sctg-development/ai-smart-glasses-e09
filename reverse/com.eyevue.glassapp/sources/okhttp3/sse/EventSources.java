package okhttp3.sse;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.dza;
import defpackage.lb8;
import defpackage.t08;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import okhttp3.sse.EventSources;

/* JADX INFO: loaded from: classes7.dex */
public final class EventSources {

    @dza
    public static final EventSources INSTANCE = new EventSources();

    private EventSources() {
    }

    @lb8
    @dza
    public static final EventSource.Factory createFactory(@dza final OkHttpClient okHttpClient) {
        t08.checkNotNullParameter(okHttpClient, "client");
        return new EventSource.Factory() { // from class: jy4
            @Override // okhttp3.sse.EventSource.Factory
            public final EventSource newEventSource(Request request, EventSourceListener eventSourceListener) {
                return EventSources.m3749createFactory$lambda1(okHttpClient, request, eventSourceListener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createFactory$lambda-1, reason: not valid java name */
    public static final EventSource m3749createFactory$lambda1(OkHttpClient okHttpClient, Request request, EventSourceListener eventSourceListener) {
        t08.checkNotNullParameter(okHttpClient, "$client");
        t08.checkNotNullParameter(request, "request");
        t08.checkNotNullParameter(eventSourceListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (request.header("Accept") == null) {
            request = request.newBuilder().addHeader("Accept", "text/event-stream").build();
        }
        RealEventSource realEventSource = new RealEventSource(request, eventSourceListener);
        realEventSource.connect(okHttpClient);
        return realEventSource;
    }

    @lb8
    public static final void processResponse(@dza Response response, @dza EventSourceListener eventSourceListener) {
        t08.checkNotNullParameter(response, "response");
        t08.checkNotNullParameter(eventSourceListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        new RealEventSource(response.request(), eventSourceListener).processResponse(response);
    }
}
