package androidx.browser.trusted;

import android.app.Notification;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.customtabs.trusted.ITrustedWebActivityCallback;
import android.support.customtabs.trusted.ITrustedWebActivityService;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.smd;
import defpackage.ssg;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final String c = "android.support.customtabs.trusted.PLATFORM_TAG";
    public static final String d = "android.support.customtabs.trusted.PLATFORM_ID";
    public static final String e = "android.support.customtabs.trusted.NOTIFICATION";
    public static final String f = "android.support.customtabs.trusted.CHANNEL_NAME";
    public static final String g = "android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS";
    public static final String h = "android.support.customtabs.trusted.NOTIFICATION_SUCCESS";
    public final ITrustedWebActivityService a;
    public final ComponentName b;

    /* JADX INFO: renamed from: androidx.browser.trusted.a$a, reason: collision with other inner class name */
    public class BinderC0023a extends ITrustedWebActivityCallback.Stub {
        public final /* synthetic */ ssg a;

        public BinderC0023a(ssg ssgVar) {
            this.a = ssgVar;
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityCallback
        public void onExtraCallback(String str, Bundle bundle) throws RemoteException {
            this.a.onExtraCallback(str, bundle);
        }
    }

    public static class b {
        public final Parcelable[] a;

        public b(Parcelable[] parcelableArr) {
            this.a = parcelableArr;
        }

        public static b fromBundle(Bundle bundle) {
            a.a(bundle, a.g);
            return new b(bundle.getParcelableArray(a.g));
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelableArray(a.g, this.a);
            return bundle;
        }
    }

    public static class c {
        public final String a;
        public final int b;

        public c(String str, int i) {
            this.a = str;
            this.b = i;
        }

        public static c fromBundle(Bundle bundle) {
            a.a(bundle, a.c);
            a.a(bundle, a.d);
            return new c(bundle.getString(a.c), bundle.getInt(a.d));
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putString(a.c, this.a);
            bundle.putInt(a.d, this.b);
            return bundle;
        }
    }

    public static class d {
        public final String a;

        public d(String str) {
            this.a = str;
        }

        public static d fromBundle(Bundle bundle) {
            a.a(bundle, a.f);
            return new d(bundle.getString(a.f));
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putString(a.f, this.a);
            return bundle;
        }
    }

    public static class e {
        public final String a;
        public final int b;
        public final Notification c;
        public final String d;

        public e(String str, int i, Notification notification, String str2) {
            this.a = str;
            this.b = i;
            this.c = notification;
            this.d = str2;
        }

        public static e fromBundle(Bundle bundle) {
            a.a(bundle, a.c);
            a.a(bundle, a.d);
            a.a(bundle, a.e);
            a.a(bundle, a.f);
            return new e(bundle.getString(a.c), bundle.getInt(a.d), (Notification) bundle.getParcelable(a.e), bundle.getString(a.f));
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putString(a.c, this.a);
            bundle.putInt(a.d, this.b);
            bundle.putParcelable(a.e, this.c);
            bundle.putString(a.f, this.d);
            return bundle;
        }
    }

    public static class f {
        public final boolean a;

        public f(boolean z) {
            this.a = z;
        }

        public static f fromBundle(Bundle bundle) {
            a.a(bundle, a.h);
            return new f(bundle.getBoolean(a.h));
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putBoolean(a.h, this.a);
            return bundle;
        }
    }

    public a(@kya ITrustedWebActivityService iTrustedWebActivityService, @kya ComponentName componentName) {
        this.a = iTrustedWebActivityService;
        this.b = componentName;
    }

    public static void a(Bundle bundle, String str) {
        if (bundle.containsKey(str)) {
            return;
        }
        throw new IllegalArgumentException("Bundle must contain " + str);
    }

    @l1b
    private static ITrustedWebActivityCallback wrapCallback(@l1b ssg ssgVar) {
        if (ssgVar == null) {
            return null;
        }
        return new BinderC0023a(ssgVar);
    }

    public boolean areNotificationsEnabled(@kya String str) throws RemoteException {
        return f.fromBundle(this.a.areNotificationsEnabled(new d(str).toBundle())).a;
    }

    public void cancel(@kya String str, int i) throws RemoteException {
        this.a.cancelNotification(new c(str, i).toBundle());
    }

    @kya
    @smd(23)
    @fpd({fpd.a.LIBRARY})
    public Parcelable[] getActiveNotifications() throws RemoteException {
        return b.fromBundle(this.a.getActiveNotifications()).a;
    }

    @kya
    public ComponentName getComponentName() {
        return this.b;
    }

    @l1b
    public Bitmap getSmallIconBitmap() throws RemoteException {
        return (Bitmap) this.a.getSmallIconBitmap().getParcelable(TrustedWebActivityService.f);
    }

    public int getSmallIconId() throws RemoteException {
        return this.a.getSmallIconId();
    }

    public boolean notify(@kya String str, int i, @kya Notification notification, @kya String str2) throws RemoteException {
        return f.fromBundle(this.a.notifyNotificationWithChannel(new e(str, i, notification, str2).toBundle())).a;
    }

    @l1b
    public Bundle sendExtraCommand(@kya String str, @kya Bundle bundle, @l1b ssg ssgVar) throws RemoteException {
        ITrustedWebActivityCallback iTrustedWebActivityCallbackWrapCallback = wrapCallback(ssgVar);
        return this.a.extraCommand(str, bundle, iTrustedWebActivityCallbackWrapCallback == null ? null : iTrustedWebActivityCallbackWrapCallback.asBinder());
    }
}
