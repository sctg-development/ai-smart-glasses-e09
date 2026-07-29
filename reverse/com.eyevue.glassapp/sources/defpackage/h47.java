package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class h47 {
    public static final String g = "HardwareConfig";
    public static final boolean h;
    public static final boolean i;

    @mkh
    public static final int j = 128;
    public static final int k = 0;
    public static final File l;
    public static final int m = 50;
    public static final int n = 700;
    public static final int o = 20000;
    public static final int p = -1;
    public static volatile h47 q;
    public static volatile int r;
    public final int b;
    public final int c;

    @k07("this")
    public int d;

    @k07("this")
    public boolean e = true;
    public final AtomicBoolean f = new AtomicBoolean(false);
    public final boolean a = isHardwareConfigAllowedByDeviceModel();

    static {
        h = Build.VERSION.SDK_INT < 29;
        i = true;
        l = new File("/proc/self/fd");
        r = -1;
    }

    @mkh
    public h47() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.b = 20000;
            this.c = 0;
        } else {
            this.b = 700;
            this.c = 128;
        }
    }

    private boolean areHardwareBitmapsBlockedByAppState() {
        return h && !this.f.get();
    }

    public static h47 getInstance() {
        if (q == null) {
            synchronized (h47.class) {
                try {
                    if (q == null) {
                        q = new h47();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return q;
    }

    private int getMaxFdCount() {
        return r != -1 ? r : this.b;
    }

    private synchronized boolean isFdSizeBelowHardwareLimit() {
        try {
            boolean z = true;
            int i2 = this.d + 1;
            this.d = i2;
            if (i2 >= 50) {
                this.d = 0;
                int length = l.list().length;
                long maxFdCount = getMaxFdCount();
                if (length >= maxFdCount) {
                    z = false;
                }
                this.e = z;
                if (!z && Log.isLoggable(wf4.f, 5)) {
                    Log.w(wf4.f, "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + maxFdCount);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }

    private static boolean isHardwareConfigAllowedByDeviceModel() {
        return (isHardwareConfigDisallowedByB112551574() || isHardwareConfigDisallowedByB147430447()) ? false : true;
    }

    private static boolean isHardwareConfigDisallowedByB112551574() {
        if (Build.VERSION.SDK_INT != 26) {
            return false;
        }
        Iterator it = Arrays.asList("SC-04J", "SM-N935", "SM-J720", "SM-G570F", "SM-G570M", "SM-G960", "SM-G965", "SM-G935", "SM-G930", "SM-A520", "SM-A720F", "moto e5", "moto e5 play", "moto e5 plus", "moto e5 cruise", "moto g(6) forge", "moto g(6) play").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean isHardwareConfigDisallowedByB147430447() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        return Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
    }

    @pxf(26)
    public boolean a(int i2, int i3, BitmapFactory.Options options, boolean z, boolean z2) {
        boolean zIsHardwareConfigAllowed = isHardwareConfigAllowed(i2, i3, z, z2);
        if (zIsHardwareConfigAllowed) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zIsHardwareConfigAllowed;
    }

    public boolean areHardwareBitmapsBlocked() {
        z8h.assertMainThread();
        return !this.f.get();
    }

    public void blockHardwareBitmaps() {
        z8h.assertMainThread();
        this.f.set(false);
    }

    public boolean isHardwareConfigAllowed(int i2, int i3, boolean z, boolean z2) {
        if (!z) {
            Log.isLoggable(g, 2);
            return false;
        }
        if (!this.a) {
            Log.isLoggable(g, 2);
            return false;
        }
        if (!i) {
            Log.isLoggable(g, 2);
            return false;
        }
        if (areHardwareBitmapsBlockedByAppState()) {
            Log.isLoggable(g, 2);
            return false;
        }
        if (z2) {
            Log.isLoggable(g, 2);
            return false;
        }
        int i4 = this.c;
        if (i2 < i4) {
            Log.isLoggable(g, 2);
            return false;
        }
        if (i3 < i4) {
            Log.isLoggable(g, 2);
            return false;
        }
        if (isFdSizeBelowHardwareLimit()) {
            return true;
        }
        Log.isLoggable(g, 2);
        return false;
    }

    public void unblockHardwareBitmaps() {
        z8h.assertMainThread();
        this.f.set(true);
    }
}
