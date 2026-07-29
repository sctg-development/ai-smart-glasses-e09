package androidx.mediarouter.media;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Handler;
import androidx.mediarouter.media.d;
import defpackage.kya;
import defpackage.ot;
import defpackage.smd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes3.dex */
public final class n {
    public final Context a;
    public final c b;
    public final PackageManager d;
    public boolean f;
    public final ArrayList<m> e = new ArrayList<>();
    public final BroadcastReceiver g = new a();
    public final Runnable h = new b();
    public final Handler c = new Handler();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            n.this.e();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.e();
        }
    }

    public interface c {
        void addProvider(d dVar);

        void releaseProviderController(@kya m mVar, @kya d.e eVar);

        void removeProvider(d dVar);
    }

    public n(Context context, c cVar) {
        this.a = context;
        this.b = cVar;
        this.d = context.getPackageManager();
    }

    public static boolean d(List<ServiceInfo> list, ServiceInfo serviceInfo) {
        if (serviceInfo != null && list != null && !list.isEmpty()) {
            for (ServiceInfo serviceInfo2 : list) {
                if (serviceInfo.packageName.equals(serviceInfo2.packageName) && serviceInfo.name.equals(serviceInfo2.name)) {
                    return true;
                }
            }
        }
        return false;
    }

    private int findProvider(String str, String str2) {
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            if (this.e.get(i).hasComponentName(str, str2)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scanPackages$0(m mVar, d.e eVar) {
        this.b.releaseProviderController(mVar, eVar);
    }

    @kya
    @smd(30)
    public List<ServiceInfo> c() {
        return (List) this.d.queryIntentServices(new Intent(androidx.mediarouter.media.b.C), 0).stream().map(new Function() { // from class: zed
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ResolveInfo) obj).serviceInfo;
            }
        }).collect(Collectors.toList());
    }

    public void e() {
        int i;
        if (this.f) {
            List<ServiceInfo> arrayList = new ArrayList<>();
            if (Build.VERSION.SDK_INT >= 30) {
                arrayList = c();
            }
            int i2 = 0;
            Iterator<ResolveInfo> it = this.d.queryIntentServices(new Intent("android.media.MediaRouteProviderService"), 0).iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = it.next().serviceInfo;
                if (serviceInfo != null && (!g.isMediaTransferEnabled() || !d(arrayList, serviceInfo))) {
                    int iFindProvider = findProvider(serviceInfo.packageName, serviceInfo.name);
                    if (iFindProvider < 0) {
                        final m mVar = new m(this.a, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        mVar.setControllerCallback(new m.b() { // from class: afd
                            @Override // androidx.mediarouter.media.m.b
                            public final void onControllerReleasedByProvider(d.e eVar) {
                                this.a.lambda$scanPackages$0(mVar, eVar);
                            }
                        });
                        mVar.start();
                        i = i2 + 1;
                        this.e.add(i2, mVar);
                        this.b.addProvider(mVar);
                    } else if (iFindProvider >= i2) {
                        m mVar2 = this.e.get(iFindProvider);
                        mVar2.start();
                        mVar2.rebindIfDisconnected();
                        i = i2 + 1;
                        Collections.swap(this.e, iFindProvider, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < this.e.size()) {
                for (int size = this.e.size() - 1; size >= i2; size--) {
                    m mVar3 = this.e.get(size);
                    this.b.removeProvider(mVar3);
                    this.e.remove(mVar3);
                    mVar3.setControllerCallback(null);
                    mVar3.stop();
                }
            }
        }
    }

    public void start() {
        if (this.f) {
            return;
        }
        this.f = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
        intentFilter.addDataScheme(ot.l);
        this.a.registerReceiver(this.g, intentFilter, null, this.c);
        this.c.post(this.h);
    }

    public void stop() {
        if (this.f) {
            this.f = false;
            this.a.unregisterReceiver(this.g);
            this.c.removeCallbacks(this.h);
            for (int size = this.e.size() - 1; size >= 0; size--) {
                this.e.get(size).stop();
            }
        }
    }
}
