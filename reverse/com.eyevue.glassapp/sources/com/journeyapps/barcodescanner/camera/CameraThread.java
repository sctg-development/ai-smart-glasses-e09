package com.journeyapps.barcodescanner.camera;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes5.dex */
class CameraThread {
    private static final String TAG = "CameraThread";
    private static CameraThread instance;
    private Handler handler;
    private HandlerThread thread;
    private int openCount = 0;
    private final Object LOCK = new Object();

    private CameraThread() {
    }

    private void checkRunning() {
        synchronized (this.LOCK) {
            try {
                if (this.handler == null) {
                    if (this.openCount <= 0) {
                        throw new IllegalStateException("CameraThread is not open");
                    }
                    HandlerThread handlerThread = new HandlerThread(TAG);
                    this.thread = handlerThread;
                    handlerThread.start();
                    this.handler = new Handler(this.thread.getLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static CameraThread getInstance() {
        if (instance == null) {
            instance = new CameraThread();
        }
        return instance;
    }

    private void quit() {
        synchronized (this.LOCK) {
            this.thread.quit();
            this.thread = null;
            this.handler = null;
        }
    }

    public void decrementInstances() {
        synchronized (this.LOCK) {
            try {
                int i = this.openCount - 1;
                this.openCount = i;
                if (i == 0) {
                    quit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void enqueue(Runnable runnable) {
        synchronized (this.LOCK) {
            checkRunning();
            this.handler.post(runnable);
        }
    }

    public void enqueueDelayed(Runnable runnable, long j) {
        synchronized (this.LOCK) {
            checkRunning();
            this.handler.postDelayed(runnable, j);
        }
    }

    public void incrementAndEnqueue(Runnable runnable) {
        synchronized (this.LOCK) {
            this.openCount++;
            enqueue(runnable);
        }
    }
}
