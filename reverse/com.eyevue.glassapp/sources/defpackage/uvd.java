package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes5.dex */
public class uvd extends c4b<b> {

    @kya
    public final c4b<b> a;

    public class a implements jbb<b> {
        public final /* synthetic */ Context a;

        /* JADX INFO: renamed from: uvd$a$a, reason: collision with other inner class name */
        public class C0724a extends BroadcastReceiver {
            public final /* synthetic */ s7b a;

            public C0724a(s7b s7bVar) {
                this.a = s7bVar;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                b bVarA = uvd.a(intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1));
                zwd.i("Adapter state changed: %s", bVarA);
                this.a.onNext(bVarA);
            }
        }

        public class b implements io1 {
            public final /* synthetic */ BroadcastReceiver a;

            public b(BroadcastReceiver broadcastReceiver) {
                this.a = broadcastReceiver;
            }

            @Override // defpackage.io1
            public void cancel() {
                a.this.a.unregisterReceiver(this.a);
            }
        }

        public a(Context context) {
            this.a = context;
        }

        @Override // defpackage.jbb
        public void subscribe(s7b<b> s7bVar) {
            C0724a c0724a = new C0724a(s7bVar);
            this.a.registerReceiver(c0724a, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
            s7bVar.setCancellable(new b(c0724a));
        }
    }

    public static class b {
        public static final b c = new b(true, "STATE_ON");
        public static final b d = new b(false, "STATE_OFF");
        public static final b e = new b(false, "STATE_TURNING_ON");
        public static final b f = new b(false, "STATE_TURNING_OFF");
        public final boolean a;
        public final String b;

        private b(boolean z, String str) {
            this.a = z;
            this.b = str;
        }

        public boolean isUsable() {
            return this.a;
        }

        @kya
        public String toString() {
            return this.b;
        }
    }

    @jp7
    public uvd(@kya Context context) {
        this.a = c4b.create(new a(context)).subscribeOn(u6e.trampoline()).unsubscribeOn(u6e.trampoline()).share();
    }

    public static b a(int i) {
        switch (i) {
            case 11:
                return b.e;
            case 12:
                return b.c;
            case 13:
                return b.f;
            default:
                return b.d;
        }
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super b> wgbVar) {
        this.a.subscribe(wgbVar);
    }
}
