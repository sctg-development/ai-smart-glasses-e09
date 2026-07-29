package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;
import defpackage.h27;
import defpackage.nrf;
import defpackage.v22;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final Context a;
    public final C0144a b;
    public final h27 c;
    public boolean d;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.a$a, reason: collision with other inner class name */
    public final class C0144a extends BroadcastReceiver {
        public final b a;
        public final h27 b;

        public C0144a(h27 h27Var, b bVar) {
            this.b = h27Var;
            this.a = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void callListenerIfEnabled() {
            if (a.this.d) {
                this.a.onAudioBecomingNoisy();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.b.post(new Runnable() { // from class: jc0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.callListenerIfEnabled();
                    }
                });
            }
        }
    }

    public interface b {
        void onAudioBecomingNoisy();
    }

    public a(Context context, Looper looper, Looper looper2, b bVar, v22 v22Var) {
        this.a = context.getApplicationContext();
        this.c = v22Var.createHandler(looper, null);
        this.b = new C0144a(v22Var.createHandler(looper2, null), bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setEnabled$0() {
        this.a.registerReceiver(this.b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setEnabled$1() {
        this.a.unregisterReceiver(this.b);
    }

    @nrf({"UnprotectedReceiver"})
    public void setEnabled(boolean z) {
        if (z == this.d) {
            return;
        }
        if (z) {
            this.c.post(new Runnable() { // from class: hc0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$setEnabled$0();
                }
            });
            this.d = true;
        } else {
            this.c.post(new Runnable() { // from class: ic0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$setEnabled$1();
                }
            });
            this.d = false;
        }
    }
}
