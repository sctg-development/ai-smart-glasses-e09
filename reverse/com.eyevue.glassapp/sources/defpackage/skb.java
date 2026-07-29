package defpackage;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.n;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nOnBackPressedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBackPressedDispatcher.kt\nandroidx/activity/OnBackPressedDispatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,430:1\n1747#2,3:431\n533#2,6:434\n533#2,6:440\n533#2,6:446\n533#2,6:452\n*S KotlinDebug\n*F\n+ 1 OnBackPressedDispatcher.kt\nandroidx/activity/OnBackPressedDispatcher\n*L\n114#1:431,3\n233#1:434,6\n251#1:440,6\n271#1:446,6\n290#1:452,6\n*E\n"})
public final class skb {

    @k1b
    public final Runnable a;

    @k1b
    public final uu2<Boolean> b;

    @dza
    public final a60<rkb> c;

    @k1b
    public rkb d;

    @k1b
    public OnBackInvokedCallback e;

    @k1b
    public OnBackInvokedDispatcher f;
    public boolean g;
    public boolean h;

    public static final class a extends ah8 implements gm6<tl0, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(tl0 tl0Var) {
            invoke2(tl0Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza tl0 tl0Var) {
            t08.checkNotNullParameter(tl0Var, "backEvent");
            skb.this.onBackStarted(tl0Var);
        }
    }

    public static final class b extends ah8 implements gm6<tl0, u1h> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(tl0 tl0Var) {
            invoke2(tl0Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza tl0 tl0Var) {
            t08.checkNotNullParameter(tl0Var, "backEvent");
            skb.this.onBackProgressed(tl0Var);
        }
    }

    public static final class c extends ah8 implements dm6<u1h> {
        public c() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            skb.this.onBackPressed();
        }
    }

    public static final class d extends ah8 implements dm6<u1h> {
        public d() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            skb.this.onBackCancelled();
        }
    }

    public static final class e extends ah8 implements dm6<u1h> {
        public e() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            skb.this.onBackPressed();
        }
    }

    @smd(33)
    public static final class f {

        @dza
        public static final f a = new f();

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void createOnBackInvokedCallback$lambda$0(dm6 dm6Var) {
            t08.checkNotNullParameter(dm6Var, "$onBackInvoked");
            dm6Var.invoke();
        }

        @la4
        @dza
        public final OnBackInvokedCallback createOnBackInvokedCallback(@dza final dm6<u1h> dm6Var) {
            t08.checkNotNullParameter(dm6Var, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: tkb
                public final void onBackInvoked() {
                    skb.f.createOnBackInvokedCallback$lambda$0(dm6Var);
                }
            };
        }

        @la4
        public final void registerOnBackInvokedCallback(@dza Object obj, int i, @dza Object obj2) {
            t08.checkNotNullParameter(obj, "dispatcher");
            t08.checkNotNullParameter(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
        }

        @la4
        public final void unregisterOnBackInvokedCallback(@dza Object obj, @dza Object obj2) {
            t08.checkNotNullParameter(obj, "dispatcher");
            t08.checkNotNullParameter(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    @smd(34)
    public static final class g {

        @dza
        public static final g a = new g();

        public static final class a implements OnBackAnimationCallback {
            public final /* synthetic */ gm6<tl0, u1h> a;
            public final /* synthetic */ gm6<tl0, u1h> b;
            public final /* synthetic */ dm6<u1h> c;
            public final /* synthetic */ dm6<u1h> d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(gm6<? super tl0, u1h> gm6Var, gm6<? super tl0, u1h> gm6Var2, dm6<u1h> dm6Var, dm6<u1h> dm6Var2) {
                this.a = gm6Var;
                this.b = gm6Var2;
                this.c = dm6Var;
                this.d = dm6Var2;
            }

            public void onBackCancelled() {
                this.d.invoke();
            }

            public void onBackInvoked() {
                this.c.invoke();
            }

            public void onBackProgressed(@dza BackEvent backEvent) {
                t08.checkNotNullParameter(backEvent, "backEvent");
                this.b.invoke(new tl0(backEvent));
            }

            public void onBackStarted(@dza BackEvent backEvent) {
                t08.checkNotNullParameter(backEvent, "backEvent");
                this.a.invoke(new tl0(backEvent));
            }
        }

        private g() {
        }

        @la4
        @dza
        public final OnBackInvokedCallback createOnBackAnimationCallback(@dza gm6<? super tl0, u1h> gm6Var, @dza gm6<? super tl0, u1h> gm6Var2, @dza dm6<u1h> dm6Var, @dza dm6<u1h> dm6Var2) {
            t08.checkNotNullParameter(gm6Var, "onBackStarted");
            t08.checkNotNullParameter(gm6Var2, "onBackProgressed");
            t08.checkNotNullParameter(dm6Var, "onBackInvoked");
            t08.checkNotNullParameter(dm6Var2, "onBackCancelled");
            return new a(gm6Var, gm6Var2, dm6Var, dm6Var2);
        }
    }

    public final class h implements n, jo1 {

        @dza
        public final androidx.lifecycle.j a;

        @dza
        public final rkb b;

        @k1b
        public jo1 c;
        public final /* synthetic */ skb d;

        public h(@dza skb skbVar, @dza androidx.lifecycle.j jVar, rkb rkbVar) {
            t08.checkNotNullParameter(jVar, "lifecycle");
            t08.checkNotNullParameter(rkbVar, "onBackPressedCallback");
            this.d = skbVar;
            this.a = jVar;
            this.b = rkbVar;
            jVar.addObserver(this);
        }

        @Override // defpackage.jo1
        public void cancel() {
            this.a.removeObserver(this);
            this.b.removeCancellable(this);
            jo1 jo1Var = this.c;
            if (jo1Var != null) {
                jo1Var.cancel();
            }
            this.c = null;
        }

        @Override // androidx.lifecycle.n
        public void onStateChanged(@dza js8 js8Var, @dza androidx.lifecycle.j.a aVar) {
            t08.checkNotNullParameter(js8Var, "source");
            t08.checkNotNullParameter(aVar, "event");
            if (aVar == androidx.lifecycle.j.a.ON_START) {
                this.c = this.d.addCancellableCallback$activity_release(this.b);
                return;
            }
            if (aVar != androidx.lifecycle.j.a.ON_STOP) {
                if (aVar == androidx.lifecycle.j.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                jo1 jo1Var = this.c;
                if (jo1Var != null) {
                    jo1Var.cancel();
                }
            }
        }
    }

    public final class i implements jo1 {

        @dza
        public final rkb a;
        public final /* synthetic */ skb b;

        public i(@dza skb skbVar, rkb rkbVar) {
            t08.checkNotNullParameter(rkbVar, "onBackPressedCallback");
            this.b = skbVar;
            this.a = rkbVar;
        }

        @Override // defpackage.jo1
        public void cancel() {
            this.b.c.remove(this.a);
            if (t08.areEqual(this.b.d, this.a)) {
                this.a.handleOnBackCancelled();
                this.b.d = null;
            }
            this.a.removeCancellable(this);
            dm6<u1h> enabledChangedCallback$activity_release = this.a.getEnabledChangedCallback$activity_release();
            if (enabledChangedCallback$activity_release != null) {
                enabledChangedCallback$activity_release.invoke();
            }
            this.a.setEnabledChangedCallback$activity_release(null);
        }
    }

    public /* synthetic */ class j extends eo6 implements dm6<u1h> {
        public j(Object obj) {
            super(0, obj, skb.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((skb) this.receiver).updateEnabledCallbacks();
        }
    }

    public /* synthetic */ class k extends eo6 implements dm6<u1h> {
        public k(Object obj) {
            super(0, obj, skb.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((skb) this.receiver).updateEnabledCallbacks();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    public skb() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @be9
    public final void onBackCancelled() {
        rkb rkbVarPrevious;
        a60<rkb> a60Var = this.c;
        ListIterator<rkb> listIterator = a60Var.listIterator(a60Var.size());
        do {
            if (!listIterator.hasPrevious()) {
                rkbVarPrevious = null;
                break;
            }
            rkbVarPrevious = listIterator.previous();
        } while (!rkbVarPrevious.isEnabled());
        rkb rkbVar = rkbVarPrevious;
        this.d = null;
        if (rkbVar != null) {
            rkbVar.handleOnBackCancelled();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @be9
    public final void onBackProgressed(tl0 tl0Var) {
        rkb rkbVarPrevious;
        a60<rkb> a60Var = this.c;
        ListIterator<rkb> listIterator = a60Var.listIterator(a60Var.size());
        do {
            if (!listIterator.hasPrevious()) {
                rkbVarPrevious = null;
                break;
            }
            rkbVarPrevious = listIterator.previous();
        } while (!rkbVarPrevious.isEnabled());
        rkb rkbVar = rkbVarPrevious;
        if (rkbVar != null) {
            rkbVar.handleOnBackProgressed(tl0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @be9
    public final void onBackStarted(tl0 tl0Var) {
        rkb rkbVarPrevious;
        a60<rkb> a60Var = this.c;
        ListIterator<rkb> listIterator = a60Var.listIterator(a60Var.size());
        do {
            if (!listIterator.hasPrevious()) {
                rkbVarPrevious = null;
                break;
            }
            rkbVarPrevious = listIterator.previous();
        } while (!rkbVarPrevious.isEnabled());
        rkb rkbVar = rkbVarPrevious;
        this.d = rkbVar;
        if (rkbVar != null) {
            rkbVar.handleOnBackStarted(tl0Var);
        }
    }

    @smd(33)
    private final void updateBackInvokedCallbackState(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f;
        OnBackInvokedCallback onBackInvokedCallback = this.e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z && !this.g) {
            f.a.registerOnBackInvokedCallback(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.g = true;
        } else {
            if (z || !this.g) {
                return;
            }
            f.a.unregisterOnBackInvokedCallback(onBackInvokedDispatcher, onBackInvokedCallback);
            this.g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateEnabledCallbacks() {
        boolean z = this.h;
        a60<rkb> a60Var = this.c;
        boolean z2 = false;
        if (a60Var == null || !a60Var.isEmpty()) {
            Iterator<rkb> it = a60Var.iterator();
            while (it.hasNext()) {
                if (it.next().isEnabled()) {
                    z2 = true;
                    break;
                }
            }
        }
        this.h = z2;
        if (z2 != z) {
            uu2<Boolean> uu2Var = this.b;
            if (uu2Var != null) {
                uu2Var.accept(Boolean.valueOf(z2));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                updateBackInvokedCallbackState(z2);
            }
        }
    }

    @be9
    public final void addCallback(@dza rkb rkbVar) {
        t08.checkNotNullParameter(rkbVar, "onBackPressedCallback");
        addCancellableCallback$activity_release(rkbVar);
    }

    @be9
    @dza
    public final jo1 addCancellableCallback$activity_release(@dza rkb rkbVar) {
        t08.checkNotNullParameter(rkbVar, "onBackPressedCallback");
        this.c.add(rkbVar);
        i iVar = new i(this, rkbVar);
        rkbVar.addCancellable(iVar);
        updateEnabledCallbacks();
        rkbVar.setEnabledChangedCallback$activity_release(new k(this));
        return iVar;
    }

    @be9
    @mkh
    public final void dispatchOnBackCancelled() {
        onBackCancelled();
    }

    @be9
    @mkh
    public final void dispatchOnBackProgressed(@dza tl0 tl0Var) {
        t08.checkNotNullParameter(tl0Var, "backEvent");
        onBackProgressed(tl0Var);
    }

    @be9
    @mkh
    public final void dispatchOnBackStarted(@dza tl0 tl0Var) {
        t08.checkNotNullParameter(tl0Var, "backEvent");
        onBackStarted(tl0Var);
    }

    @be9
    public final boolean hasEnabledCallbacks() {
        return this.h;
    }

    @be9
    public final void onBackPressed() {
        rkb rkbVarPrevious;
        a60<rkb> a60Var = this.c;
        ListIterator<rkb> listIterator = a60Var.listIterator(a60Var.size());
        do {
            if (!listIterator.hasPrevious()) {
                rkbVarPrevious = null;
                break;
            }
            rkbVarPrevious = listIterator.previous();
        } while (!rkbVarPrevious.isEnabled());
        rkb rkbVar = rkbVarPrevious;
        this.d = null;
        if (rkbVar != null) {
            rkbVar.handleOnBackPressed();
            return;
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    @smd(33)
    public final void setOnBackInvokedDispatcher(@dza OnBackInvokedDispatcher onBackInvokedDispatcher) {
        t08.checkNotNullParameter(onBackInvokedDispatcher, "invoker");
        this.f = onBackInvokedDispatcher;
        updateBackInvokedCallbackState(this.h);
    }

    public skb(@k1b Runnable runnable, @k1b uu2<Boolean> uu2Var) {
        this.a = runnable;
        this.b = uu2Var;
        this.c = new a60<>();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            this.e = i2 >= 34 ? g.a.createOnBackAnimationCallback(new a(), new b(), new c(), new d()) : f.a.createOnBackInvokedCallback(new e());
        }
    }

    @be9
    public final void addCallback(@dza js8 js8Var, @dza rkb rkbVar) {
        t08.checkNotNullParameter(js8Var, "owner");
        t08.checkNotNullParameter(rkbVar, "onBackPressedCallback");
        androidx.lifecycle.j lifecycle = js8Var.getLifecycle();
        if (lifecycle.getCurrentState() == androidx.lifecycle.j.b.DESTROYED) {
            return;
        }
        rkbVar.addCancellable(new h(this, lifecycle, rkbVar));
        updateEnabledCallbacks();
        rkbVar.setEnabledChangedCallback$activity_release(new j(this));
    }

    public /* synthetic */ skb(Runnable runnable, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? null : runnable);
    }

    @gb8
    public skb(@k1b Runnable runnable) {
        this(runnable, null);
    }
}
