package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
@kp4
@g17
@i48
@ma4("Create an AbstractIdleService")
public interface fle {

    public static abstract class a {
        public void failed(b from, Throwable failure) {
        }

        public void running() {
        }

        public void starting() {
        }

        public void stopping(b from) {
        }

        public void terminated(b from) {
        }
    }

    public enum b {
        NEW,
        STARTING,
        RUNNING,
        STOPPING,
        TERMINATED,
        FAILED
    }

    void addListener(a listener, Executor executor);

    void awaitRunning();

    void awaitRunning(long timeout, TimeUnit unit) throws TimeoutException;

    void awaitTerminated();

    void awaitTerminated(long timeout, TimeUnit unit) throws TimeoutException;

    Throwable failureCause();

    boolean isRunning();

    @vn1
    fle startAsync();

    b state();

    @vn1
    fle stopAsync();
}
