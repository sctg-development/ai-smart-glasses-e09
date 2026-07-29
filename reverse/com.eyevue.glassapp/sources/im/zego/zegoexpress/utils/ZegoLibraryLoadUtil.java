package im.zego.zegoexpress.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class ZegoLibraryLoadUtil {
    private static final int BUFFER_SIZE = 65536;
    private static final String VERSION_FILE_NAME_TEMPLATE = "cur_ver_%d.txt";

    private static boolean copyFile(File srcFile, File targetFile) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        File parentFile = targetFile.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(srcFile));
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(targetFile, false));
                try {
                    byte[] bArr = new byte[65536];
                    int i = 0;
                    while (true) {
                        int i2 = bufferedInputStream2.read(bArr, 0, 65536);
                        if (i2 == -1) {
                            bufferedOutputStream.flush();
                            bufferedInputStream2.close();
                            bufferedOutputStream.close();
                            return true;
                        }
                        bufferedOutputStream.write(bArr, 0, i2);
                        i++;
                        if (i % 10 == 0) {
                            bufferedOutputStream.flush();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = null;
        }
    }

    private static File getCustomizeLibDir(Context context, String subDirName) {
        return new File(context.getDir("libs", 0), subDirName);
    }

    private static String[] getSupportABIs() {
        return Build.SUPPORTED_ABIS;
    }

    private static int getVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static boolean loadSoFile(String fileName, Context context, boolean enableExtractLibFromAPK) {
        File customizeLibDir = getCustomizeLibDir(context, ArchiveStreamFactory.APK);
        File file = new File(customizeLibDir, versionFileName(getVersionCode(context)));
        File file2 = new File(customizeLibDir, fileName);
        Log.e("ZegoSoLoadUtil", "unzip " + fileName + " from apk, errorCode: " + ((!(file.exists() && file2.exists()) && enableExtractLibFromAPK) ? unzipSo(context, fileName, file2, file) : 0) + " enableExtractLibFromAPK: " + enableExtractLibFromAPK);
        System.load(file2.getPath());
        return true;
    }

    public static boolean loadSpecialLibrary(String customizeSoPath, Context context) throws Throwable {
        File file = new File(customizeSoPath);
        if (!file.exists()) {
            return false;
        }
        try {
            System.load(customizeSoPath);
            return true;
        } catch (UnsatisfiedLinkError unused) {
            File file2 = new File(getCustomizeLibDir(context, "ext"), file.getName());
            if (!file2.exists() || file2.length() != file.length()) {
                try {
                    copyFile(file, file2);
                } catch (Exception e) {
                    Log.e("ZEGO", String.format("copyFile from %s to %s failed", file, file2), e);
                }
            }
            System.load(file2.getAbsolutePath());
            return true;
        }
    }

    private static int unzipSo(Context context, String libName, File targetFile, File versionFile) {
        String packageCodePath = context.getPackageCodePath();
        for (String str : getSupportABIs()) {
            try {
                if (unzipSpecialABISo(packageCodePath, libName, str, targetFile)) {
                    return versionFile.createNewFile() ? 0 : -1;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return -2;
            }
        }
        return -3;
    }

    private static boolean unzipSpecialABISo(String str, String str2, String str3, File file) throws Throwable {
        ZipInputStream zipInputStream = null;
        BufferedOutputStream bufferedOutputStream = null;
        zipInputStream = null;
        zipInputStream = null;
        try {
            try {
                ZipInputStream zipInputStream2 = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
                while (true) {
                    try {
                        ZipEntry nextEntry = zipInputStream2.getNextEntry();
                        if (nextEntry == null) {
                            zipInputStream2.close();
                            break;
                        }
                        String name = nextEntry.getName();
                        if (name.contains("../")) {
                            throw new SecurityException("unsecurity zip file!");
                        }
                        if (name.startsWith("lib/") && name.startsWith(str3, 4) && name.endsWith(str2)) {
                            byte[] bArr = new byte[65536];
                            File parentFile = file.getParentFile();
                            if (!parentFile.exists()) {
                                parentFile.mkdirs();
                            }
                            try {
                                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file), 65536);
                                while (true) {
                                    try {
                                        int i = zipInputStream2.read(bArr, 0, 65536);
                                        if (i == -1) {
                                            bufferedOutputStream2.flush();
                                            bufferedOutputStream2.close();
                                            zipInputStream2.close();
                                            return true;
                                        }
                                        bufferedOutputStream2.write(bArr, 0, i);
                                    } catch (Throwable th) {
                                        th = th;
                                        bufferedOutputStream = bufferedOutputStream2;
                                        if (bufferedOutputStream != null) {
                                            bufferedOutputStream.close();
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        zipInputStream = zipInputStream2;
                        e.printStackTrace();
                        if (zipInputStream != null) {
                            zipInputStream.close();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        zipInputStream = zipInputStream2;
                        if (zipInputStream != null) {
                            zipInputStream.close();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e2) {
            e = e2;
        }
        return false;
    }

    private static String versionFileName(int versionCode) {
        return String.format(VERSION_FILE_NAME_TEMPLATE, Integer.valueOf(versionCode));
    }
}
