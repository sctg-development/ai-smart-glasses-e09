package defpackage;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;

/* JADX INFO: loaded from: classes4.dex */
public class a40 extends hd3<Bitmap> {
    public final int C;
    public final int[] d;
    public final ComponentName e;
    public final RemoteViews f;
    public final Context m;

    public a40(Context context, int i, int i2, int i3, RemoteViews remoteViews, int... iArr) {
        super(i, i2);
        if (iArr.length == 0) {
            throw new IllegalArgumentException("WidgetIds must have length > 0");
        }
        this.m = (Context) zpc.checkNotNull(context, "Context can not be null!");
        this.f = (RemoteViews) zpc.checkNotNull(remoteViews, "RemoteViews object can not be null!");
        this.d = (int[]) zpc.checkNotNull(iArr, "WidgetIds can not be null!");
        this.C = i3;
        this.e = null;
    }

    private void setBitmap(@l1b Bitmap bitmap) {
        this.f.setImageViewBitmap(this.C, bitmap);
        update();
    }

    private void update() {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(this.m);
        ComponentName componentName = this.e;
        if (componentName != null) {
            appWidgetManager.updateAppWidget(componentName, this.f);
        } else {
            appWidgetManager.updateAppWidget(this.d, this.f);
        }
    }

    @Override // defpackage.kxf
    public void onLoadCleared(@l1b Drawable drawable) {
        setBitmap(null);
    }

    @Override // defpackage.kxf
    public /* bridge */ /* synthetic */ void onResourceReady(@kya Object obj, @l1b jog jogVar) {
        onResourceReady((Bitmap) obj, (jog<? super Bitmap>) jogVar);
    }

    public void onResourceReady(@kya Bitmap bitmap, @l1b jog<? super Bitmap> jogVar) {
        setBitmap(bitmap);
    }

    public a40(Context context, int i, RemoteViews remoteViews, int... iArr) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, iArr);
    }

    public a40(Context context, int i, int i2, int i3, RemoteViews remoteViews, ComponentName componentName) {
        super(i, i2);
        this.m = (Context) zpc.checkNotNull(context, "Context can not be null!");
        this.f = (RemoteViews) zpc.checkNotNull(remoteViews, "RemoteViews object can not be null!");
        this.e = (ComponentName) zpc.checkNotNull(componentName, "ComponentName can not be null!");
        this.C = i3;
        this.d = null;
    }

    public a40(Context context, int i, RemoteViews remoteViews, ComponentName componentName) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, componentName);
    }
}
