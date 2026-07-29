package defpackage;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class sc0 {
    public final Context a;
    public final f b;
    public final Handler c;

    @l1b
    public final c d;
    public final BroadcastReceiver e;

    @l1b
    public final d f;

    @l1b
    public oc0 g;

    @l1b
    public ad0 h;
    public dc0 i;
    public boolean j;

    @smd(23)
    public static final class b {
        private b() {
        }

        public static void registerAudioDeviceCallback(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            kd0.getAudioManager(context).registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        public static void unregisterAudioDeviceCallback(Context context, AudioDeviceCallback audioDeviceCallback) {
            kd0.getAudioManager(context).unregisterAudioDeviceCallback(audioDeviceCallback);
        }
    }

    @smd(23)
    public final class c extends AudioDeviceCallback {
        private c() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            sc0 sc0Var = sc0.this;
            sc0Var.onNewAudioCapabilities(oc0.b(sc0Var.a, sc0.this.i, sc0.this.h));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (x8h.contains(audioDeviceInfoArr, sc0.this.h)) {
                sc0.this.h = null;
            }
            sc0 sc0Var = sc0.this;
            sc0Var.onNewAudioCapabilities(oc0.b(sc0Var.a, sc0.this.i, sc0.this.h));
        }
    }

    public final class d extends ContentObserver {
        public final ContentResolver a;
        public final Uri b;

        public d(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.a = contentResolver;
            this.b = uri;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            sc0 sc0Var = sc0.this;
            sc0Var.onNewAudioCapabilities(oc0.b(sc0Var.a, sc0.this.i, sc0.this.h));
        }

        public void register() {
            this.a.registerContentObserver(this.b, false, this);
        }

        public void unregister() {
            this.a.unregisterContentObserver(this);
        }
    }

    public final class e extends BroadcastReceiver {
        private e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            sc0 sc0Var = sc0.this;
            sc0Var.onNewAudioCapabilities(oc0.c(context, intent, sc0Var.i, sc0.this.h));
        }
    }

    public interface f {
        void onAudioCapabilitiesChanged(oc0 oc0Var);
    }

    @Deprecated
    public sc0(Context context, f fVar) {
        this(context, fVar, dc0.h, (AudioDeviceInfo) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onNewAudioCapabilities(oc0 oc0Var) {
        if (!this.j || oc0Var.equals(this.g)) {
            return;
        }
        this.g = oc0Var;
        this.b.onAudioCapabilitiesChanged(oc0Var);
    }

    public void overrideCapabilities(oc0 oc0Var) {
        onNewAudioCapabilities(oc0Var);
    }

    public oc0 register() {
        if (this.j) {
            return (oc0) r80.checkNotNull(this.g);
        }
        this.j = true;
        d dVar = this.f;
        if (dVar != null) {
            dVar.register();
        }
        c cVar = this.d;
        if (cVar != null) {
            b.registerAudioDeviceCallback(this.a, cVar, this.c);
        }
        oc0 oc0VarC = oc0.c(this.a, this.a.registerReceiver(this.e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.c), this.i, this.h);
        this.g = oc0VarC;
        return oc0VarC;
    }

    public void setAudioAttributes(dc0 dc0Var) {
        this.i = dc0Var;
        onNewAudioCapabilities(oc0.b(this.a, dc0Var, this.h));
    }

    @smd(23)
    public void setRoutedDevice(@l1b AudioDeviceInfo audioDeviceInfo) {
        ad0 ad0Var = this.h;
        if (Objects.equals(audioDeviceInfo, ad0Var == null ? null : ad0Var.a)) {
            return;
        }
        ad0 ad0Var2 = audioDeviceInfo != null ? new ad0(audioDeviceInfo) : null;
        this.h = ad0Var2;
        onNewAudioCapabilities(oc0.b(this.a, this.i, ad0Var2));
    }

    public void unregister() {
        if (this.j) {
            this.g = null;
            c cVar = this.d;
            if (cVar != null) {
                b.unregisterAudioDeviceCallback(this.a, cVar);
            }
            this.a.unregisterReceiver(this.e);
            d dVar = this.f;
            if (dVar != null) {
                dVar.unregister();
            }
            this.j = false;
        }
    }

    public sc0(Context context, f fVar, dc0 dc0Var, @l1b AudioDeviceInfo audioDeviceInfo) {
        this(context, fVar, dc0Var, audioDeviceInfo != null ? new ad0(audioDeviceInfo) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public sc0(Context context, f fVar, dc0 dc0Var, @l1b ad0 ad0Var) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = (f) r80.checkNotNull(fVar);
        this.i = dc0Var;
        this.h = ad0Var;
        Handler handlerCreateHandlerForCurrentOrMainLooper = x8h.createHandlerForCurrentOrMainLooper();
        this.c = handlerCreateHandlerForCurrentOrMainLooper;
        this.d = new c();
        this.e = new e();
        Uri uriD = oc0.d();
        this.f = uriD != null ? new d(handlerCreateHandlerForCurrentOrMainLooper, applicationContext.getContentResolver(), uriD) : null;
    }
}
