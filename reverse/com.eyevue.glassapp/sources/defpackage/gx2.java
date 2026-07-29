package defpackage;

import android.accounts.AccountManager;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AppOpsManager;
import android.app.DownloadManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.SearchManager;
import android.app.UiModeManager;
import android.app.WallpaperManager;
import android.app.admin.DevicePolicyManager;
import android.app.job.JobScheduler;
import android.app.usage.UsageStatsManager;
import android.appwidget.AppWidgetManager;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.RestrictionsManager;
import android.content.pm.LauncherApps;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.hardware.ConsumerIrManager;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraManager;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.hardware.usb.UsbManager;
import android.location.LocationManager;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.media.projection.MediaProjectionManager;
import android.media.session.MediaSessionManager;
import android.media.tv.TvInputManager;
import android.net.ConnectivityManager;
import android.net.nsd.NsdManager;
import android.net.wifi.WifiManager;
import android.net.wifi.p2p.WifiP2pManager;
import android.nfc.NfcManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.DropBoxManager;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Process;
import android.os.UserManager;
import android.os.Vibrator;
import android.os.storage.StorageManager;
import android.print.PrintManager;
import android.telecom.TelecomManager;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import android.view.inputmethod.InputMethodManager;
import android.view.textservice.TextServicesManager;
import androidx.core.app.LocaleManagerCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@nrf({"PrivateConstructorForUtilityClass"})
public class gx2 {
    private static final String DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION_SUFFIX = ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
    public static final int RECEIVER_EXPORTED = 2;
    public static final int RECEIVER_NOT_EXPORTED = 4;
    public static final int RECEIVER_VISIBLE_TO_INSTANT_APPS = 1;
    private static final String TAG = "ContextCompat";
    private static final Object sSync = new Object();

    @smd(21)
    public static class a {
        private a() {
        }

        @la4
        public static File a(Context context) {
            return context.getCodeCacheDir();
        }

        @la4
        public static Drawable b(Context context, int i) {
            return context.getDrawable(i);
        }

        @la4
        public static File c(Context context) {
            return context.getNoBackupFilesDir();
        }
    }

    @smd(23)
    public static class b {
        private b() {
        }

        @la4
        public static int a(Context context, int i) {
            return context.getColor(i);
        }

        @la4
        public static <T> T b(Context context, Class<T> cls) {
            return (T) context.getSystemService(cls);
        }

        @la4
        public static String c(Context context, Class<?> cls) {
            return context.getSystemServiceName(cls);
        }
    }

    @smd(24)
    public static class c {
        private c() {
        }

        @la4
        public static Context a(Context context) {
            return context.createDeviceProtectedStorageContext();
        }

        @la4
        public static File b(Context context) {
            return context.getDataDir();
        }

        @la4
        public static boolean c(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    @smd(26)
    public static class d {
        private d() {
        }

        @la4
        public static Intent a(Context context, @l1b BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) {
            return ((i & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i & 1) : context.registerReceiver(broadcastReceiver, intentFilter, gx2.obtainAndCheckReceiverPermission(context), handler);
        }

        @la4
        public static ComponentName b(Context context, Intent intent) {
            return context.startForegroundService(intent);
        }
    }

    @smd(28)
    public static class e {
        private e() {
        }

        @la4
        public static Executor a(Context context) {
            return context.getMainExecutor();
        }
    }

    @smd(30)
    public static class f {
        private f() {
        }

        @kya
        @la4
        public static Context a(@kya Context context, @l1b String str) {
            return context.createAttributionContext(str);
        }

        @la4
        public static String b(Context context) {
            return context.getAttributionTag();
        }

        @la4
        public static Display c(Context context) {
            try {
                return context.getDisplay();
            } catch (UnsupportedOperationException unused) {
                Log.w(gx2.TAG, "The context:" + context + " is not associated with any display. Return a fallback display instead.");
                return ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0);
            }
        }
    }

    @smd(33)
    public static class g {
        private g() {
        }

        @la4
        public static Intent a(Context context, @l1b BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i);
        }
    }

    public static final class h {
        public static final HashMap<Class<?>, String> a;

        static {
            HashMap<Class<?>, String> map = new HashMap<>();
            a = map;
            map.put(SubscriptionManager.class, "telephony_subscription_service");
            map.put(UsageStatsManager.class, "usagestats");
            map.put(AppWidgetManager.class, "appwidget");
            map.put(BatteryManager.class, "batterymanager");
            map.put(CameraManager.class, "camera");
            map.put(JobScheduler.class, "jobscheduler");
            map.put(LauncherApps.class, "launcherapps");
            map.put(MediaProjectionManager.class, "media_projection");
            map.put(MediaSessionManager.class, "media_session");
            map.put(RestrictionsManager.class, "restrictions");
            map.put(TelecomManager.class, "telecom");
            map.put(TvInputManager.class, "tv_input");
            map.put(AppOpsManager.class, "appops");
            map.put(CaptioningManager.class, "captioning");
            map.put(ConsumerIrManager.class, "consumer_ir");
            map.put(PrintManager.class, "print");
            map.put(BluetoothManager.class, "bluetooth");
            map.put(DisplayManager.class, "display");
            map.put(UserManager.class, "user");
            map.put(InputManager.class, "input");
            map.put(MediaRouter.class, "media_router");
            map.put(NsdManager.class, "servicediscovery");
            map.put(AccessibilityManager.class, "accessibility");
            map.put(AccountManager.class, "account");
            map.put(ActivityManager.class, "activity");
            map.put(AlarmManager.class, NotificationCompat.CATEGORY_ALARM);
            map.put(AudioManager.class, "audio");
            map.put(ClipboardManager.class, "clipboard");
            map.put(ConnectivityManager.class, "connectivity");
            map.put(DevicePolicyManager.class, "device_policy");
            map.put(DownloadManager.class, "download");
            map.put(DropBoxManager.class, "dropbox");
            map.put(InputMethodManager.class, "input_method");
            map.put(KeyguardManager.class, "keyguard");
            map.put(LayoutInflater.class, "layout_inflater");
            map.put(LocationManager.class, FirebaseAnalytics.d.s);
            map.put(NfcManager.class, "nfc");
            map.put(NotificationManager.class, "notification");
            map.put(PowerManager.class, "power");
            map.put(SearchManager.class, FirebaseAnalytics.c.o);
            map.put(SensorManager.class, "sensor");
            map.put(StorageManager.class, "storage");
            map.put(TelephonyManager.class, "phone");
            map.put(TextServicesManager.class, "textservices");
            map.put(UiModeManager.class, "uimode");
            map.put(UsbManager.class, "usb");
            map.put(Vibrator.class, "vibrator");
            map.put(WallpaperManager.class, "wallpaper");
            map.put(WifiP2pManager.class, "wifip2p");
            map.put(WifiManager.class, "wifi");
            map.put(WindowManager.class, "window");
        }

        private h() {
        }
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface i {
    }

    public static int checkSelfPermission(@kya Context context, @kya String str) {
        w3b.requireNonNull(str, "permission must be non-null");
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals(y6c.o, str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return NotificationManagerCompat.from(context).areNotificationsEnabled() ? 0 : -1;
    }

    @kya
    public static Context createAttributionContext(@kya Context context, @l1b String str) {
        return Build.VERSION.SDK_INT >= 30 ? f.a(context, str) : context;
    }

    @l1b
    public static Context createDeviceProtectedStorageContext(@kya Context context) {
        return c.a(context);
    }

    private static File createFilesDir(File file) {
        synchronized (sSync) {
            try {
                if (!file.exists()) {
                    if (file.mkdirs()) {
                        return file;
                    }
                    Log.w(TAG, "Unable to create files subdir " + file.getPath());
                }
                return file;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @l1b
    public static String getAttributionTag(@kya Context context) {
        if (Build.VERSION.SDK_INT >= 30) {
            return f.b(context);
        }
        return null;
    }

    @kya
    public static File getCodeCacheDir(@kya Context context) {
        return a.a(context);
    }

    @m92
    public static int getColor(@kya Context context, @ba2 int i2) {
        return b.a(context, i2);
    }

    @l1b
    public static ColorStateList getColorStateList(@kya Context context, @ba2 int i2) {
        return vod.getColorStateList(context.getResources(), i2, context.getTheme());
    }

    @kya
    public static Context getContextForLanguage(@kya Context context) {
        t19 applicationLocales = LocaleManagerCompat.getApplicationLocales(context);
        if (Build.VERSION.SDK_INT > 32 || applicationLocales.isEmpty()) {
            return context;
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        sq2.setLocales(configuration, applicationLocales);
        return context.createConfigurationContext(configuration);
    }

    @l1b
    public static File getDataDir(@kya Context context) {
        return c.b(context);
    }

    @kya
    public static Display getDisplayOrDefault(@kya Context context) {
        return Build.VERSION.SDK_INT >= 30 ? f.c(context) : ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    @l1b
    public static Drawable getDrawable(@kya Context context, @ui4 int i2) {
        return a.b(context, i2);
    }

    @kya
    public static File[] getExternalCacheDirs(@kya Context context) {
        return context.getExternalCacheDirs();
    }

    @kya
    public static File[] getExternalFilesDirs(@kya Context context, @l1b String str) {
        return context.getExternalFilesDirs(str);
    }

    @kya
    public static Executor getMainExecutor(@kya Context context) {
        return Build.VERSION.SDK_INT >= 28 ? e.a(context) : i05.create(new Handler(context.getMainLooper()));
    }

    @l1b
    public static File getNoBackupFilesDir(@kya Context context) {
        return a.c(context);
    }

    @kya
    public static File[] getObbDirs(@kya Context context) {
        return context.getObbDirs();
    }

    @kya
    public static String getString(@kya Context context, int i2) {
        return getContextForLanguage(context).getString(i2);
    }

    @l1b
    public static <T> T getSystemService(@kya Context context, @kya Class<T> cls) {
        return (T) b.b(context, cls);
    }

    @l1b
    public static String getSystemServiceName(@kya Context context, @kya Class<?> cls) {
        return b.c(context, cls);
    }

    public static boolean isDeviceProtectedStorage(@kya Context context) {
        return c.c(context);
    }

    public static String obtainAndCheckReceiverPermission(Context context) {
        String str = context.getPackageName() + DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION_SUFFIX;
        if (b7c.checkSelfPermission(context, str) == 0) {
            return str;
        }
        throw new RuntimeException("Permission " + str + " is required by your application to receive broadcasts, please add it to your manifest");
    }

    @l1b
    public static Intent registerReceiver(@kya Context context, @l1b BroadcastReceiver broadcastReceiver, @kya IntentFilter intentFilter, int i2) {
        return registerReceiver(context, broadcastReceiver, intentFilter, null, null, i2);
    }

    public static boolean startActivities(@kya Context context, @kya Intent[] intentArr) {
        return startActivities(context, intentArr, null);
    }

    public static void startActivity(@kya Context context, @kya Intent intent, @l1b Bundle bundle) {
        context.startActivity(intent, bundle);
    }

    public static void startForegroundService(@kya Context context, @kya Intent intent) {
        d.b(context, intent);
    }

    @l1b
    public static Intent registerReceiver(@kya Context context, @l1b BroadcastReceiver broadcastReceiver, @kya IntentFilter intentFilter, @l1b String str, @l1b Handler handler, int i2) {
        int i3 = i2 & 1;
        if (i3 != 0 && (i2 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
        }
        if (i3 != 0) {
            i2 |= 2;
        }
        int i4 = i2;
        int i5 = i4 & 2;
        if (i5 == 0 && (i4 & 4) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i5 == 0 || (i4 & 4) == 0) {
            return Build.VERSION.SDK_INT >= 33 ? g.a(context, broadcastReceiver, intentFilter, str, handler, i4) : d.a(context, broadcastReceiver, intentFilter, str, handler, i4);
        }
        throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
    }

    public static boolean startActivities(@kya Context context, @kya Intent[] intentArr, @l1b Bundle bundle) {
        context.startActivities(intentArr, bundle);
        return true;
    }
}
