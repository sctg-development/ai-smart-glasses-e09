package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public abstract class kc1<T> extends hu2<T> {
    public static final String h = u59.tagWithPrefix("BrdcstRcvrCnstrntTrckr");
    public final BroadcastReceiver g;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                kc1.this.onBroadcastReceive(context, intent);
            }
        }
    }

    public kc1(@kya Context context, @kya pyf taskExecutor) {
        super(context, taskExecutor);
        this.g = new a();
    }

    public abstract IntentFilter getIntentFilter();

    public abstract void onBroadcastReceive(Context context, @kya Intent intent);

    @Override // defpackage.hu2
    public void startTracking() {
        u59.get().debug(h, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.b.registerReceiver(this.g, getIntentFilter());
    }

    @Override // defpackage.hu2
    public void stopTracking() {
        u59.get().debug(h, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.b.unregisterReceiver(this.g);
    }
}
