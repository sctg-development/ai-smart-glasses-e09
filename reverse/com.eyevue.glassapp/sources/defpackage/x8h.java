package defpackage;

import android.app.Activity;
import android.app.Notification;
import android.app.Service;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.media.AudioFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.security.NetworkSecurityPolicy;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.util.SparseLongArray;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.firebase.firestore.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.GZIPOutputStream;
import java.util.zip.Inflater;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes3.dex */
public final class x8h {

    @f4h
    @Deprecated
    public static final int a;

    @f4h
    @Deprecated
    public static final String b;

    @f4h
    @Deprecated
    public static final String c;

    @f4h
    @Deprecated
    public static final String d;

    @f4h
    public static final String e;

    @f4h
    public static final byte[] f;

    @f4h
    public static final long[] g;
    public static final String h = "Util";
    public static final Pattern i;
    public static final Pattern j;
    public static final Pattern k;
    public static final Pattern l;
    public static final String m = "format=m3u8-aapl";
    public static final String n = "format=mpd-time-csf";
    public static final int o = 120;

    @l1b
    public static HashMap<String, String> p;
    public static final String[] q;
    public static final String[] r;
    public static final int[] s;
    public static final int[] t;
    public static final int[] u;

    @smd(29)
    public static class a {
        private a() {
        }

        public static void startForeground(Service service, int i, Notification notification, int i2, String str) {
            try {
                service.startForeground(i, notification, i2);
            } catch (RuntimeException e) {
                q49.e(x8h.h, "The service must be declared with a foregroundServiceType that includes " + str);
                throw e;
            }
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        a = i2;
        String str = Build.DEVICE;
        b = str;
        String str2 = Build.MANUFACTURER;
        c = str2;
        String str3 = Build.MODEL;
        d = str3;
        e = str + ", " + str3 + ", " + str2 + ", " + i2;
        f = new byte[0];
        g = new long[0];
        i = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        j = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        k = Pattern.compile("%([A-Fa-f0-9]{2})");
        l = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        q = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", dpg.i, "gre", "el", "fre", dpg.f, "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", u32.w, "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        r = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        s = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        t = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        u = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, BuiltinOperator.GATHER_ND, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, uq9.z1, 233, 252, uq9.B1, 242, 245, 216, 223, 214, 209, rb2.t, rb2.s, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, HideBottomViewOnScrollBehavior.p, uq9.y1, 161, 180, 179, uq9.V1, u0d.w, u8c.b, u0d.x, 201, qm2.o, 219, 220, 213, 210, 255, 248, uq9.t2, 246, rb2.i, rb2.j, 237, 234, 183, 176, 185, 190, 171, ftg.N, uq9.A1, 162, 143, 136, 129, 134, BuiltinOperator.BUCKETIZE, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, BuiltinOperator.MATRIX_SET_DIAG, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, l17.r, 191, k17.u, 173, ld4.f, uq9.t1, 164, 249, 254, 247, 240, rb2.k, rb2.h, 235, 236, zv6.u, 198, qm2.q, 200, 221, lq3.j, 211, rb2.p, 105, BuiltinOperator.RANK, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, uq9.D1, cea.F, 160, 167, 178, 181, ftg.D, uq9.q2, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, uq9.E1, rb2.r, 197, qm2.m, 203, rb2.l, 225, rb2.n, 239, 250, 253, 244, 243};
    }

    private x8h() {
    }

    @f4h
    public static long addWithOverflowDefault(long j2, long j3, long j4) {
        long j5 = j2 + j3;
        return ((j2 ^ j5) & (j3 ^ j5)) < 0 ? j4 : j5;
    }

    @f4h
    @Deprecated
    @xp7(imports = {"java.util.Objects"}, replacement = "Objects.equals(o1, o2)")
    public static boolean areEqual(@l1b Object obj, @l1b Object obj2) {
        return Objects.equals(obj, obj2);
    }

    @f4h
    public static int binarySearchCeil(int[] iArr, int i2, boolean z, boolean z2) {
        int i3;
        int i4;
        int iBinarySearch = Arrays.binarySearch(iArr, i2);
        if (iBinarySearch < 0) {
            i4 = ~iBinarySearch;
        } else {
            while (true) {
                i3 = iBinarySearch + 1;
                if (i3 >= iArr.length || iArr[i3] != i2) {
                    break;
                }
                iBinarySearch = i3;
            }
            i4 = z ? iBinarySearch : i3;
        }
        return z2 ? Math.min(iArr.length - 1, i4) : i4;
    }

    @f4h
    public static int binarySearchFloor(int[] iArr, int i2, boolean z, boolean z2) {
        int i3;
        int i4;
        int iBinarySearch = Arrays.binarySearch(iArr, i2);
        if (iBinarySearch < 0) {
            i4 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i3 = iBinarySearch - 1;
                if (i3 < 0 || iArr[i3] != i2) {
                    break;
                }
                iBinarySearch = i3;
            }
            i4 = z ? iBinarySearch : i3;
        }
        return z2 ? Math.max(0, i4) : i4;
    }

    @su4({"#1"})
    @f4h
    public static <T> T castNonNull(@l1b T t2) {
        return t2;
    }

    @su4({"#1"})
    @f4h
    public static <T> T[] castNonNullTypeArray(T[] tArr) {
        return tArr;
    }

    @f4h
    public static int ceilDivide(int i2, int i3) {
        return ((i2 + i3) - 1) / i3;
    }

    public static boolean checkCleartextTrafficPermitted(h1a... h1aVarArr) {
        for (h1a h1aVar : h1aVarArr) {
            h1a.h hVar = h1aVar.b;
            if (hVar != null) {
                if (isTrafficRestricted(hVar.a)) {
                    return false;
                }
                for (int i2 = 0; i2 < h1aVar.b.g.size(); i2++) {
                    if (isTrafficRestricted(h1aVar.b.g.get(i2).a)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @f4h
    public static void closeQuietly(@l1b Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    @f4h
    @Deprecated
    @xp7(replacement = "Long.compare(left, right)")
    public static int compareLong(long j2, long j3) {
        return Long.compare(j2, j3);
    }

    @f4h
    public static int constrainValue(int i2, int i3, int i4) {
        return Math.max(i3, Math.min(i2, i4));
    }

    @f4h
    public static boolean contains(Object[] objArr, @l1b Object obj) {
        for (Object obj2 : objArr) {
            if (Objects.equals(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    @f4h
    public static <T> boolean contentEquals(@l1b SparseArray<T> sparseArray, @l1b SparseArray<T> sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2 == null;
        }
        if (sparseArray2 == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return sparseArray.contentEquals(sparseArray2);
        }
        int size = sparseArray.size();
        if (size != sparseArray2.size()) {
            return false;
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (!Objects.equals(sparseArray.valueAt(i2), sparseArray2.get(sparseArray.keyAt(i2)))) {
                return false;
            }
        }
        return true;
    }

    @f4h
    public static <T> int contentHashCode(SparseArray<T> sparseArray) {
        if (Build.VERSION.SDK_INT >= 31) {
            return sparseArray.contentHashCode();
        }
        int iKeyAt = 17;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i2)) * 31) + Objects.hashCode(sparseArray.valueAt(i2));
        }
        return iKeyAt;
    }

    @f4h
    public static int crc16(byte[] bArr, int i2, int i3, int i4) {
        while (i2 < i3) {
            int i5 = y3h.toInt(bArr[i2]);
            i4 = crc16UpdateFourBits(i5 & 15, crc16UpdateFourBits(i5 >> 4, i4));
            i2++;
        }
        return i4;
    }

    private static int crc16UpdateFourBits(int i2, int i3) {
        return (t[(i2 ^ ((i3 >> 12) & 255)) & 255] ^ ((i3 << 4) & 65535)) & 65535;
    }

    @f4h
    public static int crc32(byte[] bArr, int i2, int i3, int i4) {
        while (i2 < i3) {
            i4 = s[((i4 >>> 24) ^ (bArr[i2] & 255)) & 255] ^ (i4 << 8);
            i2++;
        }
        return i4;
    }

    @f4h
    public static int crc8(byte[] bArr, int i2, int i3, int i4) {
        while (i2 < i3) {
            i4 = u[i4 ^ (bArr[i2] & 255)];
            i2++;
        }
        return i4;
    }

    @f4h
    public static Handler createHandler(Looper looper, @l1b Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    @f4h
    public static Handler createHandlerForCurrentLooper() {
        return createHandlerForCurrentLooper(null);
    }

    @f4h
    public static Handler createHandlerForCurrentOrMainLooper() {
        return createHandlerForCurrentOrMainLooper(null);
    }

    private static HashMap<String, String> createIsoLanguageReplacementMap() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap<String, String> map = new HashMap<>(iSOLanguages.length + q.length);
        int i2 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    map.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = q;
            if (i2 >= strArr.length) {
                return map;
            }
            map.put(strArr[i2], strArr[i2 + 1]);
            i2 += 2;
        }
    }

    @f4h
    public static ByteBuffer createReadOnlyByteBuffer(ByteBuffer byteBuffer) {
        return byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
    }

    @f4h
    public static File createTempDirectory(Context context, String str) throws IOException {
        File fileCreateTempFile = createTempFile(context, str);
        fileCreateTempFile.delete();
        fileCreateTempFile.mkdir();
        return fileCreateTempFile;
    }

    @f4h
    public static File createTempFile(Context context, String str) throws IOException {
        return File.createTempFile(str, null, (File) r80.checkNotNull(context.getCacheDir()));
    }

    @f4h
    public static long durationUsToSampleCount(long j2, int i2) {
        return scaleLargeValue(j2, i2, 1000000L, RoundingMode.UP);
    }

    @f4h
    public static String escapeFileName(String str) {
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (shouldEscapeCharacter(str.charAt(i4))) {
                i3++;
            }
        }
        if (i3 == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder((i3 * 2) + length);
        while (i3 > 0) {
            int i5 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (shouldEscapeCharacter(cCharAt)) {
                sb.append('%');
                sb.append(Integer.toHexString(cCharAt));
                i3--;
            } else {
                sb.append(cCharAt);
            }
            i2 = i5;
        }
        if (i2 < length) {
            sb.append((CharSequence) str, i2, length);
        }
        return sb.toString();
    }

    @f4h
    public static Uri fixSmoothStreamingIsmManifestUri(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            return uri;
        }
        Matcher matcher = l.matcher(path);
        return (matcher.matches() && matcher.group(1) == null) ? Uri.withAppendedPath(uri, "Manifest") : uri;
    }

    @f4h
    public static String formatInvariant(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    @f4h
    public static String fromUtf8Bytes(byte[] bArr) {
        return new String(bArr, StandardCharsets.UTF_8);
    }

    @f4h
    public static int generateAudioSessionIdV21(Context context) {
        return kd0.getAudioManager(context).generateAudioSessionId();
    }

    @l1b
    public static String getAdaptiveMimeTypeForContentType(int i2) {
        if (i2 == 0) {
            return hfa.v0;
        }
        if (i2 == 1) {
            return hfa.x0;
        }
        if (i2 != 2) {
            return null;
        }
        return hfa.w0;
    }

    @f4h
    public static int getApiLevelThatAudioFormatIntroducedAudioEncoding(int i2) {
        if (i2 == 30) {
            return 34;
        }
        switch (i2) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
                return 21;
            case 7:
            case 8:
                return 23;
            case 9:
            case 10:
            case 11:
            case 12:
                return 28;
            default:
                switch (i2) {
                    case 14:
                        return 25;
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        switch (i2) {
                            case 20:
                                return 30;
                            case 21:
                            case 22:
                                return 31;
                            default:
                                return Integer.MAX_VALUE;
                        }
                }
        }
    }

    @f4h
    @Deprecated
    public static int getAudioContentTypeForStreamType(int i2) {
        if (i2 != 0) {
            if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 5 || i2 == 8) {
                return 4;
            }
            if (i2 != 10) {
                return 2;
            }
        }
        return 1;
    }

    @f4h
    public static AudioFormat getAudioFormat(int i2, int i3, int i4) {
        return new AudioFormat.Builder().setSampleRate(i2).setChannelMask(i3).setEncoding(i4).build();
    }

    @f4h
    @nrf({"InlinedApi"})
    public static int getAudioTrackChannelConfig(int i2) {
        if (i2 == 10) {
            return Build.VERSION.SDK_INT >= 32 ? 737532 : 6396;
        }
        if (i2 == 12) {
            return 743676;
        }
        if (i2 == 24) {
            return Build.VERSION.SDK_INT >= 32 ? 67108860 : 0;
        }
        switch (i2) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return qm2.m;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                return 6396;
            default:
                return 0;
        }
    }

    @f4h
    public static int getAudioUsageForStreamType(int i2) {
        if (i2 == 0) {
            return 2;
        }
        if (i2 == 1) {
            return 13;
        }
        if (i2 == 2) {
            return 6;
        }
        int i3 = 4;
        if (i2 != 4) {
            i3 = 5;
            if (i2 != 5) {
                if (i2 != 8) {
                    return i2 != 10 ? 1 : 11;
                }
                return 3;
            }
        }
        return i3;
    }

    @f4h
    public static String getAuxiliaryTrackTypeString(int i2) {
        if (i2 == 0) {
            return "undefined";
        }
        if (i2 == 1) {
            return "original";
        }
        if (i2 == 2) {
            return "depth-linear";
        }
        if (i2 == 3) {
            return "depth-inverse";
        }
        if (i2 == 4) {
            return "depth metadata";
        }
        throw new IllegalStateException("Unsupported auxiliary track type");
    }

    @f4h
    public static yhc.c getAvailableCommands(yhc yhcVar, yhc.c cVar) {
        boolean zIsPlayingAd = yhcVar.isPlayingAd();
        boolean zIsCurrentMediaItemSeekable = yhcVar.isCurrentMediaItemSeekable();
        boolean zHasPreviousMediaItem = yhcVar.hasPreviousMediaItem();
        boolean zHasNextMediaItem = yhcVar.hasNextMediaItem();
        boolean zIsCurrentMediaItemLive = yhcVar.isCurrentMediaItemLive();
        boolean zIsCurrentMediaItemDynamic = yhcVar.isCurrentMediaItemDynamic();
        boolean zIsEmpty = yhcVar.getCurrentTimeline().isEmpty();
        boolean z = false;
        yhc.c.a aVarAddIf = new yhc.c.a().addAll(cVar).addIf(4, !zIsPlayingAd).addIf(5, zIsCurrentMediaItemSeekable && !zIsPlayingAd).addIf(6, zHasPreviousMediaItem && !zIsPlayingAd).addIf(7, !zIsEmpty && (zHasPreviousMediaItem || !zIsCurrentMediaItemLive || zIsCurrentMediaItemSeekable) && !zIsPlayingAd).addIf(8, zHasNextMediaItem && !zIsPlayingAd).addIf(9, !zIsEmpty && (zHasNextMediaItem || (zIsCurrentMediaItemLive && zIsCurrentMediaItemDynamic)) && !zIsPlayingAd).addIf(10, !zIsPlayingAd).addIf(11, zIsCurrentMediaItemSeekable && !zIsPlayingAd);
        if (zIsCurrentMediaItemSeekable && !zIsPlayingAd) {
            z = true;
        }
        return aVarAddIf.addIf(12, z).build();
    }

    @f4h
    public static int getBigEndianInt(ByteBuffer byteBuffer, int i2) {
        int i3 = byteBuffer.getInt(i2);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i3 : Integer.reverseBytes(i3);
    }

    @f4h
    public static int getBufferFlagsFromMediaCodecFlags(int i2) {
        int i3 = (i2 & 1) != 1 ? 0 : 1;
        return (i2 & 4) == 4 ? i3 | 4 : i3;
    }

    @f4h
    public static int getByteDepth(int i2) {
        if (i2 != 2) {
            if (i2 == 3) {
                return 1;
            }
            if (i2 != 4) {
                if (i2 != 21) {
                    if (i2 != 22) {
                        if (i2 != 268435456) {
                            if (i2 != 1342177280) {
                                if (i2 != 1610612736) {
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    }
                }
                return 3;
            }
            return 4;
        }
        return 2;
    }

    @f4h
    public static byte[] getBytesFromHexString(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) ((Character.digit(str.charAt(i3), 16) << 4) + Character.digit(str.charAt(i3 + 1), 16));
        }
        return bArr;
    }

    @f4h
    public static int getCodecCountOfType(@l1b String str, int i2) {
        int i3 = 0;
        for (String str2 : splitCodecs(str)) {
            if (i2 == hfa.getTrackTypeOfCodec(str2)) {
                i3++;
            }
        }
        return i3;
    }

    @l1b
    @f4h
    public static String getCodecsOfType(@l1b String str, int i2) {
        String[] strArrSplitCodecs = splitCodecs(str);
        if (strArrSplitCodecs.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrSplitCodecs) {
            if (i2 == hfa.getTrackTypeOfCodec(str2)) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str2);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    @l1b
    @f4h
    public static String getCodecsWithoutType(@l1b String str, int i2) {
        String[] strArrSplitCodecs = splitCodecs(str);
        if (strArrSplitCodecs.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrSplitCodecs) {
            if (i2 != hfa.getTrackTypeOfCodec(str2)) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str2);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    @f4h
    public static String getCountryCode(@l1b Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return e80.toUpperCase(networkCountryIso);
            }
        }
        return e80.toUpperCase(Locale.getDefault().getCountry());
    }

    @f4h
    public static Point getCurrentDisplayModeSize(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            display = ((WindowManager) r80.checkNotNull((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return getCurrentDisplayModeSize(context, display);
    }

    @f4h
    public static Looper getCurrentOrMainLooper() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    @f4h
    public static Uri getDataUriForString(String str, String str2) {
        return Uri.parse("data:" + str + ";base64," + Base64.encodeToString(str2.getBytes(), 2));
    }

    @f4h
    public static Locale getDefaultDisplayLocale() {
        return Locale.getDefault(Locale.Category.DISPLAY);
    }

    @smd(23)
    private static void getDisplaySizeV23(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    @f4h
    public static Drawable getDrawable(Context context, Resources resources, @ui4 int i2) {
        return resources.getDrawable(i2, context.getTheme());
    }

    @l1b
    public static UUID getDrmUuid(String str) {
        String lowerCase = e80.toLowerCase(str);
        lowerCase.hashCode();
        switch (lowerCase) {
            case "playready":
                return ij1.o2;
            case "widevine":
                return ij1.n2;
            case "clearkey":
                return ij1.m2;
            default:
                try {
                    return UUID.fromString(str);
                } catch (RuntimeException unused) {
                    return null;
                }
        }
    }

    @f4h
    public static int getErrorCodeForMediaDrmErrorCode(int i2) {
        if (i2 == 2 || i2 == 4) {
            return hhc.N1;
        }
        if (i2 == 10) {
            return hhc.M1;
        }
        if (i2 == 7) {
            return hhc.N1;
        }
        if (i2 == 8) {
            return hhc.L1;
        }
        switch (i2) {
            case 15:
                return hhc.L1;
            case 16:
            case 18:
                return hhc.N1;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return hhc.M1;
            default:
                switch (i2) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return hhc.K1;
                    default:
                        return hhc.O1;
                }
        }
    }

    @f4h
    public static int getErrorCodeFromPlatformDiagnosticsInfo(@l1b String str) {
        String[] strArrSplit;
        int length;
        if (str == null || (length = (strArrSplit = split(str, j43.m)).length) < 2) {
            return 0;
        }
        String str2 = strArrSplit[length - 1];
        boolean z = length >= 3 && "neg".equals(strArrSplit[length - 2]);
        try {
            int i2 = Integer.parseInt((String) r80.checkNotNull(str2));
            return z ? -i2 : i2;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    @f4h
    public static String getFormatSupportString(int i2) {
        if (i2 == 0) {
            return "NO";
        }
        if (i2 == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i2 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i2 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i2 == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    @f4h
    public static int getInt24(ByteBuffer byteBuffer, int i2) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byte b2 = byteBuffer.get(byteOrderOrder == byteOrder ? i2 : i2 + 2);
        byte b3 = byteBuffer.get(i2 + 1);
        if (byteBuffer.order() == byteOrder) {
            i2 += 2;
        }
        return (((byteBuffer.get(i2) << 8) & 65280) | (((b2 << 24) & (-16777216)) | ((b3 << 16) & ztg.s))) >> 8;
    }

    @f4h
    public static int getIntegerCodeForString(String str) {
        int length = str.length();
        r80.checkArgument(length <= 4);
        int iCharAt = 0;
        for (int i2 = 0; i2 < length; i2++) {
            iCharAt = (iCharAt << 8) | str.charAt(i2);
        }
        return iCharAt;
    }

    @f4h
    public static String getLocaleLanguageTag(Locale locale) {
        return locale.toLanguageTag();
    }

    @f4h
    public static int getMaxPendingFramesCountForMediaCodecDecoders(Context context) {
        return isFrameDropAllowedOnSurfaceInput(context) ? 1 : 5;
    }

    @f4h
    public static long getMediaDurationForPlayoutDuration(long j2, float f2) {
        return f2 == 1.0f ? j2 : Math.round(j2 * ((double) f2));
    }

    @f4h
    public static long getNowUnixTimeMs(long j2) {
        return j2 == ij1.b ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime();
    }

    @f4h
    public static int getPcmEncoding(int i2) {
        return getPcmEncoding(i2, ByteOrder.LITTLE_ENDIAN);
    }

    @f4h
    public static androidx.media3.common.a getPcmFormat(int i2, int i3, int i4) {
        return new androidx.media3.common.a.b().setSampleMimeType(hfa.P).setChannelCount(i3).setSampleRate(i4).setPcmEncoding(i2).build();
    }

    @f4h
    public static int getPcmFrameSize(int i2, int i3) {
        return getByteDepth(i2) * i3;
    }

    @f4h
    public static long getPlayoutDurationForMediaDuration(long j2, float f2) {
        return f2 == 1.0f ? j2 : Math.round(j2 / ((double) f2));
    }

    @f4h
    public static List<String> getRoleFlagStrings(int i2) {
        ArrayList arrayList = new ArrayList();
        if ((i2 & 1) != 0) {
            arrayList.add("main");
        }
        if ((i2 & 2) != 0) {
            arrayList.add("alt");
        }
        if ((i2 & 4) != 0) {
            arrayList.add("supplementary");
        }
        if ((i2 & 8) != 0) {
            arrayList.add("commentary");
        }
        if ((i2 & 16) != 0) {
            arrayList.add("dub");
        }
        if ((i2 & 32) != 0) {
            arrayList.add("emergency");
        }
        if ((i2 & 64) != 0) {
            arrayList.add("caption");
        }
        if ((i2 & 128) != 0) {
            arrayList.add("subtitle");
        }
        if ((i2 & 256) != 0) {
            arrayList.add("sign");
        }
        if ((i2 & 512) != 0) {
            arrayList.add("describes-video");
        }
        if ((i2 & 1024) != 0) {
            arrayList.add("describes-music");
        }
        if ((i2 & 2048) != 0) {
            arrayList.add("enhanced-intelligibility");
        }
        if ((i2 & 4096) != 0) {
            arrayList.add("transcribes-dialog");
        }
        if ((i2 & 8192) != 0) {
            arrayList.add("easy-read");
        }
        if ((i2 & 16384) != 0) {
            arrayList.add("trick-play");
        }
        if ((i2 & 32768) != 0) {
            arrayList.add("auxiliary");
        }
        return arrayList;
    }

    @f4h
    public static List<String> getSelectionFlagStrings(int i2) {
        ArrayList arrayList = new ArrayList();
        if ((i2 & 4) != 0) {
            arrayList.add("auto");
        }
        if ((i2 & 1) != 0) {
            arrayList.add("default");
        }
        if ((i2 & 2) != 0) {
            arrayList.add("forced");
        }
        return arrayList;
    }

    @f4h
    @Deprecated
    public static int getStreamTypeForAudioUsage(int i2) {
        switch (i2) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 12:
            default:
                return 3;
            case 13:
                return 1;
        }
    }

    @f4h
    public static String getStringForTime(StringBuilder sb, Formatter formatter, long j2) {
        if (j2 == ij1.b) {
            j2 = 0;
        }
        String str = j2 < 0 ? "-" : "";
        long jAbs = (Math.abs(j2) + 500) / 1000;
        long j3 = jAbs % 60;
        long j4 = (jAbs / 60) % 60;
        long j5 = jAbs / 3600;
        sb.setLength(0);
        return j5 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j5), Long.valueOf(j4), Long.valueOf(j3)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j4), Long.valueOf(j3)).toString();
    }

    @f4h
    public static String[] getSystemLanguageCodes() {
        String[] systemLocales = getSystemLocales();
        for (int i2 = 0; i2 < systemLocales.length; i2++) {
            systemLocales[i2] = normalizeLanguageCode(systemLocales[i2]);
        }
        return systemLocales;
    }

    private static String[] getSystemLocales() {
        return getSystemLocalesV24(Resources.getSystem().getConfiguration());
    }

    @smd(24)
    private static String[] getSystemLocalesV24(Configuration configuration) {
        return split(configuration.getLocales().toLanguageTags(), ",");
    }

    @l1b
    private static String getSystemProperty(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e2) {
            q49.e(h, "Failed to read system property " + str, e2);
            return null;
        }
    }

    @f4h
    public static String getTrackTypeString(int i2) {
        switch (i2) {
            case -2:
                return "none";
            case -1:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return "metadata";
            case 6:
                return "camera motion";
            default:
                if (i2 < 10000) {
                    return "?";
                }
                return "custom (" + i2 + wja.d;
        }
    }

    public static String getUserAgent(Context context, String str) {
        String str2;
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "?";
        }
        return str + rc4.b + str2 + " (Linux;Android " + Build.VERSION.RELEASE + ") " + o1a.c;
    }

    @f4h
    public static byte[] getUtf8Bytes(String str) {
        return str.getBytes(StandardCharsets.UTF_8);
    }

    @f4h
    public static byte[] gzip(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    gZIPOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static boolean handlePauseButtonAction(@l1b yhc yhcVar) {
        if (yhcVar == null || !yhcVar.isCommandAvailable(1)) {
            return false;
        }
        yhcVar.pause();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    public static boolean handlePlayButtonAction(@l1b yhc yhcVar) {
        boolean z = false;
        if (yhcVar == null) {
            return false;
        }
        int playbackState = yhcVar.getPlaybackState();
        if (playbackState != 1 || !yhcVar.isCommandAvailable(2)) {
            if (playbackState == 4 && yhcVar.isCommandAvailable(4)) {
                yhcVar.seekToDefaultPosition();
            }
            if (yhcVar.isCommandAvailable(1)) {
                return z;
            }
            yhcVar.play();
            return true;
        }
        yhcVar.prepare();
        z = true;
        if (yhcVar.isCommandAvailable(1)) {
            return z;
        }
        yhcVar.play();
        return true;
    }

    public static boolean handlePlayPauseButtonAction(@l1b yhc yhcVar) {
        return handlePlayPauseButtonAction(yhcVar, true);
    }

    @f4h
    @Deprecated
    public static int inferContentType(Uri uri, @l1b String str) {
        return TextUtils.isEmpty(str) ? inferContentType(uri) : inferContentTypeForExtension(str);
    }

    public static int inferContentTypeForExtension(String str) {
        String lowerCase = e80.toLowerCase(str);
        lowerCase.hashCode();
        switch (lowerCase) {
            case "ism":
            case "isml":
                return 1;
            case "mpd":
                return 0;
            case "m3u8":
                return 2;
            default:
                return 4;
        }
    }

    public static int inferContentTypeForUriAndMimeType(Uri uri, @l1b String str) {
        if (str == null) {
            return inferContentType(uri);
        }
        switch (str) {
            case "application/x-mpegURL":
                return 2;
            case "application/vnd.ms-sstr+xml":
                return 1;
            case "application/dash+xml":
                return 0;
            case "application/x-rtsp":
                return 3;
            default:
                return 4;
        }
    }

    @f4h
    public static boolean inflate(o0c o0cVar, o0c o0cVar2, @l1b Inflater inflater) {
        if (o0cVar.bytesLeft() == 0) {
            return false;
        }
        if (o0cVar2.capacity() < o0cVar.bytesLeft()) {
            o0cVar2.ensureCapacity(o0cVar.bytesLeft() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(o0cVar.getData(), o0cVar.getPosition(), o0cVar.bytesLeft());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(o0cVar2.getData(), iInflate, o0cVar2.capacity() - iInflate);
                if (inflater.finished()) {
                    o0cVar2.setLimit(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    if (iInflate == o0cVar2.capacity()) {
                        o0cVar2.ensureCapacity(o0cVar2.capacity() * 2);
                    }
                }
                inflater.reset();
                return false;
            } catch (DataFormatException unused) {
                inflater.reset();
                return false;
            } catch (Throwable th) {
                inflater.reset();
                throw th;
            }
        }
    }

    @f4h
    public static String intToStringMaxRadix(int i2) {
        return Integer.toString(i2, 36);
    }

    private static boolean isAppSpecificStorageFileUri(Activity activity, Uri uri) {
        try {
            String path = uri.getPath();
            if (path == null) {
                return false;
            }
            String canonicalPath = new File(path).getCanonicalPath();
            String canonicalPath2 = activity.getFilesDir().getCanonicalPath();
            String canonicalPath3 = null;
            File externalFilesDir = activity.getExternalFilesDir(null);
            if (externalFilesDir != null) {
                canonicalPath3 = externalFilesDir.getCanonicalPath();
            }
            return canonicalPath.startsWith(canonicalPath2) || (canonicalPath3 != null && canonicalPath.startsWith(canonicalPath3));
        } catch (IOException unused) {
            return false;
        }
    }

    @f4h
    public static boolean isAutomotive(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    @f4h
    public static boolean isBitmapFactorySupportedMimeType(String str) {
        str.hashCode();
        switch (str) {
            case "image/avif":
                return Build.VERSION.SDK_INT >= 34;
            case "image/heic":
            case "image/heif":
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return true;
            default:
                return false;
        }
    }

    @f4h
    public static boolean isEncodingHighResolutionPcm(int i2) {
        return i2 == 21 || i2 == 1342177280 || i2 == 22 || i2 == 1610612736 || i2 == 4;
    }

    @f4h
    public static boolean isEncodingLinearPcm(int i2) {
        return i2 == 3 || i2 == 2 || i2 == 268435456 || i2 == 21 || i2 == 1342177280 || i2 == 22 || i2 == 1610612736 || i2 == 4;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    @f4h
    public static boolean isFrameDropAllowedOnSurfaceInput(Context context) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            if (i2 != 30) {
                if (i2 == 34) {
                }
                return false;
            }
            String str = Build.MODEL;
            if (!e80.equalsIgnoreCase(str, "moto g(20)") && !e80.equalsIgnoreCase(str, "rmx3231")) {
                if (i2 == 34 || !e80.equalsIgnoreCase(Build.MODEL, "sm-x200")) {
                    return false;
                }
            }
        }
        return true;
    }

    @f4h
    public static boolean isLinebreak(int i2) {
        return i2 == 10 || i2 == 13;
    }

    @f4h
    public static boolean isLocalFileUri(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || Objects.equals(scheme, "file");
    }

    private static boolean isMediaStoreExternalContentUri(Uri uri) {
        if (!Objects.equals(uri.getScheme(), "content") || !Objects.equals(uri.getAuthority(), "media")) {
            return false;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.isEmpty()) {
            return false;
        }
        String str = pathSegments.get(0);
        return "external".equals(str) || "external_primary".equals(str);
    }

    @ow1(api = 23)
    private static boolean isReadStoragePermissionRequestNeeded(Activity activity, Uri uri) {
        if (isLocalFileUri(uri)) {
            return !isAppSpecificStorageFileUri(activity, uri);
        }
        return isMediaStoreExternalContentUri(uri);
    }

    @f4h
    public static boolean isRunningOnEmulator() {
        String lowerCase = e80.toLowerCase(Build.DEVICE);
        return lowerCase.contains(BuildConfig.TARGET_BACKEND) || lowerCase.contains("emu64a") || lowerCase.contains("emu64x") || lowerCase.contains("generic");
    }

    @f4h
    public static boolean isSorted(long[] jArr) {
        int i2 = 0;
        while (i2 < jArr.length - 1) {
            long j2 = jArr[i2];
            i2++;
            if (j2 > jArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @smd(api = 24)
    private static boolean isTrafficRestricted(Uri uri) {
        return "http".equals(uri.getScheme()) && !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted((String) r80.checkNotNull(uri.getHost()));
    }

    @f4h
    public static boolean isTv(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    @f4h
    public static boolean isWear(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$newSingleThreadExecutor$3(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$newSingleThreadScheduledExecutor$4(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$postOrRunWithCompletion$0(xne xneVar, Runnable runnable, Object obj) {
        try {
            if (xneVar.isCancelled()) {
                return;
            }
            runnable.run();
            xneVar.set(obj);
        } catch (Throwable th) {
            xneVar.setException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$transformFutureAsync$1(xne xneVar, lx8 lx8Var) {
        if (xneVar.isCancelled()) {
            lx8Var.cancel(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$transformFutureAsync$2(lx8 lx8Var, xne xneVar, q90 q90Var) {
        try {
            try {
                xneVar.setFuture(q90Var.apply(np6.getDone(lx8Var)));
            } catch (Throwable th) {
                xneVar.setException(th);
            }
        } catch (Error e2) {
            e = e2;
            xneVar.setException(e);
        } catch (CancellationException unused) {
            xneVar.cancel(false);
        } catch (RuntimeException e3) {
            e = e3;
            xneVar.setException(e);
        } catch (ExecutionException e4) {
            e = e4;
            Throwable cause = e.getCause();
            if (cause != null) {
                e = cause;
            }
            xneVar.setException(e);
        }
    }

    @f4h
    public static int linearSearch(int[] iArr, int i2) {
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (iArr[i3] == i2) {
                return i3;
            }
        }
        return -1;
    }

    @f4h
    public static String loadAsset(Context context, String str) throws IOException {
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            return fromUtf8Bytes(si1.toByteArray(inputStreamOpen));
        } finally {
            closeQuietly(inputStreamOpen);
        }
    }

    @f4h
    public static long maxValue(SparseLongArray sparseLongArray) {
        if (sparseLongArray.size() == 0) {
            throw new NoSuchElementException();
        }
        long jMax = Long.MIN_VALUE;
        for (int i2 = 0; i2 < sparseLongArray.size(); i2++) {
            jMax = Math.max(jMax, sparseLongArray.valueAt(i2));
        }
        return jMax;
    }

    @f4h
    public static boolean maybeInflate(o0c o0cVar, o0c o0cVar2, @l1b Inflater inflater) {
        return o0cVar.bytesLeft() > 0 && o0cVar.peekUnsignedByte() == 120 && inflate(o0cVar, o0cVar2, inflater);
    }

    private static String maybeReplaceLegacyLanguageTags(String str) {
        int i2 = 0;
        while (true) {
            String[] strArr = r;
            if (i2 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i2])) {
                return strArr[i2 + 1] + str.substring(strArr[i2].length());
            }
            i2 += 2;
        }
    }

    @Deprecated
    public static boolean maybeRequestReadExternalStoragePermission(Activity activity, Uri... uriArr) {
        for (Uri uri : uriArr) {
            if (maybeRequestReadStoragePermission(activity, uri)) {
                return true;
            }
        }
        return false;
    }

    public static boolean maybeRequestReadStoragePermission(Activity activity, h1a... h1aVarArr) {
        for (h1a h1aVar : h1aVarArr) {
            h1a.h hVar = h1aVar.b;
            if (hVar != null) {
                if (maybeRequestReadStoragePermission(activity, hVar.a)) {
                    return true;
                }
                qk7<h1a.k> qk7Var = h1aVar.b.g;
                for (int i2 = 0; i2 < qk7Var.size(); i2++) {
                    if (maybeRequestReadStoragePermission(activity, qk7Var.get(i2).a)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @f4h
    public static long minValue(SparseLongArray sparseLongArray) {
        if (sparseLongArray.size() == 0) {
            throw new NoSuchElementException();
        }
        long jMin = Long.MAX_VALUE;
        for (int i2 = 0; i2 < sparseLongArray.size(); i2++) {
            jMin = Math.min(jMin, sparseLongArray.valueAt(i2));
        }
        return jMin;
    }

    @f4h
    public static <T> void moveItems(List<T> list, int i2, int i3, int i4) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i5 = (i3 - i2) - 1; i5 >= 0; i5--) {
            arrayDeque.addFirst(list.remove(i2 + i5));
        }
        list.addAll(Math.min(i4, list.size()), arrayDeque);
    }

    @f4h
    public static long msToUs(long j2) {
        return (j2 == ij1.b || j2 == Long.MIN_VALUE) ? j2 : j2 * 1000;
    }

    @f4h
    public static ExecutorService newSingleThreadExecutor(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: q8h
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return x8h.lambda$newSingleThreadExecutor$3(str, runnable);
            }
        });
    }

    @f4h
    public static ScheduledExecutorService newSingleThreadScheduledExecutor(final String str) {
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: t8h
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return x8h.lambda$newSingleThreadScheduledExecutor$4(str, runnable);
            }
        });
    }

    @f4h
    public static String normalizeLanguageCode(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals(ij1.n1)) {
            str = strReplace;
        }
        String lowerCase = e80.toLowerCase(str);
        String str2 = splitAtFirst(lowerCase, "-")[0];
        if (p == null) {
            p = createIsoLanguageReplacementMap();
        }
        String str3 = p.get(str2);
        if (str3 != null) {
            lowerCase = str3 + lowerCase.substring(str2.length());
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) ? maybeReplaceLegacyLanguageTags(lowerCase) : lowerCase;
    }

    @f4h
    public static <T> T[] nullSafeArrayAppend(T[] tArr, T t2) {
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length + 1);
        objArrCopyOf[tArr.length] = t2;
        return (T[]) castNonNullTypeArray(objArrCopyOf);
    }

    @f4h
    public static <T> T[] nullSafeArrayConcatenation(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    @f4h
    public static <T> T[] nullSafeArrayCopy(T[] tArr, int i2) {
        r80.checkArgument(i2 <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i2);
    }

    @f4h
    public static <T> T[] nullSafeArrayCopyOfRange(T[] tArr, int i2, int i3) {
        r80.checkArgument(i2 >= 0);
        r80.checkArgument(i3 <= tArr.length);
        return (T[]) Arrays.copyOfRange(tArr, i2, i3);
    }

    @f4h
    public static <T> void nullSafeListToArray(List<T> list, T[] tArr) {
        r80.checkState(list.size() == tArr.length);
        list.toArray(tArr);
    }

    @f4h
    public static long parseXsDateTime(String str) throws b1c {
        Matcher matcher = i.matcher(str);
        if (!matcher.matches()) {
            throw b1c.createForMalformedContainer("Invalid date/time format: " + str, null);
        }
        int i2 = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            i2 = (Integer.parseInt(matcher.group(12)) * 60) + Integer.parseInt(matcher.group(13));
            if ("-".equals(matcher.group(11))) {
                i2 *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i2 != 0 ? timeInMillis - (((long) i2) * 60000) : timeInMillis;
    }

    @f4h
    public static long parseXsDuration(String str) {
        Matcher matcher = j.matcher(str);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(str) * 3600.0d * 1000.0d);
        }
        boolean zIsEmpty = TextUtils.isEmpty(matcher.group(1));
        String strGroup = matcher.group(3);
        double d2 = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
        String strGroup2 = matcher.group(5);
        double d3 = d2 + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
        String strGroup3 = matcher.group(7);
        double d4 = d3 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
        String strGroup4 = matcher.group(10);
        double d5 = d4 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
        String strGroup5 = matcher.group(12);
        double d6 = d5 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
        String strGroup6 = matcher.group(14);
        long j2 = (long) ((d6 + (strGroup6 != null ? Double.parseDouble(strGroup6) : 0.0d)) * 1000.0d);
        return !zIsEmpty ? -j2 : j2;
    }

    @f4h
    public static float percentFloat(long j2, long j3) {
        if (j3 == 0 || j2 != j3) {
            return (j2 / j3) * 100.0f;
        }
        return 100.0f;
    }

    @f4h
    public static int percentInt(long j2, long j3) {
        long jSaturatedMultiply = e89.saturatedMultiply(j2, 100L);
        return y08.checkedCast((jSaturatedMultiply == Long.MAX_VALUE || jSaturatedMultiply == Long.MIN_VALUE) ? j2 / (j3 / 100) : jSaturatedMultiply / j3);
    }

    @f4h
    public static boolean postOrRun(Handler handler, Runnable runnable) {
        Looper looper = handler.getLooper();
        if (!looper.getThread().isAlive()) {
            return false;
        }
        if (looper != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    @f4h
    public static <T> lx8<T> postOrRunWithCompletion(Handler handler, final Runnable runnable, final T t2) {
        final xne xneVarCreate = xne.create();
        postOrRun(handler, new Runnable() { // from class: s8h
            @Override // java.lang.Runnable
            public final void run() {
                x8h.lambda$postOrRunWithCompletion$0(xneVarCreate, runnable, t2);
            }
        });
        return xneVarCreate;
    }

    @f4h
    public static void putInt24(ByteBuffer byteBuffer, int i2) {
        r80.checkArgument(((-16777216) & i2) == 0 || (i2 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: " + Integer.toHexString(i2));
        r80.checkArgument(byteBuffer.remaining() >= 3);
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byteBuffer.put((byte) (byteOrderOrder == byteOrder ? (i2 & ztg.s) >> 16 : i2 & 255)).put((byte) ((65280 & i2) >> 8)).put((byte) (byteBuffer.order() == byteOrder ? i2 & 255 : (i2 & ztg.s) >> 16));
    }

    @f4h
    public static boolean readBoolean(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    @f4h
    public static void recursiveDelete(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                recursiveDelete(file2);
            }
        }
        file.delete();
    }

    @l1b
    @f4h
    public static Intent registerReceiverNotExported(Context context, @l1b BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return Build.VERSION.SDK_INT < 33 ? context.registerReceiver(broadcastReceiver, intentFilter) : context.registerReceiver(broadcastReceiver, intentFilter, 4);
    }

    @f4h
    public static <T> void removeRange(List<T> list, int i2, int i3) {
        if (i2 < 0 || i3 > list.size() || i2 > i3) {
            throw new IllegalArgumentException();
        }
        if (i2 != i3) {
            list.subList(i2, i3).clear();
        }
    }

    @smd(api = 23)
    private static boolean requestExternalStoragePermission(Activity activity) {
        if (activity.checkSelfPermission(y6c.D) == 0) {
            return false;
        }
        activity.requestPermissions(new String[]{y6c.D}, 0);
        return true;
    }

    @smd(api = 33)
    private static boolean requestReadMediaPermissions(Activity activity) {
        if (activity.checkSelfPermission(y6c.t) == 0 && activity.checkSelfPermission(y6c.s) == 0 && activity.checkSelfPermission(y6c.r) == 0) {
            return false;
        }
        activity.requestPermissions(new String[]{y6c.t, y6c.r, y6c.s}, 0);
        return true;
    }

    @f4h
    public static long sampleCountToDurationUs(long j2, int i2) {
        return scaleLargeValue(j2, 1000000L, i2, RoundingMode.DOWN);
    }

    @f4h
    public static long scaleLargeTimestamp(long j2, long j3, long j4) {
        return scaleLargeValue(j2, j3, j4, RoundingMode.DOWN);
    }

    @f4h
    public static long[] scaleLargeTimestamps(List<Long> list, long j2, long j3) {
        return scaleLargeValues(list, j2, j3, RoundingMode.DOWN);
    }

    @f4h
    public static void scaleLargeTimestampsInPlace(long[] jArr, long j2, long j3) {
        scaleLargeValuesInPlace(jArr, j2, j3, RoundingMode.DOWN);
    }

    @f4h
    public static long scaleLargeValue(long j2, long j3, long j4, RoundingMode roundingMode) {
        if (j2 == 0 || j3 == 0) {
            return 0L;
        }
        if (j4 >= j3 && j4 % j3 == 0) {
            return e89.divide(j2, e89.divide(j4, j3, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (j4 < j3 && j3 % j4 == 0) {
            return e89.saturatedMultiply(j2, e89.divide(j3, j4, RoundingMode.UNNECESSARY));
        }
        if (j4 < j2 || j4 % j2 != 0) {
            return (j4 >= j2 || j2 % j4 != 0) ? scaleLargeValueFallback(j2, j3, j4, roundingMode) : e89.saturatedMultiply(j3, e89.divide(j2, j4, RoundingMode.UNNECESSARY));
        }
        return e89.divide(j3, e89.divide(j4, j2, RoundingMode.UNNECESSARY), roundingMode);
    }

    private static long scaleLargeValueFallback(long j2, long j3, long j4, RoundingMode roundingMode) {
        long jSaturatedMultiply = e89.saturatedMultiply(j2, j3);
        if (jSaturatedMultiply != Long.MAX_VALUE && jSaturatedMultiply != Long.MIN_VALUE) {
            return e89.divide(jSaturatedMultiply, j4, roundingMode);
        }
        long jGcd = e89.gcd(Math.abs(j3), Math.abs(j4));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long jDivide = e89.divide(j3, jGcd, roundingMode2);
        long jDivide2 = e89.divide(j4, jGcd, roundingMode2);
        long jGcd2 = e89.gcd(Math.abs(j2), Math.abs(jDivide2));
        long jDivide3 = e89.divide(j2, jGcd2, roundingMode2);
        long jDivide4 = e89.divide(jDivide2, jGcd2, roundingMode2);
        long jSaturatedMultiply2 = e89.saturatedMultiply(jDivide3, jDivide);
        if (jSaturatedMultiply2 != Long.MAX_VALUE && jSaturatedMultiply2 != Long.MIN_VALUE) {
            return e89.divide(jSaturatedMultiply2, jDivide4, roundingMode);
        }
        double d2 = jDivide3 * (jDivide / jDivide4);
        if (d2 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d2 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return ld4.roundToLong(d2, roundingMode);
    }

    @f4h
    public static long[] scaleLargeValues(List<Long> list, long j2, long j3, RoundingMode roundingMode) {
        int i2;
        int size = list.size();
        long[] jArr = new long[size];
        if (j2 == 0) {
            return jArr;
        }
        int i3 = 0;
        if (j3 >= j2 && j3 % j2 == 0) {
            long jDivide = e89.divide(j3, j2, RoundingMode.UNNECESSARY);
            while (i3 < size) {
                jArr[i3] = e89.divide(list.get(i3).longValue(), jDivide, roundingMode);
                i3++;
            }
            return jArr;
        }
        if (j3 < j2 && j2 % j3 == 0) {
            long jDivide2 = e89.divide(j2, j3, RoundingMode.UNNECESSARY);
            while (i3 < size) {
                jArr[i3] = e89.saturatedMultiply(list.get(i3).longValue(), jDivide2);
                i3++;
            }
            return jArr;
        }
        int i4 = 0;
        while (i4 < size) {
            long jLongValue = list.get(i4).longValue();
            if (jLongValue != 0) {
                if (j3 >= jLongValue && j3 % jLongValue == 0) {
                    jArr[i4] = e89.divide(j2, e89.divide(j3, jLongValue, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j3 >= jLongValue || jLongValue % j3 != 0) {
                    i2 = i4;
                    jArr[i2] = scaleLargeValueFallback(jLongValue, j2, j3, roundingMode);
                } else {
                    jArr[i4] = e89.saturatedMultiply(j2, e89.divide(jLongValue, j3, RoundingMode.UNNECESSARY));
                }
                i2 = i4;
            } else {
                i2 = i4;
            }
            i4 = i2 + 1;
        }
        return jArr;
    }

    @f4h
    public static void scaleLargeValuesInPlace(long[] jArr, long j2, long j3, RoundingMode roundingMode) {
        if (j2 == 0) {
            Arrays.fill(jArr, 0L);
            return;
        }
        int i2 = 0;
        if (j3 >= j2 && j3 % j2 == 0) {
            long jDivide = e89.divide(j3, j2, RoundingMode.UNNECESSARY);
            while (i2 < jArr.length) {
                jArr[i2] = e89.divide(jArr[i2], jDivide, roundingMode);
                i2++;
            }
            return;
        }
        if (j3 < j2 && j2 % j3 == 0) {
            long jDivide2 = e89.divide(j2, j3, RoundingMode.UNNECESSARY);
            while (i2 < jArr.length) {
                jArr[i2] = e89.saturatedMultiply(jArr[i2], jDivide2);
                i2++;
            }
            return;
        }
        for (int i3 = 0; i3 < jArr.length; i3++) {
            long j4 = jArr[i3];
            if (j4 != 0) {
                if (j3 >= j4 && j3 % j4 == 0) {
                    jArr[i3] = e89.divide(j2, e89.divide(j3, j4, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j3 >= j4 || j4 % j3 != 0) {
                    jArr[i3] = scaleLargeValueFallback(j4, j2, j3, roundingMode);
                } else {
                    jArr[i3] = e89.saturatedMultiply(j2, e89.divide(j4, j3, RoundingMode.UNNECESSARY));
                }
            }
        }
    }

    @f4h
    public static void setForegroundServiceNotification(Service service, int i2, Notification notification, int i3, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.startForeground(service, i2, notification, i3, str);
        } else {
            service.startForeground(i2, notification);
        }
    }

    @tu4(expression = {"#1"}, result = true)
    @f4h
    public static boolean shouldEnablePlayPauseButton(@l1b yhc yhcVar) {
        return (yhcVar == null || !yhcVar.isCommandAvailable(1) || (yhcVar.isCommandAvailable(17) && yhcVar.getCurrentTimeline().isEmpty())) ? false : true;
    }

    private static boolean shouldEscapeCharacter(char c2) {
        return c2 == '\"' || c2 == '%' || c2 == '*' || c2 == '/' || c2 == ':' || c2 == '<' || c2 == '\\' || c2 == '|' || c2 == '>' || c2 == '?';
    }

    @tu4(expression = {"#1"}, result = false)
    public static boolean shouldShowPlayButton(@l1b yhc yhcVar) {
        return shouldShowPlayButton(yhcVar, true);
    }

    @f4h
    public static void sneakyThrow(Throwable th) throws Throwable {
        sneakyThrowInternal(th);
    }

    private static <T extends Throwable> void sneakyThrowInternal(Throwable th) throws Throwable {
        throw th;
    }

    @f4h
    public static String[] split(String str, String str2) {
        return str.split(str2, -1);
    }

    @f4h
    public static String[] splitAtFirst(String str, String str2) {
        return str.split(str2, 2);
    }

    @f4h
    public static String[] splitCodecs(@l1b String str) {
        return TextUtils.isEmpty(str) ? new String[0] : split(str.trim(), "(\\s*,\\s*)");
    }

    @l1b
    @f4h
    public static ComponentName startForegroundService(Context context, Intent intent) {
        return context.startForegroundService(intent);
    }

    @f4h
    public static long subtractWithOverflowDefault(long j2, long j3, long j4) {
        long j5 = j2 - j3;
        return ((j2 ^ j5) & (j3 ^ j2)) < 0 ? j4 : j5;
    }

    @f4h
    public static long sum(long... jArr) {
        long j2 = 0;
        for (long j3 : jArr) {
            j2 += j3;
        }
        return j2;
    }

    @f4h
    public static boolean tableExists(SQLiteDatabase sQLiteDatabase, String str) {
        return DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{str}) > 0;
    }

    @f4h
    @Deprecated
    public static byte[] toByteArray(InputStream inputStream) throws IOException {
        return si1.toByteArray(inputStream);
    }

    @f4h
    public static String toHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i2 = 0; i2 < bArr.length; i2++) {
            sb.append(Character.forDigit((bArr[i2] >> 4) & 15, 16));
            sb.append(Character.forDigit(bArr[i2] & 15, 16));
        }
        return sb.toString();
    }

    @f4h
    public static long toLong(int i2, int i3) {
        return toUnsignedLong(i3) | (toUnsignedLong(i2) << 32);
    }

    @f4h
    public static long toUnsignedLong(int i2) {
        return ((long) i2) & 4294967295L;
    }

    @f4h
    public static <T, U> lx8<T> transformFutureAsync(final lx8<U> lx8Var, final q90<U, T> q90Var) {
        final xne xneVarCreate = xne.create();
        xneVarCreate.addListener(new Runnable() { // from class: m8h
            @Override // java.lang.Runnable
            public final void run() {
                x8h.lambda$transformFutureAsync$1(xneVarCreate, lx8Var);
            }
        }, sia.directExecutor());
        lx8Var.addListener(new Runnable() { // from class: o8h
            @Override // java.lang.Runnable
            public final void run() {
                x8h.lambda$transformFutureAsync$2(lx8Var, xneVarCreate, q90Var);
            }
        }, sia.directExecutor());
        return xneVarCreate;
    }

    @l1b
    @f4h
    public static String unescapeFileName(String str) {
        int length = str.length();
        int iEnd = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.charAt(i3) == '%') {
                i2++;
            }
        }
        if (i2 == 0) {
            return str;
        }
        int i4 = length - (i2 * 2);
        StringBuilder sb = new StringBuilder(i4);
        Matcher matcher = k.matcher(str);
        while (i2 > 0 && matcher.find()) {
            char c2 = (char) Integer.parseInt((String) r80.checkNotNull(matcher.group(1)), 16);
            sb.append((CharSequence) str, iEnd, matcher.start());
            sb.append(c2);
            iEnd = matcher.end();
            i2--;
        }
        if (iEnd < length) {
            sb.append((CharSequence) str, iEnd, length);
        }
        if (sb.length() != i4) {
            return null;
        }
        return sb.toString();
    }

    @f4h
    public static long usToMs(long j2) {
        return (j2 == ij1.b || j2 == Long.MIN_VALUE) ? j2 : j2 / 1000;
    }

    @f4h
    public static void writeBoolean(Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }

    @f4h
    public static long ceilDivide(long j2, long j3) {
        return ((j2 + j3) - 1) / j3;
    }

    @f4h
    public static long constrainValue(long j2, long j3, long j4) {
        return Math.max(j3, Math.min(j2, j4));
    }

    @f4h
    public static Handler createHandlerForCurrentLooper(@l1b Handler.Callback callback) {
        return createHandler((Looper) r80.checkStateNotNull(Looper.myLooper()), callback);
    }

    @f4h
    public static Handler createHandlerForCurrentOrMainLooper(@l1b Handler.Callback callback) {
        return createHandler(getCurrentOrMainLooper(), callback);
    }

    @f4h
    public static String fromUtf8Bytes(byte[] bArr, int i2, int i3) {
        return new String(bArr, i2, i3, StandardCharsets.UTF_8);
    }

    @f4h
    public static int getPcmEncoding(int i2, ByteOrder byteOrder) {
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 2 : 268435456;
        }
        if (i2 == 24) {
            if (byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) {
                return 21;
            }
            return ij1.D;
        }
        if (i2 != 32) {
            return 0;
        }
        if (byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) {
            return 22;
        }
        return ij1.F;
    }

    @f4h
    public static boolean handlePlayPauseButtonAction(@l1b yhc yhcVar, boolean z) {
        return shouldShowPlayButton(yhcVar, z) ? handlePlayButtonAction(yhcVar) : handlePauseButtonAction(yhcVar);
    }

    @tu4(expression = {"#1"}, result = false)
    @f4h
    public static boolean shouldShowPlayButton(@l1b yhc yhcVar, boolean z) {
        if (yhcVar == null || !yhcVar.getPlayWhenReady() || yhcVar.getPlaybackState() == 1 || yhcVar.getPlaybackState() == 4) {
            return true;
        }
        return (!z || yhcVar.getPlaybackSuppressionReason() == 0 || yhcVar.getPlaybackSuppressionReason() == 4) ? false : true;
    }

    @f4h
    public static byte[] toByteArray(int... iArr) {
        byte[] bArr = new byte[iArr.length * 4];
        int i2 = 0;
        for (int i3 : iArr) {
            bArr[i2] = (byte) (i3 >> 24);
            bArr[i2 + 1] = (byte) (i3 >> 16);
            int i4 = i2 + 3;
            bArr[i2 + 2] = (byte) (i3 >> 8);
            i2 += 4;
            bArr[i4] = (byte) i3;
        }
        return bArr;
    }

    @f4h
    public static float constrainValue(float f2, float f3, float f4) {
        return Math.max(f3, Math.min(f2, f4));
    }

    @f4h
    public static <T> boolean contains(SparseArray<T> sparseArray, int i2) {
        return sparseArray.indexOfKey(i2) >= 0;
    }

    @f4h
    public static int linearSearch(long[] jArr, long j2) {
        for (int i2 = 0; i2 < jArr.length; i2++) {
            if (jArr[i2] == j2) {
                return i2;
            }
        }
        return -1;
    }

    @Deprecated
    public static boolean maybeRequestReadExternalStoragePermission(Activity activity, h1a... h1aVarArr) {
        return maybeRequestReadStoragePermission(activity, h1aVarArr);
    }

    @f4h
    public static int binarySearchCeil(long[] jArr, long j2, boolean z, boolean z2) {
        int i2;
        int i3;
        int iBinarySearch = Arrays.binarySearch(jArr, j2);
        if (iBinarySearch < 0) {
            i3 = ~iBinarySearch;
        } else {
            while (true) {
                i2 = iBinarySearch + 1;
                if (i2 >= jArr.length || jArr[i2] != j2) {
                    break;
                }
                iBinarySearch = i2;
            }
            i3 = z ? iBinarySearch : i2;
        }
        return z2 ? Math.min(jArr.length - 1, i3) : i3;
    }

    @f4h
    public static int binarySearchFloor(long[] jArr, long j2, boolean z, boolean z2) {
        int i2;
        int i3;
        int iBinarySearch = Arrays.binarySearch(jArr, j2);
        if (iBinarySearch < 0) {
            i3 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i2 = iBinarySearch - 1;
                if (i2 < 0 || jArr[i2] != j2) {
                    break;
                }
                iBinarySearch = i2;
            }
            i3 = z ? iBinarySearch : i2;
        }
        return z2 ? Math.max(0, i3) : i3;
    }

    public static int inferContentType(Uri uri) {
        int iInferContentTypeForExtension;
        String scheme = uri.getScheme();
        if (scheme != null && (e80.equalsIgnoreCase("rtsp", scheme) || e80.equalsIgnoreCase("rtspt", scheme))) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0 && (iInferContentTypeForExtension = inferContentTypeForExtension(lastPathSegment.substring(iLastIndexOf + 1))) != 4) {
            return iInferContentTypeForExtension;
        }
        Matcher matcher = l.matcher((CharSequence) r80.checkNotNull(uri.getPath()));
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            if (strGroup.contains(n)) {
                return 0;
            }
            if (strGroup.contains(m)) {
                return 2;
            }
        }
        return 1;
    }

    @f4h
    public static <T extends Comparable<? super T>> int binarySearchCeil(List<? extends Comparable<? super T>> list, T t2, boolean z, boolean z2) {
        int i2;
        int i3;
        int iBinarySearch = Collections.binarySearch(list, t2);
        if (iBinarySearch < 0) {
            i3 = ~iBinarySearch;
        } else {
            int size = list.size();
            while (true) {
                i2 = iBinarySearch + 1;
                if (i2 >= size || list.get(i2).compareTo(t2) != 0) {
                    break;
                }
                iBinarySearch = i2;
            }
            i3 = z ? iBinarySearch : i2;
        }
        return z2 ? Math.min(list.size() - 1, i3) : i3;
    }

    @f4h
    public static <T extends Comparable<? super T>> int binarySearchFloor(List<? extends Comparable<? super T>> list, T t2, boolean z, boolean z2) {
        int i2;
        int i3;
        int iBinarySearch = Collections.binarySearch(list, t2);
        if (iBinarySearch < 0) {
            i3 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i2 = iBinarySearch - 1;
                if (i2 < 0 || list.get(i2).compareTo(t2) != 0) {
                    break;
                }
                iBinarySearch = i2;
            }
            i3 = z ? iBinarySearch : i2;
        }
        return z2 ? Math.max(0, i3) : i3;
    }

    @f4h
    public static androidx.media3.common.a getPcmFormat(ie0.a aVar) {
        return getPcmFormat(aVar.c, aVar.b, aVar.a);
    }

    private static boolean maybeRequestReadStoragePermission(Activity activity, Uri uri) {
        if (!isReadStoragePermissionRequestNeeded(activity, uri)) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 33) {
            return requestExternalStoragePermission(activity);
        }
        return requestReadMediaPermissions(activity);
    }

    @f4h
    public static Point getCurrentDisplayModeSize(Context context, Display display) {
        String systemProperty;
        if (display.getDisplayId() == 0 && isTv(context)) {
            if (Build.VERSION.SDK_INT < 28) {
                systemProperty = getSystemProperty("sys.display-size");
            } else {
                systemProperty = getSystemProperty("vendor.display-size");
            }
            if (!TextUtils.isEmpty(systemProperty)) {
                try {
                    String[] strArrSplit = split(systemProperty.trim(), "x");
                    if (strArrSplit.length == 2) {
                        int i2 = Integer.parseInt(strArrSplit[0]);
                        int i3 = Integer.parseInt(strArrSplit[1]);
                        if (i2 > 0 && i3 > 0) {
                            return new Point(i2, i3);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                q49.e(h, "Invalid display size: " + systemProperty);
            }
            if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, i84.b);
            }
        }
        Point point = new Point();
        getDisplaySizeV23(display, point);
        return point;
    }

    @f4h
    public static byte[] toByteArray(float f2) {
        return y08.toByteArray(Float.floatToIntBits(f2));
    }

    @f4h
    public static int binarySearchFloor(g79 g79Var, long j2, boolean z, boolean z2) {
        int i2;
        int size = g79Var.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            if (g79Var.get(i4) < j2) {
                i3 = i4 + 1;
            } else {
                size = i4 - 1;
            }
        }
        if (z && (i2 = size + 1) < g79Var.size() && g79Var.get(i2) == j2) {
            return i2;
        }
        if (z2 && size == -1) {
            return 0;
        }
        return size;
    }

    @f4h
    @Deprecated
    public static int inferContentType(String str) {
        return inferContentType(Uri.parse("file:///" + str));
    }
}
