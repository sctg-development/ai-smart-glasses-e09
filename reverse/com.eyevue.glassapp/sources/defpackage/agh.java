package defpackage;

import androidx.compose.ui.platform.AbstractComposeView;
import androidx.lifecycle.j;
import androidx.lifecycle.n;

/* JADX INFO: loaded from: classes.dex */
public final class agh {

    public static final class a extends ah8 implements dm6<u1h> {
        public final /* synthetic */ j a;
        public final /* synthetic */ n b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(j jVar, n nVar) {
            super(0);
            this.a = jVar;
            this.b = nVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.removeObserver(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dm6<u1h> installForLifecycle(final AbstractComposeView abstractComposeView, j jVar) {
        if (jVar.getCurrentState().compareTo(j.b.DESTROYED) > 0) {
            n nVar = new n() { // from class: zfh
                @Override // androidx.lifecycle.n
                public final void onStateChanged(js8 js8Var, j.a aVar) {
                    agh.installForLifecycle$lambda$1(abstractComposeView, js8Var, aVar);
                }
            };
            jVar.addObserver(nVar);
            return new a(jVar, nVar);
        }
        throw new IllegalStateException(("Cannot configure " + abstractComposeView + " to disposeComposition at Lifecycle ON_DESTROY: " + jVar + "is already destroyed").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installForLifecycle$lambda$1(AbstractComposeView abstractComposeView, js8 js8Var, j.a aVar) {
        if (aVar == j.a.ON_DESTROY) {
            abstractComposeView.disposeComposition();
        }
    }
}
