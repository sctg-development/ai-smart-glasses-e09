package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.eyevue.glassapp.floatwindow.service.DaemonService;

/* JADX INFO: loaded from: classes4.dex */
public class eu5 {
    public static eu5 d;
    public du5 a;
    public cu5 b = cu5.getInstance();
    public xlb c;

    public class a implements l8c.a {
        public final /* synthetic */ Activity a;

        public a(final Activity val$activity) {
            this.a = val$activity;
        }

        @Override // l8c.a
        public void onDismiss() {
            if (eu5.this.c != null) {
                eu5.this.c.onResult(true, 2);
            }
        }

        @Override // l8c.a
        public void onOk() {
            eu5.this.requestFloatWindowPermission(this.a);
        }
    }

    public class b implements dnb {
        public final /* synthetic */ Activity a;

        public b(final Activity val$activity) {
            this.a = val$activity;
        }

        @Override // defpackage.dnb
        public void permissionResult(boolean isOpen) {
            if (isOpen) {
                eu5.this.createFloatingView(this.a);
            } else if (eu5.this.c != null) {
                eu5.this.c.onResult(true, 1);
            }
        }
    }

    public class c implements dnb {
        public final /* synthetic */ Activity a;

        public c(final Activity val$activity) {
            this.a = val$activity;
        }

        @Override // defpackage.dnb
        public void permissionResult(boolean isOpen) {
            if (isOpen) {
                eu5.this.createFloatingView(this.a);
            } else if (eu5.this.c != null) {
                eu5.this.c.onResult(true, 2);
            }
        }
    }

    private eu5(Context context) {
        this.a = du5.getInstance(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createFloatingView(Activity activity) {
        try {
            if (!o0b.checkPermission(activity)) {
                requestNotificationPermission(activity);
                return;
            }
            startDaemonService(activity);
            xlb xlbVar = this.c;
            if (xlbVar != null) {
                xlbVar.onResult(true, 0);
            }
        } catch (Exception unused) {
            xlb xlbVar2 = this.c;
            if (xlbVar2 != null) {
                xlbVar2.onResult(true, 3);
            }
        }
    }

    public static synchronized eu5 getInstance(Context context) {
        try {
            if (d == null) {
                d = new eu5(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return d;
    }

    private void goSystemOpenFloatWindow(Activity activity) {
        l8c l8cVar = new l8c(activity, new a(activity));
        if (l8cVar.isShowing()) {
            return;
        }
        l8cVar.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestFloatWindowPermission(Activity activity) {
        u8c.requestPermission(activity, new c(activity));
    }

    private void stopDaemonService(Activity activity) {
        activity.stopService(new Intent(activity, (Class<?>) DaemonService.class));
    }

    public void close() {
        this.a.close();
        d = null;
    }

    public void create(Activity activity) {
        createFloatingView(activity);
    }

    public void hideFloatingView() {
        this.b.setVisible(Boolean.FALSE);
        this.a.setFloatingViewVisibility();
    }

    public void removeFloatingView() {
        this.a.removeFloatingView();
    }

    public void requestNotificationPermission(Activity activity) {
        o0b.requestPermission(activity, new b(activity));
    }

    public void setDraggable(boolean isDrag) {
        this.b.setDrag(Boolean.valueOf(isDrag));
        this.a.setDraggable();
    }

    public void showFloatingView() {
        this.b.setVisible(Boolean.TRUE);
        this.a.setFloatingViewVisibility();
    }

    public void startDaemonService(Activity activity) {
        activity.startForegroundService(new Intent(activity, (Class<?>) DaemonService.class));
    }

    public void updateFloatingViewConfig() {
        this.a.updateFloatingViewPosition();
        this.a.setDraggable();
        this.a.setFloatingViewVisibility();
    }

    public void updateFloatingViewPosition(int x, int y) {
        this.b.setxPosition(x);
        this.b.setyPosition(y);
        this.a.updateFloatingViewPosition();
    }

    public void create(Activity activity, xlb callback) {
        this.c = callback;
        createFloatingView(activity);
    }
}
