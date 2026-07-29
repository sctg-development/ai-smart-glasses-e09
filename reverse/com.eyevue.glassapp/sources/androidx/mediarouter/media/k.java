package androidx.mediarouter.media;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.media.MediaRouter;
import android.os.Handler;
import android.util.Log;
import android.view.Display;
import defpackage.smd;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
@smd(17)
public final class k {
    public static final String a = "MediaRouterJellybeanMr1";

    public static final class a implements Runnable {
        public static final int e = 15000;
        public final DisplayManager a;
        public final Handler b;
        public Method c;
        public boolean d;

        public a(Context context, Handler handler) {
            throw new UnsupportedOperationException();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.d) {
                try {
                    this.c.invoke(this.a, null);
                } catch (IllegalAccessException e2) {
                    Log.w(k.a, "Cannot scan for wifi displays.", e2);
                } catch (InvocationTargetException e3) {
                    Log.w(k.a, "Cannot scan for wifi displays.", e3);
                }
                this.b.postDelayed(this, 15000L);
            }
        }

        public void setActiveScanRouteTypes(int i) {
            if ((i & 2) == 0) {
                if (this.d) {
                    this.d = false;
                    this.b.removeCallbacks(this);
                    return;
                }
                return;
            }
            if (this.d) {
                return;
            }
            if (this.c == null) {
                Log.w(k.a, "Cannot scan for wifi displays because the DisplayManager.scanWifiDisplays() method is not available on this device.");
            } else {
                this.d = true;
                this.b.post(this);
            }
        }
    }

    public interface b extends j.a {
        void onRoutePresentationDisplayChanged(Object obj);
    }

    public static class c<T extends b> extends j.b<T> {
        public c(T t) {
            super(t);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
            ((b) this.a).onRoutePresentationDisplayChanged(routeInfo);
        }
    }

    public static final class d {
        public Method a;
        public int b;

        public d() {
            throw new UnsupportedOperationException();
        }

        public boolean isConnecting(Object obj) {
            MediaRouter.RouteInfo routeInfo = (MediaRouter.RouteInfo) obj;
            Method method = this.a;
            if (method == null) {
                return false;
            }
            try {
                return ((Integer) method.invoke(routeInfo, null)).intValue() == this.b;
            } catch (IllegalAccessException | InvocationTargetException unused) {
                return false;
            }
        }
    }

    public static final class e {
        private e() {
        }

        public static Display getPresentationDisplay(Object obj) {
            try {
                return ((MediaRouter.RouteInfo) obj).getPresentationDisplay();
            } catch (NoSuchMethodError e) {
                Log.w(k.a, "Cannot get presentation display for the route.", e);
                return null;
            }
        }

        public static boolean isEnabled(Object obj) {
            return ((MediaRouter.RouteInfo) obj).isEnabled();
        }
    }

    private k() {
    }

    public static Object createCallback(b bVar) {
        return new c(bVar);
    }
}
