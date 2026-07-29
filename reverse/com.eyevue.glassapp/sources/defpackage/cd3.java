package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.app.BundleCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class cd3 {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = 2;
    public static final int D = 2;
    public static final String E = "androidx.browser.customtabs.extra.SHARE_STATE";

    @Deprecated
    public static final String F = "android.support.customtabs.extra.SHARE_MENU_ITEM";
    public static final String G = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS";
    public static final String H = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_VIEW_IDS";
    public static final String I = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_PENDINGINTENT";
    public static final String J = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_CLICKED_ID";
    public static final String K = "android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS";
    public static final String L = "androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS";
    public static final String M = "androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR";
    public static final String N = "androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR";
    public static final String O = "android.support.customtabs.customaction.ID";
    public static final int P = 0;
    public static final int Q = 5;
    public static final String c = "android.support.customtabs.extra.user_opt_out";
    public static final String d = "android.support.customtabs.extra.SESSION";

    @fpd({fpd.a.LIBRARY})
    public static final String e = "android.support.customtabs.extra.SESSION_ID";
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 2;
    public static final String j = "androidx.browser.customtabs.extra.COLOR_SCHEME";
    public static final String k = "android.support.customtabs.extra.TOOLBAR_COLOR";
    public static final String l = "android.support.customtabs.extra.ENABLE_URLBAR_HIDING";
    public static final String m = "android.support.customtabs.extra.CLOSE_BUTTON_ICON";
    public static final String n = "android.support.customtabs.extra.TITLE_VISIBILITY";
    public static final int o = 0;
    public static final int p = 1;
    public static final String q = "android.support.customtabs.extra.ACTION_BUTTON_BUNDLE";
    public static final String r = "android.support.customtabs.extra.TOOLBAR_ITEMS";
    public static final String s = "android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR";
    public static final String t = "android.support.customtabs.customaction.ICON";
    public static final String u = "android.support.customtabs.customaction.DESCRIPTION";
    public static final String v = "android.support.customtabs.customaction.PENDING_INTENT";
    public static final String w = "android.support.customtabs.extra.TINT_ACTION_BUTTON";
    public static final String x = "android.support.customtabs.extra.MENU_ITEMS";
    public static final String y = "android.support.customtabs.customaction.MENU_ITEM_TITLE";
    public static final String z = "android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE";

    @kya
    public final Intent a;

    @l1b
    public final Bundle b;

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public cd3(@kya Intent intent, @l1b Bundle bundle) {
        this.a = intent;
        this.b = bundle;
    }

    @kya
    public static zc3 getColorSchemeParams(@kya Intent intent, int i2) {
        Bundle bundle;
        if (i2 < 0 || i2 > 2 || i2 == 0) {
            throw new IllegalArgumentException("Invalid colorScheme: " + i2);
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return zc3.a(null);
        }
        zc3 zc3VarA = zc3.a(extras);
        SparseArray sparseParcelableArray = extras.getSparseParcelableArray(L);
        return (sparseParcelableArray == null || (bundle = (Bundle) sparseParcelableArray.get(i2)) == null) ? zc3VarA : zc3.a(bundle).c(zc3VarA);
    }

    public static int getMaxToolbarItems() {
        return 5;
    }

    @kya
    public static Intent setAlwaysUseBrowserUI(@l1b Intent intent) {
        if (intent == null) {
            intent = new Intent("android.intent.action.VIEW");
        }
        intent.addFlags(268435456);
        intent.putExtra(c, true);
        return intent;
    }

    public static boolean shouldAlwaysUseBrowserUI(@kya Intent intent) {
        return intent.getBooleanExtra(c, false) && (intent.getFlags() & 268435456) != 0;
    }

    public void launchUrl(@kya Context context, @kya Uri uri) {
        this.a.setData(uri);
        gx2.startActivity(context, this.a, this.b);
    }

    public static final class a {

        @l1b
        public ArrayList<Bundle> c;

        @l1b
        public Bundle d;

        @l1b
        public ArrayList<Bundle> e;

        @l1b
        public SparseArray<Bundle> f;

        @l1b
        public Bundle g;
        public final Intent a = new Intent("android.intent.action.VIEW");
        public final zc3.a b = new zc3.a();
        public int h = 0;
        public boolean i = true;

        public a() {
        }

        private void setSessionParameters(@l1b IBinder iBinder, @l1b PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            BundleCompat.putBinder(bundle, cd3.d, iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable(cd3.e, pendingIntent);
            }
            this.a.putExtras(bundle);
        }

        @kya
        @Deprecated
        public a addDefaultShareMenuItem() {
            setShareState(1);
            return this;
        }

        @kya
        public a addMenuItem(@kya String str, @kya PendingIntent pendingIntent) {
            if (this.c == null) {
                this.c = new ArrayList<>();
            }
            Bundle bundle = new Bundle();
            bundle.putString(cd3.y, str);
            bundle.putParcelable(cd3.v, pendingIntent);
            this.c.add(bundle);
            return this;
        }

        @kya
        @Deprecated
        public a addToolbarItem(int i, @kya Bitmap bitmap, @kya String str, @kya PendingIntent pendingIntent) throws IllegalStateException {
            if (this.e == null) {
                this.e = new ArrayList<>();
            }
            if (this.e.size() >= 5) {
                throw new IllegalStateException("Exceeded maximum toolbar item count of 5");
            }
            Bundle bundle = new Bundle();
            bundle.putInt(cd3.O, i);
            bundle.putParcelable(cd3.t, bitmap);
            bundle.putString(cd3.u, str);
            bundle.putParcelable(cd3.v, pendingIntent);
            this.e.add(bundle);
            return this;
        }

        @kya
        public cd3 build() {
            if (!this.a.hasExtra(cd3.d)) {
                setSessionParameters(null, null);
            }
            ArrayList<Bundle> arrayList = this.c;
            if (arrayList != null) {
                this.a.putParcelableArrayListExtra(cd3.x, arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.e;
            if (arrayList2 != null) {
                this.a.putParcelableArrayListExtra(cd3.r, arrayList2);
            }
            this.a.putExtra(cd3.K, this.i);
            this.a.putExtras(this.b.build().b());
            Bundle bundle = this.g;
            if (bundle != null) {
                this.a.putExtras(bundle);
            }
            if (this.f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray(cd3.L, this.f);
                this.a.putExtras(bundle2);
            }
            this.a.putExtra(cd3.E, this.h);
            return new cd3(this.a, this.d);
        }

        @kya
        @Deprecated
        public a enableUrlBarHiding() {
            this.a.putExtra(cd3.l, true);
            return this;
        }

        @kya
        public a setActionButton(@kya Bitmap bitmap, @kya String str, @kya PendingIntent pendingIntent, boolean z) {
            Bundle bundle = new Bundle();
            bundle.putInt(cd3.O, 0);
            bundle.putParcelable(cd3.t, bitmap);
            bundle.putString(cd3.u, str);
            bundle.putParcelable(cd3.v, pendingIntent);
            this.a.putExtra(cd3.q, bundle);
            this.a.putExtra(cd3.w, z);
            return this;
        }

        @kya
        public a setCloseButtonIcon(@kya Bitmap bitmap) {
            this.a.putExtra(cd3.m, bitmap);
            return this;
        }

        @kya
        public a setColorScheme(int i) {
            if (i < 0 || i > 2) {
                throw new IllegalArgumentException("Invalid value for the colorScheme argument");
            }
            this.a.putExtra(cd3.j, i);
            return this;
        }

        @kya
        public a setColorSchemeParams(int i, @kya zc3 zc3Var) {
            if (i < 0 || i > 2 || i == 0) {
                throw new IllegalArgumentException("Invalid colorScheme: " + i);
            }
            if (this.f == null) {
                this.f = new SparseArray<>();
            }
            this.f.put(i, zc3Var.b());
            return this;
        }

        @kya
        public a setDefaultColorSchemeParams(@kya zc3 zc3Var) {
            this.g = zc3Var.b();
            return this;
        }

        @kya
        @Deprecated
        public a setDefaultShareMenuItemEnabled(boolean z) {
            if (z) {
                setShareState(1);
            } else {
                setShareState(2);
            }
            return this;
        }

        @kya
        public a setExitAnimations(@kya Context context, @pw int i, @pw int i2) {
            this.a.putExtra(cd3.z, ActivityOptionsCompat.makeCustomAnimation(context, i, i2).toBundle());
            return this;
        }

        @kya
        public a setInstantAppsEnabled(boolean z) {
            this.i = z;
            return this;
        }

        @kya
        @Deprecated
        public a setNavigationBarColor(@m92 int i) {
            this.b.setNavigationBarColor(i);
            return this;
        }

        @kya
        @Deprecated
        public a setNavigationBarDividerColor(@m92 int i) {
            this.b.setNavigationBarDividerColor(i);
            return this;
        }

        @kya
        @fpd({fpd.a.LIBRARY})
        public a setPendingSession(@kya fd3.b bVar) {
            setSessionParameters(null, bVar.b());
            return this;
        }

        @kya
        @Deprecated
        public a setSecondaryToolbarColor(@m92 int i) {
            this.b.setSecondaryToolbarColor(i);
            return this;
        }

        @kya
        public a setSecondaryToolbarViews(@kya RemoteViews remoteViews, @l1b int[] iArr, @l1b PendingIntent pendingIntent) {
            this.a.putExtra(cd3.G, remoteViews);
            this.a.putExtra(cd3.H, iArr);
            this.a.putExtra(cd3.I, pendingIntent);
            return this;
        }

        @kya
        public a setSession(@kya fd3 fd3Var) {
            this.a.setPackage(fd3Var.b().getPackageName());
            setSessionParameters(fd3Var.a(), fd3Var.c());
            return this;
        }

        @kya
        public a setShareState(int i) {
            if (i < 0 || i > 2) {
                throw new IllegalArgumentException("Invalid value for the shareState argument");
            }
            this.h = i;
            if (i == 1) {
                this.a.putExtra(cd3.F, true);
            } else if (i == 2) {
                this.a.putExtra(cd3.F, false);
            } else {
                this.a.removeExtra(cd3.F);
            }
            return this;
        }

        @kya
        public a setShowTitle(boolean z) {
            this.a.putExtra(cd3.n, z ? 1 : 0);
            return this;
        }

        @kya
        public a setStartAnimations(@kya Context context, @pw int i, @pw int i2) {
            this.d = ActivityOptionsCompat.makeCustomAnimation(context, i, i2).toBundle();
            return this;
        }

        @kya
        @Deprecated
        public a setToolbarColor(@m92 int i) {
            this.b.setToolbarColor(i);
            return this;
        }

        @kya
        public a setUrlBarHidingEnabled(boolean z) {
            this.a.putExtra(cd3.l, z);
            return this;
        }

        public a(@l1b fd3 fd3Var) {
            if (fd3Var != null) {
                setSession(fd3Var);
            }
        }

        @kya
        public a setActionButton(@kya Bitmap bitmap, @kya String str, @kya PendingIntent pendingIntent) {
            return setActionButton(bitmap, str, pendingIntent, false);
        }
    }
}
