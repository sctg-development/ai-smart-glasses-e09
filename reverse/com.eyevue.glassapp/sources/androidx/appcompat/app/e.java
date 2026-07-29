package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.AttributeSet;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.e;
import androidx.appcompat.widget.Toolbar;
import defpackage.c00;
import defpackage.c70;
import defpackage.dr1;
import defpackage.em1;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.la4;
import defpackage.lbh;
import defpackage.me7;
import defpackage.mkh;
import defpackage.qnf;
import defpackage.smd;
import defpackage.t19;
import defpackage.tpb;
import defpackage.w10;
import defpackage.we1;
import defpackage.x8;
import defpackage.zj8;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final int C = 2;
    public static final int F = 3;
    public static final int H = -100;
    public static final boolean a = false;
    public static final String b = "AppCompatDelegate";
    public static final int d = -1;

    @Deprecated
    public static final int e = 0;

    @Deprecated
    public static final int f = 0;
    public static final int h1 = 108;
    public static final int i1 = 109;
    public static final int j1 = 10;
    public static final int m = 1;
    public static f.a c = new f.a(new f.b());
    public static int L = -100;
    public static t19 M = null;
    public static t19 N = null;
    public static Boolean Q = null;
    public static boolean X = false;
    public static final c70<WeakReference<e>> Y = new c70<>();
    public static final Object Z = new Object();
    public static final Object g1 = new Object();

    @smd(24)
    public static class a {
        private a() {
        }

        @la4
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    @smd(33)
    public static class b {
        private b() {
        }

        @la4
        public static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        @la4
        public static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    private static void applyDayNightToActiveDelegates() {
        synchronized (Z) {
            try {
                Iterator<WeakReference<e>> it = Y.iterator();
                while (it.hasNext()) {
                    e eVar = it.next().get();
                    if (eVar != null) {
                        eVar.applyDayNight();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void applyLocalesToActiveDelegates() {
        Iterator<WeakReference<e>> it = Y.iterator();
        while (it.hasNext()) {
            e eVar = it.next().get();
            if (eVar != null) {
                eVar.d();
            }
        }
    }

    public static void c(@kya e eVar) {
        synchronized (Z) {
            removeDelegateFromActives(eVar);
            Y.add(new WeakReference<>(eVar));
        }
    }

    @kya
    public static e create(@kya Activity activity, @l1b w10 w10Var) {
        return new AppCompatDelegateImpl(activity, w10Var);
    }

    @smd(33)
    public static Object f() {
        Context contextForDelegate;
        Iterator<WeakReference<e>> it = Y.iterator();
        while (it.hasNext()) {
            e eVar = it.next().get();
            if (eVar != null && (contextForDelegate = eVar.getContextForDelegate()) != null) {
                return contextForDelegate.getSystemService(dr1.B);
            }
        }
        return null;
    }

    @l1b
    public static t19 g() {
        return M;
    }

    @c00
    @tpb(markerClass = {we1.b.class})
    @kya
    public static t19 getApplicationLocales() {
        if (we1.isAtLeastT()) {
            Object objF = f();
            if (objF != null) {
                return t19.wrap(b.a(objF));
            }
        } else {
            t19 t19Var = M;
            if (t19Var != null) {
                return t19Var;
            }
        }
        return t19.getEmptyLocaleList();
    }

    public static int getDefaultNightMode() {
        return L;
    }

    @l1b
    public static t19 h() {
        return N;
    }

    public static boolean i(Context context) {
        if (Q == null) {
            try {
                Bundle bundle = AppLocalesMetadataHolderService.getServiceInfo(context).metaData;
                if (bundle != null) {
                    Q = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Q = Boolean.FALSE;
            }
        }
        return Q.booleanValue();
    }

    public static boolean isCompatVectorFromResourcesEnabled() {
        return lbh.isCompatVectorFromResourcesEnabled();
    }

    public static void j(@kya e eVar) {
        synchronized (Z) {
            removeDelegateFromActives(eVar);
        }
    }

    @mkh
    public static void k() {
        M = null;
        N = null;
    }

    @mkh
    public static void l(boolean z) {
        Q = Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$syncRequestedAndStoredLocales$1(Context context) {
        f.c(context);
        X = true;
    }

    @tpb(markerClass = {we1.b.class})
    public static void m(final Context context) {
        if (i(context)) {
            if (we1.isAtLeastT()) {
                if (X) {
                    return;
                }
                c.execute(new Runnable() { // from class: z10
                    @Override // java.lang.Runnable
                    public final void run() {
                        e.lambda$syncRequestedAndStoredLocales$1(context);
                    }
                });
                return;
            }
            synchronized (g1) {
                try {
                    t19 t19Var = M;
                    if (t19Var == null) {
                        if (N == null) {
                            N = t19.forLanguageTags(f.b(context));
                        }
                        if (N.isEmpty()) {
                        } else {
                            M = N;
                        }
                    } else if (!t19Var.equals(N)) {
                        t19 t19Var2 = M;
                        N = t19Var2;
                        f.a(context, t19Var2.toLanguageTags());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static void removeDelegateFromActives(@kya e eVar) {
        synchronized (Z) {
            try {
                Iterator<WeakReference<e>> it = Y.iterator();
                while (it.hasNext()) {
                    e eVar2 = it.next().get();
                    if (eVar2 == eVar || eVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @tpb(markerClass = {we1.b.class})
    public static void setApplicationLocales(@kya t19 t19Var) {
        Objects.requireNonNull(t19Var);
        if (we1.isAtLeastT()) {
            Object objF = f();
            if (objF != null) {
                b.b(objF, a.a(t19Var.toLanguageTags()));
                return;
            }
            return;
        }
        if (t19Var.equals(M)) {
            return;
        }
        synchronized (Z) {
            M = t19Var;
            applyLocalesToActiveDelegates();
        }
    }

    public static void setCompatVectorFromResourcesEnabled(boolean z) {
        lbh.setCompatVectorFromResourcesEnabled(z);
    }

    public static void setDefaultNightMode(int i) {
        if ((i == -1 || i == 0 || i == 1 || i == 2 || i == 3) && L != i) {
            L = i;
            applyDayNightToActiveDelegates();
        }
    }

    public abstract void addContentView(View view, ViewGroup.LayoutParams layoutParams);

    public abstract boolean applyDayNight();

    @Deprecated
    public void attachBaseContext(Context context) {
    }

    @em1
    @kya
    public Context attachBaseContext2(@kya Context context) {
        attachBaseContext(context);
        return context;
    }

    public abstract View createView(@l1b View view, String str, @kya Context context, @kya AttributeSet attributeSet);

    public boolean d() {
        return false;
    }

    public void e(final Context context) {
        c.execute(new Runnable() { // from class: a20
            @Override // java.lang.Runnable
            public final void run() {
                e.m(context);
            }
        });
    }

    @l1b
    public abstract <T extends View> T findViewById(@me7 int i);

    @l1b
    public Context getContextForDelegate() {
        return null;
    }

    @l1b
    public abstract androidx.appcompat.app.b.InterfaceC0019b getDrawerToggleDelegate();

    public int getLocalNightMode() {
        return -100;
    }

    public abstract MenuInflater getMenuInflater();

    @l1b
    public abstract androidx.appcompat.app.a getSupportActionBar();

    public abstract boolean hasWindowFeature(int i);

    public abstract void installViewFactory();

    public abstract void invalidateOptionsMenu();

    public abstract boolean isHandleNativeActionModesEnabled();

    public abstract void onConfigurationChanged(Configuration configuration);

    public abstract void onCreate(Bundle bundle);

    public abstract void onDestroy();

    public abstract void onPostCreate(Bundle bundle);

    public abstract void onPostResume();

    public abstract void onSaveInstanceState(Bundle bundle);

    public abstract void onStart();

    public abstract void onStop();

    public abstract boolean requestWindowFeature(int i);

    public abstract void setContentView(@zj8 int i);

    public abstract void setContentView(View view);

    public abstract void setContentView(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void setHandleNativeActionModesEnabled(boolean z);

    @smd(17)
    public abstract void setLocalNightMode(int i);

    @em1
    @smd(33)
    public void setOnBackInvokedDispatcher(@l1b OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public abstract void setSupportActionBar(@l1b Toolbar toolbar);

    public void setTheme(@qnf int i) {
    }

    public abstract void setTitle(@l1b CharSequence charSequence);

    @l1b
    public abstract x8 startSupportActionMode(@kya x8.a aVar);

    @kya
    public static e create(@kya Dialog dialog, @l1b w10 w10Var) {
        return new AppCompatDelegateImpl(dialog, w10Var);
    }

    @kya
    public static e create(@kya Context context, @kya Window window, @l1b w10 w10Var) {
        return new AppCompatDelegateImpl(context, window, w10Var);
    }

    @kya
    public static e create(@kya Context context, @kya Activity activity, @l1b w10 w10Var) {
        return new AppCompatDelegateImpl(context, activity, w10Var);
    }
}
