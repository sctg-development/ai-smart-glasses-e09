package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import defpackage.cd3;
import defpackage.fpd;
import defpackage.gd3;
import defpackage.kya;
import defpackage.l1b;
import defpackage.rte;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class CustomTabsService extends Service {
    public static final String C = "androidx.browser.trusted.category.ImmersiveMode";
    public static final String F = "android.support.customtabs.otherurls.URL";
    public static final String H = "androidx.browser.customtabs.SUCCESS";
    public static final int L = 0;
    public static final int M = -1;
    public static final int N = -2;
    public static final int Q = -3;
    public static final int X = 1;
    public static final int Y = 2;
    public static final int Z = 1;
    public static final String c = "android.support.customtabs.action.CustomTabsService";
    public static final String d = "androidx.browser.customtabs.category.NavBarColorCustomization";
    public static final String e = "androidx.browser.customtabs.category.ColorSchemeCustomization";
    public static final String f = "androidx.browser.trusted.category.TrustedWebActivities";
    public static final String m = "androidx.browser.trusted.category.WebShareTargetV2";
    public final rte<IBinder, IBinder.DeathRecipient> a = new rte<>();
    public ICustomTabsService.Stub b = new a();

    public class a extends ICustomTabsService.Stub {
        public a() {
        }

        @l1b
        private PendingIntent getSessionIdFromBundle(@l1b Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(cd3.e);
            bundle.remove(cd3.e);
            return pendingIntent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$newSessionInternal$0(gd3 gd3Var) {
            CustomTabsService.this.a(gd3Var);
        }

        private boolean newSessionInternal(@kya ICustomTabsCallback iCustomTabsCallback, @l1b PendingIntent pendingIntent) {
            final gd3 gd3Var = new gd3(iCustomTabsCallback, pendingIntent);
            try {
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: dd3
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        this.a.lambda$newSessionInternal$0(gd3Var);
                    }
                };
                synchronized (CustomTabsService.this.a) {
                    iCustomTabsCallback.asBinder().linkToDeath(deathRecipient, 0);
                    CustomTabsService.this.a.put(iCustomTabsCallback.asBinder(), deathRecipient);
                }
                return CustomTabsService.this.d(gd3Var);
            } catch (RemoteException unused) {
                return false;
            }
        }

        @Override // android.support.customtabs.ICustomTabsService
        public Bundle extraCommand(@kya String str, @l1b Bundle bundle) {
            return CustomTabsService.this.b(str, bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean mayLaunchUrl(@l1b ICustomTabsCallback iCustomTabsCallback, @l1b Uri uri, @l1b Bundle bundle, @l1b List<Bundle> list) {
            return CustomTabsService.this.c(new gd3(iCustomTabsCallback, getSessionIdFromBundle(bundle)), uri, bundle, list);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSession(@kya ICustomTabsCallback iCustomTabsCallback) {
            return newSessionInternal(iCustomTabsCallback, null);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSessionWithExtras(@kya ICustomTabsCallback iCustomTabsCallback, @l1b Bundle bundle) {
            return newSessionInternal(iCustomTabsCallback, getSessionIdFromBundle(bundle));
        }

        @Override // android.support.customtabs.ICustomTabsService
        public int postMessage(@kya ICustomTabsCallback iCustomTabsCallback, @kya String str, @l1b Bundle bundle) {
            return CustomTabsService.this.e(new gd3(iCustomTabsCallback, getSessionIdFromBundle(bundle)), str, bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean receiveFile(@kya ICustomTabsCallback iCustomTabsCallback, @kya Uri uri, int i, @l1b Bundle bundle) {
            return CustomTabsService.this.f(new gd3(iCustomTabsCallback, getSessionIdFromBundle(bundle)), uri, i, bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannel(@kya ICustomTabsCallback iCustomTabsCallback, @kya Uri uri) {
            return CustomTabsService.this.g(new gd3(iCustomTabsCallback, null), uri);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannelWithExtras(@kya ICustomTabsCallback iCustomTabsCallback, @kya Uri uri, @kya Bundle bundle) {
            return CustomTabsService.this.g(new gd3(iCustomTabsCallback, getSessionIdFromBundle(bundle)), uri);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean updateVisuals(@kya ICustomTabsCallback iCustomTabsCallback, @l1b Bundle bundle) {
            return CustomTabsService.this.h(new gd3(iCustomTabsCallback, getSessionIdFromBundle(bundle)), bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean validateRelationship(@kya ICustomTabsCallback iCustomTabsCallback, int i, @kya Uri uri, @l1b Bundle bundle) {
            return CustomTabsService.this.i(new gd3(iCustomTabsCallback, getSessionIdFromBundle(bundle)), i, uri, bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean warmup(long j) {
            return CustomTabsService.this.j(j);
        }
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public boolean a(@kya gd3 gd3Var) {
        try {
            synchronized (this.a) {
                try {
                    IBinder iBinderA = gd3Var.a();
                    if (iBinderA == null) {
                        return false;
                    }
                    iBinderA.unlinkToDeath(this.a.get(iBinderA), 0);
                    this.a.remove(iBinderA);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    @l1b
    public abstract Bundle b(@kya String str, @l1b Bundle bundle);

    public abstract boolean c(@kya gd3 gd3Var, @l1b Uri uri, @l1b Bundle bundle, @l1b List<Bundle> list);

    public abstract boolean d(@kya gd3 gd3Var);

    public abstract int e(@kya gd3 gd3Var, @kya String str, @l1b Bundle bundle);

    public abstract boolean f(@kya gd3 gd3Var, @kya Uri uri, int i, @l1b Bundle bundle);

    public abstract boolean g(@kya gd3 gd3Var, @kya Uri uri);

    public abstract boolean h(@kya gd3 gd3Var, @l1b Bundle bundle);

    public abstract boolean i(@kya gd3 gd3Var, int i, @kya Uri uri, @l1b Bundle bundle);

    public abstract boolean j(long j);

    @Override // android.app.Service
    @kya
    public IBinder onBind(@l1b Intent intent) {
        return this.b;
    }
}
