package com.zego.zegoavkit2.hardwaremonitor;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoMEMUtils {
    public static double getAppUsedMemory(Context context, int pid) {
        return Build.VERSION.SDK_INT < 28 ? getPSSFromActivityManager(context, pid) : getPSSFromDebug();
    }

    private static double getPSSFromActivityManager(Context context, int pid) {
        if (pid < 0) {
            return 0.0d;
        }
        try {
            return ((double) ((ActivityManager) context.getSystemService("activity")).getProcessMemoryInfo(new int[]{pid})[0].getTotalPss()) / 1024.0d;
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0d;
        }
    }

    private static double getPSSFromDebug() {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        return ((double) memoryInfo.getTotalPss()) / 1024.0d;
    }

    public static double getTotalMemory(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return (memoryInfo.totalMem / 1024.0d) / 1024.0d;
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0d;
        }
    }

    public static double getUsedMemory(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return ((memoryInfo.totalMem - memoryInfo.availMem) / 1024.0d) / 1024.0d;
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0d;
        }
    }
}
