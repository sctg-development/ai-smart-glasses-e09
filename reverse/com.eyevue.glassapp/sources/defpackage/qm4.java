package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import com.google.android.material.R;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class qm4 {
    public static final int[] a = {R.attr.dynamicColorThemeOverlay};
    public static final c b;

    @nrf({"PrivateApi"})
    public static final c c;
    public static final Map<String, c> d;
    public static final Map<String, c> e;
    public static final int f = 0;

    public class a implements c {
        @Override // qm4.c
        public boolean isSupported() {
            return true;
        }
    }

    public class b implements c {
        public Long a;

        @Override // qm4.c
        public boolean isSupported() {
            if (this.a == null) {
                try {
                    Method declaredMethod = Build.class.getDeclaredMethod("getLong", String.class);
                    declaredMethod.setAccessible(true);
                    Long l = (Long) declaredMethod.invoke(null, "ro.build.version.oneui");
                    l.longValue();
                    this.a = l;
                } catch (Exception unused) {
                    this.a = -1L;
                }
            }
            return this.a.longValue() >= 40100;
        }
    }

    public interface c {
        boolean isSupported();
    }

    public static class d implements Application.ActivityLifecycleCallbacks {
        public final rm4 a;

        public d(@kya rm4 rm4Var) {
            this.a = rm4Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@kya Activity activity, @l1b Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@kya Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@kya Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(@kya Activity activity, @l1b Bundle bundle) {
            qm4.applyToActivityIfAvailable(activity, this.a);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@kya Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@kya Activity activity, @kya Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@kya Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@kya Activity activity) {
        }
    }

    public interface e {
        void onApplied(@kya Activity activity);
    }

    public interface f {
        boolean shouldApplyDynamicColors(@kya Activity activity, @qnf int i);
    }

    static {
        a aVar = new a();
        b = aVar;
        b bVar = new b();
        c = bVar;
        HashMap map = new HashMap();
        map.put("fcnt", aVar);
        map.put("google", aVar);
        map.put("hmd global", aVar);
        map.put("infinix", aVar);
        map.put("infinix mobility limited", aVar);
        map.put("itel", aVar);
        map.put("kyocera", aVar);
        map.put("lenovo", aVar);
        map.put(te9.a, aVar);
        map.put("motorola", aVar);
        map.put("nothing", aVar);
        map.put("oneplus", aVar);
        map.put("oppo", aVar);
        map.put("realme", aVar);
        map.put("robolectric", aVar);
        map.put(te9.b, bVar);
        map.put("sharp", aVar);
        map.put("sony", aVar);
        map.put("tcl", aVar);
        map.put("tecno", aVar);
        map.put("tecno mobile limited", aVar);
        map.put("vivo", aVar);
        map.put("wingtech", aVar);
        map.put("xiaomi", aVar);
        d = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("asus", aVar);
        map2.put("jio", aVar);
        e = Collections.unmodifiableMap(map2);
    }

    private qm4() {
    }

    @Deprecated
    public static void applyIfAvailable(@kya Activity activity) {
        applyToActivityIfAvailable(activity);
    }

    public static void applyToActivitiesIfAvailable(@kya Application application) {
        applyToActivitiesIfAvailable(application, new rm4.c().build());
    }

    public static void applyToActivityIfAvailable(@kya Activity activity) {
        applyToActivityIfAvailable(activity, new rm4.c().build());
    }

    private static int getDefaultThemeOverlay(@kya Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(a);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    @ow1(api = 31)
    @nrf({"DefaultLocale"})
    public static boolean isDynamicColorAvailable() {
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        if (we1.isAtLeastT()) {
            return true;
        }
        c cVar = d.get(Build.MANUFACTURER.toLowerCase());
        if (cVar == null) {
            cVar = e.get(Build.BRAND.toLowerCase());
        }
        return cVar != null && cVar.isSupported();
    }

    @kya
    public static Context wrapContextIfAvailable(@kya Context context) {
        return wrapContextIfAvailable(context, 0);
    }

    @Deprecated
    public static void applyIfAvailable(@kya Activity activity, @qnf int i) {
        applyToActivityIfAvailable(activity, new rm4.c().setThemeOverlay(i).build());
    }

    @Deprecated
    public static void applyToActivitiesIfAvailable(@kya Application application, @qnf int i) {
        applyToActivitiesIfAvailable(application, new rm4.c().setThemeOverlay(i).build());
    }

    public static void applyToActivityIfAvailable(@kya Activity activity, @kya rm4 rm4Var) {
        int defaultThemeOverlay;
        if (isDynamicColorAvailable()) {
            if (rm4Var.getContentBasedSeedColor() == null) {
                defaultThemeOverlay = rm4Var.getThemeOverlay() == 0 ? getDefaultThemeOverlay(activity) : rm4Var.getThemeOverlay();
            } else {
                defaultThemeOverlay = 0;
            }
            if (rm4Var.getPrecondition().shouldApplyDynamicColors(activity, defaultThemeOverlay)) {
                if (rm4Var.getContentBasedSeedColor() != null) {
                    s7e s7eVar = new s7e(t57.fromInt(rm4Var.getContentBasedSeedColor().intValue()), !xi9.resolveBoolean(activity, R.attr.isLightTheme, true), 0.0d);
                    ja2 ja2Var = ja2.getInstance();
                    if (ja2Var == null || !ja2Var.applyIfPossible(activity, dj9.createColorResourcesIdsToColorValues(s7eVar))) {
                        return;
                    }
                } else {
                    z7g.a(activity, defaultThemeOverlay);
                }
                rm4Var.getOnAppliedCallback().onApplied(activity);
            }
        }
    }

    @kya
    public static Context wrapContextIfAvailable(@kya Context context, @qnf int i) {
        if (!isDynamicColorAvailable()) {
            return context;
        }
        if (i == 0) {
            i = getDefaultThemeOverlay(context);
        }
        return i == 0 ? context : new ContextThemeWrapper(context, i);
    }

    @Deprecated
    public static void applyIfAvailable(@kya Activity activity, @kya f fVar) {
        applyToActivityIfAvailable(activity, new rm4.c().setPrecondition(fVar).build());
    }

    @Deprecated
    public static void applyToActivitiesIfAvailable(@kya Application application, @kya f fVar) {
        applyToActivitiesIfAvailable(application, new rm4.c().setPrecondition(fVar).build());
    }

    @Deprecated
    public static void applyToActivitiesIfAvailable(@kya Application application, @qnf int i, @kya f fVar) {
        applyToActivitiesIfAvailable(application, new rm4.c().setThemeOverlay(i).setPrecondition(fVar).build());
    }

    public static void applyToActivitiesIfAvailable(@kya Application application, @kya rm4 rm4Var) {
        application.registerActivityLifecycleCallbacks(new d(rm4Var));
    }
}
