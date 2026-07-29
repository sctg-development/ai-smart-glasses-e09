package com.zego.zegoavkit2.utils;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.blankj.utilcode.util.f;
import defpackage.j9h;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class SysUtil {
    private static void closeReader(Reader br) {
        if (br != null) {
            try {
                br.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static int getAPILevel() {
        return Build.VERSION.SDK_INT;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static int getCPUCores() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        Exception e;
        int i;
        try {
            bufferedReader = new BufferedReader(new FileReader("/sys/devices/system/cpu/present"));
            try {
                try {
                    i = Integer.parseInt(bufferedReader.readLine().trim().split("-")[1]) + 1;
                    try {
                        bufferedReader.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    i = 0;
                }
            } catch (Throwable th2) {
                th = th2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e6) {
            bufferedReader = null;
            e = e6;
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            throw th;
        }
        if (i != 0) {
            return i;
        }
        try {
            return new File("/sys/devices/system/cpu").listFiles(new FileFilter() { // from class: com.zego.zegoavkit2.utils.SysUtil.1
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    return file.getName().matches("cpu\\d+");
                }
            }).length;
        } catch (Exception e7) {
            e7.printStackTrace();
            return i;
        }
    }

    public static String getCPUFreq() throws Throwable {
        int i;
        int cPUCores = getCPUCores();
        int i2 = 0;
        for (int i3 = 0; i3 < cPUCores; i3++) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/sys/devices/system/cpu/cpu" + i3 + "/cpufreq/cpuinfo_max_freq"));
                int i4 = Integer.parseInt(bufferedReader.readLine());
                if (i4 > i2) {
                    i2 = i4;
                }
                bufferedReader.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (i2 == 0) {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/cpuinfo"));
                while (true) {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.contains("CPU MHz") && (i = Integer.parseInt(line.trim().split(j9h.c)[1].trim())) > i2) {
                        i2 = i;
                    }
                }
                bufferedReader2.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            i2 *= 1000;
        }
        return String.valueOf(i2 / 1000);
    }

    public static String getCarrierName(Context context) {
        if (context == null) {
            return null;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            try {
                return telephonyManager.getNetworkOperatorName();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    public static String getOsInfo() {
        return (Build.MANUFACTURER + j9h.c + Build.VERSION.RELEASE + j9h.c + Build.MODEL + j9h.c + Build.VERSION.SDK_INT + j9h.c + Build.BRAND).replaceAll(",", ".");
    }

    public static String getPreferredLanguage() {
        return Locale.getDefault().toLanguageTag();
    }

    public static String getSoCModel() throws Throwable {
        String prop;
        String soCModelFromCPUInfo = getSoCModelFromCPUInfo();
        if (isValidSoCModel(soCModelFromCPUInfo)) {
            prop = soCModelFromCPUInfo.split(f.z)[0];
        } else {
            prop = readProp("ro.board.platform");
            if (!isValidSoCModel(prop)) {
                prop = Build.HARDWARE;
                if (!isValidSoCModel(prop) && prop == null) {
                    prop = "";
                }
            }
        }
        return prop.toLowerCase();
    }

    public static String getSoCModelFromCPUInfo() {
        BufferedReader bufferedReader;
        File file = new File("/proc/cpuinfo");
        String strGroup = "";
        if (file.exists() && file.canRead()) {
            BufferedReader bufferedReader2 = null;
            try {
                bufferedReader = new BufferedReader(new FileReader(file), 8192);
                try {
                    for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                        if (line.startsWith("Hardware")) {
                            Matcher matcher = Pattern.compile("sm\\d+.*").matcher(line.toLowerCase());
                            if (matcher.find()) {
                                strGroup = matcher.toMatchResult().group(0);
                                break;
                            }
                            Matcher matcher2 = Pattern.compile("sdm\\d+.*").matcher(line.toLowerCase());
                            if (matcher2.find()) {
                                strGroup = matcher2.toMatchResult().group(0);
                                break;
                            }
                            Matcher matcher3 = Pattern.compile("msm\\d+.*").matcher(line.toLowerCase());
                            if (matcher3.find()) {
                                strGroup = matcher3.toMatchResult().group(0);
                                break;
                            }
                            Matcher matcher4 = Pattern.compile("apq\\d+.*").matcher(line.toLowerCase());
                            if (matcher4.find()) {
                                strGroup = matcher4.toMatchResult().group(0);
                                break;
                            }
                            Matcher matcher5 = Pattern.compile("((waipio)|(lahaina)|(kona)|(huracan)|(hana)|(napali)|(nairo)|(lito)|(atoll)|(trinket)|(bengal))").matcher(line.toLowerCase());
                            if (matcher5.find()) {
                                strGroup = matcher5.toMatchResult().group(0);
                                break;
                            }
                            Matcher matcher6 = Pattern.compile("kirin\\d+.*").matcher(line.toLowerCase());
                            if (matcher6.find()) {
                                strGroup = matcher6.toMatchResult().group(0);
                                break;
                            }
                            Matcher matcher7 = Pattern.compile("hi\\d+.*").matcher(line.toLowerCase());
                            if (matcher7.find()) {
                                strGroup = matcher7.toMatchResult().group(0);
                                break;
                            }
                            Matcher matcher8 = Pattern.compile("mt\\d+.*").matcher(line.toLowerCase());
                            if (matcher8.find()) {
                                strGroup = matcher8.toMatchResult().group(0);
                                break;
                            }
                            Matcher matcher9 = Pattern.compile("kompanio\\d+.*").matcher(line.toLowerCase());
                            if (matcher9.find()) {
                                strGroup = matcher9.toMatchResult().group(0);
                                break;
                            }
                            Matcher matcher10 = Pattern.compile("(samsung)?e(xynos)?\\d+.*").matcher(line.toLowerCase());
                            if (matcher10.find()) {
                                strGroup = matcher10.toMatchResult().group(0);
                                break;
                            }
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    bufferedReader2 = bufferedReader;
                    e.printStackTrace();
                    bufferedReader = bufferedReader2;
                }
            } catch (Exception e2) {
                e = e2;
            }
            closeReader(bufferedReader);
        }
        return strGroup;
    }

    public static String getTimeZone() {
        return TimeZone.getDefault().getID();
    }

    public static String getVersion() {
        return Build.VERSION.RELEASE.replaceAll(",", ".");
    }

    public static boolean isValidSoCModel(String socModel) {
        if (socModel != null && !socModel.isEmpty()) {
            String lowerCase = socModel.trim().toLowerCase();
            if (Pattern.matches("^sm\\d+.*", lowerCase) || Pattern.matches("^sdm\\d+.*", lowerCase) || Pattern.matches("^msm\\d+.*", lowerCase) || Pattern.matches("^apq\\d+.*", lowerCase) || Pattern.matches("^((waipio)|(lahaina)|(kona)|(huracan)|(hana)|(napali)|(nairo)|(lito)|(atoll)|(trinket)|(bengal))", lowerCase) || Pattern.matches("^kirin\\d+.*", lowerCase) || Pattern.matches("^hi\\d+.*", lowerCase) || Pattern.matches("^mt\\d+.*", lowerCase) || Pattern.matches("^kompanio\\d+.*", lowerCase) || Pattern.matches("^(samsung)?e(xynos)?\\d+.*", lowerCase)) {
                return true;
            }
        }
        return false;
    }

    public static String readProp(String propName) throws Throwable {
        Process processStart;
        BufferedReader bufferedReader = null;
        try {
            processStart = new ProcessBuilder(new String[0]).command("getprop", propName).redirectErrorStream(true).start();
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processStart.getInputStream()));
                try {
                    String line = bufferedReader2.readLine();
                    String str = line != null ? line : "";
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused) {
                    }
                    processStart.destroy();
                    return str;
                } catch (Exception unused2) {
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (processStart != null) {
                        processStart.destroy();
                    }
                    return "";
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused4) {
                        }
                    }
                    if (processStart == null) {
                        throw th;
                    }
                    processStart.destroy();
                    throw th;
                }
            } catch (Exception unused5) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused6) {
            processStart = null;
        } catch (Throwable th3) {
            th = th3;
            processStart = null;
        }
    }
}
