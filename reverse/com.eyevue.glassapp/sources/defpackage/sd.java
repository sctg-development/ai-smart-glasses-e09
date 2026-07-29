package defpackage;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;

/* JADX INFO: loaded from: classes.dex */
public final class sd {

    @p9f({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$1\n*L\n1#1,90:1\n*E\n"})
    public static final class a extends ah8 implements dm6<thh> {
        public final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ComponentActivity componentActivity) {
            super(0);
            this.a = componentActivity;
        }

        @Override // defpackage.dm6
        @dza
        public final thh invoke() {
            return this.a.getViewModelStore();
        }
    }

    @p9f({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$2\n*L\n1#1,90:1\n*E\n"})
    public static final class b extends ah8 implements dm6<e63> {
        public final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ComponentActivity componentActivity) {
            super(0);
            this.a = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final e63 invoke() {
            return this.a.getDefaultViewModelCreationExtras();
        }
    }

    @p9f({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$3\n*L\n1#1,90:1\n*E\n"})
    public static final class c extends ah8 implements dm6<thh> {
        public final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ComponentActivity componentActivity) {
            super(0);
            this.a = componentActivity;
        }

        @Override // defpackage.dm6
        @dza
        public final thh invoke() {
            return this.a.getViewModelStore();
        }
    }

    @p9f({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$4\n*L\n1#1,90:1\n*E\n"})
    public static final class d extends ah8 implements dm6<e63> {
        public final /* synthetic */ dm6<e63> a;
        public final /* synthetic */ ComponentActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(dm6<? extends e63> dm6Var, ComponentActivity componentActivity) {
            super(0);
            this.a = dm6Var;
            this.b = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final e63 invoke() {
            e63 e63VarInvoke;
            dm6<e63> dm6Var = this.a;
            return (dm6Var == null || (e63VarInvoke = dm6Var.invoke()) == null) ? this.b.getDefaultViewModelCreationExtras() : e63VarInvoke;
        }
    }

    @p9f({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$1\n*L\n1#1,90:1\n*E\n"})
    public static final class e extends ah8 implements dm6<f0.c> {
        public final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ComponentActivity componentActivity) {
            super(0);
            this.a = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final f0.c invoke() {
            return this.a.getDefaultViewModelProviderFactory();
        }
    }

    @p9f({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$2\n*L\n1#1,90:1\n*E\n"})
    public static final class f extends ah8 implements dm6<f0.c> {
        public final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ComponentActivity componentActivity) {
            super(0);
            this.a = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final f0.c invoke() {
            return this.a.getDefaultViewModelProviderFactory();
        }
    }

    @be9
    @qz3(level = uz3.HIDDEN, message = "Superseded by viewModels that takes a CreationExtras")
    public static final /* synthetic */ <VM extends jhh> kk8<VM> viewModels(ComponentActivity componentActivity, dm6<? extends f0.c> dm6Var) {
        if (dm6Var == null) {
            dm6Var = new e(componentActivity);
        }
        t08.reifiedOperationMarker(4, "VM");
        return new e0(sdd.getOrCreateKotlinClass(jhh.class), new a(componentActivity), dm6Var, new b(componentActivity));
    }

    public static /* synthetic */ kk8 viewModels$default(ComponentActivity componentActivity, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            dm6Var = null;
        }
        if (dm6Var == null) {
            dm6Var = new e(componentActivity);
        }
        t08.reifiedOperationMarker(4, "VM");
        return new e0(sdd.getOrCreateKotlinClass(jhh.class), new a(componentActivity), dm6Var, new b(componentActivity));
    }

    @be9
    public static final /* synthetic */ <VM extends jhh> kk8<VM> viewModels(ComponentActivity componentActivity, dm6<? extends e63> dm6Var, dm6<? extends f0.c> dm6Var2) {
        if (dm6Var2 == null) {
            dm6Var2 = new f(componentActivity);
        }
        t08.reifiedOperationMarker(4, "VM");
        return new e0(sdd.getOrCreateKotlinClass(jhh.class), new c(componentActivity), dm6Var2, new d(dm6Var, componentActivity));
    }

    public static /* synthetic */ kk8 viewModels$default(ComponentActivity componentActivity, dm6 dm6Var, dm6 dm6Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            dm6Var = null;
        }
        if ((i & 2) != 0) {
            dm6Var2 = null;
        }
        if (dm6Var2 == null) {
            dm6Var2 = new f(componentActivity);
        }
        t08.reifiedOperationMarker(4, "VM");
        return new e0(sdd.getOrCreateKotlinClass(jhh.class), new c(componentActivity), dm6Var2, new d(dm6Var, componentActivity));
    }
}
