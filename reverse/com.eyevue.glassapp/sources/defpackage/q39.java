package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes5.dex */
@pxf(19)
public class q39 {
    public final Context a;
    public final t39 b;

    public class a implements jbb<Boolean> {

        /* JADX INFO: renamed from: q39$a$a, reason: collision with other inner class name */
        public class C0611a extends BroadcastReceiver {
            public final /* synthetic */ s7b a;

            public C0611a(s7b s7bVar) {
                this.a = s7bVar;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                this.a.onNext(Boolean.valueOf(q39.this.b.isLocationProviderOk()));
            }
        }

        public class b implements io1 {
            public final /* synthetic */ BroadcastReceiver a;

            public b(BroadcastReceiver broadcastReceiver) {
                this.a = broadcastReceiver;
            }

            @Override // defpackage.io1
            public void cancel() {
                q39.this.a.unregisterReceiver(this.a);
            }
        }

        public a() {
        }

        @Override // defpackage.jbb
        public void subscribe(s7b<Boolean> s7bVar) {
            boolean zIsLocationProviderOk = q39.this.b.isLocationProviderOk();
            C0611a c0611a = new C0611a(s7bVar);
            s7bVar.onNext(Boolean.valueOf(zIsLocationProviderOk));
            q39.this.a.registerReceiver(c0611a, new IntentFilter("android.location.MODE_CHANGED"));
            s7bVar.setCancellable(new b(c0611a));
        }
    }

    @jp7
    public q39(Context context, t39 t39Var) {
        this.a = context;
        this.b = t39Var;
    }

    public c4b<Boolean> get() {
        return c4b.create(new a()).distinctUntilChanged().subscribeOn(u6e.trampoline()).unsubscribeOn(u6e.trampoline());
    }
}
