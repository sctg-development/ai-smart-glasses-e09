package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.ui.R;
import androidx.lifecycle.j;
import androidx.lifecycle.n;
import defpackage.ah8;
import defpackage.dp4;
import defpackage.dza;
import defpackage.eo2;
import defpackage.fo2;
import defpackage.gm6;
import defpackage.in2;
import defpackage.jm2;
import defpackage.js8;
import defpackage.k1b;
import defpackage.kl2;
import defpackage.kug;
import defpackage.ln2;
import defpackage.ls7;
import defpackage.opd;
import defpackage.p9f;
import defpackage.qm2;
import defpackage.r13;
import defpackage.rk2;
import defpackage.si3;
import defpackage.sk2;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.vn2;
import defpackage.w08;
import defpackage.wk2;
import defpackage.wm6;
import defpackage.yrf;
import defpackage.yzc;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class f implements in2, n, fo2 {

    @dza
    public final AndroidComposeView a;

    @dza
    public final in2 b;
    public boolean c;

    @k1b
    public j d;

    @dza
    public wm6<? super jm2, ? super Integer, u1h> e = kl2.a.m2918getLambda1$ui_release();

    public static final class a extends ah8 implements gm6<AndroidComposeView.b, u1h> {
        public final /* synthetic */ wm6<jm2, Integer, u1h> b;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.f$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nWrapper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Wrapper.android.kt\nandroidx/compose/ui/platform/WrappedComposition$setContent$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,193:1\n1223#2,6:194\n1223#2,6:200\n*S KotlinDebug\n*F\n+ 1 Wrapper.android.kt\nandroidx/compose/ui/platform/WrappedComposition$setContent$1$1\n*L\n147#1:194,6\n150#1:200,6\n*E\n"})
        public static final class C0115a extends ah8 implements wm6<jm2, Integer, u1h> {
            public final /* synthetic */ f a;
            public final /* synthetic */ wm6<jm2, Integer, u1h> b;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.f$a$a$a, reason: collision with other inner class name */
            @si3(c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1$1", f = "Wrapper.android.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0116a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ f b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0116a(f fVar, uy2<? super C0116a> uy2Var) {
                    super(2, uy2Var);
                    this.b = fVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new C0116a(this.b, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((C0116a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        AndroidComposeView owner = this.b.getOwner();
                        this.a = 1;
                        if (owner.boundsUpdatesAccessibilityEventLoop(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return u1h.a;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.f$a$a$b */
            @si3(c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$2$1", f = "Wrapper.android.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
            public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ f b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(f fVar, uy2<? super b> uy2Var) {
                    super(2, uy2Var);
                    this.b = fVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new b(this.b, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        AndroidComposeView owner = this.b.getOwner();
                        this.a = 1;
                        if (owner.boundsUpdatesContentCaptureEventLoop(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return u1h.a;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.f$a$a$c */
            public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
                public final /* synthetic */ f a;
                public final /* synthetic */ wm6<jm2, Integer, u1h> b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public c(f fVar, wm6<? super jm2, ? super Integer, u1h> wm6Var) {
                    super(2);
                    this.a = fVar;
                    this.b = wm6Var;
                }

                @Override // defpackage.wm6
                public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
                    invoke(jm2Var, num.intValue());
                    return u1h.a;
                }

                @rk2
                public final void invoke(@k1b jm2 jm2Var, int i) {
                    if ((i & 3) == 2 && jm2Var.getSkipping()) {
                        jm2Var.skipToGroupEnd();
                        return;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1193460702, i, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous>.<anonymous> (Wrapper.android.kt:154)");
                    }
                    AndroidCompositionLocals_androidKt.ProvideAndroidCompositionLocals(this.a.getOwner(), this.b, jm2Var, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0115a(f fVar, wm6<? super jm2, ? super Integer, u1h> wm6Var) {
                super(2);
                this.a = fVar;
                this.b = wm6Var;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
                invoke(jm2Var, num.intValue());
                return u1h.a;
            }

            @rk2
            public final void invoke(@k1b jm2 jm2Var, int i) {
                if ((i & 3) == 2 && jm2Var.getSkipping()) {
                    jm2Var.skipToGroupEnd();
                    return;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-2000640158, i, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous> (Wrapper.android.kt:134)");
                }
                Object tag = this.a.getOwner().getTag(R.id.inspection_slot_table_set);
                Set<ln2> set = kug.isMutableSet(tag) ? (Set) tag : null;
                if (set == null) {
                    Object parent = this.a.getOwner().getParent();
                    View view = parent instanceof View ? (View) parent : null;
                    Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                    set = kug.isMutableSet(tag2) ? (Set) tag2 : null;
                }
                if (set != null) {
                    set.add(jm2Var.getCompositionData());
                    jm2Var.collectParameterInformation();
                }
                AndroidComposeView owner = this.a.getOwner();
                boolean zChangedInstance = jm2Var.changedInstance(this.a);
                f fVar = this.a;
                Object objRememberedValue = jm2Var.rememberedValue();
                if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                    objRememberedValue = new C0116a(fVar, null);
                    jm2Var.updateRememberedValue(objRememberedValue);
                }
                dp4.LaunchedEffect(owner, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue, jm2Var, 0);
                AndroidComposeView owner2 = this.a.getOwner();
                boolean zChangedInstance2 = jm2Var.changedInstance(this.a);
                f fVar2 = this.a;
                Object objRememberedValue2 = jm2Var.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == jm2.a.getEmpty()) {
                    objRememberedValue2 = new b(fVar2, null);
                    jm2Var.updateRememberedValue(objRememberedValue2);
                }
                dp4.LaunchedEffect(owner2, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2Var, 0);
                vn2.CompositionLocalProvider(ls7.getLocalInspectionTables().provides(set), wk2.rememberComposableLambda(-1193460702, true, new c(this.a, this.b), jm2Var, 54), jm2Var, yzc.i | 48);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super jm2, ? super Integer, u1h> wm6Var) {
            super(1);
            this.b = wm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(AndroidComposeView.b bVar) {
            invoke2(bVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza AndroidComposeView.b bVar) {
            if (f.this.c) {
                return;
            }
            j lifecycle = bVar.getLifecycleOwner().getLifecycle();
            f.this.e = this.b;
            if (f.this.d == null) {
                f.this.d = lifecycle;
                lifecycle.addObserver(f.this);
            } else if (lifecycle.getCurrentState().isAtLeast(j.b.CREATED)) {
                f.this.getOriginal().setContent(wk2.composableLambdaInstance(-2000640158, true, new C0115a(f.this, this.b)));
            }
        }
    }

    public f(@dza AndroidComposeView androidComposeView, @dza in2 in2Var) {
        this.a = androidComposeView;
        this.b = in2Var;
    }

    @Override // defpackage.in2
    public void dispose() {
        if (!this.c) {
            this.c = true;
            this.a.getView().setTag(R.id.wrapped_composition_tag, null);
            j jVar = this.d;
            if (jVar != null) {
                jVar.removeObserver(this);
            }
        }
        this.b.dispose();
    }

    @Override // defpackage.fo2
    @k1b
    public <T> T getCompositionService(@dza eo2<T> eo2Var) {
        in2 in2Var = this.b;
        fo2 fo2Var = in2Var instanceof fo2 ? (fo2) in2Var : null;
        if (fo2Var != null) {
            return (T) fo2Var.getCompositionService(eo2Var);
        }
        return null;
    }

    @Override // defpackage.in2
    public boolean getHasInvalidations() {
        return this.b.getHasInvalidations();
    }

    @dza
    public final in2 getOriginal() {
        return this.b;
    }

    @dza
    public final AndroidComposeView getOwner() {
        return this.a;
    }

    @Override // defpackage.in2
    public boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // androidx.lifecycle.n
    public void onStateChanged(@dza js8 js8Var, @dza j.a aVar) {
        if (aVar == j.a.ON_DESTROY) {
            dispose();
        } else {
            if (aVar != j.a.ON_CREATE || this.c) {
                return;
            }
            setContent(this.e);
        }
    }

    @Override // defpackage.in2
    @sk2(scheme = "[0[0]]")
    public void setContent(@dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        this.a.setOnViewTreeOwnersAvailable(new a(wm6Var));
    }
}
