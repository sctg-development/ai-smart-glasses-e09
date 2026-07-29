package androidx.lifecycle;

import androidx.lifecycle.j;
import androidx.lifecycle.k;
import defpackage.be9;
import defpackage.dza;
import defpackage.js8;
import defpackage.p9f;
import defpackage.s68;
import defpackage.t08;
import defpackage.x74;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
@be9
@p9f({"SMAP\nLifecycleController.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleController.jvm.kt\nandroidx/lifecycle/LifecycleController\n*L\n1#1,71:1\n57#1,3:72\n57#1,3:75\n*S KotlinDebug\n*F\n+ 1 LifecycleController.jvm.kt\nandroidx/lifecycle/LifecycleController\n*L\n49#1:72,3\n36#1:75,3\n*E\n"})
public final class k {

    @dza
    public final j a;

    @dza
    public final j.b b;

    @dza
    public final x74 c;

    @dza
    public final n d;

    public k(@dza j jVar, @dza j.b bVar, @dza x74 x74Var, @dza final s68 s68Var) {
        t08.checkNotNullParameter(jVar, "lifecycle");
        t08.checkNotNullParameter(bVar, "minState");
        t08.checkNotNullParameter(x74Var, "dispatchQueue");
        t08.checkNotNullParameter(s68Var, "parentJob");
        this.a = jVar;
        this.b = bVar;
        this.c = x74Var;
        n nVar = new n() { // from class: yr8
            @Override // androidx.lifecycle.n
            public final void onStateChanged(js8 js8Var, j.a aVar) {
                k.observer$lambda$0(this.a, s68Var, js8Var, aVar);
            }
        };
        this.d = nVar;
        if (jVar.getCurrentState() != j.b.DESTROYED) {
            jVar.addObserver(nVar);
        } else {
            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
            finish();
        }
    }

    private final void handleDestroy(s68 s68Var) {
        s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$0(k kVar, s68 s68Var, js8 js8Var, j.a aVar) {
        t08.checkNotNullParameter(kVar, "this$0");
        t08.checkNotNullParameter(s68Var, "$parentJob");
        t08.checkNotNullParameter(js8Var, "source");
        t08.checkNotNullParameter(aVar, "<anonymous parameter 1>");
        if (js8Var.getLifecycle().getCurrentState() == j.b.DESTROYED) {
            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
            kVar.finish();
        } else if (js8Var.getLifecycle().getCurrentState().compareTo(kVar.b) < 0) {
            kVar.c.pause();
        } else {
            kVar.c.resume();
        }
    }

    @be9
    public final void finish() {
        this.a.removeObserver(this.d);
        this.c.finish();
    }
}
