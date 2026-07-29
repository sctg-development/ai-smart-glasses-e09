package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NavUtils;
import defpackage.aj8;
import defpackage.b20;
import defpackage.c20;
import defpackage.cy2;
import defpackage.em1;
import defpackage.fdg;
import defpackage.fpd;
import defpackage.gnc;
import defpackage.gx2;
import defpackage.hk3;
import defpackage.i20;
import defpackage.j20;
import defpackage.js8;
import defpackage.kya;
import defpackage.l1b;
import defpackage.la4;
import defpackage.lbh;
import defpackage.lih;
import defpackage.me7;
import defpackage.mjh;
import defpackage.mkh;
import defpackage.nrf;
import defpackage.oih;
import defpackage.pkb;
import defpackage.qnf;
import defpackage.qsh;
import defpackage.r20;
import defpackage.rdf;
import defpackage.rte;
import defpackage.smd;
import defpackage.t19;
import defpackage.td8;
import defpackage.u0d;
import defpackage.utg;
import defpackage.vfh;
import defpackage.vod;
import defpackage.vth;
import defpackage.w10;
import defpackage.wqf;
import defpackage.x8;
import defpackage.yqf;
import defpackage.z19;
import defpackage.z20;
import defpackage.zi8;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public class AppCompatDelegateImpl extends androidx.appcompat.app.e implements androidx.appcompat.view.menu.e.a, LayoutInflater.Factory2 {
    public static final rte<String, Integer> k2 = new rte<>();
    public static final boolean l2 = false;
    public static final int[] m2 = {R.attr.windowBackground};
    public static final boolean n2 = !"robolectric".equals(Build.FINGERPRINT);
    public static final boolean o2 = true;
    public static boolean p2 = false;
    public static final String q2 = ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.";
    public boolean A1;
    public boolean B1;
    public ViewGroup C1;
    public TextView D1;
    public View E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public boolean I1;
    public boolean J1;
    public boolean K1;
    public boolean L1;
    public boolean M1;
    public PanelFeatureState[] N1;
    public PanelFeatureState O1;
    public boolean P1;
    public boolean Q1;
    public boolean R1;
    public boolean S1;
    public Configuration T1;
    public int U1;
    public int V1;
    public int W1;
    public boolean X1;
    public s Y1;
    public s Z1;
    public boolean a2;
    public int b2;
    public final Runnable c2;
    public boolean d2;
    public Rect e2;
    public Rect f2;
    public z20 g2;
    public zi8 h2;
    public OnBackInvokedDispatcher i2;
    public OnBackInvokedCallback j2;
    public final Object k1;
    public final Context l1;
    public Window m1;
    public q n1;
    public final w10 o1;
    public androidx.appcompat.app.a p1;
    public MenuInflater q1;
    public CharSequence r1;
    public hk3 s1;
    public j t1;
    public w u1;
    public x8 v1;
    public ActionBarContextView w1;
    public PopupWindow x1;
    public Runnable y1;
    public lih z1;

    public static final class PanelFeatureState {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public ViewGroup g;
        public View h;
        public View i;
        public androidx.appcompat.view.menu.e j;
        public androidx.appcompat.view.menu.c k;
        public Context l;
        public boolean m;
        public boolean n;
        public boolean o;
        public boolean p;
        public boolean q = false;
        public boolean r;
        public boolean s;
        public Bundle t;
        public Bundle u;

        @nrf({"BanParcelableUsage"})
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();
            public int a;
            public boolean b;
            public Bundle c;

            public class a implements Parcelable.ClassLoaderCreator<SavedState> {
                @Override // android.os.Parcelable.Creator
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.ClassLoaderCreator
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.b(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.b(parcel, null);
                }
            }

            public static SavedState b(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.a = parcel.readInt();
                boolean z = parcel.readInt() == 1;
                savedState.b = z;
                if (z) {
                    savedState.c = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.a);
                parcel.writeInt(this.b ? 1 : 0);
                if (this.b) {
                    parcel.writeBundle(this.c);
                }
            }
        }

        public PanelFeatureState(int i) {
            this.a = i;
        }

        public void a() {
            Bundle bundle;
            androidx.appcompat.view.menu.e eVar = this.j;
            if (eVar == null || (bundle = this.t) == null) {
                return;
            }
            eVar.restorePresenterStates(bundle);
            this.t = null;
        }

        public androidx.appcompat.view.menu.k b(androidx.appcompat.view.menu.j.a aVar) {
            if (this.j == null) {
                return null;
            }
            if (this.k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.l, androidx.appcompat.R.layout.abc_list_menu_item_layout);
                this.k = cVar;
                cVar.setCallback(aVar);
                this.j.addMenuPresenter(this.k);
            }
            return this.k.getMenuView(this.g);
        }

        public void c(Parcelable parcelable) {
            SavedState savedState = (SavedState) parcelable;
            this.a = savedState.a;
            this.s = savedState.b;
            this.t = savedState.c;
            this.h = null;
            this.g = null;
        }

        public void clearMenuPresenters() {
            androidx.appcompat.view.menu.e eVar = this.j;
            if (eVar != null) {
                eVar.removeMenuPresenter(this.k);
            }
            this.k = null;
        }

        public Parcelable d() {
            SavedState savedState = new SavedState();
            savedState.a = this.a;
            savedState.b = this.o;
            if (this.j != null) {
                Bundle bundle = new Bundle();
                savedState.c = bundle;
                this.j.savePresenterStates(bundle);
            }
            return savedState;
        }

        public void e(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.removeMenuPresenter(this.k);
            }
            this.j = eVar;
            if (eVar == null || (cVar = this.k) == null) {
                return;
            }
            eVar.addMenuPresenter(cVar);
        }

        public void f(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(androidx.appcompat.R.attr.actionBarPopupTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                themeNewTheme.applyStyle(i, true);
            }
            themeNewTheme.resolveAttribute(androidx.appcompat.R.attr.panelMenuListTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                themeNewTheme.applyStyle(i2, true);
            } else {
                themeNewTheme.applyStyle(androidx.appcompat.R.style.Theme_AppCompat_CompactMenu, true);
            }
            cy2 cy2Var = new cy2(context, 0);
            cy2Var.getTheme().setTo(themeNewTheme);
            this.l = cy2Var;
            TypedArray typedArrayObtainStyledAttributes = cy2Var.obtainStyledAttributes(androidx.appcompat.R.styleable.AppCompatTheme);
            this.b = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.AppCompatTheme_panelBackground, 0);
            this.f = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public boolean hasPanelItems() {
            if (this.h == null) {
                return false;
            }
            return this.i != null || this.k.getAdapter().getCount() > 0;
        }
    }

    public class a implements Thread.UncaughtExceptionHandler {
        public final /* synthetic */ Thread.UncaughtExceptionHandler a;

        public a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.a = uncaughtExceptionHandler;
        }

        private boolean shouldWrapException(Throwable th) {
            String message;
            if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                return false;
            }
            return message.contains("drawable") || message.contains("Drawable");
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(@kya Thread thread, @kya Throwable th) {
            if (!shouldWrapException(th)) {
                this.a.uncaughtException(thread, th);
                return;
            }
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + AppCompatDelegateImpl.q2);
            notFoundException.initCause(th.getCause());
            notFoundException.setStackTrace(th.getStackTrace());
            this.a.uncaughtException(thread, notFoundException);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.b2 & 1) != 0) {
                appCompatDelegateImpl.u(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.b2 & 4096) != 0) {
                appCompatDelegateImpl2.u(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.a2 = false;
            appCompatDelegateImpl3.b2 = 0;
        }
    }

    public class c implements pkb {
        public c() {
        }

        @Override // defpackage.pkb
        public vth onApplyWindowInsets(View view, vth vthVar) {
            int systemWindowInsetTop = vthVar.getSystemWindowInsetTop();
            int iT = AppCompatDelegateImpl.this.T(vthVar, null);
            if (systemWindowInsetTop != iT) {
                vthVar = vthVar.replaceSystemWindowInsets(vthVar.getSystemWindowInsetLeft(), iT, vthVar.getSystemWindowInsetRight(), vthVar.getSystemWindowInsetBottom());
            }
            return vfh.onApplyWindowInsets(view, vthVar);
        }
    }

    public class d implements androidx.appcompat.widget.b.a {
        public d() {
        }

        @Override // androidx.appcompat.widget.b.a
        public void onFitSystemWindows(Rect rect) {
            rect.top = AppCompatDelegateImpl.this.T(null, rect);
        }
    }

    public class e implements ContentFrameLayout.a {
        public e() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onAttachedFromWindow() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.s();
        }
    }

    public class f implements Runnable {

        public class a extends oih {
            public a() {
            }

            @Override // defpackage.oih, defpackage.nih
            public void onAnimationEnd(View view) {
                AppCompatDelegateImpl.this.w1.setAlpha(1.0f);
                AppCompatDelegateImpl.this.z1.setListener(null);
                AppCompatDelegateImpl.this.z1 = null;
            }

            @Override // defpackage.oih, defpackage.nih
            public void onAnimationStart(View view) {
                AppCompatDelegateImpl.this.w1.setVisibility(0);
            }
        }

        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.x1.showAtLocation(appCompatDelegateImpl.w1, 55, 0, 0);
            AppCompatDelegateImpl.this.v();
            if (!AppCompatDelegateImpl.this.P()) {
                AppCompatDelegateImpl.this.w1.setAlpha(1.0f);
                AppCompatDelegateImpl.this.w1.setVisibility(0);
            } else {
                AppCompatDelegateImpl.this.w1.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.z1 = vfh.animate(appCompatDelegateImpl2.w1).alpha(1.0f);
                AppCompatDelegateImpl.this.z1.setListener(new a());
            }
        }
    }

    public class g extends oih {
        public g() {
        }

        @Override // defpackage.oih, defpackage.nih
        public void onAnimationEnd(View view) {
            AppCompatDelegateImpl.this.w1.setAlpha(1.0f);
            AppCompatDelegateImpl.this.z1.setListener(null);
            AppCompatDelegateImpl.this.z1 = null;
        }

        @Override // defpackage.oih, defpackage.nih
        public void onAnimationStart(View view) {
            AppCompatDelegateImpl.this.w1.setVisibility(0);
            if (AppCompatDelegateImpl.this.w1.getParent() instanceof View) {
                vfh.requestApplyInsets((View) AppCompatDelegateImpl.this.w1.getParent());
            }
        }
    }

    public class h implements androidx.appcompat.app.b.InterfaceC0019b {
        public h() {
        }

        @Override // androidx.appcompat.app.b.InterfaceC0019b
        public Context getActionBarThemedContext() {
            return AppCompatDelegateImpl.this.x();
        }

        @Override // androidx.appcompat.app.b.InterfaceC0019b
        public Drawable getThemeUpIndicator() {
            fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(getActionBarThemedContext(), (AttributeSet) null, new int[]{androidx.appcompat.R.attr.homeAsUpIndicator});
            Drawable drawable = fdgVarObtainStyledAttributes.getDrawable(0);
            fdgVarObtainStyledAttributes.recycle();
            return drawable;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0019b
        public boolean isNavigationVisible() {
            androidx.appcompat.app.a supportActionBar = AppCompatDelegateImpl.this.getSupportActionBar();
            return (supportActionBar == null || (supportActionBar.getDisplayOptions() & 4) == 0) ? false : true;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0019b
        public void setActionBarDescription(int i) {
            androidx.appcompat.app.a supportActionBar = AppCompatDelegateImpl.this.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setHomeActionContentDescription(i);
            }
        }

        @Override // androidx.appcompat.app.b.InterfaceC0019b
        public void setActionBarUpIndicator(Drawable drawable, int i) {
            androidx.appcompat.app.a supportActionBar = AppCompatDelegateImpl.this.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setHomeAsUpIndicator(drawable);
                supportActionBar.setHomeActionContentDescription(i);
            }
        }
    }

    public interface i {
        @l1b
        View onCreatePanelView(int i);

        boolean onPreparePanel(int i);
    }

    public final class j implements androidx.appcompat.view.menu.j.a {
        public j() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void onCloseMenu(@kya androidx.appcompat.view.menu.e eVar, boolean z) {
            AppCompatDelegateImpl.this.p(eVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean onOpenSubMenu(@kya androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackD = AppCompatDelegateImpl.this.D();
            if (callbackD == null) {
                return true;
            }
            callbackD.onMenuOpened(108, eVar);
            return true;
        }
    }

    public class k implements x8.a {
        public x8.a a;

        public class a extends oih {
            public a() {
            }

            @Override // defpackage.oih, defpackage.nih
            public void onAnimationEnd(View view) {
                AppCompatDelegateImpl.this.w1.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.x1;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.w1.getParent() instanceof View) {
                    vfh.requestApplyInsets((View) AppCompatDelegateImpl.this.w1.getParent());
                }
                AppCompatDelegateImpl.this.w1.killMode();
                AppCompatDelegateImpl.this.z1.setListener(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.z1 = null;
                vfh.requestApplyInsets(appCompatDelegateImpl2.C1);
            }
        }

        public k(x8.a aVar) {
            this.a = aVar;
        }

        @Override // x8.a
        public boolean onActionItemClicked(x8 x8Var, MenuItem menuItem) {
            return this.a.onActionItemClicked(x8Var, menuItem);
        }

        @Override // x8.a
        public boolean onCreateActionMode(x8 x8Var, Menu menu) {
            return this.a.onCreateActionMode(x8Var, menu);
        }

        @Override // x8.a
        public void onDestroyActionMode(x8 x8Var) {
            this.a.onDestroyActionMode(x8Var);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.x1 != null) {
                appCompatDelegateImpl.m1.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.y1);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.w1 != null) {
                appCompatDelegateImpl2.v();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.z1 = vfh.animate(appCompatDelegateImpl3.w1).alpha(0.0f);
                AppCompatDelegateImpl.this.z1.setListener(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            w10 w10Var = appCompatDelegateImpl4.o1;
            if (w10Var != null) {
                w10Var.onSupportActionModeFinished(appCompatDelegateImpl4.v1);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.v1 = null;
            vfh.requestApplyInsets(appCompatDelegateImpl5.C1);
            AppCompatDelegateImpl.this.S();
        }

        @Override // x8.a
        public boolean onPrepareActionMode(x8 x8Var, Menu menu) {
            vfh.requestApplyInsets(AppCompatDelegateImpl.this.C1);
            return this.a.onPrepareActionMode(x8Var, menu);
        }
    }

    @smd(17)
    public static class l {
        private l() {
        }

        public static Context a(@kya Context context, @kya Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        public static void b(@kya Configuration configuration, @kya Configuration configuration2, @kya Configuration configuration3) {
            int i = configuration.densityDpi;
            int i2 = configuration2.densityDpi;
            if (i != i2) {
                configuration3.densityDpi = i2;
            }
        }

        @la4
        public static void c(Configuration configuration, Locale locale) {
            configuration.setLayoutDirection(locale);
        }

        @la4
        public static void d(Configuration configuration, Locale locale) {
            configuration.setLocale(locale);
        }
    }

    @smd(21)
    public static class m {
        private m() {
        }

        public static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        @la4
        public static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    @smd(24)
    public static class n {
        private n() {
        }

        @la4
        public static void a(@kya Configuration configuration, @kya Configuration configuration2, @kya Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        @la4
        public static t19 b(Configuration configuration) {
            return t19.forLanguageTags(configuration.getLocales().toLanguageTags());
        }

        @la4
        public static void c(Configuration configuration, t19 t19Var) {
            configuration.setLocales(LocaleList.forLanguageTags(t19Var.toLanguageTags()));
        }

        @la4
        public static void setDefaultLocales(t19 t19Var) {
            LocaleList.setDefault(LocaleList.forLanguageTags(t19Var.toLanguageTags()));
        }
    }

    @smd(26)
    public static class o {
        private o() {
        }

        public static void a(@kya Configuration configuration, @kya Configuration configuration2, @kya Configuration configuration3) {
            int i = configuration.colorMode & 3;
            int i2 = configuration2.colorMode;
            if (i != (i2 & 3)) {
                configuration3.colorMode |= i2 & 3;
            }
            int i3 = configuration.colorMode & 12;
            int i4 = configuration2.colorMode;
            if (i3 != (i4 & 12)) {
                configuration3.colorMode |= i4 & 12;
            }
        }
    }

    @smd(33)
    public static class p {
        private p() {
        }

        @la4
        public static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        @la4
        public static OnBackInvokedCallback b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: g20
                public final void onBackInvoked() {
                    appCompatDelegateImpl.F();
                }
            };
            c20.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        @la4
        public static void c(Object obj, Object obj2) {
            c20.a(obj).unregisterOnBackInvokedCallback(b20.a(obj2));
        }
    }

    public class q extends qsh {
        public i b;
        public boolean c;
        public boolean d;
        public boolean e;

        public q(Window.Callback callback) {
            super(callback);
        }

        public void a(@l1b i iVar) {
            this.b = iVar;
        }

        public final ActionMode b(ActionMode.Callback callback) {
            wqf.a aVar = new wqf.a(AppCompatDelegateImpl.this.l1, callback);
            x8 x8VarStartSupportActionMode = AppCompatDelegateImpl.this.startSupportActionMode(aVar);
            if (x8VarStartSupportActionMode != null) {
                return aVar.getActionModeWrapper(x8VarStartSupportActionMode);
            }
            return null;
        }

        public boolean bypassDispatchKeyEvent(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.d = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.d = false;
            }
        }

        public void bypassOnContentChanged(Window.Callback callback) {
            try {
                this.c = true;
                callback.onContentChanged();
            } finally {
                this.c = false;
            }
        }

        public void bypassOnPanelClosed(Window.Callback callback, int i, Menu menu) {
            try {
                this.e = true;
                callback.onPanelClosed(i, menu);
            } finally {
                this.e = false;
            }
        }

        @Override // defpackage.qsh, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.d) {
                return getWrapped().dispatchKeyEvent(keyEvent);
            }
            return AppCompatDelegateImpl.this.t(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // defpackage.qsh, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.H(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // defpackage.qsh, android.view.Window.Callback
        public void onContentChanged() {
            if (this.c) {
                getWrapped().onContentChanged();
            }
        }

        @Override // defpackage.qsh, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // defpackage.qsh, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            View viewOnCreatePanelView;
            i iVar = this.b;
            return (iVar == null || (viewOnCreatePanelView = iVar.onCreatePanelView(i)) == null) ? super.onCreatePanelView(i) : viewOnCreatePanelView;
        }

        @Override // defpackage.qsh, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            AppCompatDelegateImpl.this.J(i);
            return true;
        }

        @Override // defpackage.qsh, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            if (this.e) {
                getWrapped().onPanelClosed(i, menu);
            } else {
                super.onPanelClosed(i, menu);
                AppCompatDelegateImpl.this.K(i);
            }
        }

        @Override // defpackage.qsh, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.setOverrideVisibleItems(true);
            }
            i iVar = this.b;
            boolean zOnPreparePanel = iVar != null && iVar.onPreparePanel(i);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i, view, menu);
            }
            if (eVar != null) {
                eVar.setOverrideVisibleItems(false);
            }
            return zOnPreparePanel;
        }

        @Override // defpackage.qsh, android.view.Window.Callback
        @smd(24)
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            androidx.appcompat.view.menu.e eVar;
            PanelFeatureState panelFeatureStateA = AppCompatDelegateImpl.this.A(0, true);
            if (panelFeatureStateA == null || (eVar = panelFeatureStateA.j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i);
            }
        }

        @Override // defpackage.qsh, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // defpackage.qsh, android.view.Window.Callback
        @smd(23)
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            return (AppCompatDelegateImpl.this.isHandleNativeActionModesEnabled() && i == 0) ? b(callback) : super.onWindowStartingActionMode(callback, i);
        }
    }

    public class r extends s {
        public final PowerManager c;

        public r(Context context) {
            super();
            this.c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.s
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.s
        public int getApplyableNightMode() {
            return m.a(this.c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.s
        public void onChange() {
            AppCompatDelegateImpl.this.applyDayNight();
        }
    }

    @fpd({fpd.a.LIBRARY})
    @mkh
    public abstract class s {
        public BroadcastReceiver a;

        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                s.this.onChange();
            }
        }

        public s() {
        }

        public void a() {
            BroadcastReceiver broadcastReceiver = this.a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.l1.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.a = null;
            }
        }

        @l1b
        public abstract IntentFilter b();

        public boolean c() {
            return this.a != null;
        }

        public void d() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.a == null) {
                this.a = new a();
            }
            AppCompatDelegateImpl.this.l1.registerReceiver(this.a, intentFilterB);
        }

        public abstract int getApplyableNightMode();

        public abstract void onChange();
    }

    public class t extends s {
        public final utg c;

        public t(utg utgVar) {
            super();
            this.c = utgVar;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.s
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.s
        public int getApplyableNightMode() {
            return this.c.b() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.s
        public void onChange() {
            AppCompatDelegateImpl.this.applyDayNight();
        }
    }

    @smd(17)
    public static class u {
        private u() {
        }

        public static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    public class v extends ContentFrameLayout {
        public v(Context context) {
            super(context);
        }

        private boolean isOutOfBounds(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.t(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !isOutOfBounds((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.q(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(r20.getDrawable(getContext(), i));
        }
    }

    public final class w implements androidx.appcompat.view.menu.j.a {
        public w() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void onCloseMenu(@kya androidx.appcompat.view.menu.e eVar, boolean z) {
            androidx.appcompat.view.menu.e rootMenu = eVar.getRootMenu();
            boolean z2 = rootMenu != eVar;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z2) {
                eVar = rootMenu;
            }
            PanelFeatureState panelFeatureStateW = appCompatDelegateImpl.w(eVar);
            if (panelFeatureStateW != null) {
                if (!z2) {
                    AppCompatDelegateImpl.this.r(panelFeatureStateW, z);
                } else {
                    AppCompatDelegateImpl.this.o(panelFeatureStateW.a, panelFeatureStateW, rootMenu);
                    AppCompatDelegateImpl.this.r(panelFeatureStateW, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean onOpenSubMenu(@kya androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackD;
            if (eVar != eVar.getRootMenu()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.H1 || (callbackD = appCompatDelegateImpl.D()) == null || AppCompatDelegateImpl.this.S1) {
                return true;
            }
            callbackD.onMenuOpened(108, eVar);
            return true;
        }
    }

    public AppCompatDelegateImpl(Activity activity, w10 w10Var) {
        this(activity, null, w10Var, activity);
    }

    private boolean applyApplicationSpecificConfig(boolean z) {
        return applyApplicationSpecificConfig(z, true);
    }

    private void applyFixedSizeWindow() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.C1.findViewById(R.id.content);
        View decorView = this.m1.getDecorView();
        contentFrameLayout.setDecorPadding(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.l1.obtainStyledAttributes(androidx.appcompat.R.styleable.AppCompatTheme);
        typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.AppCompatTheme_windowFixedWidthMajor)) {
            typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.AppCompatTheme_windowFixedWidthMinor)) {
            typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.AppCompatTheme_windowFixedHeightMajor)) {
            typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.AppCompatTheme_windowFixedHeightMinor)) {
            typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void attachToWindow(@kya Window window) {
        if (this.m1 != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof q) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        q qVar = new q(callback);
        this.n1 = qVar;
        window.setCallback(qVar);
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(this.l1, (AttributeSet) null, m2);
        Drawable drawableIfKnown = fdgVarObtainStyledAttributes.getDrawableIfKnown(0);
        if (drawableIfKnown != null) {
            window.setBackgroundDrawable(drawableIfKnown);
        }
        fdgVarObtainStyledAttributes.recycle();
        this.m1 = window;
        if (Build.VERSION.SDK_INT < 33 || this.i2 != null) {
            return;
        }
        setOnBackInvokedDispatcher(null);
    }

    private int calculateNightMode() {
        int i2 = this.U1;
        return i2 != -100 ? i2 : androidx.appcompat.app.e.getDefaultNightMode();
    }

    private void cleanupAutoManagers() {
        s sVar = this.Y1;
        if (sVar != null) {
            sVar.a();
        }
        s sVar2 = this.Z1;
        if (sVar2 != null) {
            sVar2.a();
        }
    }

    @kya
    private Configuration createOverrideAppConfiguration(@kya Context context, int i2, @l1b t19 t19Var, @l1b Configuration configuration, boolean z) {
        int i3;
        if (i2 == 1) {
            i3 = 16;
        } else if (i2 != 2) {
            i3 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i3 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        if (t19Var != null) {
            N(configuration2, t19Var);
        }
        return configuration2;
    }

    private ViewGroup createSubDecor() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.l1.obtainStyledAttributes(androidx.appcompat.R.styleable.AppCompatTheme);
        if (!typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.AppCompatTheme_windowActionBar)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.AppCompatTheme_windowNoTitle, false)) {
            requestWindowFeature(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.AppCompatTheme_windowActionBar, false)) {
            requestWindowFeature(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.AppCompatTheme_windowActionBarOverlay, false)) {
            requestWindowFeature(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.AppCompatTheme_windowActionModeOverlay, false)) {
            requestWindowFeature(10);
        }
        this.K1 = typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        ensureWindow();
        this.m1.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.l1);
        if (this.L1) {
            viewGroup = this.J1 ? (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.K1) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.I1 = false;
            this.H1 = false;
        } else if (this.H1) {
            TypedValue typedValue = new TypedValue();
            this.l1.getTheme().resolveAttribute(androidx.appcompat.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new cy2(this.l1, typedValue.resourceId) : this.l1).inflate(androidx.appcompat.R.layout.abc_screen_toolbar, (ViewGroup) null);
            hk3 hk3Var = (hk3) viewGroup.findViewById(androidx.appcompat.R.id.decor_content_parent);
            this.s1 = hk3Var;
            hk3Var.setWindowCallback(D());
            if (this.I1) {
                this.s1.initFeature(109);
            }
            if (this.F1) {
                this.s1.initFeature(2);
            }
            if (this.G1) {
                this.s1.initFeature(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.H1 + ", windowActionBarOverlay: " + this.I1 + ", android:windowIsFloating: " + this.K1 + ", windowActionModeOverlay: " + this.J1 + ", windowNoTitle: " + this.L1 + " }");
        }
        vfh.setOnApplyWindowInsetsListener(viewGroup, new c());
        if (this.s1 == null) {
            this.D1 = (TextView) viewGroup.findViewById(androidx.appcompat.R.id.title);
        }
        mjh.makeOptionalFitsSystemWindows(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(androidx.appcompat.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.m1.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.m1.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new e());
        return viewGroup;
    }

    private void ensureSubDecor() {
        if (this.B1) {
            return;
        }
        this.C1 = createSubDecor();
        CharSequence charSequenceC = C();
        if (!TextUtils.isEmpty(charSequenceC)) {
            hk3 hk3Var = this.s1;
            if (hk3Var != null) {
                hk3Var.setWindowTitle(charSequenceC);
            } else if (M() != null) {
                M().setWindowTitle(charSequenceC);
            } else {
                TextView textView = this.D1;
                if (textView != null) {
                    textView.setText(charSequenceC);
                }
            }
        }
        applyFixedSizeWindow();
        L(this.C1);
        this.B1 = true;
        PanelFeatureState panelFeatureStateA = A(0, false);
        if (this.S1) {
            return;
        }
        if (panelFeatureStateA == null || panelFeatureStateA.j == null) {
            invalidatePanelMenu(108);
        }
    }

    private void ensureWindow() {
        if (this.m1 == null) {
            Object obj = this.k1;
            if (obj instanceof Activity) {
                attachToWindow(((Activity) obj).getWindow());
            }
        }
        if (this.m1 == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    @kya
    private static Configuration generateConfigDelta(@kya Configuration configuration, @l1b Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f2 = configuration.fontScale;
            float f3 = configuration2.fontScale;
            if (f2 != f3) {
                configuration3.fontScale = f3;
            }
            int i2 = configuration.mcc;
            int i3 = configuration2.mcc;
            if (i2 != i3) {
                configuration3.mcc = i3;
            }
            int i4 = configuration.mnc;
            int i5 = configuration2.mnc;
            if (i4 != i5) {
                configuration3.mnc = i5;
            }
            n.a(configuration, configuration2, configuration3);
            int i6 = configuration.touchscreen;
            int i7 = configuration2.touchscreen;
            if (i6 != i7) {
                configuration3.touchscreen = i7;
            }
            int i8 = configuration.keyboard;
            int i9 = configuration2.keyboard;
            if (i8 != i9) {
                configuration3.keyboard = i9;
            }
            int i10 = configuration.keyboardHidden;
            int i11 = configuration2.keyboardHidden;
            if (i10 != i11) {
                configuration3.keyboardHidden = i11;
            }
            int i12 = configuration.navigation;
            int i13 = configuration2.navigation;
            if (i12 != i13) {
                configuration3.navigation = i13;
            }
            int i14 = configuration.navigationHidden;
            int i15 = configuration2.navigationHidden;
            if (i14 != i15) {
                configuration3.navigationHidden = i15;
            }
            int i16 = configuration.orientation;
            int i17 = configuration2.orientation;
            if (i16 != i17) {
                configuration3.orientation = i17;
            }
            int i18 = configuration.screenLayout & 15;
            int i19 = configuration2.screenLayout;
            if (i18 != (i19 & 15)) {
                configuration3.screenLayout |= i19 & 15;
            }
            int i20 = configuration.screenLayout & u0d.x;
            int i21 = configuration2.screenLayout;
            if (i20 != (i21 & u0d.x)) {
                configuration3.screenLayout |= i21 & u0d.x;
            }
            int i22 = configuration.screenLayout & 48;
            int i23 = configuration2.screenLayout;
            if (i22 != (i23 & 48)) {
                configuration3.screenLayout |= i23 & 48;
            }
            int i24 = configuration.screenLayout & 768;
            int i25 = configuration2.screenLayout;
            if (i24 != (i25 & 768)) {
                configuration3.screenLayout |= i25 & 768;
            }
            o.a(configuration, configuration2, configuration3);
            int i26 = configuration.uiMode & 15;
            int i27 = configuration2.uiMode;
            if (i26 != (i27 & 15)) {
                configuration3.uiMode |= i27 & 15;
            }
            int i28 = configuration.uiMode & 48;
            int i29 = configuration2.uiMode;
            if (i28 != (i29 & 48)) {
                configuration3.uiMode |= i29 & 48;
            }
            int i30 = configuration.screenWidthDp;
            int i31 = configuration2.screenWidthDp;
            if (i30 != i31) {
                configuration3.screenWidthDp = i31;
            }
            int i32 = configuration.screenHeightDp;
            int i33 = configuration2.screenHeightDp;
            if (i32 != i33) {
                configuration3.screenHeightDp = i33;
            }
            int i34 = configuration.smallestScreenWidthDp;
            int i35 = configuration2.smallestScreenWidthDp;
            if (i34 != i35) {
                configuration3.smallestScreenWidthDp = i35;
            }
            l.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    private int getActivityHandlesConfigChangesFlags(Context context) {
        if (!this.X1 && (this.k1 instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.k1.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.W1 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                this.W1 = 0;
            }
        }
        this.X1 = true;
        return this.W1;
    }

    private s getAutoBatteryNightModeManager(@kya Context context) {
        if (this.Z1 == null) {
            this.Z1 = new r(context);
        }
        return this.Z1;
    }

    private s getAutoTimeNightModeManager(@kya Context context) {
        if (this.Y1 == null) {
            this.Y1 = new t(utg.a(context));
        }
        return this.Y1;
    }

    private void initWindowDecorActionBar() {
        ensureSubDecor();
        if (this.H1 && this.p1 == null) {
            Object obj = this.k1;
            if (obj instanceof Activity) {
                this.p1 = new androidx.appcompat.app.i((Activity) this.k1, this.I1);
            } else if (obj instanceof Dialog) {
                this.p1 = new androidx.appcompat.app.i((Dialog) this.k1);
            }
            androidx.appcompat.app.a aVar = this.p1;
            if (aVar != null) {
                aVar.setDefaultDisplayHomeAsUpEnabled(this.d2);
            }
        }
    }

    private boolean initializePanelContent(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.i;
        if (view != null) {
            panelFeatureState.h = view;
            return true;
        }
        if (panelFeatureState.j == null) {
            return false;
        }
        if (this.u1 == null) {
            this.u1 = new w();
        }
        View view2 = (View) panelFeatureState.b(this.u1);
        panelFeatureState.h = view2;
        return view2 != null;
    }

    private boolean initializePanelDecor(PanelFeatureState panelFeatureState) {
        panelFeatureState.f(x());
        panelFeatureState.g = new v(panelFeatureState.l);
        panelFeatureState.c = 81;
        return true;
    }

    private boolean initializePanelMenu(PanelFeatureState panelFeatureState) {
        Resources.Theme themeNewTheme;
        Context context = this.l1;
        int i2 = panelFeatureState.a;
        if ((i2 == 0 || i2 == 108) && this.s1 != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(androidx.appcompat.R.attr.actionBarTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(androidx.appcompat.R.attr.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(androidx.appcompat.R.attr.actionBarWidgetTheme, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                cy2 cy2Var = new cy2(context, 0);
                cy2Var.getTheme().setTo(themeNewTheme);
                context = cy2Var;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.setCallback(this);
        panelFeatureState.e(eVar);
        return true;
    }

    private void invalidatePanelMenu(int i2) {
        this.b2 = (1 << i2) | this.b2;
        if (this.a2) {
            return;
        }
        vfh.postOnAnimation(this.m1.getDecorView(), this.c2);
        this.a2 = true;
    }

    private boolean onKeyDownPanel(int i2, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState panelFeatureStateA = A(i2, true);
        if (panelFeatureStateA.o) {
            return false;
        }
        return preparePanel(panelFeatureStateA, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    private boolean onKeyUpPanel(int i2, KeyEvent keyEvent) {
        boolean zPreparePanel;
        hk3 hk3Var;
        if (this.v1 != null) {
            return false;
        }
        boolean zHideOverflowMenu = true;
        PanelFeatureState panelFeatureStateA = A(i2, true);
        if (i2 != 0 || (hk3Var = this.s1) == null || !hk3Var.canShowOverflowMenu() || ViewConfiguration.get(this.l1).hasPermanentMenuKey()) {
            boolean z = panelFeatureStateA.o;
            if (z || panelFeatureStateA.n) {
                r(panelFeatureStateA, true);
                zHideOverflowMenu = z;
            } else if (panelFeatureStateA.m) {
                if (panelFeatureStateA.r) {
                    panelFeatureStateA.m = false;
                    zPreparePanel = preparePanel(panelFeatureStateA, keyEvent);
                } else {
                    zPreparePanel = true;
                }
                if (zPreparePanel) {
                    openPanel(panelFeatureStateA, keyEvent);
                } else {
                    zHideOverflowMenu = false;
                }
            } else {
                zHideOverflowMenu = false;
            }
        } else if (this.s1.isOverflowMenuShowing()) {
            zHideOverflowMenu = this.s1.hideOverflowMenu();
        } else if (this.S1 || !preparePanel(panelFeatureStateA, keyEvent)) {
            zHideOverflowMenu = false;
        } else {
            zHideOverflowMenu = this.s1.showOverflowMenu();
        }
        if (zHideOverflowMenu) {
            AudioManager audioManager = (AudioManager) this.l1.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w(androidx.appcompat.app.e.b, "Couldn't get audio manager");
            }
        }
        return zHideOverflowMenu;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    private void openPanel(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i2;
        ViewGroup.LayoutParams layoutParams;
        if (panelFeatureState.o || this.S1) {
            return;
        }
        if (panelFeatureState.a == 0 && (this.l1.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackD = D();
        if (callbackD != null && !callbackD.onMenuOpened(panelFeatureState.a, panelFeatureState.j)) {
            r(panelFeatureState, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.l1.getSystemService("window");
        if (windowManager != null && preparePanel(panelFeatureState, keyEvent)) {
            ViewGroup viewGroup = panelFeatureState.g;
            if (viewGroup != null && !panelFeatureState.q) {
                View view = panelFeatureState.i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i2 = -1;
                }
                panelFeatureState.n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i2, -2, panelFeatureState.d, panelFeatureState.e, 1002, 8519680, -3);
                layoutParams2.gravity = panelFeatureState.c;
                layoutParams2.windowAnimations = panelFeatureState.f;
                windowManager.addView(panelFeatureState.g, layoutParams2);
                panelFeatureState.o = true;
                if (panelFeatureState.a == 0) {
                    S();
                }
            }
            if (viewGroup == null) {
                if (!initializePanelDecor(panelFeatureState) || panelFeatureState.g == null) {
                    return;
                }
            } else if (panelFeatureState.q && viewGroup.getChildCount() > 0) {
                panelFeatureState.g.removeAllViews();
            }
            if (!initializePanelContent(panelFeatureState) || !panelFeatureState.hasPanelItems()) {
                panelFeatureState.q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = panelFeatureState.h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            panelFeatureState.g.setBackgroundResource(panelFeatureState.b);
            ViewParent parent = panelFeatureState.h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(panelFeatureState.h);
            }
            panelFeatureState.g.addView(panelFeatureState.h, layoutParams3);
            if (!panelFeatureState.h.hasFocus()) {
                panelFeatureState.h.requestFocus();
            }
            i2 = -2;
            panelFeatureState.n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i2, -2, panelFeatureState.d, panelFeatureState.e, 1002, 8519680, -3);
            layoutParams4.gravity = panelFeatureState.c;
            layoutParams4.windowAnimations = panelFeatureState.f;
            windowManager.addView(panelFeatureState.g, layoutParams4);
            panelFeatureState.o = true;
            if (panelFeatureState.a == 0) {
                S();
            }
        }
    }

    private boolean performPanelShortcut(PanelFeatureState panelFeatureState, int i2, KeyEvent keyEvent, int i3) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.m || preparePanel(panelFeatureState, keyEvent)) && (eVar = panelFeatureState.j) != null) {
            zPerformShortcut = eVar.performShortcut(i2, keyEvent, i3);
        }
        if (zPerformShortcut && (i3 & 1) == 0 && this.s1 == null) {
            r(panelFeatureState, true);
        }
        return zPerformShortcut;
    }

    private boolean preparePanel(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        hk3 hk3Var;
        hk3 hk3Var2;
        hk3 hk3Var3;
        if (this.S1) {
            return false;
        }
        if (panelFeatureState.m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.O1;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            r(panelFeatureState2, false);
        }
        Window.Callback callbackD = D();
        if (callbackD != null) {
            panelFeatureState.i = callbackD.onCreatePanelView(panelFeatureState.a);
        }
        int i2 = panelFeatureState.a;
        boolean z = i2 == 0 || i2 == 108;
        if (z && (hk3Var3 = this.s1) != null) {
            hk3Var3.setMenuPrepared();
        }
        if (panelFeatureState.i == null && (!z || !(M() instanceof androidx.appcompat.app.h))) {
            androidx.appcompat.view.menu.e eVar = panelFeatureState.j;
            if (eVar == null || panelFeatureState.r) {
                if (eVar == null && (!initializePanelMenu(panelFeatureState) || panelFeatureState.j == null)) {
                    return false;
                }
                if (z && this.s1 != null) {
                    if (this.t1 == null) {
                        this.t1 = new j();
                    }
                    this.s1.setMenu(panelFeatureState.j, this.t1);
                }
                panelFeatureState.j.stopDispatchingItemsChanged();
                if (!callbackD.onCreatePanelMenu(panelFeatureState.a, panelFeatureState.j)) {
                    panelFeatureState.e(null);
                    if (z && (hk3Var = this.s1) != null) {
                        hk3Var.setMenu(null, this.t1);
                    }
                    return false;
                }
                panelFeatureState.r = false;
            }
            panelFeatureState.j.stopDispatchingItemsChanged();
            Bundle bundle = panelFeatureState.u;
            if (bundle != null) {
                panelFeatureState.j.restoreActionViewStates(bundle);
                panelFeatureState.u = null;
            }
            if (!callbackD.onPreparePanel(0, panelFeatureState.i, panelFeatureState.j)) {
                if (z && (hk3Var2 = this.s1) != null) {
                    hk3Var2.setMenu(null, this.t1);
                }
                panelFeatureState.j.startDispatchingItemsChanged();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.p = z2;
            panelFeatureState.j.setQwertyMode(z2);
            panelFeatureState.j.startDispatchingItemsChanged();
        }
        panelFeatureState.m = true;
        panelFeatureState.n = false;
        this.O1 = panelFeatureState;
        return true;
    }

    private void reopenMenu(boolean z) {
        hk3 hk3Var = this.s1;
        if (hk3Var == null || !hk3Var.canShowOverflowMenu() || (ViewConfiguration.get(this.l1).hasPermanentMenuKey() && !this.s1.isOverflowMenuShowPending())) {
            PanelFeatureState panelFeatureStateA = A(0, true);
            panelFeatureStateA.q = true;
            r(panelFeatureStateA, false);
            openPanel(panelFeatureStateA, null);
            return;
        }
        Window.Callback callbackD = D();
        if (this.s1.isOverflowMenuShowing() && z) {
            this.s1.hideOverflowMenu();
            if (this.S1) {
                return;
            }
            callbackD.onPanelClosed(108, A(0, true).j);
            return;
        }
        if (callbackD == null || this.S1) {
            return;
        }
        if (this.a2 && (this.b2 & 1) != 0) {
            this.m1.getDecorView().removeCallbacks(this.c2);
            this.c2.run();
        }
        PanelFeatureState panelFeatureStateA2 = A(0, true);
        androidx.appcompat.view.menu.e eVar = panelFeatureStateA2.j;
        if (eVar == null || panelFeatureStateA2.r || !callbackD.onPreparePanel(0, panelFeatureStateA2.i, eVar)) {
            return;
        }
        callbackD.onMenuOpened(108, panelFeatureStateA2.j);
        this.s1.showOverflowMenu();
    }

    private int sanitizeWindowFeatureId(int i2) {
        if (i2 == 8) {
            Log.i(androidx.appcompat.app.e.b, "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i2 != 9) {
            return i2;
        }
        Log.i(androidx.appcompat.app.e.b, "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean shouldInheritContext(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.m1.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || vfh.isAttachedToWindow((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private void throwFeatureRequestIfSubDecorInstalled() {
        if (this.B1) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    @l1b
    private AppCompatActivity tryUnwrapContext() {
        for (Context baseContext = this.l1; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AppCompatActivity) {
                return (AppCompatActivity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void updateActivityConfiguration(Configuration configuration) {
        Activity activity = (Activity) this.k1;
        if (activity instanceof js8) {
            if (((js8) activity).getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.j.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.R1 || this.S1) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    private boolean updateAppConfiguration(int i2, @l1b t19 t19Var, boolean z) {
        boolean z2;
        Configuration configurationCreateOverrideAppConfiguration = createOverrideAppConfiguration(this.l1, i2, t19Var, null, false);
        int activityHandlesConfigChangesFlags = getActivityHandlesConfigChangesFlags(this.l1);
        Configuration configuration = this.T1;
        if (configuration == null) {
            configuration = this.l1.getResources().getConfiguration();
        }
        int i3 = configuration.uiMode & 48;
        int i4 = configurationCreateOverrideAppConfiguration.uiMode & 48;
        t19 t19VarZ = z(configuration);
        t19 t19VarZ2 = t19Var == null ? null : z(configurationCreateOverrideAppConfiguration);
        int i5 = i3 != i4 ? 512 : 0;
        if (t19VarZ2 != null && !t19VarZ.equals(t19VarZ2)) {
            i5 |= 8196;
        }
        boolean z3 = true;
        if (((~activityHandlesConfigChangesFlags) & i5) != 0 && z && this.Q1 && (n2 || this.R1)) {
            Object obj = this.k1;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z2 = false;
            } else {
                ActivityCompat.recreate((Activity) this.k1);
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (z2 || i5 == 0) {
            z3 = z2;
        } else {
            updateResourcesConfiguration(i4, t19VarZ2, (i5 & activityHandlesConfigChangesFlags) == i5, null);
        }
        if (z3) {
            Object obj2 = this.k1;
            if (obj2 instanceof AppCompatActivity) {
                if ((i5 & 512) != 0) {
                    ((AppCompatActivity) obj2).onNightModeChanged(i2);
                }
                if ((i5 & 4) != 0) {
                    ((AppCompatActivity) this.k1).onLocalesChanged(t19Var);
                }
            }
        }
        if (z3 && t19VarZ2 != null) {
            O(z(this.l1.getResources().getConfiguration()));
        }
        return z3;
    }

    private void updateResourcesConfiguration(int i2, @l1b t19 t19Var, boolean z, @l1b Configuration configuration) {
        Resources resources = this.l1.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i2 | (resources.getConfiguration().uiMode & (-49));
        if (t19Var != null) {
            N(configuration2, t19Var);
        }
        resources.updateConfiguration(configuration2, null);
        int i3 = this.V1;
        if (i3 != 0) {
            this.l1.setTheme(i3);
            this.l1.getTheme().applyStyle(this.V1, true);
        }
        if (z && (this.k1 instanceof Activity)) {
            updateActivityConfiguration(configuration2);
        }
    }

    private void updateStatusGuardColor(View view) {
        view.setBackgroundColor((vfh.getWindowSystemUiVisibility(view) & 8192) != 0 ? gx2.getColor(this.l1, androidx.appcompat.R.color.abc_decor_view_status_guard_light) : gx2.getColor(this.l1, androidx.appcompat.R.color.abc_decor_view_status_guard));
    }

    public PanelFeatureState A(int i2, boolean z) {
        PanelFeatureState[] panelFeatureStateArr = this.N1;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i2) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i2 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.N1 = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i2];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i2);
        panelFeatureStateArr[i2] = panelFeatureState2;
        return panelFeatureState2;
    }

    public ViewGroup B() {
        return this.C1;
    }

    public final CharSequence C() {
        Object obj = this.k1;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.r1;
    }

    public final Window.Callback D() {
        return this.m1.getCallback();
    }

    public int E(@kya Context context, int i2) {
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return getAutoTimeNightModeManager(context).getApplyableNightMode();
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3) {
                    return getAutoBatteryNightModeManager(context).getApplyableNightMode();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i2;
    }

    public boolean F() {
        boolean z = this.P1;
        this.P1 = false;
        PanelFeatureState panelFeatureStateA = A(0, false);
        if (panelFeatureStateA != null && panelFeatureStateA.o) {
            if (!z) {
                r(panelFeatureStateA, true);
            }
            return true;
        }
        x8 x8Var = this.v1;
        if (x8Var != null) {
            x8Var.finish();
            return true;
        }
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        return supportActionBar != null && supportActionBar.collapseActionView();
    }

    public boolean G(int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            this.P1 = (keyEvent.getFlags() & 128) != 0;
        } else if (i2 == 82) {
            onKeyDownPanel(0, keyEvent);
            return true;
        }
        return false;
    }

    public boolean H(int i2, KeyEvent keyEvent) {
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null && supportActionBar.onKeyShortcut(i2, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.O1;
        if (panelFeatureState != null && performPanelShortcut(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.O1;
            if (panelFeatureState2 != null) {
                panelFeatureState2.n = true;
            }
            return true;
        }
        if (this.O1 == null) {
            PanelFeatureState panelFeatureStateA = A(0, true);
            preparePanel(panelFeatureStateA, keyEvent);
            boolean zPerformPanelShortcut = performPanelShortcut(panelFeatureStateA, keyEvent.getKeyCode(), keyEvent, 1);
            panelFeatureStateA.m = false;
            if (zPerformPanelShortcut) {
                return true;
            }
        }
        return false;
    }

    public boolean I(int i2, KeyEvent keyEvent) {
        if (i2 != 4) {
            if (i2 == 82) {
                onKeyUpPanel(0, keyEvent);
                return true;
            }
        } else if (F()) {
            return true;
        }
        return false;
    }

    public void J(int i2) {
        androidx.appcompat.app.a supportActionBar;
        if (i2 != 108 || (supportActionBar = getSupportActionBar()) == null) {
            return;
        }
        supportActionBar.dispatchMenuVisibilityChanged(true);
    }

    public void K(int i2) {
        if (i2 == 108) {
            androidx.appcompat.app.a supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.dispatchMenuVisibilityChanged(false);
                return;
            }
            return;
        }
        if (i2 == 0) {
            PanelFeatureState panelFeatureStateA = A(i2, true);
            if (panelFeatureStateA.o) {
                r(panelFeatureStateA, false);
            }
        }
    }

    public void L(ViewGroup viewGroup) {
    }

    public final androidx.appcompat.app.a M() {
        return this.p1;
    }

    public void N(Configuration configuration, @kya t19 t19Var) {
        n.c(configuration, t19Var);
    }

    public void O(t19 t19Var) {
        n.setDefaultLocales(t19Var);
    }

    public final boolean P() {
        ViewGroup viewGroup;
        return this.B1 && (viewGroup = this.C1) != null && vfh.isLaidOut(viewGroup);
    }

    public boolean Q() {
        if (this.i2 == null) {
            return false;
        }
        PanelFeatureState panelFeatureStateA = A(0, false);
        return (panelFeatureStateA != null && panelFeatureStateA.o) || this.v1 != null;
    }

    public x8 R(@kya x8.a aVar) {
        x8 x8VarOnWindowStartingSupportActionMode;
        Context cy2Var;
        w10 w10Var;
        v();
        x8 x8Var = this.v1;
        if (x8Var != null) {
            x8Var.finish();
        }
        if (!(aVar instanceof k)) {
            aVar = new k(aVar);
        }
        w10 w10Var2 = this.o1;
        if (w10Var2 == null || this.S1) {
            x8VarOnWindowStartingSupportActionMode = null;
        } else {
            try {
                x8VarOnWindowStartingSupportActionMode = w10Var2.onWindowStartingSupportActionMode(aVar);
            } catch (AbstractMethodError unused) {
                x8VarOnWindowStartingSupportActionMode = null;
            }
        }
        if (x8VarOnWindowStartingSupportActionMode != null) {
            this.v1 = x8VarOnWindowStartingSupportActionMode;
        } else {
            if (this.w1 == null) {
                if (this.K1) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.l1.getTheme();
                    theme.resolveAttribute(androidx.appcompat.R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.l1.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        cy2Var = new cy2(this.l1, 0);
                        cy2Var.getTheme().setTo(themeNewTheme);
                    } else {
                        cy2Var = this.l1;
                    }
                    this.w1 = new ActionBarContextView(cy2Var);
                    PopupWindow popupWindow = new PopupWindow(cy2Var, (AttributeSet) null, androidx.appcompat.R.attr.actionModePopupWindowStyle);
                    this.x1 = popupWindow;
                    gnc.setWindowLayoutType(popupWindow, 2);
                    this.x1.setContentView(this.w1);
                    this.x1.setWidth(-1);
                    cy2Var.getTheme().resolveAttribute(androidx.appcompat.R.attr.actionBarSize, typedValue, true);
                    this.w1.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, cy2Var.getResources().getDisplayMetrics()));
                    this.x1.setHeight(-2);
                    this.y1 = new f();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.C1.findViewById(androidx.appcompat.R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(x()));
                        this.w1 = (ActionBarContextView) viewStubCompat.inflate();
                    }
                }
            }
            if (this.w1 != null) {
                v();
                this.w1.killMode();
                rdf rdfVar = new rdf(this.w1.getContext(), this.w1, aVar, this.x1 == null);
                if (aVar.onCreateActionMode(rdfVar, rdfVar.getMenu())) {
                    rdfVar.invalidate();
                    this.w1.initForMode(rdfVar);
                    this.v1 = rdfVar;
                    if (P()) {
                        this.w1.setAlpha(0.0f);
                        lih lihVarAlpha = vfh.animate(this.w1).alpha(1.0f);
                        this.z1 = lihVarAlpha;
                        lihVarAlpha.setListener(new g());
                    } else {
                        this.w1.setAlpha(1.0f);
                        this.w1.setVisibility(0);
                        if (this.w1.getParent() instanceof View) {
                            vfh.requestApplyInsets((View) this.w1.getParent());
                        }
                    }
                    if (this.x1 != null) {
                        this.m1.getDecorView().post(this.y1);
                    }
                } else {
                    this.v1 = null;
                }
            }
        }
        x8 x8Var2 = this.v1;
        if (x8Var2 != null && (w10Var = this.o1) != null) {
            w10Var.onSupportActionModeStarted(x8Var2);
        }
        S();
        return this.v1;
    }

    public void S() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zQ = Q();
            if (zQ && this.j2 == null) {
                this.j2 = p.b(this.i2, this);
            } else {
                if (zQ || (onBackInvokedCallback = this.j2) == null) {
                    return;
                }
                p.c(this.i2, onBackInvokedCallback);
            }
        }
    }

    public final int T(@l1b vth vthVar, @l1b Rect rect) {
        int systemWindowInsetTop;
        boolean z;
        boolean z2;
        if (vthVar != null) {
            systemWindowInsetTop = vthVar.getSystemWindowInsetTop();
        } else {
            systemWindowInsetTop = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.w1;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.w1.getLayoutParams();
            boolean z3 = true;
            if (this.w1.isShown()) {
                if (this.e2 == null) {
                    this.e2 = new Rect();
                    this.f2 = new Rect();
                }
                Rect rect2 = this.e2;
                Rect rect3 = this.f2;
                if (vthVar == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(vthVar.getSystemWindowInsetLeft(), vthVar.getSystemWindowInsetTop(), vthVar.getSystemWindowInsetRight(), vthVar.getSystemWindowInsetBottom());
                }
                mjh.computeFitSystemWindows(this.C1, rect2, rect3);
                int i2 = rect2.top;
                int i3 = rect2.left;
                int i4 = rect2.right;
                vth rootWindowInsets = vfh.getRootWindowInsets(this.C1);
                int systemWindowInsetLeft = rootWindowInsets == null ? 0 : rootWindowInsets.getSystemWindowInsetLeft();
                int systemWindowInsetRight = rootWindowInsets == null ? 0 : rootWindowInsets.getSystemWindowInsetRight();
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 <= 0 || this.E1 != null) {
                    View view = this.E1;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != systemWindowInsetLeft || marginLayoutParams2.rightMargin != systemWindowInsetRight) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = systemWindowInsetLeft;
                            marginLayoutParams2.rightMargin = systemWindowInsetRight;
                            this.E1.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.l1);
                    this.E1 = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = systemWindowInsetLeft;
                    layoutParams.rightMargin = systemWindowInsetRight;
                    this.C1.addView(this.E1, -1, layoutParams);
                }
                View view3 = this.E1;
                z3 = view3 != null;
                if (z3 && view3.getVisibility() != 0) {
                    updateStatusGuardColor(this.E1);
                }
                if (!this.J1 && z3) {
                    systemWindowInsetTop = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                this.w1.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.E1;
        if (view4 != null) {
            view4.setVisibility(z ? 0 : 8);
        }
        return systemWindowInsetTop;
    }

    @Override // androidx.appcompat.app.e
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ensureSubDecor();
        ((ViewGroup) this.C1.findViewById(R.id.content)).addView(view, layoutParams);
        this.n1.bypassOnContentChanged(this.m1.getCallback());
    }

    @Override // androidx.appcompat.app.e
    public boolean applyDayNight() {
        return applyApplicationSpecificConfig(true);
    }

    @Override // androidx.appcompat.app.e
    @em1
    @kya
    public Context attachBaseContext2(@kya Context context) {
        this.Q1 = true;
        int iE = E(context, calculateNightMode());
        if (androidx.appcompat.app.e.i(context)) {
            androidx.appcompat.app.e.m(context);
        }
        t19 t19VarN = n(context);
        if (o2 && (context instanceof ContextThemeWrapper)) {
            try {
                u.a((ContextThemeWrapper) context, createOverrideAppConfiguration(context, iE, t19VarN, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof cy2) {
            try {
                ((cy2) context).applyOverrideConfiguration(createOverrideAppConfiguration(context, iE, t19VarN, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!n2) {
            return super.attachBaseContext2(context);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = l.a(context, configuration).getResources().getConfiguration();
        Configuration configuration3 = context.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationCreateOverrideAppConfiguration = createOverrideAppConfiguration(context, iE, t19VarN, !configuration2.equals(configuration3) ? generateConfigDelta(configuration2, configuration3) : null, true);
        cy2 cy2Var = new cy2(context, androidx.appcompat.R.style.Theme_AppCompat_Empty);
        cy2Var.applyOverrideConfiguration(configurationCreateOverrideAppConfiguration);
        try {
            if (context.getTheme() != null) {
                vod.g.rebase(cy2Var.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.attachBaseContext2(cy2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.e
    public View createView(View view, String str, @kya Context context, @kya AttributeSet attributeSet) {
        boolean z;
        if (this.g2 == null) {
            String string = this.l1.obtainStyledAttributes(androidx.appcompat.R.styleable.AppCompatTheme).getString(androidx.appcompat.R.styleable.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                this.g2 = new z20();
            } else {
                try {
                    this.g2 = (z20) this.l1.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i(androidx.appcompat.app.e.b, "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.g2 = new z20();
                }
            }
        }
        boolean z2 = l2;
        boolean zShouldInheritContext = false;
        if (z2) {
            if (this.h2 == null) {
                this.h2 = new zi8();
            }
            if (this.h2.a(attributeSet)) {
                z = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zShouldInheritContext = shouldInheritContext((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zShouldInheritContext = true;
                }
                z = zShouldInheritContext;
            }
        } else {
            z = zShouldInheritContext;
        }
        return this.g2.createView(view, str, context, attributeSet, z, z2, true, lbh.shouldBeUsed());
    }

    @Override // androidx.appcompat.app.e
    public boolean d() {
        if (androidx.appcompat.app.e.i(this.l1) && androidx.appcompat.app.e.g() != null && !androidx.appcompat.app.e.g().equals(androidx.appcompat.app.e.h())) {
            e(this.l1);
        }
        return applyApplicationSpecificConfig(true);
    }

    @Override // androidx.appcompat.app.e
    @l1b
    public <T extends View> T findViewById(@me7 int i2) {
        ensureSubDecor();
        return (T) this.m1.findViewById(i2);
    }

    @Override // androidx.appcompat.app.e
    public Context getContextForDelegate() {
        return this.l1;
    }

    @Override // androidx.appcompat.app.e
    public final androidx.appcompat.app.b.InterfaceC0019b getDrawerToggleDelegate() {
        return new h();
    }

    @Override // androidx.appcompat.app.e
    public int getLocalNightMode() {
        return this.U1;
    }

    @Override // androidx.appcompat.app.e
    public MenuInflater getMenuInflater() {
        if (this.q1 == null) {
            initWindowDecorActionBar();
            androidx.appcompat.app.a aVar = this.p1;
            this.q1 = new yqf(aVar != null ? aVar.getThemedContext() : this.l1);
        }
        return this.q1;
    }

    @Override // androidx.appcompat.app.e
    public androidx.appcompat.app.a getSupportActionBar() {
        initWindowDecorActionBar();
        return this.p1;
    }

    @Override // androidx.appcompat.app.e
    public boolean hasWindowFeature(int i2) {
        boolean z;
        int iSanitizeWindowFeatureId = sanitizeWindowFeatureId(i2);
        if (iSanitizeWindowFeatureId == 1) {
            z = this.L1;
        } else if (iSanitizeWindowFeatureId == 2) {
            z = this.F1;
        } else if (iSanitizeWindowFeatureId == 5) {
            z = this.G1;
        } else if (iSanitizeWindowFeatureId == 10) {
            z = this.J1;
        } else if (iSanitizeWindowFeatureId != 108) {
            z = iSanitizeWindowFeatureId != 109 ? false : this.I1;
        } else {
            z = this.H1;
        }
        return z || this.m1.hasFeature(i2);
    }

    @Override // androidx.appcompat.app.e
    public void installViewFactory() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.l1);
        if (layoutInflaterFrom.getFactory() == null) {
            aj8.setFactory2(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof AppCompatDelegateImpl) {
                return;
            }
            Log.i(androidx.appcompat.app.e.b, "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // androidx.appcompat.app.e
    public void invalidateOptionsMenu() {
        if (M() == null || getSupportActionBar().invalidateOptionsMenu()) {
            return;
        }
        invalidatePanelMenu(0);
    }

    @Override // androidx.appcompat.app.e
    public boolean isHandleNativeActionModesEnabled() {
        return this.A1;
    }

    @l1b
    public t19 n(@kya Context context) {
        t19 t19VarG;
        if (Build.VERSION.SDK_INT >= 33 || (t19VarG = androidx.appcompat.app.e.g()) == null) {
            return null;
        }
        t19 t19VarZ = z(context.getApplicationContext().getResources().getConfiguration());
        t19 t19VarA = z19.a(t19VarG, t19VarZ);
        return t19VarA.isEmpty() ? t19VarZ : t19VarA;
    }

    public void o(int i2, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i2 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.N1;
                if (i2 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i2];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.o) && !this.S1) {
            this.n1.bypassOnPanelClosed(this.m1.getCallback(), i2, menu);
        }
    }

    @Override // androidx.appcompat.app.e
    public void onConfigurationChanged(Configuration configuration) {
        androidx.appcompat.app.a supportActionBar;
        if (this.H1 && this.B1 && (supportActionBar = getSupportActionBar()) != null) {
            supportActionBar.onConfigurationChanged(configuration);
        }
        j20.get().onConfigurationChanged(this.l1);
        this.T1 = new Configuration(this.l1.getResources().getConfiguration());
        applyApplicationSpecificConfig(false, false);
    }

    @Override // androidx.appcompat.app.e
    public void onCreate(Bundle bundle) {
        String parentActivityName;
        this.Q1 = true;
        applyApplicationSpecificConfig(false);
        ensureWindow();
        Object obj = this.k1;
        if (obj instanceof Activity) {
            try {
                parentActivityName = NavUtils.getParentActivityName((Activity) obj);
            } catch (IllegalArgumentException unused) {
                parentActivityName = null;
            }
            if (parentActivityName != null) {
                androidx.appcompat.app.a aVarM = M();
                if (aVarM == null) {
                    this.d2 = true;
                } else {
                    aVarM.setDefaultDisplayHomeAsUpEnabled(true);
                }
            }
            androidx.appcompat.app.e.c(this);
        }
        this.T1 = new Configuration(this.l1.getResources().getConfiguration());
        this.R1 = true;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return createView(view, str, context, attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.e
    public void onDestroy() {
        if (this.k1 instanceof Activity) {
            androidx.appcompat.app.e.j(this);
        }
        if (this.a2) {
            this.m1.getDecorView().removeCallbacks(this.c2);
        }
        this.S1 = true;
        if (this.U1 != -100) {
            Object obj = this.k1;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                k2.put(this.k1.getClass().getName(), Integer.valueOf(this.U1));
            } else {
                k2.remove(this.k1.getClass().getName());
            }
        } else {
            k2.remove(this.k1.getClass().getName());
        }
        androidx.appcompat.app.a aVar = this.p1;
        if (aVar != null) {
            aVar.a();
        }
        cleanupAutoManagers();
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean onMenuItemSelected(@kya androidx.appcompat.view.menu.e eVar, @kya MenuItem menuItem) {
        PanelFeatureState panelFeatureStateW;
        Window.Callback callbackD = D();
        if (callbackD == null || this.S1 || (panelFeatureStateW = w(eVar.getRootMenu())) == null) {
            return false;
        }
        return callbackD.onMenuItemSelected(panelFeatureStateW.a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void onMenuModeChange(@kya androidx.appcompat.view.menu.e eVar) {
        reopenMenu(true);
    }

    @Override // androidx.appcompat.app.e
    public void onPostCreate(Bundle bundle) {
        ensureSubDecor();
    }

    @Override // androidx.appcompat.app.e
    public void onPostResume() {
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setShowHideAnimationEnabled(true);
        }
    }

    @Override // androidx.appcompat.app.e
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // androidx.appcompat.app.e
    public void onStart() {
        applyApplicationSpecificConfig(true, false);
    }

    @Override // androidx.appcompat.app.e
    public void onStop() {
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setShowHideAnimationEnabled(false);
        }
    }

    public void p(@kya androidx.appcompat.view.menu.e eVar) {
        if (this.M1) {
            return;
        }
        this.M1 = true;
        this.s1.dismissPopups();
        Window.Callback callbackD = D();
        if (callbackD != null && !this.S1) {
            callbackD.onPanelClosed(108, eVar);
        }
        this.M1 = false;
    }

    public void q(int i2) {
        r(A(i2, true), true);
    }

    public void r(PanelFeatureState panelFeatureState, boolean z) {
        ViewGroup viewGroup;
        hk3 hk3Var;
        if (z && panelFeatureState.a == 0 && (hk3Var = this.s1) != null && hk3Var.isOverflowMenuShowing()) {
            p(panelFeatureState.j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.l1.getSystemService("window");
        if (windowManager != null && panelFeatureState.o && (viewGroup = panelFeatureState.g) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                o(panelFeatureState.a, panelFeatureState, null);
            }
        }
        panelFeatureState.m = false;
        panelFeatureState.n = false;
        panelFeatureState.o = false;
        panelFeatureState.h = null;
        panelFeatureState.q = true;
        if (this.O1 == panelFeatureState) {
            this.O1 = null;
        }
        if (panelFeatureState.a == 0) {
            S();
        }
    }

    @Override // androidx.appcompat.app.e
    public boolean requestWindowFeature(int i2) {
        int iSanitizeWindowFeatureId = sanitizeWindowFeatureId(i2);
        if (this.L1 && iSanitizeWindowFeatureId == 108) {
            return false;
        }
        if (this.H1 && iSanitizeWindowFeatureId == 1) {
            this.H1 = false;
        }
        if (iSanitizeWindowFeatureId == 1) {
            throwFeatureRequestIfSubDecorInstalled();
            this.L1 = true;
            return true;
        }
        if (iSanitizeWindowFeatureId == 2) {
            throwFeatureRequestIfSubDecorInstalled();
            this.F1 = true;
            return true;
        }
        if (iSanitizeWindowFeatureId == 5) {
            throwFeatureRequestIfSubDecorInstalled();
            this.G1 = true;
            return true;
        }
        if (iSanitizeWindowFeatureId == 10) {
            throwFeatureRequestIfSubDecorInstalled();
            this.J1 = true;
            return true;
        }
        if (iSanitizeWindowFeatureId == 108) {
            throwFeatureRequestIfSubDecorInstalled();
            this.H1 = true;
            return true;
        }
        if (iSanitizeWindowFeatureId != 109) {
            return this.m1.requestFeature(iSanitizeWindowFeatureId);
        }
        throwFeatureRequestIfSubDecorInstalled();
        this.I1 = true;
        return true;
    }

    public void s() {
        androidx.appcompat.view.menu.e eVar;
        hk3 hk3Var = this.s1;
        if (hk3Var != null) {
            hk3Var.dismissPopups();
        }
        if (this.x1 != null) {
            this.m1.getDecorView().removeCallbacks(this.y1);
            if (this.x1.isShowing()) {
                try {
                    this.x1.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.x1 = null;
        }
        v();
        PanelFeatureState panelFeatureStateA = A(0, false);
        if (panelFeatureStateA == null || (eVar = panelFeatureStateA.j) == null) {
            return;
        }
        eVar.close();
    }

    @Override // androidx.appcompat.app.e
    public void setContentView(View view) {
        ensureSubDecor();
        ViewGroup viewGroup = (ViewGroup) this.C1.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.n1.bypassOnContentChanged(this.m1.getCallback());
    }

    @Override // androidx.appcompat.app.e
    public void setHandleNativeActionModesEnabled(boolean z) {
        this.A1 = z;
    }

    @Override // androidx.appcompat.app.e
    @smd(17)
    public void setLocalNightMode(int i2) {
        if (this.U1 != i2) {
            this.U1 = i2;
            if (this.Q1) {
                applyDayNight();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.e
    @smd(33)
    public void setOnBackInvokedDispatcher(@l1b OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.setOnBackInvokedDispatcher(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.i2;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.j2) != null) {
            p.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.j2 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.k1;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.i2 = onBackInvokedDispatcher;
            } else {
                this.i2 = p.a((Activity) this.k1);
            }
        } else {
            this.i2 = onBackInvokedDispatcher;
        }
        S();
    }

    @Override // androidx.appcompat.app.e
    public void setSupportActionBar(Toolbar toolbar) {
        if (this.k1 instanceof Activity) {
            androidx.appcompat.app.a supportActionBar = getSupportActionBar();
            if (supportActionBar instanceof androidx.appcompat.app.i) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.q1 = null;
            if (supportActionBar != null) {
                supportActionBar.a();
            }
            this.p1 = null;
            if (toolbar != null) {
                androidx.appcompat.app.h hVar = new androidx.appcompat.app.h(toolbar, C(), this.n1);
                this.p1 = hVar;
                this.n1.a(hVar.k);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.n1.a(null);
            }
            invalidateOptionsMenu();
        }
    }

    @Override // androidx.appcompat.app.e
    public void setTheme(@qnf int i2) {
        this.V1 = i2;
    }

    @Override // androidx.appcompat.app.e
    public final void setTitle(CharSequence charSequence) {
        this.r1 = charSequence;
        hk3 hk3Var = this.s1;
        if (hk3Var != null) {
            hk3Var.setWindowTitle(charSequence);
            return;
        }
        if (M() != null) {
            M().setWindowTitle(charSequence);
            return;
        }
        TextView textView = this.D1;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.appcompat.app.e
    public x8 startSupportActionMode(@kya x8.a aVar) {
        w10 w10Var;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        x8 x8Var = this.v1;
        if (x8Var != null) {
            x8Var.finish();
        }
        k kVar = new k(aVar);
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            x8 x8VarStartActionMode = supportActionBar.startActionMode(kVar);
            this.v1 = x8VarStartActionMode;
            if (x8VarStartActionMode != null && (w10Var = this.o1) != null) {
                w10Var.onSupportActionModeStarted(x8VarStartActionMode);
            }
        }
        if (this.v1 == null) {
            this.v1 = R(kVar);
        }
        S();
        return this.v1;
    }

    public boolean t(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.k1;
        if (((obj instanceof td8.a) || (obj instanceof i20)) && (decorView = this.m1.getDecorView()) != null && td8.dispatchBeforeHierarchy(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.n1.bypassDispatchKeyEvent(this.m1.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? G(keyCode, keyEvent) : I(keyCode, keyEvent);
    }

    public void u(int i2) {
        PanelFeatureState panelFeatureStateA;
        PanelFeatureState panelFeatureStateA2 = A(i2, true);
        if (panelFeatureStateA2.j != null) {
            Bundle bundle = new Bundle();
            panelFeatureStateA2.j.saveActionViewStates(bundle);
            if (bundle.size() > 0) {
                panelFeatureStateA2.u = bundle;
            }
            panelFeatureStateA2.j.stopDispatchingItemsChanged();
            panelFeatureStateA2.j.clear();
        }
        panelFeatureStateA2.r = true;
        panelFeatureStateA2.q = true;
        if ((i2 != 108 && i2 != 0) || this.s1 == null || (panelFeatureStateA = A(0, false)) == null) {
            return;
        }
        panelFeatureStateA.m = false;
        preparePanel(panelFeatureStateA, null);
    }

    public void v() {
        lih lihVar = this.z1;
        if (lihVar != null) {
            lihVar.cancel();
        }
    }

    public PanelFeatureState w(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.N1;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i2];
            if (panelFeatureState != null && panelFeatureState.j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    public final Context x() {
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        Context themedContext = supportActionBar != null ? supportActionBar.getThemedContext() : null;
        return themedContext == null ? this.l1 : themedContext;
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    @mkh
    public final s y() {
        return getAutoTimeNightModeManager(this.l1);
    }

    public t19 z(Configuration configuration) {
        return n.b(configuration);
    }

    public AppCompatDelegateImpl(Dialog dialog, w10 w10Var) {
        this(dialog.getContext(), dialog.getWindow(), w10Var, dialog);
    }

    private boolean applyApplicationSpecificConfig(boolean z, boolean z2) {
        if (this.S1) {
            return false;
        }
        int iCalculateNightMode = calculateNightMode();
        int iE = E(this.l1, iCalculateNightMode);
        t19 t19VarN = Build.VERSION.SDK_INT < 33 ? n(this.l1) : null;
        if (!z2 && t19VarN != null) {
            t19VarN = z(this.l1.getResources().getConfiguration());
        }
        boolean zUpdateAppConfiguration = updateAppConfiguration(iE, t19VarN, z);
        if (iCalculateNightMode == 0) {
            getAutoTimeNightModeManager(this.l1).d();
        } else {
            s sVar = this.Y1;
            if (sVar != null) {
                sVar.a();
            }
        }
        if (iCalculateNightMode == 3) {
            getAutoBatteryNightModeManager(this.l1).d();
        } else {
            s sVar2 = this.Z1;
            if (sVar2 != null) {
                sVar2.a();
            }
        }
        return zUpdateAppConfiguration;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    public AppCompatDelegateImpl(Context context, Window window, w10 w10Var) {
        this(context, window, w10Var, context);
    }

    public AppCompatDelegateImpl(Context context, Activity activity, w10 w10Var) {
        this(context, null, w10Var, activity);
    }

    private AppCompatDelegateImpl(Context context, Window window, w10 w10Var, Object obj) {
        rte<String, Integer> rteVar;
        Integer num;
        AppCompatActivity appCompatActivityTryUnwrapContext;
        this.z1 = null;
        this.A1 = true;
        this.U1 = -100;
        this.c2 = new b();
        this.l1 = context;
        this.o1 = w10Var;
        this.k1 = obj;
        if (this.U1 == -100 && (obj instanceof Dialog) && (appCompatActivityTryUnwrapContext = tryUnwrapContext()) != null) {
            this.U1 = appCompatActivityTryUnwrapContext.getDelegate().getLocalNightMode();
        }
        if (this.U1 == -100 && (num = (rteVar = k2).get(obj.getClass().getName())) != null) {
            this.U1 = num.intValue();
            rteVar.remove(obj.getClass().getName());
        }
        if (window != null) {
            attachToWindow(window);
        }
        j20.preload();
    }

    @Override // androidx.appcompat.app.e
    public void setContentView(int i2) {
        ensureSubDecor();
        ViewGroup viewGroup = (ViewGroup) this.C1.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.l1).inflate(i2, viewGroup);
        this.n1.bypassOnContentChanged(this.m1.getCallback());
    }

    @Override // androidx.appcompat.app.e
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ensureSubDecor();
        ViewGroup viewGroup = (ViewGroup) this.C1.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.n1.bypassOnContentChanged(this.m1.getCallback());
    }
}
