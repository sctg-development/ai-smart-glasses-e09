package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class vn {
    public final aw3<qn> a;
    public volatile wn b;
    public volatile jb1 c;

    @k07("this")
    public final List<ib1> d;

    public vn(aw3<qn> aw3Var) {
        this(aw3Var, new z64(), new zzg());
    }

    private void init() {
        this.a.whenAvailable(new aw3.a() { // from class: un
            @Override // aw3.a
            public final void handle(zzc zzcVar) {
                this.a.lambda$init$2(zzcVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAnalyticsEventLogger$1(String str, Bundle bundle) {
        this.b.logEvent(str, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDeferredBreadcrumbSource$0(ib1 ib1Var) {
        synchronized (this) {
            try {
                if (this.c instanceof z64) {
                    this.d.add(ib1Var);
                }
                this.c.registerBreadcrumbHandler(ib1Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$2(zzc zzcVar) {
        w59.getLogger().d("AnalyticsConnector now available.");
        qn qnVar = (qn) zzcVar.get();
        q33 q33Var = new q33(qnVar);
        p23 p23Var = new p23();
        if (subscribeToAnalyticsEvents(qnVar, p23Var) == null) {
            w59.getLogger().w("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        w59.getLogger().d("Registered Firebase Analytics listener.");
        hb1 hb1Var = new hb1();
        b51 b51Var = new b51(q33Var, 500, TimeUnit.MILLISECONDS);
        synchronized (this) {
            try {
                Iterator<ib1> it = this.d.iterator();
                while (it.hasNext()) {
                    hb1Var.registerBreadcrumbHandler(it.next());
                }
                p23Var.setBreadcrumbEventReceiver(hb1Var);
                p23Var.setCrashlyticsOriginEventReceiver(b51Var);
                this.c = hb1Var;
                this.b = b51Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @cw3
    private static qn.a subscribeToAnalyticsEvents(@kya qn qnVar, @kya p23 p23Var) {
        qn.a aVarRegisterAnalyticsConnectorListener = qnVar.registerAnalyticsConnectorListener("clx", p23Var);
        if (aVarRegisterAnalyticsConnectorListener == null) {
            w59.getLogger().d("Could not register AnalyticsConnectorListener with Crashlytics origin.");
            aVarRegisterAnalyticsConnectorListener = qnVar.registerAnalyticsConnectorListener("crash", p23Var);
            if (aVarRegisterAnalyticsConnectorListener != null) {
                w59.getLogger().w("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
            }
        }
        return aVarRegisterAnalyticsConnectorListener;
    }

    public wn getAnalyticsEventLogger() {
        return new wn() { // from class: tn
            @Override // defpackage.wn
            public final void logEvent(String str, Bundle bundle) {
                this.a.lambda$getAnalyticsEventLogger$1(str, bundle);
            }
        };
    }

    public jb1 getDeferredBreadcrumbSource() {
        return new jb1() { // from class: sn
            @Override // defpackage.jb1
            public final void registerBreadcrumbHandler(ib1 ib1Var) {
                this.a.lambda$getDeferredBreadcrumbSource$0(ib1Var);
            }
        };
    }

    public vn(aw3<qn> aw3Var, @kya jb1 jb1Var, @kya wn wnVar) {
        this.a = aw3Var;
        this.c = jb1Var;
        this.d = new ArrayList();
        this.b = wnVar;
        init();
    }
}
