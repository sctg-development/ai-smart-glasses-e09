package com.zego.ve;

import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* JADX INFO: loaded from: classes6.dex */
public class VSurView implements SurfaceHolder.Callback {
    private long pthis = 0;
    private SurfaceView mSurView = null;
    private final Object lock = new Object();

    private static native int on_surface_changed(long j, SurfaceHolder surfaceHolder, int i, int i2, int i3);

    private static native int on_surface_created(long j, SurfaceHolder surfaceHolder);

    private static native int on_surface_destroyed(long j, SurfaceHolder surfaceHolder);

    public int removeView() {
        synchronized (this.lock) {
            try {
                SurfaceView surfaceView = this.mSurView;
                if (surfaceView != null) {
                    SurfaceHolder holder = surfaceView.getHolder();
                    if (holder != null) {
                        holder.removeCallback(this);
                    }
                    this.mSurView = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return 0;
    }

    public int setThis(long j) {
        synchronized (this.lock) {
            this.pthis = j;
        }
        return 0;
    }

    public int setView(SurfaceView surfaceView) {
        SurfaceHolder holder;
        synchronized (this.lock) {
            try {
                removeView();
                this.mSurView = surfaceView;
                if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
                    holder.addCallback(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return 0;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        synchronized (this.lock) {
            try {
                long j = this.pthis;
                if (j != 0) {
                    on_surface_changed(j, surfaceHolder, i, i2, i3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        synchronized (this.lock) {
            try {
                long j = this.pthis;
                if (j != 0) {
                    on_surface_created(j, surfaceHolder);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        synchronized (this.lock) {
            try {
                long j = this.pthis;
                if (j != 0) {
                    on_surface_destroyed(j, surfaceHolder);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
