package defpackage;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public final class n8g {

    @tv1
    public String a = null;

    @tv1
    public Boolean b = null;

    @tv1
    public Integer c = null;

    @tv1
    public Thread.UncaughtExceptionHandler d = null;

    @tv1
    public ThreadFactory e = null;

    public class a implements ThreadFactory {
        public final /* synthetic */ ThreadFactory a;
        public final /* synthetic */ String b;
        public final /* synthetic */ AtomicLong c;
        public final /* synthetic */ Boolean d;
        public final /* synthetic */ Integer e;
        public final /* synthetic */ Thread.UncaughtExceptionHandler f;

        public a(final ThreadFactory val$backingThreadFactory, final String val$nameFormat, final AtomicLong val$count, final Boolean val$daemon, final Integer val$priority, final Thread.UncaughtExceptionHandler val$uncaughtExceptionHandler) {
            this.a = val$backingThreadFactory;
            this.b = val$nameFormat;
            this.c = val$count;
            this.d = val$daemon;
            this.e = val$priority;
            this.f = val$uncaughtExceptionHandler;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.a.newThread(runnable);
            Objects.requireNonNull(threadNewThread);
            String str = this.b;
            if (str != null) {
                AtomicLong atomicLong = this.c;
                Objects.requireNonNull(atomicLong);
                threadNewThread.setName(n8g.format(str, Long.valueOf(atomicLong.getAndIncrement())));
            }
            Boolean bool = this.d;
            if (bool != null) {
                threadNewThread.setDaemon(bool.booleanValue());
            }
            Integer num = this.e;
            if (num != null) {
                threadNewThread.setPriority(num.intValue());
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f;
            if (uncaughtExceptionHandler != null) {
                threadNewThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
            }
            return threadNewThread;
        }
    }

    private static ThreadFactory doBuild(n8g builder) {
        String str = builder.a;
        Boolean bool = builder.b;
        Integer num = builder.c;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = builder.d;
        ThreadFactory threadFactoryDefaultThreadFactory = builder.e;
        if (threadFactoryDefaultThreadFactory == null) {
            threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        }
        return new a(threadFactoryDefaultThreadFactory, str, str != null ? new AtomicLong(0L) : null, bool, num, uncaughtExceptionHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String format(String format, Object... args) {
        return String.format(Locale.ROOT, format, args);
    }

    public ThreadFactory build() {
        return doBuild(this);
    }

    @vn1
    public n8g setDaemon(boolean daemon) {
        this.b = Boolean.valueOf(daemon);
        return this;
    }

    @vn1
    public n8g setNameFormat(String nameFormat) {
        format(nameFormat, 0);
        this.a = nameFormat;
        return this;
    }

    @vn1
    public n8g setPriority(int priority) {
        bqc.checkArgument(priority >= 1, "Thread priority (%s) must be >= %s", priority, 1);
        bqc.checkArgument(priority <= 10, "Thread priority (%s) must be <= %s", priority, 10);
        this.c = Integer.valueOf(priority);
        return this;
    }

    @vn1
    public n8g setThreadFactory(ThreadFactory backingThreadFactory) {
        this.e = (ThreadFactory) bqc.checkNotNull(backingThreadFactory);
        return this;
    }

    @vn1
    public n8g setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.d = (Thread.UncaughtExceptionHandler) bqc.checkNotNull(uncaughtExceptionHandler);
        return this;
    }
}
