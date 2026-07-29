package androidx.mediarouter.media;

import android.media.MediaRouter;
import defpackage.smd;

/* JADX INFO: loaded from: classes3.dex */
@smd(24)
public final class i {

    public static final class a {
        private a() {
        }

        public static int getDeviceType(Object obj) {
            return ((MediaRouter.RouteInfo) obj).getDeviceType();
        }
    }

    private i() {
    }
}
