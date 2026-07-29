package androidx.appcompat.app;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import defpackage.kya;
import defpackage.la4;
import defpackage.smd;

/* JADX INFO: loaded from: classes.dex */
public final class AppLocalesMetadataHolderService extends Service {

    @smd(24)
    public static class a {
        private a() {
        }

        @la4
        public static int a() {
            return 512;
        }
    }

    @kya
    public static ServiceInfo getServiceInfo(@kya Context context) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), a.a() | 128);
    }

    @Override // android.app.Service
    @kya
    public IBinder onBind(@kya Intent intent) {
        throw new UnsupportedOperationException();
    }
}
