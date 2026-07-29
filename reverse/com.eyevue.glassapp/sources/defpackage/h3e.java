package defpackage;

import android.os.Bundle;
import androidx.lifecycle.a0;
import androidx.lifecycle.x;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nSavedStateHandleSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandlesProvider\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n215#2,2:227\n1#3:229\n*S KotlinDebug\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandlesProvider\n*L\n147#1:227,2\n*E\n"})
public final class h3e implements k3e.c {

    @dza
    public final k3e a;
    public boolean b;

    @k1b
    public Bundle c;

    @dza
    public final kk8 d;

    public static final class a extends ah8 implements dm6<i3e> {
        public final /* synthetic */ uhh a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(uhh uhhVar) {
            super(0);
            this.a = uhhVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final i3e invoke() {
            return a0.getSavedStateHandlesVM(this.a);
        }
    }

    public h3e(@dza k3e k3eVar, @dza uhh uhhVar) {
        t08.checkNotNullParameter(k3eVar, "savedStateRegistry");
        t08.checkNotNullParameter(uhhVar, "viewModelStoreOwner");
        this.a = k3eVar;
        this.d = mm8.lazy(new a(uhhVar));
    }

    private final i3e getViewModel() {
        return (i3e) this.d.getValue();
    }

    @k1b
    public final Bundle consumeRestoredStateForKey(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        performRestore();
        Bundle bundle = this.c;
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.c;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.c = null;
        }
        return bundle2;
    }

    public final void performRestore() {
        if (this.b) {
            return;
        }
        Bundle bundleConsumeRestoredStateForKey = this.a.consumeRestoredStateForKey(a0.b);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleConsumeRestoredStateForKey != null) {
            bundle.putAll(bundleConsumeRestoredStateForKey);
        }
        this.c = bundle;
        this.b = true;
        getViewModel();
    }

    @Override // k3e.c
    @dza
    public Bundle saveState() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry<String, x> entry : getViewModel().getHandles().entrySet()) {
            String key = entry.getKey();
            Bundle bundleSaveState = entry.getValue().savedStateProvider().saveState();
            if (!t08.areEqual(bundleSaveState, Bundle.EMPTY)) {
                bundle.putBundle(key, bundleSaveState);
            }
        }
        this.b = false;
        return bundle;
    }
}
