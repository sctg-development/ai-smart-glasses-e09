package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Looper;
import androidx.media3.exoplayer.u;
import defpackage.bn6;
import defpackage.kd0;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.q49;
import defpackage.r80;
import defpackage.rm0;
import defpackage.v22;

/* JADX INFO: loaded from: classes3.dex */
public final class u {
    public static final String g = "StreamVolumeManager";
    public static final String h = "android.media.VOLUME_CHANGED_ACTION";
    public final Context a;
    public final b b;
    public final rm0<c> c;
    public AudioManager d;

    @l1b
    public d e;
    public int f;

    public interface b {
        void onStreamTypeChanged(int i);

        void onStreamVolumeChanged(int i, boolean z);
    }

    public static final class c {
        public final int a;
        public final int b;
        public final boolean c;
        public final int d;
        public final int e;

        public c(int i, int i2, boolean z, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = z;
            this.d = i3;
            this.e = i4;
        }
    }

    public final class d extends BroadcastReceiver {
        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceive$0() {
            if (u.this.e == null) {
                return;
            }
            u.this.c.setStateInBackground(u.this.generateState(((c) u.this.c.get()).a));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            u.this.c.runInBackground(new Runnable() { // from class: kjf
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onReceive$0();
                }
            });
        }
    }

    public u(Context context, b bVar, final int i, Looper looper, Looper looper2, v22 v22Var) {
        this.a = context.getApplicationContext();
        this.b = bVar;
        rm0<c> rm0Var = new rm0<>(new c(i, 0, false, 0, 0), looper, looper2, v22Var, new rm0.a() { // from class: wif
            @Override // rm0.a
            public final void onStateChanged(Object obj, Object obj2) {
                this.a.onStreamVolumeStateChanged((u.c) obj, (u.c) obj2);
            }
        });
        this.c = rm0Var;
        rm0Var.runInBackground(new Runnable() { // from class: bjf
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c generateState(int i) {
        r80.checkNotNull(this.d);
        return new c(i, kd0.getStreamVolume(this.d, i), kd0.isStreamMute(this.d, i), kd0.getStreamMinVolume(this.d, i), kd0.getStreamMaxVolume(this.d, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c lambda$decreaseVolume$7(c cVar) {
        int i = cVar.a;
        int i2 = cVar.b;
        int i3 = cVar.d;
        return new c(i, i2 > i3 ? i2 - 1 : i3, i2 <= 1, i3, cVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c lambda$decreaseVolume$8(int i, c cVar) {
        if (cVar.b <= cVar.d) {
            return cVar;
        }
        ((AudioManager) r80.checkNotNull(this.d)).adjustStreamVolume(cVar.a, -1, i);
        return generateState(cVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c lambda$increaseVolume$5(c cVar) {
        int i = cVar.a;
        int i2 = cVar.b;
        int i3 = cVar.e;
        return new c(i, i2 < i3 ? i2 + 1 : i3, false, cVar.d, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c lambda$increaseVolume$6(int i, c cVar) {
        if (cVar.b >= cVar.e) {
            return cVar;
        }
        ((AudioManager) r80.checkNotNull(this.d)).adjustStreamVolume(cVar.a, 1, i);
        return generateState(cVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i) {
        this.d = (AudioManager) r80.checkStateNotNull((AudioManager) this.a.getSystemService("audio"));
        d dVar = new d();
        try {
            this.a.registerReceiver(dVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.e = dVar;
        } catch (RuntimeException e) {
            q49.w(g, "Error registering stream volume receiver", e);
        }
        this.c.setStateInBackground(generateState(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c lambda$release$11(c cVar) {
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c lambda$release$12(c cVar) {
        d dVar = this.e;
        if (dVar != null) {
            try {
                this.a.unregisterReceiver(dVar);
            } catch (RuntimeException e) {
                q49.w(g, "Error unregistering stream volume receiver", e);
            }
            this.e = null;
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c lambda$setMuted$10(boolean z, int i, c cVar) {
        if (cVar.c == z) {
            return cVar;
        }
        r80.checkNotNull(this.d);
        this.d.adjustStreamVolume(cVar.a, z ? -100 : 100, i);
        return generateState(cVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c lambda$setMuted$9(boolean z, c cVar) {
        int i;
        int i2 = cVar.a;
        if (cVar.c == z) {
            i = cVar.b;
        } else {
            i = z ? 0 : this.f;
        }
        return new c(i2, i, z, cVar.d, cVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c lambda$setStreamType$1(int i, c cVar) {
        return new c(i, cVar.b, cVar.c, cVar.d, cVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c lambda$setStreamType$2(int i, c cVar) {
        return cVar.a == i ? cVar : generateState(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c lambda$setVolume$3(int i, c cVar) {
        int i2 = cVar.a;
        int i3 = cVar.d;
        return new c(i2, (i < i3 || i > cVar.e) ? cVar.b : i, i == 0, i3, cVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c lambda$setVolume$4(int i, int i2, c cVar) {
        if (i == cVar.b || i < cVar.d || i > cVar.e) {
            return cVar;
        }
        ((AudioManager) r80.checkNotNull(this.d)).setStreamVolume(cVar.a, i, i2);
        return generateState(cVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStreamVolumeStateChanged(c cVar, c cVar2) {
        boolean z = cVar.c;
        if (!z && cVar2.c) {
            this.f = cVar.b;
        }
        int i = cVar.b;
        int i2 = cVar2.b;
        if (i != i2 || z != cVar2.c) {
            this.b.onStreamVolumeChanged(i2, cVar2.c);
        }
        int i3 = cVar.a;
        int i4 = cVar2.a;
        if (i3 == i4 && cVar.d == cVar2.d && cVar.e == cVar2.e) {
            return;
        }
        this.b.onStreamTypeChanged(i4);
    }

    @nrf({"WrongConstant"})
    public void decreaseVolume(final int i) {
        this.c.updateStateAsync(new bn6() { // from class: cjf
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return u.lambda$decreaseVolume$7((u.c) obj);
            }
        }, new bn6() { // from class: djf
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return this.a.lambda$decreaseVolume$8(i, (u.c) obj);
            }
        });
    }

    public int getMaxVolume() {
        return this.c.get().e;
    }

    public int getMinVolume() {
        return this.c.get().d;
    }

    public int getVolume() {
        return this.c.get().b;
    }

    @nrf({"WrongConstant"})
    public void increaseVolume(final int i) {
        this.c.updateStateAsync(new bn6() { // from class: zif
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return u.lambda$increaseVolume$5((u.c) obj);
            }
        }, new bn6() { // from class: ajf
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return this.a.lambda$increaseVolume$6(i, (u.c) obj);
            }
        });
    }

    public boolean isMuted() {
        return this.c.get().c;
    }

    public void release() {
        this.c.updateStateAsync(new bn6() { // from class: xif
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return u.lambda$release$11((u.c) obj);
            }
        }, new bn6() { // from class: yif
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return this.a.lambda$release$12((u.c) obj);
            }
        });
    }

    @nrf({"WrongConstant"})
    public void setMuted(final boolean z, final int i) {
        this.c.updateStateAsync(new bn6() { // from class: ijf
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return this.a.lambda$setMuted$9(z, (u.c) obj);
            }
        }, new bn6() { // from class: jjf
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return this.a.lambda$setMuted$10(z, i, (u.c) obj);
            }
        });
    }

    public void setStreamType(final int i) {
        this.c.updateStateAsync(new bn6() { // from class: gjf
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return u.lambda$setStreamType$1(i, (u.c) obj);
            }
        }, new bn6() { // from class: hjf
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return this.a.lambda$setStreamType$2(i, (u.c) obj);
            }
        });
    }

    @nrf({"WrongConstant"})
    public void setVolume(final int i, final int i2) {
        this.c.updateStateAsync(new bn6() { // from class: ejf
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return u.lambda$setVolume$3(i, (u.c) obj);
            }
        }, new bn6() { // from class: fjf
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return this.a.lambda$setVolume$4(i, i2, (u.c) obj);
            }
        });
    }
}
