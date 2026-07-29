package im.zego.internal.screencapture;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import defpackage.pxf;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes6.dex */
@pxf(21)
public class ZegoScreenCaptureService extends Service {
    private boolean occurSecurityException = false;

    public class ZegoScreenCaptureLocalBinder extends Binder {
        public ZegoScreenCaptureLocalBinder() {
        }

        public ZegoScreenCaptureService getService() {
            return ZegoScreenCaptureService.this;
        }
    }

    private void createNotificationChannel() {
        Notification.Builder builder = new Notification.Builder(getApplicationContext());
        int i = Build.VERSION.SDK_INT;
        builder.setChannelId("notification_id");
        ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel("notification_id", "notification_name", 2));
        Notification notificationBuild = builder.build();
        notificationBuild.defaults = 1;
        if (i >= 29) {
            try {
                startForeground(BuiltinOperator.RANK, notificationBuild, 32);
                return;
            } catch (SecurityException e) {
                e.printStackTrace();
                this.occurSecurityException = true;
                return;
            }
        }
        try {
            startForeground(BuiltinOperator.RANK, notificationBuild);
        } catch (SecurityException e2) {
            e2.printStackTrace();
            this.occurSecurityException = true;
        }
    }

    public boolean occurSecurityException() {
        return this.occurSecurityException;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        createNotificationChannel();
        return new ZegoScreenCaptureLocalBinder();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        stopForeground(true);
        return super.onUnbind(intent);
    }
}
