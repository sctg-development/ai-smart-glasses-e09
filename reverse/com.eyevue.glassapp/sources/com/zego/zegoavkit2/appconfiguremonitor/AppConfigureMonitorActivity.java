package com.zego.zegoavkit2.appconfiguremonitor;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;

/* JADX INFO: loaded from: classes6.dex */
class AppConfigureMonitorActivity {
    private DisplayManager.DisplayListener display_listener_;
    private Context mContext;
    private long mThis;
    private int task_delay_internal_ = 100;
    private Handler mUIHandler = new Handler(Looper.getMainLooper());

    public static native void onAppOrientationChanged(long pThis, int orientation);

    public void StartDisplayListener() {
        this.display_listener_ = new DisplayManager.DisplayListener() { // from class: com.zego.zegoavkit2.appconfiguremonitor.AppConfigureMonitorActivity.1
            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayAdded(int displayId) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayChanged(int displayId) {
                AppConfigureMonitorActivity.this.mUIHandler.postDelayed(new Runnable() { // from class: com.zego.zegoavkit2.appconfiguremonitor.AppConfigureMonitorActivity.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AppConfigureMonitorActivity.this.UpdateOrientationManual();
                    }
                }, AppConfigureMonitorActivity.this.task_delay_internal_);
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayRemoved(int displayId) {
            }
        };
        ((DisplayManager) this.mContext.getSystemService("display")).registerDisplayListener(this.display_listener_, this.mUIHandler);
    }

    public void StopDisplayListener() {
        ((DisplayManager) this.mContext.getSystemService("display")).unregisterDisplayListener(this.display_listener_);
        this.display_listener_ = null;
    }

    public synchronized void UpdateOrientationManual() {
        Display display;
        if (this.mContext != null) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            int i = runningAppProcessInfo.importance;
            if ((i == 100 || i == 200) && (display = ((DisplayManager) this.mContext.getSystemService("display")).getDisplay(0)) != null) {
                onAppOrientationChanged(this.mThis, display.getRotation());
            }
        }
    }

    public synchronized int init(Context ctx) {
        this.mContext = ctx;
        if (ctx == null) {
            return -1;
        }
        StartDisplayListener();
        return 0;
    }

    public void setThis(long pThis) {
        this.mThis = pThis;
    }

    public synchronized int uninit() {
        if (this.mContext == null) {
            return -1;
        }
        StopDisplayListener();
        this.mContext = null;
        return 0;
    }
}
