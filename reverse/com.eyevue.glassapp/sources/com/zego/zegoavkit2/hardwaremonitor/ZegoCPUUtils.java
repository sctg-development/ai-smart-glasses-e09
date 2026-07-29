package com.zego.zegoavkit2.hardwaremonitor;

import android.os.Process;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoCPUUtils {
    private RandomAccessFile appProcStatFile;
    private RandomAccessFile sysProcStatFile;
    private long tickInHz = 0;
    private final int cpuCount = Runtime.getRuntime().availableProcessors();
    private float appCpuUseTimeLast = 0.0f;
    private float appCpuUsage = 0.0f;
    private long sysCpuTotalTimeLast = 0;
    private long sysCpuIdelTimeLast = 0;
    private float sysCpuUsage = 0.0f;

    public ZegoCPUUtils() {
        try {
            this.appProcStatFile = new RandomAccessFile(String.format("/proc/%d/stat", Integer.valueOf(Process.myPid())), "r");
        } catch (IOException unused) {
        }
        try {
            this.sysProcStatFile = new RandomAccessFile("proc/stat", "r");
        } catch (IOException unused2) {
        }
    }

    private static String[] getStrsFromFile(RandomAccessFile randomAccessFile) {
        String line;
        if (randomAccessFile == null) {
            return null;
        }
        try {
            randomAccessFile.seek(0L);
            line = randomAccessFile.readLine();
        } catch (IOException unused) {
            line = null;
        }
        if (line.isEmpty()) {
            return null;
        }
        return line.split("\\s+");
    }

    private void updateCpuUsage() {
        long jCurrentTimeMillis;
        long j;
        String[] strsFromFile = getStrsFromFile(this.appProcStatFile);
        if (strsFromFile == null || strsFromFile.length < 52) {
            return;
        }
        long j2 = (long) (((((Long.parseLong(strsFromFile[13]) + Long.parseLong(strsFromFile[14])) + Long.parseLong(strsFromFile[15])) + Long.parseLong(strsFromFile[16])) * 1000.0f) / this.tickInHz);
        String[] strsFromFile2 = getStrsFromFile(this.sysProcStatFile);
        if (strsFromFile2 == null || strsFromFile2.length < 8) {
            jCurrentTimeMillis = System.currentTimeMillis() * ((long) this.cpuCount);
            j = jCurrentTimeMillis;
        } else {
            long j3 = Long.parseLong(strsFromFile2[1]) + Long.parseLong(strsFromFile2[2]) + Long.parseLong(strsFromFile2[3]) + Long.parseLong(strsFromFile2[4]) + Long.parseLong(strsFromFile2[5]) + Long.parseLong(strsFromFile2[6]) + Long.parseLong(strsFromFile2[7]);
            long j4 = Long.parseLong(strsFromFile2[4]) + Long.parseLong(strsFromFile2[5]);
            float f = j3 * 1000.0f;
            long j5 = this.tickInHz;
            jCurrentTimeMillis = (long) (f / j5);
            j = (long) ((j4 * 1000.0f) / j5);
        }
        long j6 = this.sysCpuIdelTimeLast;
        if (j < j6) {
            return;
        }
        float f2 = j2;
        float f3 = jCurrentTimeMillis - this.sysCpuTotalTimeLast;
        this.appCpuUsage = ((f2 - this.appCpuUseTimeLast) * 100.0f) / f3;
        this.sysCpuUsage = ((f3 - (j - j6)) * 100.0f) / f3;
        this.appCpuUseTimeLast = f2;
        this.sysCpuIdelTimeLast = j;
        this.sysCpuTotalTimeLast = jCurrentTimeMillis;
    }

    public double[] getCpuUsage() {
        double[] dArr;
        synchronized (this) {
            updateCpuUsage();
            float f = this.appCpuUsage;
            double d = ((double) f) > 0.0d ? f : 0.0d;
            float f2 = this.sysCpuUsage;
            dArr = new double[]{d, ((double) f2) > 0.0d ? f2 : 0.0d};
        }
        return dArr;
    }

    public void setTimeTick(long time_tick) {
        this.tickInHz = time_tick;
    }
}
