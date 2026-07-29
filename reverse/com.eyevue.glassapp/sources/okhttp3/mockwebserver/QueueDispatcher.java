package okhttp3.mockwebserver;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes7.dex */
public class QueueDispatcher extends Dispatcher {
    private static final MockResponse DEAD_LETTER = new MockResponse().setStatus("HTTP/1.1 503 shutting down");
    private static final Logger logger = Logger.getLogger(QueueDispatcher.class.getName());
    private MockResponse failFastResponse;
    protected final BlockingQueue<MockResponse> responseQueue = new LinkedBlockingQueue();

    @Override // okhttp3.mockwebserver.Dispatcher
    public MockResponse dispatch(RecordedRequest recordedRequest) throws InterruptedException {
        String requestLine = recordedRequest.getRequestLine();
        if (requestLine != null && requestLine.equals("GET /favicon.ico HTTP/1.1")) {
            logger.info("served " + requestLine);
            return new MockResponse().setResponseCode(404);
        }
        if (this.failFastResponse != null && this.responseQueue.peek() == null) {
            return this.failFastResponse;
        }
        MockResponse mockResponseTake = this.responseQueue.take();
        MockResponse mockResponse = DEAD_LETTER;
        if (mockResponseTake == mockResponse) {
            this.responseQueue.add(mockResponse);
        }
        return mockResponseTake;
    }

    public void enqueueResponse(MockResponse mockResponse) {
        this.responseQueue.add(mockResponse);
    }

    @Override // okhttp3.mockwebserver.Dispatcher
    public MockResponse peek() {
        MockResponse mockResponsePeek = this.responseQueue.peek();
        if (mockResponsePeek != null) {
            return mockResponsePeek;
        }
        MockResponse mockResponse = this.failFastResponse;
        return mockResponse != null ? mockResponse : super.peek();
    }

    public void setFailFast(boolean z) {
        setFailFast(z ? new MockResponse().setResponseCode(404) : null);
    }

    @Override // okhttp3.mockwebserver.Dispatcher
    public void shutdown() {
        this.responseQueue.add(DEAD_LETTER);
    }

    public void setFailFast(MockResponse mockResponse) {
        this.failFastResponse = mockResponse;
    }
}
