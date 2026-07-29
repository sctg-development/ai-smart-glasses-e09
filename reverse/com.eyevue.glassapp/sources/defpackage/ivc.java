package defpackage;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class ivc {

    @dza
    public static final String f = "SupportSQLiteLock";
    public final boolean a;

    @k1b
    public final File b;

    @dza
    @nrf({"SyntheticAccessor"})
    public final Lock c;

    @k1b
    public FileChannel d;

    @dza
    public static final a e = new a(null);

    @dza
    public static final Map<String, Lock> g = new HashMap();

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Lock getThreadLock(String str) {
            Lock lock;
            synchronized (ivc.g) {
                try {
                    Map map = ivc.g;
                    Object reentrantLock = map.get(str);
                    if (reentrantLock == null) {
                        reentrantLock = new ReentrantLock();
                        map.put(str, reentrantLock);
                    }
                    lock = (Lock) reentrantLock;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return lock;
        }

        private a() {
        }
    }

    public ivc(@dza String str, @k1b File file, boolean z) {
        File file2;
        t08.checkNotNullParameter(str, "name");
        this.a = z;
        if (file != null) {
            file2 = new File(file, str + ".lck");
        } else {
            file2 = null;
        }
        this.b = file2;
        this.c = e.getThreadLock(str);
    }

    public static /* synthetic */ void lock$default(ivc ivcVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = ivcVar.a;
        }
        ivcVar.lock(z);
    }

    public final void lock(boolean z) {
        this.c.lock();
        if (z) {
            try {
                File file = this.b;
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(this.b).getChannel();
                channel.lock();
                this.d = channel;
            } catch (IOException e2) {
                this.d = null;
                Log.w(f, "Unable to grab file lock.", e2);
            }
        }
    }

    public final void unlock() {
        try {
            FileChannel fileChannel = this.d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.c.unlock();
    }
}
