package okio;

import defpackage.dza;
import defpackage.fb8;
import defpackage.t08;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class ForwardingTimeout extends Timeout {

    @dza
    private Timeout delegate;

    public ForwardingTimeout(@dza Timeout timeout) {
        t08.checkNotNullParameter(timeout, "delegate");
        this.delegate = timeout;
    }

    @Override // okio.Timeout
    @dza
    public Timeout clearDeadline() {
        return this.delegate.clearDeadline();
    }

    @Override // okio.Timeout
    @dza
    public Timeout clearTimeout() {
        return this.delegate.clearTimeout();
    }

    @Override // okio.Timeout
    public long deadlineNanoTime() {
        return this.delegate.deadlineNanoTime();
    }

    @fb8(name = "delegate")
    @dza
    public final Timeout delegate() {
        return this.delegate;
    }

    @Override // okio.Timeout
    public boolean hasDeadline() {
        return this.delegate.hasDeadline();
    }

    /* JADX INFO: renamed from: setDelegate, reason: collision with other method in class */
    public final /* synthetic */ void m3767setDelegate(Timeout timeout) {
        t08.checkNotNullParameter(timeout, "<set-?>");
        this.delegate = timeout;
    }

    @Override // okio.Timeout
    public void throwIfReached() throws IOException {
        this.delegate.throwIfReached();
    }

    @Override // okio.Timeout
    @dza
    public Timeout timeout(long j, @dza TimeUnit timeUnit) {
        t08.checkNotNullParameter(timeUnit, "unit");
        return this.delegate.timeout(j, timeUnit);
    }

    @Override // okio.Timeout
    public long timeoutNanos() {
        return this.delegate.timeoutNanos();
    }

    @Override // okio.Timeout
    @dza
    public Timeout deadlineNanoTime(long j) {
        return this.delegate.deadlineNanoTime(j);
    }

    @dza
    public final ForwardingTimeout setDelegate(@dza Timeout timeout) {
        t08.checkNotNullParameter(timeout, "delegate");
        this.delegate = timeout;
        return this;
    }
}
