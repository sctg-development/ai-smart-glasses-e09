package okhttp3.mockwebserver;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Dispatcher {
    public abstract MockResponse dispatch(RecordedRequest recordedRequest) throws InterruptedException;

    public MockResponse peek() {
        return new MockResponse().setSocketPolicy(SocketPolicy.KEEP_OPEN);
    }

    public void shutdown() {
    }
}
