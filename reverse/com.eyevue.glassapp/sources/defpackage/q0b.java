package defpackage;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;

/* JADX INFO: loaded from: classes4.dex */
public class q0b extends hd3<Bitmap> {
    public final Notification C;
    public final int F;
    public final RemoteViews d;
    public final Context e;
    public final int f;
    public final String m;

    public q0b(Context context, int i, RemoteViews remoteViews, Notification notification, int i2) {
        this(context, i, remoteViews, notification, i2, null);
    }

    private void setBitmap(@l1b Bitmap bitmap) {
        this.d.setImageViewBitmap(this.F, bitmap);
        update();
    }

    private void update() {
        ((NotificationManager) zpc.checkNotNull((NotificationManager) this.e.getSystemService("notification"))).notify(this.m, this.f, this.C);
    }

    @Override // defpackage.kxf
    public void onLoadCleared(@l1b Drawable drawable) {
        setBitmap(null);
    }

    @Override // defpackage.kxf
    public /* bridge */ /* synthetic */ void onResourceReady(@kya Object obj, @l1b jog jogVar) {
        onResourceReady((Bitmap) obj, (jog<? super Bitmap>) jogVar);
    }

    public q0b(Context context, int i, RemoteViews remoteViews, Notification notification, int i2, String str) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, notification, i2, str);
    }

    public void onResourceReady(@kya Bitmap bitmap, @l1b jog<? super Bitmap> jogVar) {
        setBitmap(bitmap);
    }

    public q0b(Context context, int i, int i2, int i3, RemoteViews remoteViews, Notification notification, int i4, String str) {
        super(i, i2);
        this.e = (Context) zpc.checkNotNull(context, "Context must not be null!");
        this.C = (Notification) zpc.checkNotNull(notification, "Notification object can not be null!");
        this.d = (RemoteViews) zpc.checkNotNull(remoteViews, "RemoteViews object can not be null!");
        this.F = i3;
        this.f = i4;
        this.m = str;
    }
}
