package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import defpackage.bn4;
import defpackage.f4h;
import defpackage.l1b;
import defpackage.mu6;
import defpackage.q49;
import defpackage.r80;
import defpackage.xp7;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class PlaceholderSurface extends Surface {
    public static final String d = "PlaceholderSurface";
    public static int e;
    public static boolean f;
    public final boolean a;
    public final b b;
    public boolean c;

    public static class b extends HandlerThread implements Handler.Callback {
        public static final int f = 1;
        public static final int m = 2;
        public bn4 a;
        public Handler b;

        @l1b
        public Error c;

        @l1b
        public RuntimeException d;

        @l1b
        public PlaceholderSurface e;

        public b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        private void initInternal(int i) throws mu6.a {
            r80.checkNotNull(this.a);
            this.a.init(i);
            this.e = new PlaceholderSurface(this, this.a.getSurfaceTexture(), i != 0);
        }

        private void releaseInternal() {
            r80.checkNotNull(this.a);
            this.a.release();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            try {
                if (i != 1) {
                    if (i != 2) {
                        return true;
                    }
                    try {
                        releaseInternal();
                    } catch (Throwable th) {
                        try {
                            q49.e(PlaceholderSurface.d, "Failed to release placeholder surface", th);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    initInternal(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e) {
                    q49.e(PlaceholderSurface.d, "Failed to initialize placeholder surface", e);
                    this.c = e;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e2) {
                    q49.e(PlaceholderSurface.d, "Failed to initialize placeholder surface", e2);
                    this.d = e2;
                    synchronized (this) {
                        notify();
                    }
                } catch (mu6.a e3) {
                    q49.e(PlaceholderSurface.d, "Failed to initialize placeholder surface", e3);
                    this.d = new IllegalStateException(e3);
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th2) {
                synchronized (this) {
                    notify();
                    throw th2;
                }
            }
        }

        public PlaceholderSurface init(int i) {
            boolean z;
            start();
            this.b = new Handler(getLooper(), this);
            this.a = new bn4(this.b);
            synchronized (this) {
                z = false;
                this.b.obtainMessage(1, i, 0).sendToTarget();
                while (this.e == null && this.d == null && this.c == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.c;
            if (error == null) {
                return (PlaceholderSurface) r80.checkNotNull(this.e);
            }
            throw error;
        }

        public void release() {
            r80.checkNotNull(this.b);
            this.b.sendEmptyMessage(2);
        }
    }

    private static int getSecureMode(Context context) {
        try {
            if (mu6.isProtectedContentExtensionSupported(context)) {
                return mu6.isSurfacelessContextExtensionSupported() ? 1 : 2;
            }
            return 0;
        } catch (mu6.a e2) {
            q49.e(d, "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean isSecureSupported(Context context) {
        try {
            if (!f) {
                e = getSecureMode(context);
                f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return e != 0;
    }

    public static PlaceholderSurface newInstance(Context context, boolean z) {
        r80.checkState(!z || isSecureSupported(context));
        return new b().init(z ? e : 0);
    }

    @Deprecated
    @xp7(imports = {"androidx.media3.exoplayer.video.PlaceholderSurface"}, replacement = "PlaceholderSurface.newInstance(context, secure)")
    public static PlaceholderSurface newInstanceV17(Context context, boolean z) {
        return newInstance(context, z);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.b) {
            try {
                if (!this.c) {
                    this.b.release();
                    this.c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private PlaceholderSurface(b bVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = bVar;
        this.a = z;
    }
}
