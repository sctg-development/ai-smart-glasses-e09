package com.blankj.utilcode.util;

import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import defpackage.f07;
import defpackage.fh;
import defpackage.i4f;
import defpackage.ia8;
import defpackage.ij7;
import defpackage.ixd;
import defpackage.ji3;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l6h;
import defpackage.ljh;
import defpackage.lxd;
import defpackage.mvc;
import defpackage.n8e;
import defpackage.nt4;
import defpackage.qz2;
import defpackage.rw7;
import defpackage.smd;
import defpackage.tkf;
import defpackage.ubg;
import defpackage.v9g;
import defpackage.wh5;
import defpackage.wle;
import defpackage.y6c;
import defpackage.yi5;
import defpackage.zj8;
import defpackage.zkf;
import defpackage.zmd;
import defpackage.zn0;
import defpackage.zs4;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class n {
    public static j.b A(String str, boolean z) {
        return j.execCmd(str, z);
    }

    public static boolean A0() {
        return i.isSamsung();
    }

    public static Uri B(File file) {
        return l6h.file2Uri(file);
    }

    public static boolean B0(String str) {
        return wle.isServiceRunning(str);
    }

    public static void C() {
        com.blankj.utilcode.util.a.finishAllActivities();
    }

    public static boolean C0(String str) {
        return zkf.isSpace(str);
    }

    public static void D(Activity activity) {
        KeyboardUtils.fixSoftInputLeaks(activity);
    }

    public static boolean D0(@kya View view, long j) {
        if (view != null) {
            return ji3.isValid(view, j);
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static String E(@l1b String str, Object... objArr) {
        return zkf.format(str, objArr);
    }

    public static byte[] E0(JSONArray jSONArray) {
        return qz2.jsonArray2Bytes(jSONArray);
    }

    public static String F(String str) {
        return ia8.formatJson(str);
    }

    public static byte[] F0(JSONObject jSONObject) {
        return qz2.jsonObject2Bytes(jSONObject);
    }

    public static <T> T G(String str, Type type) {
        return (T) f07.fromJson(str, type);
    }

    public static View G0(@zj8 int i) {
        return ljh.layoutId2View(i);
    }

    public static Activity H(Context context) {
        return com.blankj.utilcode.util.a.getActivityByContext(context);
    }

    public static String H0(long j, int i) {
        return ubg.a(j, i);
    }

    public static List<Activity> I() {
        return m.m.f();
    }

    public static void I0(File file) {
        yi5.notifySystemToScan(file);
    }

    public static int J() {
        return n8e.getAppScreenWidth();
    }

    public static byte[] J0(Parcelable parcelable) {
        return qz2.parcelable2Bytes(parcelable);
    }

    public static Application K() {
        return m.m.g();
    }

    public static void K0() {
        preLoad(fh.b());
    }

    @zmd(y6c.P)
    public static Intent L(String str) {
        return rw7.getCallIntent(str);
    }

    public static int L0(float f) {
        return i4f.px2dp(f);
    }

    public static String M() {
        return mvc.getCurrentProcessName();
    }

    public static int M0(float f) {
        return i4f.px2sp(f);
    }

    public static Intent N(String str) {
        return rw7.getDialIntent(str);
    }

    public static byte[] N0(File file) {
        return wh5.readFile2BytesByChannel(file);
    }

    public static File O(String str) {
        return yi5.getFileByPath(str);
    }

    public static void O0() {
        b.relaunchApp();
    }

    public static String P() {
        return mvc.getForegroundProcessName();
    }

    public static void P0(Activity activity) {
        m.m.k(activity);
    }

    public static long Q(String str) {
        return yi5.getFsAvailableSize(str);
    }

    public static void Q0(Activity activity, l.a aVar) {
        m.m.l(activity, aVar);
    }

    public static long R(String str) {
        return yi5.getFsTotalSize(str);
    }

    public static void R0(l.a aVar) {
        m.m.m(aVar);
    }

    public static String S(Throwable th) {
        return v9g.getFullStackTrace(th);
    }

    public static void S0(Runnable runnable) {
        k.runOnUiThread(runnable);
    }

    public static Gson T() {
        return f07.a();
    }

    public static void T0(Runnable runnable, long j) {
        k.runOnUiThreadDelayed(runnable, j);
    }

    public static Intent U(Uri uri) {
        return rw7.getInstallAppIntent(uri);
    }

    public static byte[] U0(Serializable serializable) {
        return qz2.serializable2Bytes(serializable);
    }

    public static Intent V(File file) {
        return rw7.getInstallAppIntent(file);
    }

    public static int V0(float f) {
        return i4f.sp2px(f);
    }

    public static Intent W(String str, boolean z) {
        return rw7.getLaunchAppDetailsSettingsIntent(str, z);
    }

    public static void W0() {
        com.blankj.utilcode.util.a.startHomeActivity();
    }

    public static Intent X(String str) {
        return rw7.getLaunchAppIntent(str);
    }

    public static byte[] X0(String str) {
        return qz2.string2Bytes(str);
    }

    public static String Y(String str) {
        return com.blankj.utilcode.util.a.getLauncherActivity(str);
    }

    public static String Y0(Object obj) {
        return f07.toJson(obj);
    }

    public static int Z() {
        return zn0.getNavBarHeight();
    }

    public static void Z0() {
        ToastUtils.cancel();
    }

    public static void a(Activity activity, l.a aVar) {
        m.m.d(activity, aVar);
    }

    public static Notification a0(g.a aVar, l.b<NotificationCompat.Builder> bVar) {
        return g.getNotification(aVar, bVar);
    }

    public static void a1(CharSequence charSequence) {
        ToastUtils.showShort(charSequence);
    }

    public static void addOnAppStatusChangedListener(l.d dVar) {
        m.m.addOnAppStatusChangedListener(dVar);
    }

    public static void b(l.a aVar) {
        m.m.e(aVar);
    }

    public static Intent b0(String str, String str2) {
        return rw7.getSendSmsIntent(str, str2);
    }

    public static void b1(Application application) {
        m.m.n(application);
    }

    public static byte[] c(byte[] bArr) {
        return zs4.base64Decode(bArr);
    }

    public static lxd c0() {
        return lxd.getInstance("Utils");
    }

    public static File c1(Uri uri) {
        return l6h.uri2File(uri);
    }

    public static byte[] d(byte[] bArr) {
        return zs4.base64Encode(bArr);
    }

    public static int d0() {
        return zn0.getStatusBarHeight();
    }

    public static Bitmap d1(View view) {
        return ij7.view2Bitmap(view);
    }

    public static byte[] e(Bitmap bitmap) {
        return ij7.bitmap2Bytes(bitmap);
    }

    public static String e0(@tkf int i) {
        return zkf.getString(i);
    }

    public static boolean e1(File file, byte[] bArr) {
        return wh5.writeFileFromBytesByChannel(file, bArr, true);
    }

    public static byte[] f(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i) {
        return ij7.bitmap2Bytes(bitmap, compressFormat, i);
    }

    public static String f0(@tkf int i, Object... objArr) {
        return zkf.getString(i, objArr);
    }

    public static boolean f1(String str, InputStream inputStream) {
        return wh5.writeFileFromIS(str, inputStream);
    }

    public static Drawable g(Bitmap bitmap) {
        return ij7.bitmap2Drawable(bitmap);
    }

    public static Activity g0() {
        return m.m.h();
    }

    public static boolean g1(String str, String str2, boolean z) {
        return wh5.writeFileFromString(str, str2, z);
    }

    public static String h(long j) {
        return qz2.byte2FitMemorySize(j);
    }

    public static Intent h0(String str) {
        return rw7.getUninstallAppIntent(str);
    }

    public static Bitmap i(byte[] bArr) {
        return ij7.bytes2Bitmap(bArr);
    }

    public static byte[] i0(byte[] bArr, String str) {
        return nt4.a(bArr, str);
    }

    public static Drawable j(byte[] bArr) {
        return ij7.bytes2Drawable(bArr);
    }

    public static byte[] j0(String str) {
        return qz2.hexString2Bytes(str);
    }

    public static String k(byte[] bArr) {
        return qz2.bytes2HexString(bArr);
    }

    public static void k0(Application application) {
        m.m.i(application);
    }

    public static JSONArray l(byte[] bArr) {
        return qz2.bytes2JSONArray(bArr);
    }

    public static ByteArrayOutputStream l0(InputStream inputStream) {
        return qz2.input2OutputStream(inputStream);
    }

    public static JSONObject m(byte[] bArr) {
        return qz2.bytes2JSONObject(bArr);
    }

    public static byte[] m0(InputStream inputStream) {
        return qz2.inputStream2Bytes(inputStream);
    }

    public static Object n(byte[] bArr) {
        return qz2.bytes2Object(bArr);
    }

    public static List<String> n0(InputStream inputStream, String str) {
        return qz2.inputStream2Lines(inputStream, str);
    }

    public static <T> T o(byte[] bArr, Parcelable.Creator<T> creator) {
        return (T) qz2.bytes2Parcelable(bArr, creator);
    }

    public static boolean o0(Activity activity) {
        return com.blankj.utilcode.util.a.isActivityAlive(activity);
    }

    public static String p(byte[] bArr) {
        return qz2.bytes2String(bArr);
    }

    public static boolean p0() {
        return b.isAppDebug();
    }

    private static void preLoad(Runnable... runnableArr) {
        for (Runnable runnable : runnableArr) {
            k.getCachedPool().execute(runnable);
        }
    }

    public static boolean q(File file) {
        return yi5.createFileByDeleteOldFile(file);
    }

    public static boolean q0() {
        return m.m.j();
    }

    public static boolean r(File file) {
        return yi5.createOrExistsDir(file);
    }

    public static boolean r0(String str) {
        return b.isAppInstalled(str);
    }

    public static void removeOnAppStatusChangedListener(l.d dVar) {
        m.m.removeOnAppStatusChangedListener(dVar);
    }

    public static boolean s(File file) {
        return yi5.createOrExistsFile(file);
    }

    public static boolean s0(@kya String str) {
        if (str != null) {
            return b.isAppRunning(str);
        }
        throw new NullPointerException("Argument 'pkgName' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static boolean t(File file) {
        return yi5.deleteAllInDir(file);
    }

    public static boolean t0(File file) {
        return yi5.isFileExists(file);
    }

    public static <T> l.f<T> u(l.f<T> fVar) {
        k.getCachedPool().execute(fVar);
        return fVar;
    }

    public static boolean u0(String... strArr) {
        return h.isGranted(strArr);
    }

    public static int v(float f) {
        return i4f.dp2px(f);
    }

    @smd(api = 23)
    public static boolean v0() {
        return h.isGrantedDrawOverlays();
    }

    public static Bitmap w(Drawable drawable) {
        return ij7.drawable2Bitmap(drawable);
    }

    public static boolean w0(Intent intent) {
        return rw7.isIntentAvailable(intent);
    }

    public static byte[] x(Drawable drawable) {
        return ij7.drawable2Bytes(drawable);
    }

    public static boolean x0() {
        return ljh.isLayoutRtl();
    }

    public static byte[] y(Drawable drawable, Bitmap.CompressFormat compressFormat, int i) {
        return ij7.drawable2Bytes(drawable, compressFormat, i);
    }

    public static boolean y0() {
        return mvc.isMainProcess();
    }

    public static boolean z(CharSequence charSequence, CharSequence charSequence2) {
        return zkf.equals(charSequence, charSequence2);
    }

    public static boolean z0() {
        return ixd.isSDCardEnableByEnvironment();
    }

    public static final class a {
        public String a;
        public LinkedHashMap<String, String> b = new LinkedHashMap<>();
        public LinkedHashMap<String, String> c = new LinkedHashMap<>();

        public a(String str) {
            this.a = str;
        }

        private void append2Host(Map<String, String> map, Map<String, String> map2) {
            if (map2 == null || map2.isEmpty()) {
                return;
            }
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                append2Host(map, entry.getKey(), entry.getValue());
            }
        }

        public void a(String str, String str2) {
            append2Host(this.b, str, str2);
        }

        public void b(String str, String str2) {
            append2Host(this.c, str, str2);
        }

        public void c(Map<String, String> map) {
            append2Host(this.c, map);
        }

        public String getAppended() {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : this.c.entrySet()) {
                sb.append(entry.getKey());
                sb.append(": ");
                sb.append(entry.getValue());
                sb.append("\n");
            }
            return sb.toString();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = "************* " + this.a + " Head ****************\n";
            sb.append(str);
            for (Map.Entry<String, String> entry : this.b.entrySet()) {
                sb.append(entry.getKey());
                sb.append(": ");
                sb.append(entry.getValue());
                sb.append("\n");
            }
            sb.append("Rom Info           : ");
            sb.append(i.getRomInfo());
            sb.append("\n");
            sb.append("Device Manufacturer: ");
            sb.append(Build.MANUFACTURER);
            sb.append("\n");
            sb.append("Device Model       : ");
            sb.append(Build.MODEL);
            sb.append("\n");
            sb.append("Android Version    : ");
            sb.append(Build.VERSION.RELEASE);
            sb.append("\n");
            sb.append("Android SDK        : ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append("\n");
            sb.append("App VersionName    : ");
            sb.append(b.getAppVersionName());
            sb.append("\n");
            sb.append("App VersionCode    : ");
            sb.append(b.getAppVersionCode());
            sb.append("\n");
            sb.append(getAppended());
            sb.append(str);
            sb.append("\n");
            return sb.toString();
        }

        private void append2Host(Map<String, String> map, String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            int length = 19 - str.length();
            if (length > 0) {
                str = str + "                   ".substring(0, length);
            }
            map.put(str, str2);
        }
    }
}
