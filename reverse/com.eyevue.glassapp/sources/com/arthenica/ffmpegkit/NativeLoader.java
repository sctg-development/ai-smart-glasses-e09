package com.arthenica.ffmpegkit;

import android.os.Build;
import com.arthenica.smartexception.java.Exceptions;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class NativeLoader {
    static final String[] FFMPEG_LIBRARIES = {"avutil", "swscale", "swresample", "avcodec", "avformat", "avfilter", "avdevice"};
    static final String[] LIBRARIES_LINKED_WITH_CXX = {"chromaprint", "openh264", "rubberband", "snappy", "srt", "tesseract", "x265", "zimg", "libilbc"};

    public static void enableRedirection() {
        if (isTestModeDisabled()) {
            FFmpegKitConfig.enableRedirection();
        }
    }

    public static String getDeviceDebugInformation() {
        return "brand: " + Build.BRAND + ", model: " + Build.MODEL + ", device: " + Build.DEVICE + ", api level: " + Build.VERSION.SDK_INT + ", abis: " + FFmpegKitConfig.argumentsToString(Build.SUPPORTED_ABIS) + ", 32bit abis: " + FFmpegKitConfig.argumentsToString(Build.SUPPORTED_32_BIT_ABIS) + ", 64bit abis: " + FFmpegKitConfig.argumentsToString(Build.SUPPORTED_64_BIT_ABIS);
    }

    public static boolean isTestModeDisabled() {
        return System.getProperty("enable.ffmpeg.kit.test.mode") == null;
    }

    public static String loadAbi() {
        return isTestModeDisabled() ? AbiDetect.getAbi() : Abi.ABI_X86_64.getName();
    }

    public static String loadBuildDate() {
        return isTestModeDisabled() ? FFmpegKitConfig.getBuildDate() : new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
    }

    private static List<String> loadExternalLibraries() {
        return isTestModeDisabled() ? Packages.getExternalLibraries() : Collections.emptyList();
    }

    public static boolean loadFFmpeg() {
        return false;
    }

    public static void loadFFmpegKit(boolean z) {
        boolean z2 = false;
        if (!z && "arm-v7a".equals(loadNativeAbi())) {
            try {
                loadLibrary("ffmpegkit_armv7a_neon");
                z2 = true;
                AbiDetect.setArmV7aNeonLoaded();
            } catch (Error e) {
                android.util.Log.i("ffmpeg-kit", String.format("NEON supported armeabi-v7a ffmpegkit library not found. Loading default armeabi-v7a library.%s", Exceptions.getStackTraceString(e)));
            }
        }
        if (z2) {
            return;
        }
        loadLibrary("ffmpegkit");
    }

    public static void loadFFmpegKitAbiDetect() {
        loadLibrary("ffmpegkit_abidetect");
    }

    public static boolean loadIsLTSBuild() {
        if (isTestModeDisabled()) {
            return AbiDetect.isNativeLTSBuild();
        }
        return true;
    }

    private static void loadLibrary(String str) {
        if (isTestModeDisabled()) {
            try {
                System.loadLibrary(str);
            } catch (UnsatisfiedLinkError e) {
                throw new Error(String.format("FFmpegKit failed to start on %s.", getDeviceDebugInformation()), e);
            }
        }
    }

    public static int loadLogLevel() {
        return isTestModeDisabled() ? FFmpegKitConfig.getNativeLogLevel() : Level.AV_LOG_DEBUG.getValue();
    }

    private static String loadNativeAbi() {
        return isTestModeDisabled() ? AbiDetect.getNativeAbi() : Abi.ABI_X86_64.getName();
    }

    public static String loadPackageName() {
        return isTestModeDisabled() ? Packages.getPackageName() : "test";
    }

    public static String loadVersion() {
        if (isTestModeDisabled()) {
            return FFmpegKitConfig.getVersion();
        }
        return loadIsLTSBuild() ? String.format("%s-lts", "6.0") : "6.0";
    }
}
