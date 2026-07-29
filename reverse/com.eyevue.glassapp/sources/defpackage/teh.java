package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class teh {
    public static final String r = "VideoFrameReleaseHelper";
    public static final long s = 5000000000L;
    public static final float t = 0.02f;
    public static final float u = 1.0f;
    public static final int v = 30;
    public static final long w = 500;
    public static final long x = 20000000;
    public static final long y = 80;
    public final vq5 a = new vq5();

    @l1b
    public final b b;

    @l1b
    public final c c;
    public boolean d;

    @l1b
    public Surface e;
    public float f;
    public float g;
    public float h;
    public float i;
    public int j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;

    @smd(30)
    public static final class a {
        private a() {
        }

        public static void setSurfaceFrameRate(Surface surface, float f) {
            try {
                surface.setFrameRate(f, f == 0.0f ? 0 : 1);
            } catch (IllegalStateException e) {
                q49.e(teh.r, "Failed to call Surface.setFrameRate", e);
            }
        }
    }

    public final class b implements DisplayManager.DisplayListener {
        public final DisplayManager a;

        public b(DisplayManager displayManager) {
            this.a = displayManager;
        }

        private Display getDefaultDisplay() {
            return this.a.getDisplay(0);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                teh.this.updateDefaultDisplayRefreshRateParams(getDefaultDisplay());
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        public void register() {
            this.a.registerDisplayListener(this, x8h.createHandlerForCurrentLooper());
            teh.this.updateDefaultDisplayRefreshRateParams(getDefaultDisplay());
        }

        public void unregister() {
            this.a.unregisterDisplayListener(this);
        }
    }

    public static final class c implements Choreographer.FrameCallback, Handler.Callback {
        public static final int C = 3;
        public static final c F = new c();
        public static final int f = 1;
        public static final int m = 2;
        public volatile long a = ij1.b;
        public final Handler b;
        public final HandlerThread c;
        public Choreographer d;
        public int e;

        private c() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.c = handlerThread;
            handlerThread.start();
            Handler handlerCreateHandler = x8h.createHandler(handlerThread.getLooper(), this);
            this.b = handlerCreateHandler;
            handlerCreateHandler.sendEmptyMessage(1);
        }

        private void addObserverInternal() {
            Choreographer choreographer = this.d;
            if (choreographer != null) {
                int i = this.e + 1;
                this.e = i;
                if (i == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        private void createChoreographerInstanceInternal() {
            try {
                this.d = Choreographer.getInstance();
            } catch (RuntimeException e) {
                q49.w(teh.r, "Vsync sampling disabled due to platform error", e);
            }
        }

        public static c getInstance() {
            return F;
        }

        private void removeObserverInternal() {
            Choreographer choreographer = this.d;
            if (choreographer != null) {
                int i = this.e - 1;
                this.e = i;
                if (i == 0) {
                    choreographer.removeFrameCallback(this);
                    this.a = ij1.b;
                }
            }
        }

        public void addObserver() {
            this.b.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.a = j;
            ((Choreographer) r80.checkNotNull(this.d)).postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                createChoreographerInstanceInternal();
                return true;
            }
            if (i == 2) {
                addObserverInternal();
                return true;
            }
            if (i != 3) {
                return false;
            }
            removeObserverInternal();
            return true;
        }

        public void removeObserver() {
            this.b.sendEmptyMessage(3);
        }
    }

    public teh(@l1b Context context) {
        b bVarMaybeBuildDisplayHelper = maybeBuildDisplayHelper(context);
        this.b = bVarMaybeBuildDisplayHelper;
        this.c = bVarMaybeBuildDisplayHelper != null ? c.getInstance() : null;
        this.k = ij1.b;
        this.l = ij1.b;
        this.f = -1.0f;
        this.i = 1.0f;
        this.j = 0;
    }

    private static boolean adjustmentAllowed(long j, long j2) {
        return Math.abs(j - j2) <= x;
    }

    private void clearSurfaceFrameRate() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.e) == null || this.j == Integer.MIN_VALUE || this.h == 0.0f) {
            return;
        }
        this.h = 0.0f;
        a.setSurfaceFrameRate(surface, 0.0f);
    }

    private static long closestVsync(long j, long j2, long j3) {
        long j4;
        long j5 = j2 + (((j - j2) / j3) * j3);
        if (j <= j5) {
            j4 = j5 - j3;
        } else {
            j5 = j3 + j5;
            j4 = j5;
        }
        return j5 - j < j - j4 ? j5 : j4;
    }

    @l1b
    private b maybeBuildDisplayHelper(@l1b Context context) {
        DisplayManager displayManager;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) {
            return null;
        }
        return new b(displayManager);
    }

    private void resetAdjustment() {
        this.m = 0L;
        this.p = -1L;
        this.n = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDefaultDisplayRefreshRateParams(@l1b Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.k = refreshRate;
            this.l = (refreshRate * 80) / 100;
        } else {
            q49.w(r, "Unable to query display refresh rate");
            this.k = ij1.b;
            this.l = ij1.b;
        }
    }

    private void updateSurfaceMediaFrameRate() {
        if (Build.VERSION.SDK_INT < 30 || this.e == null) {
            return;
        }
        float frameRate = this.a.isSynced() ? this.a.getFrameRate() : this.f;
        float f = this.g;
        if (frameRate == f) {
            return;
        }
        if (frameRate != -1.0f && f != -1.0f) {
            if (Math.abs(frameRate - this.g) < ((!this.a.isSynced() || this.a.getMatchingFrameDurationSumNs() < s) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (frameRate == -1.0f && this.a.getFramesWithoutSyncCount() < 30) {
            return;
        }
        this.g = frameRate;
        updateSurfacePlaybackFrameRate(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    private void updateSurfacePlaybackFrameRate(boolean z) {
        Surface surface;
        float f;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.e) == null || this.j == Integer.MIN_VALUE) {
            return;
        }
        if (this.d) {
            float f2 = this.g;
            if (f2 != -1.0f) {
                f = f2 * this.i;
            } else {
                f = 0.0f;
            }
        } else {
            f = 0.0f;
        }
        if (z || this.h != f) {
            this.h = f;
            a.setSurfaceFrameRate(surface, f);
        }
    }

    public long adjustReleaseTime(long j) {
        long j2;
        if (this.p == -1 || !this.a.isSynced()) {
            j2 = j;
        } else {
            long frameDurationNs = this.q + ((long) ((this.a.getFrameDurationNs() * (this.m - this.p)) / this.i));
            if (adjustmentAllowed(j, frameDurationNs)) {
                j2 = frameDurationNs;
            } else {
                resetAdjustment();
                j2 = j;
            }
        }
        this.n = this.m;
        this.o = j2;
        c cVar = this.c;
        if (cVar == null || this.k == ij1.b) {
            return j2;
        }
        long j3 = cVar.a;
        return j3 == ij1.b ? j2 : closestVsync(j2, j3, this.k) - this.l;
    }

    public void onFormatChanged(float f) {
        this.f = f;
        this.a.reset();
        updateSurfaceMediaFrameRate();
    }

    public void onNextFrame(long j) {
        long j2 = this.n;
        if (j2 != -1) {
            this.p = j2;
            this.q = this.o;
        }
        this.m++;
        this.a.onNextFrame(j * 1000);
        updateSurfaceMediaFrameRate();
    }

    public void onPlaybackSpeed(float f) {
        this.i = f;
        resetAdjustment();
        updateSurfacePlaybackFrameRate(false);
    }

    public void onPositionReset() {
        resetAdjustment();
    }

    public void onStarted() {
        this.d = true;
        resetAdjustment();
        if (this.b != null) {
            ((c) r80.checkNotNull(this.c)).addObserver();
            this.b.register();
        }
        updateSurfacePlaybackFrameRate(false);
    }

    public void onStopped() {
        this.d = false;
        b bVar = this.b;
        if (bVar != null) {
            bVar.unregister();
            ((c) r80.checkNotNull(this.c)).removeObserver();
        }
        clearSurfaceFrameRate();
    }

    public void onSurfaceChanged(@l1b Surface surface) {
        if (this.e == surface) {
            return;
        }
        clearSurfaceFrameRate();
        this.e = surface;
        updateSurfacePlaybackFrameRate(true);
    }

    public void setChangeFrameRateStrategy(int i) {
        if (this.j == i) {
            return;
        }
        this.j = i;
        updateSurfacePlaybackFrameRate(true);
    }
}
