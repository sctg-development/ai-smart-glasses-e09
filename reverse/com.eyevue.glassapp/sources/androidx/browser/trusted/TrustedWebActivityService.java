package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.support.customtabs.trusted.ITrustedWebActivityService;
import androidx.core.app.NotificationManagerCompat;
import defpackage.be9;
import defpackage.c0b;
import defpackage.ceg;
import defpackage.d0b;
import defpackage.em1;
import defpackage.fpd;
import defpackage.geg;
import defpackage.k01;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.tsg;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class TrustedWebActivityService extends Service {
    public static final int C = -1;

    @nrf({"ActionValue", "ServiceName"})
    public static final String d = "android.support.customtabs.trusted.TRUSTED_WEB_ACTIVITY_SERVICE";
    public static final String e = "android.support.customtabs.trusted.SMALL_ICON";
    public static final String f = "android.support.customtabs.trusted.SMALL_ICON_BITMAP";
    public static final String m = "androidx.browser.trusted.SUCCESS";
    public NotificationManager a;
    public int b = -1;
    public final ITrustedWebActivityService.Stub c = new a();

    public class a extends ITrustedWebActivityService.Stub {
        public a() {
        }

        private void checkCaller() {
            TrustedWebActivityService trustedWebActivityService = TrustedWebActivityService.this;
            if (trustedWebActivityService.b == -1) {
                String[] packagesForUid = trustedWebActivityService.getPackageManager().getPackagesForUid(Binder.getCallingUid());
                if (packagesForUid == null) {
                    packagesForUid = new String[0];
                }
                ceg cegVarLoad = TrustedWebActivityService.this.getTokenStore().load();
                PackageManager packageManager = TrustedWebActivityService.this.getPackageManager();
                if (cegVarLoad != null) {
                    for (String str : packagesForUid) {
                        if (cegVarLoad.matches(str, packageManager)) {
                            TrustedWebActivityService.this.b = Binder.getCallingUid();
                            break;
                        }
                    }
                }
            }
            if (TrustedWebActivityService.this.b != Binder.getCallingUid()) {
                throw new SecurityException("Caller is not verified as Trusted Web Activity provider.");
            }
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle areNotificationsEnabled(Bundle bundle) {
            checkCaller();
            return new androidx.browser.trusted.a.f(TrustedWebActivityService.this.onAreNotificationsEnabled(androidx.browser.trusted.a.d.fromBundle(bundle).a)).toBundle();
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public void cancelNotification(Bundle bundle) {
            checkCaller();
            androidx.browser.trusted.a.c cVarFromBundle = androidx.browser.trusted.a.c.fromBundle(bundle);
            TrustedWebActivityService.this.onCancelNotification(cVarFromBundle.a, cVarFromBundle.b);
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle extraCommand(String str, Bundle bundle, IBinder iBinder) {
            checkCaller();
            return TrustedWebActivityService.this.onExtraCommand(str, bundle, tsg.a(iBinder));
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle getActiveNotifications() {
            checkCaller();
            return new androidx.browser.trusted.a.b(TrustedWebActivityService.this.onGetActiveNotifications()).toBundle();
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle getSmallIconBitmap() {
            checkCaller();
            return TrustedWebActivityService.this.onGetSmallIconBitmap();
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public int getSmallIconId() {
            checkCaller();
            return TrustedWebActivityService.this.onGetSmallIconId();
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        public Bundle notifyNotificationWithChannel(Bundle bundle) {
            checkCaller();
            androidx.browser.trusted.a.e eVarFromBundle = androidx.browser.trusted.a.e.fromBundle(bundle);
            return new androidx.browser.trusted.a.f(TrustedWebActivityService.this.onNotifyNotificationWithChannel(eVarFromBundle.a, eVarFromBundle.b, eVarFromBundle.c, eVarFromBundle.d)).toBundle();
        }
    }

    private static String channelNameToId(String str) {
        return str.toLowerCase(Locale.ROOT).replace(' ', '_') + "_channel_id";
    }

    private void ensureOnCreateCalled() {
        if (this.a == null) {
            throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
        }
    }

    @kya
    @k01
    public abstract geg getTokenStore();

    @k01
    public boolean onAreNotificationsEnabled(@kya String str) {
        ensureOnCreateCalled();
        if (NotificationManagerCompat.from(this).areNotificationsEnabled()) {
            return d0b.b(this.a, channelNameToId(str));
        }
        return false;
    }

    @Override // android.app.Service
    @be9
    @l1b
    public final IBinder onBind(@l1b Intent intent) {
        return this.c;
    }

    @k01
    public void onCancelNotification(@kya String str, int i) {
        ensureOnCreateCalled();
        this.a.cancel(str, i);
    }

    @Override // android.app.Service
    @be9
    @em1
    public void onCreate() {
        super.onCreate();
        this.a = (NotificationManager) getSystemService("notification");
    }

    @l1b
    @k01
    public Bundle onExtraCommand(@kya String str, @kya Bundle bundle, @l1b tsg tsgVar) {
        return null;
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    @k01
    public Parcelable[] onGetActiveNotifications() {
        ensureOnCreateCalled();
        return c0b.a(this.a);
    }

    @kya
    @k01
    public Bundle onGetSmallIconBitmap() {
        int iOnGetSmallIconId = onGetSmallIconId();
        Bundle bundle = new Bundle();
        if (iOnGetSmallIconId == -1) {
            return bundle;
        }
        bundle.putParcelable(f, BitmapFactory.decodeResource(getResources(), iOnGetSmallIconId));
        return bundle;
    }

    @k01
    public int onGetSmallIconId() {
        try {
            Bundle bundle = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), 128).metaData;
            if (bundle == null) {
                return -1;
            }
            return bundle.getInt(e, -1);
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    @k01
    public boolean onNotifyNotificationWithChannel(@kya String str, int i, @kya Notification notification, @kya String str2) {
        ensureOnCreateCalled();
        if (!NotificationManagerCompat.from(this).areNotificationsEnabled()) {
            return false;
        }
        String strChannelNameToId = channelNameToId(str2);
        Notification notificationA = d0b.a(this, this.a, notification, strChannelNameToId, str2);
        if (!d0b.b(this.a, strChannelNameToId)) {
            return false;
        }
        this.a.notify(str, i, notificationA);
        return true;
    }

    @Override // android.app.Service
    @be9
    public final boolean onUnbind(@l1b Intent intent) {
        this.b = -1;
        return super.onUnbind(intent);
    }
}
