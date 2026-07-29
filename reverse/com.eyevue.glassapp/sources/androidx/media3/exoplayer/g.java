package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.g;
import defpackage.cu3;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.ot3;
import defpackage.qk7;
import defpackage.qt3;
import defpackage.r80;
import defpackage.rm0;
import defpackage.smd;
import defpackage.st3;
import defpackage.tt3;
import defpackage.v22;
import defpackage.wt3;
import defpackage.x8h;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements v {

    @l1b
    public final v a;

    @smd(23)
    public static final class b implements v {

        @l1b
        public AudioManager a;
        public AudioDeviceCallback b;
        public rm0<Boolean> c;

        public class a extends AudioDeviceCallback {
            public a() {
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                b.this.c.setStateInBackground(Boolean.valueOf(b.this.hasSupportedAudioOutput()));
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                b.this.c.setStateInBackground(Boolean.valueOf(b.this.hasSupportedAudioOutput()));
            }
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean hasSupportedAudioOutput() {
            for (AudioDeviceInfo audioDeviceInfo : ((AudioManager) r80.checkStateNotNull(this.a)).getDevices(2)) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                int i = Build.VERSION.SDK_INT;
                if (audioDeviceInfo.getType() == 22) {
                    return true;
                }
                if (i >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$disable$2() {
            AudioManager audioManager = this.a;
            if (audioManager != null) {
                audioManager.unregisterAudioDeviceCallback((AudioDeviceCallback) r80.checkNotNull(this.b));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$enable$0(v.a aVar, Boolean bool, Boolean bool2) {
            aVar.onSelectedOutputSuitabilityChanged(bool2.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enable$1(Context context) {
            AudioManager audioManager;
            r80.checkNotNull(this.c);
            if (x8h.isWear(context) && (audioManager = (AudioManager) context.getSystemService("audio")) != null) {
                this.a = audioManager;
                a aVar = new a();
                this.b = aVar;
                audioManager.registerAudioDeviceCallback(aVar, new Handler((Looper) r80.checkNotNull(Looper.myLooper())));
                this.c.setStateInBackground(Boolean.valueOf(hasSupportedAudioOutput()));
            }
        }

        @Override // androidx.media3.exoplayer.v
        public void disable() {
            ((rm0) r80.checkNotNull(this.c)).runInBackground(new Runnable() { // from class: it3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$disable$2();
                }
            });
        }

        @Override // androidx.media3.exoplayer.v
        public void enable(final v.a aVar, final Context context, Looper looper, Looper looper2, v22 v22Var) {
            rm0<Boolean> rm0Var = new rm0<>(Boolean.TRUE, looper2, looper, v22Var, new rm0.a() { // from class: jt3
                @Override // rm0.a
                public final void onStateChanged(Object obj, Object obj2) {
                    g.b.lambda$enable$0(aVar, (Boolean) obj, (Boolean) obj2);
                }
            });
            this.c = rm0Var;
            rm0Var.runInBackground(new Runnable() { // from class: kt3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$enable$1(context);
                }
            });
        }

        @Override // androidx.media3.exoplayer.v
        public boolean isSelectedOutputSuitableForPlayback() {
            rm0<Boolean> rm0Var = this.c;
            if (rm0Var == null) {
                return true;
            }
            return rm0Var.get().booleanValue();
        }
    }

    @smd(35)
    public static final class c implements v {
        public static final RouteDiscoveryPreference e;
        public MediaRouter2 a;
        public MediaRouter2$RouteCallback b;

        @l1b
        public MediaRouter2$ControllerCallback c;
        public rm0<Boolean> d;

        public class a extends MediaRouter2$RouteCallback {
            public a() {
            }
        }

        public class b extends MediaRouter2$ControllerCallback {
            public b() {
            }

            public void onControllerUpdated(MediaRouter2.RoutingController routingController) {
                c.this.d.setStateInBackground(Boolean.valueOf(c.isSelectedOutputSuitableForPlayback(c.this.a)));
            }
        }

        static {
            tt3.a();
            e = st3.a(qk7.of(), false).build();
        }

        private c() {
        }

        private static boolean isRouteSuitableForMediaPlayback(MediaRoute2Info mediaRoute2Info, int i, boolean z) {
            int suitabilityStatus = mediaRoute2Info.getSuitabilityStatus();
            if (suitabilityStatus == 1) {
                return (i == 1 || i == 2) && z;
            }
            return suitabilityStatus == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$disable$2() {
            wt3.a(r80.checkNotNull(this.a)).unregisterControllerCallback(ot3.a(r80.checkNotNull(this.c)));
            this.c = null;
            this.a.unregisterRouteCallback(qt3.a(r80.checkNotNull(this.b)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$enable$0(v.a aVar, Boolean bool, Boolean bool2) {
            aVar.onSelectedOutputSuitabilityChanged(bool2.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enable$1(Context context) {
            r80.checkNotNull(this.d);
            this.a = MediaRouter2.getInstance(context);
            this.b = new a();
            final rm0<Boolean> rm0Var = this.d;
            Objects.requireNonNull(rm0Var);
            Executor executor = new Executor() { // from class: du3
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    rm0Var.runInBackground(runnable);
                }
            };
            this.a.registerRouteCallback(executor, this.b, e);
            b bVar = new b();
            this.c = bVar;
            this.a.registerControllerCallback(executor, bVar);
            this.d.setStateInBackground(Boolean.valueOf(isSelectedOutputSuitableForPlayback(this.a)));
        }

        @Override // androidx.media3.exoplayer.v
        public void disable() {
            ((rm0) r80.checkStateNotNull(this.d)).runInBackground(new Runnable() { // from class: eu3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$disable$2();
                }
            });
        }

        @Override // androidx.media3.exoplayer.v
        @nrf({"ThreadSafe"})
        public void enable(final v.a aVar, final Context context, Looper looper, Looper looper2, v22 v22Var) {
            rm0<Boolean> rm0Var = new rm0<>(Boolean.TRUE, looper2, looper, v22Var, new rm0.a() { // from class: fu3
                @Override // rm0.a
                public final void onStateChanged(Object obj, Object obj2) {
                    g.c.lambda$enable$0(aVar, (Boolean) obj, (Boolean) obj2);
                }
            });
            this.d = rm0Var;
            rm0Var.runInBackground(new Runnable() { // from class: gu3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$enable$1(context);
                }
            });
        }

        @Override // androidx.media3.exoplayer.v
        public boolean isSelectedOutputSuitableForPlayback() {
            rm0<Boolean> rm0Var = this.d;
            if (rm0Var == null) {
                return true;
            }
            return rm0Var.get().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isSelectedOutputSuitableForPlayback(MediaRouter2 mediaRouter2) {
            int transferReason = wt3.a(r80.checkNotNull(mediaRouter2)).getSystemController().getRoutingSessionInfo().getTransferReason();
            boolean zWasTransferInitiatedBySelf = mediaRouter2.getSystemController().wasTransferInitiatedBySelf();
            Iterator it = mediaRouter2.getSystemController().getSelectedRoutes().iterator();
            while (it.hasNext()) {
                if (isRouteSuitableForMediaPlayback(cu3.a(it.next()), transferReason, zWasTransferInitiatedBySelf)) {
                    return true;
                }
            }
            return false;
        }
    }

    public g() {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new c();
        } else {
            this.a = new b();
        }
    }

    @Override // androidx.media3.exoplayer.v
    public void disable() {
        v vVar = this.a;
        if (vVar != null) {
            vVar.disable();
        }
    }

    @Override // androidx.media3.exoplayer.v
    public void enable(v.a aVar, Context context, Looper looper, Looper looper2, v22 v22Var) {
        v vVar = this.a;
        if (vVar != null) {
            vVar.enable(aVar, context, looper, looper2, v22Var);
        }
    }

    @Override // androidx.media3.exoplayer.v
    public boolean isSelectedOutputSuitableForPlayback() {
        v vVar = this.a;
        return vVar == null || vVar.isSelectedOutputSuitableForPlayback();
    }
}
