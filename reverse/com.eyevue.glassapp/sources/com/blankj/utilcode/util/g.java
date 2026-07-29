package com.blankj.utilcode.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.media.AudioAttributes;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import defpackage.zmd;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public class g {
    public static final int a = -1000;
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;

    public static class a {
        public static final a b = new a(l.getApp().getPackageName(), l.getApp().getPackageName(), 3);
        public NotificationChannel a;

        public a(String str, CharSequence charSequence, int i) {
            this.a = new NotificationChannel(str, charSequence, i);
        }

        public NotificationChannel getNotificationChannel() {
            return this.a;
        }

        public a setBypassDnd(boolean z) {
            this.a.setBypassDnd(z);
            return this;
        }

        public a setDescription(String str) {
            this.a.setDescription(str);
            return this;
        }

        public a setGroup(String str) {
            this.a.setGroup(str);
            return this;
        }

        public a setImportance(int i) {
            this.a.setImportance(i);
            return this;
        }

        public a setLightColor(int i) {
            this.a.setLightColor(i);
            return this;
        }

        public a setLockscreenVisibility(int i) {
            this.a.setLockscreenVisibility(i);
            return this;
        }

        public a setName(CharSequence charSequence) {
            this.a.setName(charSequence);
            return this;
        }

        public a setShowBadge(boolean z) {
            this.a.setShowBadge(z);
            return this;
        }

        public a setSound(Uri uri, AudioAttributes audioAttributes) {
            this.a.setSound(uri, audioAttributes);
            return this;
        }

        public a setVibrationPattern(long[] jArr) {
            this.a.setVibrationPattern(jArr);
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public static boolean areNotificationsEnabled() {
        return NotificationManagerCompat.from(l.getApp()).areNotificationsEnabled();
    }

    public static void cancel(String str, int i) {
        NotificationManagerCompat.from(l.getApp()).cancel(str, i);
    }

    public static void cancelAll() {
        NotificationManagerCompat.from(l.getApp()).cancelAll();
    }

    public static Notification getNotification(a aVar, l.b<NotificationCompat.Builder> bVar) {
        ((NotificationManager) l.getApp().getSystemService("notification")).createNotificationChannel(aVar.getNotificationChannel());
        NotificationCompat.Builder builder = new NotificationCompat.Builder(l.getApp());
        builder.setChannelId(aVar.a.getId());
        if (bVar != null) {
            bVar.accept(builder);
        }
        return builder.build();
    }

    private static void invokePanels(String str) {
        try {
            Class.forName("android.app.StatusBarManager").getMethod(str, null).invoke(l.getApp().getSystemService("statusbar"), null);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void notify(int i, l.b<NotificationCompat.Builder> bVar) {
        notify(null, i, a.b, bVar);
    }

    @zmd("android.permission.EXPAND_STATUS_BAR")
    public static void setNotificationBarVisibility(boolean z) {
        invokePanels(z ? "expandNotificationsPanel" : "collapsePanels");
    }

    public static void cancel(int i) {
        NotificationManagerCompat.from(l.getApp()).cancel(i);
    }

    public static void notify(String str, int i, l.b<NotificationCompat.Builder> bVar) {
        notify(str, i, a.b, bVar);
    }

    public static void notify(int i, a aVar, l.b<NotificationCompat.Builder> bVar) {
        notify(null, i, aVar, bVar);
    }

    public static void notify(String str, int i, a aVar, l.b<NotificationCompat.Builder> bVar) {
        NotificationManagerCompat.from(l.getApp()).notify(str, i, getNotification(aVar, bVar));
    }
}
