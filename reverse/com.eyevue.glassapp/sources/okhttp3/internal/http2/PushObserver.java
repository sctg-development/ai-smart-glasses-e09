package okhttp3.internal.http2;

import defpackage.cb8;
import defpackage.dza;
import defpackage.t08;
import java.io.IOException;
import java.util.List;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes7.dex */
public interface PushObserver {

    @dza
    public static final Companion Companion = Companion.$$INSTANCE;

    @dza
    @cb8
    public static final PushObserver CANCEL = new Companion.PushObserverCancel();

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static final class PushObserverCancel implements PushObserver {
            @Override // okhttp3.internal.http2.PushObserver
            public boolean onData(int i, @dza BufferedSource bufferedSource, int i2, boolean z) throws IOException {
                t08.checkNotNullParameter(bufferedSource, "source");
                bufferedSource.skip(i2);
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public boolean onHeaders(int i, @dza List<Header> list, boolean z) {
                t08.checkNotNullParameter(list, "responseHeaders");
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public boolean onRequest(int i, @dza List<Header> list) {
                t08.checkNotNullParameter(list, "requestHeaders");
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public void onReset(int i, @dza ErrorCode errorCode) {
                t08.checkNotNullParameter(errorCode, "errorCode");
            }
        }

        private Companion() {
        }
    }

    boolean onData(int i, @dza BufferedSource bufferedSource, int i2, boolean z) throws IOException;

    boolean onHeaders(int i, @dza List<Header> list, boolean z);

    boolean onRequest(int i, @dza List<Header> list);

    void onReset(int i, @dza ErrorCode errorCode);
}
