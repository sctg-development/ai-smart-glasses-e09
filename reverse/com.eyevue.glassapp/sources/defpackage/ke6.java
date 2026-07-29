package defpackage;

import android.app.Notification;

/* JADX INFO: loaded from: classes3.dex */
public final class ke6 {
    public final int a;
    public final int b;
    public final Notification c;

    public ke6(int notificationId, @kya Notification notification) {
        this(notificationId, notification, 0);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || ke6.class != o.getClass()) {
            return false;
        }
        ke6 ke6Var = (ke6) o;
        if (this.a == ke6Var.a && this.b == ke6Var.b) {
            return this.c.equals(ke6Var.c);
        }
        return false;
    }

    public int getForegroundServiceType() {
        return this.b;
    }

    @kya
    public Notification getNotification() {
        return this.c;
    }

    public int getNotificationId() {
        return this.a;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.a + ", mForegroundServiceType=" + this.b + ", mNotification=" + this.c + '}';
    }

    public ke6(int notificationId, @kya Notification notification, int foregroundServiceType) {
        this.a = notificationId;
        this.c = notification;
        this.b = foregroundServiceType;
    }
}
