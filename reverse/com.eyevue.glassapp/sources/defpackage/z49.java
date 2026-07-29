package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class z49 {
    public static final String a = "LogFileWriter";
    public static final String b = "android_log_";
    public static final String c = ".txt";
    public static final int d = 10000;
    public static final int e = 3;
    public static final int f = 2048;
    public static volatile long h;
    public static Context i;
    public static ThreadPoolExecutor m;
    public static BlockingQueue<Runnable> n;
    public static ScheduledExecutorService o;
    public static ScheduledFuture<?> p;
    public static BufferedOutputStream q;
    public static String r;
    public static final AtomicInteger g = new AtomicInteger(0);
    public static String j = "unknown";
    public static String k = "unknown";
    public static String l = "unknown";
    public static volatile boolean s = false;

    public class a implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            if (threadPoolExecutor.isShutdown()) {
                return;
            }
            threadPoolExecutor.getQueue().poll();
            threadPoolExecutor.execute(runnable);
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (z49.s) {
                z49.flushOutputStream();
                long unused = z49.h = System.currentTimeMillis();
                z49.g.set(0);
            }
        }
    }

    public class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(100L);
                z49.ensureOutputStream();
            } catch (Exception e) {
                Log.e(z49.a, "Re-initialize output stream failed", e);
            }
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ CountDownLatch a;

        public d(CountDownLatch countDownLatch) {
            this.a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                z49.flushOutputStream();
            } finally {
                this.a.countDown();
            }
        }
    }

    public static class e implements Runnable {
        private e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z49.flushOutputStream();
        }
    }

    public static class f implements Runnable {
        public final String a;
        public final String b;
        public final String c;

        public f(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (z49.doWrite(this.a, this.b, this.c)) {
                int iIncrementAndGet = z49.g.incrementAndGet();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (iIncrementAndGet >= 3 || jCurrentTimeMillis - z49.h > 1000) {
                    z49.flushOutputStream();
                    long unused = z49.h = jCurrentTimeMillis;
                    z49.g.set(0);
                }
            }
        }
    }

    private static void checkFileStatus() {
        try {
            if (r != null) {
                File file = new File(i.getFilesDir(), r);
                if (file.exists()) {
                    long length = file.length();
                    StringBuilder sb = new StringBuilder();
                    sb.append("Current log file size: ");
                    sb.append(length);
                    sb.append(" bytes");
                    if (length == 0) {
                        Log.w(a, "Log file is 0 bytes, potential issue detected");
                        closeOutputStream();
                        ensureOutputStream();
                    }
                } else {
                    Log.w(a, "Log file does not exist, reinitializing");
                    closeOutputStream();
                    ensureOutputStream();
                }
            }
        } catch (Exception e2) {
            Log.e(a, "Check file status failed", e2);
        }
    }

    private static synchronized void closeOutputStream() {
        BufferedOutputStream bufferedOutputStream = q;
        if (bufferedOutputStream != null) {
            try {
                try {
                    bufferedOutputStream.flush();
                    q.close();
                } catch (Exception e2) {
                    Log.e(a, "Error closing output stream", e2);
                }
                q = null;
            } catch (Throwable th) {
                q = null;
                throw th;
            }
        }
    }

    public static void debug(String str, String str2) {
        save("DEBUG", str, str2);
    }

    public static void delete() {
        File logFile = getLogFile();
        if (logFile == null || !logFile.exists()) {
            return;
        }
        logFile.delete();
        if (s) {
            forceNewFile();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean doWrite(String str, String str2, String str3) {
        if (!s) {
            Log.e(a, "LogFileWriter not initialized");
            return false;
        }
        if (i == null) {
            Log.e(a, "App context is null");
            return false;
        }
        try {
            ensureOutputStream();
            if (q == null) {
                Log.e(a, "OutputStream is null after ensureOutputStream");
                return false;
            }
            String str4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date());
            String str5 = k;
            String str6 = l;
            if (str6 == null) {
                str6 = "unknown";
            }
            q.write(String.format("%s   %s   %s   %s   UID:%s   IP:%s   App:%s\n", str4, str, str2, str3, str5, str6, j).getBytes("UTF-8"));
            return true;
        } catch (Exception e2) {
            Log.e(a, "Write log failed: " + str3, e2);
            handleWriteException(e2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void ensureOutputStream() {
        try {
            try {
                String str = b + new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()) + c;
                if (q == null || !str.equals(r)) {
                    closeOutputStream();
                    File file = new File(i.getFilesDir(), str);
                    q = new BufferedOutputStream(new FileOutputStream(file, true), 2048);
                    r = str;
                    Log.i(a, "Log file created: " + file.getAbsolutePath());
                }
            } catch (Exception e2) {
                Log.e(a, "Error ensuring output stream", e2);
                q = null;
                r = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void error(String str, String str2) {
        save("ERROR", str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void flushOutputStream() {
        BufferedOutputStream bufferedOutputStream = q;
        if (bufferedOutputStream != null) {
            try {
                bufferedOutputStream.flush();
                checkFileStatus();
            } catch (Exception e2) {
                Log.e(a, "Error flushing output stream", e2);
                closeOutputStream();
                ensureOutputStream();
            }
        }
    }

    public static void flushSync() {
        if (!s) {
            Log.w(a, "Not initialized, cannot flush");
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ThreadPoolExecutor threadPoolExecutor = m;
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            flushOutputStream();
            return;
        }
        try {
            m.execute(new d(countDownLatch));
            if (countDownLatch.await(3L, TimeUnit.SECONDS)) {
                return;
            }
            Log.w(a, "Flush timeout, forcing direct flush");
            flushOutputStream();
        } catch (Exception e2) {
            Log.e(a, "Sync flush failed", e2);
            flushOutputStream();
        }
    }

    public static void forceNewFile() {
        if (s) {
            closeOutputStream();
            ensureOutputStream();
            flushOutputStream();
        }
    }

    public static File getLogFile() {
        if (!s) {
            Log.e(a, "LogFileWriter not initialized");
            return null;
        }
        flushSync();
        try {
            File file = new File(i.getFilesDir(), b + new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()) + c);
            if (file.exists()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Log file retrieved: ");
                sb.append(file.getAbsolutePath());
                sb.append(", size: ");
                sb.append(file.length());
                sb.append(" bytes");
            } else {
                Log.w(a, "Log file does not exist: " + file.getAbsolutePath());
            }
            return file;
        } catch (Exception e2) {
            Log.e(a, "Get log file failed", e2);
            return null;
        }
    }

    public static String getStatus() {
        Boolean boolValueOf = Boolean.valueOf(s);
        BlockingQueue<Runnable> blockingQueue = n;
        return String.format("Initialized: %s, QueueSize: %d, FlushCount: %d, LastFlush: %dms ago, File: %s", boolValueOf, Integer.valueOf(blockingQueue != null ? blockingQueue.size() : 0), Integer.valueOf(g.get()), Long.valueOf(System.currentTimeMillis() - h), r);
    }

    private static void handleWriteException(Exception exc) {
        closeOutputStream();
        ThreadPoolExecutor threadPoolExecutor = m;
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        m.execute(new c());
    }

    public static void info(String str, String str2) {
        save("INFO", str, str2);
    }

    public static void init(Context context, String str, String str2, String str3) {
        if (context == null) {
            Log.e(a, "Context cannot be null");
            return;
        }
        i = context.getApplicationContext();
        if (str != null) {
            j = str;
        }
        if (str2 != null) {
            k = str2;
        }
        if (str3 != null) {
            l = str3;
        }
        try {
            n = new LinkedBlockingQueue(10000);
            m = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, n, Executors.defaultThreadFactory(), new a());
            ensureOutputStream();
            h = System.currentTimeMillis();
            String str4 = String.format("%s   INFO   %s   LogFileWriter initialized - App:%s\n", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date()), a, j);
            BufferedOutputStream bufferedOutputStream = q;
            if (bufferedOutputStream != null) {
                bufferedOutputStream.write(str4.getBytes("UTF-8"));
                q.flush();
            }
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
            o = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
            p = scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new b(), 1L, 1L, TimeUnit.SECONDS);
            s = true;
            Log.i(a, "LogFileWriter initialized successfully");
        } catch (Exception e2) {
            Log.e(a, "Initialization failed", e2);
            s = false;
        }
    }

    public static boolean isInitialized() {
        return s;
    }

    public static void save(String str, String str2, String str3) {
        ThreadPoolExecutor threadPoolExecutor;
        if (s && (threadPoolExecutor = m) != null && !threadPoolExecutor.isShutdown()) {
            m.execute(new f(str, str2, str3));
            return;
        }
        Log.w(a, "LogFileWriter not initialized or shutdown, log discarded: " + str3);
    }

    public static void setUserIp(String str) {
        if (str != null) {
            l = str;
        }
    }

    public static void shutdown() {
        s = false;
        ScheduledFuture<?> scheduledFuture = p;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = o;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
        flushOutputStream();
        ThreadPoolExecutor threadPoolExecutor = m;
        if (threadPoolExecutor != null && !threadPoolExecutor.isShutdown()) {
            m.shutdown();
            try {
                if (!m.awaitTermination(3L, TimeUnit.SECONDS)) {
                    m.shutdownNow();
                }
            } catch (InterruptedException unused) {
                m.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
        closeOutputStream();
        Log.i(a, "LogFileWriter shutdown completed");
    }

    public static void warn(String str, String str2) {
        save("WARN", str, str2);
    }

    public static void error(String str, String str2, Throwable th) {
        save("ERROR", str, str2 + ": " + Log.getStackTraceString(th));
    }
}
