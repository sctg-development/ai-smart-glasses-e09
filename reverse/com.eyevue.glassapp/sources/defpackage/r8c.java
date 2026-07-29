package defpackage;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes5.dex */
public final class r8c {
    public static final Handler a = new Handler(Looper.getMainLooper());

    public static boolean a(@kya Context context, @l1b Intent intent) {
        if (intent == null) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        return bw.f() ? !packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH)).isEmpty() : !packageManager.queryIntentActivities(intent, 65536).isEmpty();
    }

    @kya
    public static <T> ArrayList<T> b(@l1b T... tArr) {
        ArrayList<T> arrayList = new ArrayList<>(tArr != null ? tArr.length : 0);
        if (tArr != null && tArr.length != 0) {
            for (T t : tArr) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @SafeVarargs
    @kya
    public static <T> ArrayList<T> c(@l1b T[]... tArr) {
        ArrayList<T> arrayList = new ArrayList<>();
        if (tArr != null && tArr.length != 0) {
            for (T[] tArr2 : tArr) {
                arrayList.addAll(b(tArr2));
            }
        }
        return arrayList;
    }

    @smd(19)
    public static boolean d(Context context, String str) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        return (bw.c() ? appOpsManager.unsafeCheckOpNoThrow(str, context.getApplicationInfo().uid, context.getPackageName()) : appOpsManager.checkOpNoThrow(str, context.getApplicationInfo().uid, context.getPackageName())) == 0;
    }

    @smd(19)
    public static boolean e(Context context, String str, int i) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = context.getApplicationContext().getPackageName();
        int i2 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            try {
                i = ((Integer) cls.getDeclaredField(str).get(Integer.class)).intValue();
            } catch (NoSuchFieldException e) {
                e.printStackTrace();
            }
            Class cls2 = Integer.TYPE;
            return ((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, Integer.valueOf(i), Integer.valueOf(i2), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    @smd(api = 23)
    public static boolean f(@kya Context context, @kya String str) {
        return context.checkSelfPermission(str) == 0;
    }

    public static boolean g(@kya Collection<String> collection, @kya String str) {
        if (collection.isEmpty()) {
            return false;
        }
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            if (i(it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean h(@kya String[] strArr, @kya String str) {
        return g(Arrays.asList(strArr), str);
    }

    public static boolean i(@kya String str, @kya String str2) {
        int length = str.length();
        if (length != str2.length()) {
            return false;
        }
        for (int i = length - 1; i >= 0; i--) {
            if (str.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    @l1b
    public static Activity j(@kya Context context) {
        while (!(context instanceof Activity)) {
            if (!(context instanceof ContextWrapper) || (context = ((ContextWrapper) context).getBaseContext()) == null) {
                return null;
            }
        }
        return (Activity) context;
    }

    @nrf({"PrivateApi"})
    public static int k(@kya Context context, @kya String str) {
        AssetManager assets = context.getAssets();
        try {
            if (bw.b(context) >= 28 && bw.a() >= 28 && bw.a() < 30) {
                Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                declaredMethod.setAccessible(true);
                Method method = (Method) declaredMethod.invoke(AssetManager.class, "findCookieForPath", new Class[]{String.class});
                if (method != null) {
                    method.setAccessible(true);
                    Integer num = (Integer) method.invoke(context.getAssets(), str);
                    if (num != null) {
                        return num.intValue();
                    }
                }
            }
            Integer num2 = (Integer) assets.getClass().getDeclaredMethod("addAssetPath", String.class).invoke(assets, str);
            if (num2 != null) {
                return num2.intValue();
            }
            return 0;
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return 0;
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
            return 0;
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    @l1b
    public static nt l(Context context) {
        int iK = k(context, context.getApplicationInfo().sourceDir);
        nt ntVar = null;
        if (iK == 0) {
            return null;
        }
        try {
            nt ntVarA = ot.a(context, iK);
            try {
                if (TextUtils.equals(context.getPackageName(), ntVarA.a)) {
                    return ntVarA;
                }
                return null;
            } catch (IOException | XmlPullParserException e) {
                e = e;
                ntVar = ntVarA;
                e.printStackTrace();
                return ntVar;
            }
        } catch (IOException e2) {
            e = e2;
        } catch (XmlPullParserException e3) {
            e = e3;
        }
    }

    public static Uri m(@kya Context context) {
        return Uri.parse("package:" + context.getPackageName());
    }

    public static Intent n(@kya Context context, @l1b List<String> list) {
        if (list == null || list.isEmpty()) {
            return c8c.b(context);
        }
        if (!z6c.a(list)) {
            return list.size() == 1 ? z6c.f(context, list.get(0)) : c8c.c(context, list);
        }
        int size = list.size();
        if (size == 1) {
            return z6c.f(context, list.get(0));
        }
        if (size != 2) {
            if (size == 3 && bw.d() && g(list, "android.permission.MANAGE_EXTERNAL_STORAGE") && g(list, y6c.D) && g(list, y6c.E)) {
                return z6c.f(context, "android.permission.MANAGE_EXTERNAL_STORAGE");
            }
        } else if (!bw.f() && g(list, y6c.m) && g(list, y6c.o)) {
            return z6c.f(context, y6c.m);
        }
        return c8c.b(context);
    }

    public static boolean o(@kya Activity activity) {
        Display defaultDisplay;
        if (bw.d()) {
            defaultDisplay = activity.getDisplay();
        } else {
            WindowManager windowManager = activity.getWindowManager();
            defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        }
        if (defaultDisplay == null) {
            return false;
        }
        int rotation = defaultDisplay.getRotation();
        return rotation == 2 || rotation == 3;
    }

    public static boolean p(@kya Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    public static boolean q(@kya Context context) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle == null || !bundle.containsKey("ScopedStorage")) {
                return false;
            }
            return bundle.getBoolean("ScopedStorage");
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    @nrf({"SwitchIntDef"})
    public static void r(@kya Activity activity) {
        try {
            int i = activity.getResources().getConfiguration().orientation;
            if (i == 1) {
                activity.setRequestedOrientation(o(activity) ? 9 : 1);
            } else if (i == 2) {
                activity.setRequestedOrientation(o(activity) ? 8 : 0);
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }

    public static void s(Activity activity, @kya String[] strArr, @kya int[] iArr) {
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            if (z6c.l(str)) {
                iArr[i] = z6c.g(activity, str);
            } else if (i(str, y6c.a)) {
                iArr[i] = z6c.g(activity, str);
            } else if (bw.g() && h(new String[]{y6c.r, y6c.s}, str)) {
                iArr[i] = z6c.g(activity, y6c.n);
            } else if (bw.f() && bw.b(activity) >= 33 && i(str, y6c.E)) {
                iArr[i] = z6c.g(activity, str);
            } else if (y6c.a(str) > bw.a()) {
                iArr[i] = z6c.g(activity, str);
            }
        }
    }

    public static void t(@kya List<String> list, @kya Runnable runnable) {
        long j = 300;
        long j2 = bw.d() ? 200L : 300L;
        if (!xbc.c() && !xbc.d()) {
            j = (xbc.f() && bw.d() && g(list, y6c.h)) ? 1000L : j2;
        } else if (!bw.q()) {
            j = 500;
        }
        u(runnable, j);
    }

    public static void u(@kya Runnable runnable, long j) {
        a.postDelayed(runnable, j);
    }

    @smd(api = 23)
    public static boolean v(@kya Activity activity, @kya String str) {
        if (bw.a() == 31) {
            try {
                return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                e.printStackTrace();
            }
        }
        return activity.shouldShowRequestPermissionRationale(str);
    }
}
