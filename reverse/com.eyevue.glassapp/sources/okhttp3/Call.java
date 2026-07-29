package okhttp3;

import defpackage.dza;
import java.io.IOException;
import okio.Timeout;

/* JADX INFO: loaded from: classes7.dex */
public interface Call extends Cloneable {

    public interface Factory {
        @dza
        Call newCall(@dza Request request);
    }

    void cancel();

    @dza
    Call clone();

    void enqueue(@dza Callback callback);

    @dza
    Response execute() throws IOException;

    boolean isCanceled();

    boolean isExecuted();

    @dza
    Request request();

    @dza
    Timeout timeout();
}
