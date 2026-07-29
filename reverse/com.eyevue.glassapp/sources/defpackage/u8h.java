package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.StatFs;
import android.util.Log;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class u8h {
    public static final String a = "HEAD";
    public static final String b = "Range";
    public static final String c = "If-Match";
    public static final String d = "User-Agent";
    public static final String e = "Content-Length";
    public static final String f = "Content-Range";
    public static final String g = "Etag";
    public static final String h = "Transfer-Encoding";
    public static final String i = "Accept-Ranges";
    public static final String j = "Content-Disposition";
    public static final String k = "chunked";
    public static final int l = -1;
    public static final int m = 416;
    public static c n = new b();

    public static class a implements ThreadFactory {
        public final /* synthetic */ String a;
        public final /* synthetic */ boolean b;

        public a(String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@kya Runnable runnable) {
            Thread thread = new Thread(runnable, this.a);
            thread.setDaemon(this.b);
            return thread;
        }
    }

    public static class b implements c {
        @Override // u8h.c
        public void d(String str, String str2) {
        }

        @Override // u8h.c
        public void e(String str, String str2, Exception exc) {
        }

        @Override // u8h.c
        public void i(String str, String str2) {
        }

        @Override // u8h.c
        public void w(String str, String str2) {
        }
    }

    public interface c {
        void d(String str, String str2);

        void e(String str, String str2, Exception exc);

        void i(String str, String str2);

        void w(String str, String str2);
    }

    public static void addDefaultUserAgent(@kya ge4 ge4Var) {
        ge4Var.addHeader("User-Agent", "OkDownload/1.0.7");
    }

    public static void addRequestHeaderFields(@kya Map<String, List<String>> map, @kya ge4 ge4Var) {
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                ge4Var.addHeader(key, it.next());
            }
        }
    }

    public static void addUserRequestHeaderField(@kya Map<String, List<String>> map, @kya ge4 ge4Var) throws IOException {
        inspectUserHeader(map);
        addRequestHeaderFields(map, ge4Var);
    }

    public static void assembleBlock(@kya rf4 rf4Var, @kya kb1 kb1Var, long j2, boolean z) {
        int iDetermineBlockCount = ajb.with().downloadStrategy().isUseMultiBlock(z) ? ajb.with().downloadStrategy().determineBlockCount(rf4Var, j2) : 1;
        kb1Var.resetBlockInfos();
        long j3 = iDetermineBlockCount;
        long j4 = j2 / j3;
        long j5 = 0;
        int i2 = 0;
        long j6 = 0;
        while (i2 < iDetermineBlockCount) {
            j5 += j6;
            j6 = i2 == 0 ? (j2 % j3) + j4 : j4;
            kb1Var.addBlock(new l41(j5, j6));
            i2++;
        }
    }

    public static boolean checkPermission(String str) {
        return ajb.with().context().checkCallingOrSelfPermission(str) == 0;
    }

    @kya
    public static ge4.b createDefaultConnectionFactory() {
        try {
            return (ge4.b) hf4.a.class.getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            return new tf4.b();
        }
    }

    @kya
    public static pf4 createDefaultDatabase(Context context) {
        try {
            return (pf4) Class.forName("com.liulishuo.okdownload.core.breakpoint.BreakpointStoreOnSQLite").getDeclaredConstructor(Context.class).newInstance(context);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            return new qb1();
        }
    }

    @kya
    public static pf4 createRemitDatabase(@kya pf4 pf4Var) {
        try {
            pf4Var = (pf4) pf4Var.getClass().getMethod("createRemitSelf", null).invoke(pf4Var, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        d(x8h.h, "Get final download store is " + pf4Var);
        return pf4Var;
    }

    public static void d(String str, String str2) {
        c cVar = n;
        if (cVar != null) {
            cVar.d(str, str2);
        }
    }

    public static void e(String str, String str2, Exception exc) {
        c cVar = n;
        if (cVar != null) {
            cVar.e(str, str2, exc);
        } else {
            Log.e(str, str2, exc);
        }
    }

    public static void enableConsoleLog() {
        n = null;
    }

    @l1b
    public static String getFilenameFromContentUri(@kya Uri uri) {
        Cursor cursorQuery = ajb.with().context().getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            cursorQuery.moveToFirst();
            return cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
        } finally {
            cursorQuery.close();
        }
    }

    public static long getFreeSpaceBytes(@kya StatFs statFs) {
        return statFs.getAvailableBytes();
    }

    public static c getLogger() {
        return n;
    }

    @SuppressFBWarnings({"DMI"})
    @kya
    public static File getParentFile(File file) {
        File parentFile = file.getParentFile();
        return parentFile == null ? new File(rc4.b) : parentFile;
    }

    public static long getSizeFromContentUri(@kya Uri uri) {
        Cursor cursorQuery = ajb.with().context().getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery == null) {
            return 0L;
        }
        try {
            cursorQuery.moveToFirst();
            return cursorQuery.getLong(cursorQuery.getColumnIndex("_size"));
        } finally {
            cursorQuery.close();
        }
    }

    public static String humanReadableBytes(long j2, boolean z) {
        int i2 = z ? 1000 : 1024;
        if (j2 < i2) {
            return j2 + " B";
        }
        double d2 = j2;
        double d3 = i2;
        int iLog = (int) (Math.log(d2) / Math.log(d3));
        StringBuilder sb = new StringBuilder();
        sb.append((z ? "kMGTPE" : "KMGTPE").charAt(iLog - 1));
        sb.append(z ? "" : "i");
        return String.format(Locale.ENGLISH, "%.1f %sB", Double.valueOf(d2 / Math.pow(d3, iLog)), sb.toString());
    }

    public static void i(String str, String str2) {
        c cVar = n;
        if (cVar != null) {
            cVar.i(str, str2);
        } else {
            Log.i(str, str2);
        }
    }

    public static void inspectUserHeader(@kya Map<String, List<String>> map) throws IOException {
        if (map.containsKey("If-Match") || map.containsKey("Range")) {
            throw new IOException("If-Match and Range only can be handle by internal!");
        }
    }

    public static boolean isCorrectFull(long j2, long j3) {
        return j2 == j3;
    }

    public static boolean isEmpty(@l1b CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static boolean isNetworkAvailable(ConnectivityManager connectivityManager) {
        if (connectivityManager == null) {
            w(x8h.h, "failed to get connectivity manager!");
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public static boolean isNetworkNotOnWifiType(ConnectivityManager connectivityManager) {
        if (connectivityManager == null) {
            w(x8h.h, "failed to get connectivity manager!");
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo == null || activeNetworkInfo.getType() != 1;
    }

    public static boolean isUriContentScheme(@kya Uri uri) {
        return uri.getScheme().equals("content");
    }

    public static boolean isUriFileScheme(@kya Uri uri) {
        return uri.getScheme().equals("file");
    }

    @l1b
    public static String md5(String str) {
        byte[] bArrDigest;
        try {
            bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            bArrDigest = null;
        }
        if (bArrDigest == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
        for (byte b2 : bArrDigest) {
            int i2 = b2 & 255;
            if (i2 < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i2));
        }
        return sb.toString();
    }

    public static long parseContentLength(@l1b String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            d(x8h.h, "parseContentLength failed parse for '" + str + "'");
            return -1L;
        }
    }

    public static long parseContentLengthFromContentRange(@l1b String str) {
        if (str != null && str.length() != 0) {
            try {
                Matcher matcher = Pattern.compile("bytes (\\d+)-(\\d+)/\\d+").matcher(str);
                if (matcher.find()) {
                    return (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                }
            } catch (Exception e2) {
                w(x8h.h, "parse content-length from content-range failed " + e2);
            }
        }
        return -1L;
    }

    public static void resetBlockIfDirty(l41 l41Var) {
        if (l41Var.getCurrentOffset() >= 0 && l41Var.getCurrentOffset() <= l41Var.getContentLength()) {
            return;
        }
        w("resetBlockIfDirty", "block is dirty so have to reset: " + l41Var);
        l41Var.resetBlock();
    }

    public static void setLogger(@l1b c cVar) {
        n = cVar;
    }

    public static ThreadFactory threadFactory(String str, boolean z) {
        return new a(str, z);
    }

    public static void w(String str, String str2) {
        c cVar = n;
        if (cVar != null) {
            cVar.w(str, str2);
        } else {
            Log.w(str, str2);
        }
    }
}
