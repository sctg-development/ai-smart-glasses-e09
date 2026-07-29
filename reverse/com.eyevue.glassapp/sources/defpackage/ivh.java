package defpackage;

import android.view.View;
import android.view.WindowInsets;
import androidx.compose.ui.R;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ivh {
    public static boolean A;

    @dza
    public static final a x = new a(null);
    public static final int y = 8;

    @dza
    public static final WeakHashMap<View, ivh> z = new WeakHashMap<>();

    @dza
    public final lw a;

    @dza
    public final lw b;

    @dza
    public final lw c;

    @dza
    public final lw d;

    @dza
    public final lw e;

    @dza
    public final lw f;

    @dza
    public final lw g;

    @dza
    public final lw h;

    @dza
    public final lw i;

    @dza
    public final qah j;

    @dza
    public final ysh k;

    @dza
    public final ysh l;

    @dza
    public final ysh m;

    @dza
    public final qah n;

    @dza
    public final qah o;

    @dza
    public final qah p;

    @dza
    public final qah q;

    @dza
    public final qah r;

    @dza
    public final qah s;

    @dza
    public final qah t;
    public final boolean u;
    public int v;

    @dza
    public final bs7 w;

    @p9f({"SMAP\nWindowInsets.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder$Companion\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,785:1\n77#2:786\n1223#3,6:787\n361#4,7:793\n1#5:800\n*S KotlinDebug\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder$Companion\n*L\n628#1:786\n631#1:787,6\n646#1:793,7\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: ivh$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nWindowInsets.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder$Companion$current$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,785:1\n64#2,5:786\n*S KotlinDebug\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder$Companion$current$1$1\n*L\n633#1:786,5\n*E\n"})
        public static final class C0430a extends ah8 implements gm6<z84, y84> {
            public final /* synthetic */ ivh a;
            public final /* synthetic */ View b;

            /* JADX INFO: renamed from: ivh$a$a$a, reason: collision with other inner class name */
            @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 WindowInsets.android.kt\nandroidx/compose/foundation/layout/WindowInsetsHolder$Companion$current$1$1\n*L\n1#1,497:1\n634#2,2:498\n*E\n"})
            public static final class C0431a implements y84 {
                public final /* synthetic */ ivh a;
                public final /* synthetic */ View b;

                public C0431a(ivh ivhVar, View view) {
                    this.a = ivhVar;
                    this.b = view;
                }

                @Override // defpackage.y84
                public void dispose() {
                    this.a.decrementAccessors(this.b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0430a(ivh ivhVar, View view) {
                super(1);
                this.a = ivhVar;
                this.b = view;
            }

            @Override // defpackage.gm6
            @dza
            public final y84 invoke(@dza z84 z84Var) {
                this.a.incrementAccessors(this.b);
                return new C0431a(this.a, this.b);
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private final ivh getOrCreateFor(View view) {
            ivh ivhVar;
            synchronized (ivh.z) {
                try {
                    WeakHashMap weakHashMap = ivh.z;
                    Object obj = weakHashMap.get(view);
                    Object obj2 = obj;
                    if (obj == null) {
                        ivh ivhVar2 = new ivh(null, view, false ? 1 : 0);
                        weakHashMap.put(view, ivhVar2);
                        obj2 = ivhVar2;
                    }
                    ivhVar = (ivh) obj2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return ivhVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final lw systemInsets(vth vthVar, int i, String str) {
            lw lwVar = new lw(i, str);
            if (vthVar != null) {
                lwVar.update$foundation_layout_release(vthVar, i);
            }
            return lwVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final qah valueInsetsIgnoringVisibility(vth vthVar, int i, String str) {
            yr7 insetsIgnoringVisibility;
            if (vthVar == null || (insetsIgnoringVisibility = vthVar.getInsetsIgnoringVisibility(i)) == null) {
                insetsIgnoringVisibility = yr7.e;
            }
            return zvh.ValueInsets(insetsIgnoringVisibility, str);
        }

        @dza
        @rk2
        public final ivh current(@k1b jm2 jm2Var, int i) {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1366542614, i, -1, "androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current (WindowInsets.android.kt:626)");
            }
            View view = (View) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalView());
            ivh orCreateFor = getOrCreateFor(view);
            boolean zChangedInstance = jm2Var.changedInstance(orCreateFor) | jm2Var.changedInstance(view);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new C0430a(orCreateFor, view);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            dp4.DisposableEffect(orCreateFor, (gm6<? super z84, ? extends y84>) objRememberedValue, jm2Var, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            return orCreateFor;
        }

        @c0g
        public final void setUseTestInsets(boolean z) {
            ivh.A = z;
        }

        private a() {
        }
    }

    public /* synthetic */ ivh(vth vthVar, View view, oo3 oo3Var) {
        this(vthVar, view);
    }

    public static /* synthetic */ void update$default(ivh ivhVar, vth vthVar, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        ivhVar.update(vthVar, i);
    }

    public final void decrementAccessors(@dza View view) {
        int i = this.v - 1;
        this.v = i;
        if (i == 0) {
            vfh.setOnApplyWindowInsetsListener(view, null);
            vfh.setWindowInsetsAnimationCallback(view, null);
            view.removeOnAttachStateChangeListener(this.w);
        }
    }

    @dza
    public final lw getCaptionBar() {
        return this.a;
    }

    @dza
    public final qah getCaptionBarIgnoringVisibility() {
        return this.n;
    }

    public final boolean getConsumes() {
        return this.u;
    }

    @dza
    public final lw getDisplayCutout() {
        return this.b;
    }

    @dza
    public final lw getIme() {
        return this.c;
    }

    @dza
    public final qah getImeAnimationSource() {
        return this.t;
    }

    @dza
    public final qah getImeAnimationTarget() {
        return this.s;
    }

    @dza
    public final lw getMandatorySystemGestures() {
        return this.d;
    }

    @dza
    public final lw getNavigationBars() {
        return this.e;
    }

    @dza
    public final qah getNavigationBarsIgnoringVisibility() {
        return this.o;
    }

    @dza
    public final ysh getSafeContent() {
        return this.m;
    }

    @dza
    public final ysh getSafeDrawing() {
        return this.k;
    }

    @dza
    public final ysh getSafeGestures() {
        return this.l;
    }

    @dza
    public final lw getStatusBars() {
        return this.f;
    }

    @dza
    public final qah getStatusBarsIgnoringVisibility() {
        return this.p;
    }

    @dza
    public final lw getSystemBars() {
        return this.g;
    }

    @dza
    public final qah getSystemBarsIgnoringVisibility() {
        return this.q;
    }

    @dza
    public final lw getSystemGestures() {
        return this.h;
    }

    @dza
    public final lw getTappableElement() {
        return this.i;
    }

    @dza
    public final qah getTappableElementIgnoringVisibility() {
        return this.r;
    }

    @dza
    public final qah getWaterfall() {
        return this.j;
    }

    public final void incrementAccessors(@dza View view) {
        if (this.v == 0) {
            vfh.setOnApplyWindowInsetsListener(view, this.w);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(this.w);
            vfh.setWindowInsetsAnimationCallback(view, this.w);
        }
        this.v++;
    }

    public final void update(@dza vth vthVar, int i) {
        if (A) {
            WindowInsets windowInsets = vthVar.toWindowInsets();
            t08.checkNotNull(windowInsets);
            vthVar = vth.toWindowInsetsCompat(windowInsets);
        }
        this.a.update$foundation_layout_release(vthVar, i);
        this.c.update$foundation_layout_release(vthVar, i);
        this.b.update$foundation_layout_release(vthVar, i);
        this.e.update$foundation_layout_release(vthVar, i);
        this.f.update$foundation_layout_release(vthVar, i);
        this.g.update$foundation_layout_release(vthVar, i);
        this.h.update$foundation_layout_release(vthVar, i);
        this.i.update$foundation_layout_release(vthVar, i);
        this.d.update$foundation_layout_release(vthVar, i);
        if (i == 0) {
            this.n.setValue$foundation_layout_release(zvh.toInsetsValues(vthVar.getInsetsIgnoringVisibility(vth.m.captionBar())));
            this.o.setValue$foundation_layout_release(zvh.toInsetsValues(vthVar.getInsetsIgnoringVisibility(vth.m.navigationBars())));
            this.p.setValue$foundation_layout_release(zvh.toInsetsValues(vthVar.getInsetsIgnoringVisibility(vth.m.statusBars())));
            this.q.setValue$foundation_layout_release(zvh.toInsetsValues(vthVar.getInsetsIgnoringVisibility(vth.m.systemBars())));
            this.r.setValue$foundation_layout_release(zvh.toInsetsValues(vthVar.getInsetsIgnoringVisibility(vth.m.tappableElement())));
            l84 displayCutout = vthVar.getDisplayCutout();
            if (displayCutout != null) {
                this.j.setValue$foundation_layout_release(zvh.toInsetsValues(displayCutout.getWaterfallInsets()));
            }
        }
        j6f.e.sendApplyNotifications();
    }

    public final void updateImeAnimationSource(@dza vth vthVar) {
        this.t.setValue$foundation_layout_release(zvh.toInsetsValues(vthVar.getInsets(vth.m.ime())));
    }

    public final void updateImeAnimationTarget(@dza vth vthVar) {
        this.s.setValue$foundation_layout_release(zvh.toInsetsValues(vthVar.getInsets(vth.m.ime())));
    }

    private ivh(vth vthVar, View view) {
        l84 displayCutout;
        yr7 waterfallInsets;
        a aVar = x;
        this.a = aVar.systemInsets(vthVar, vth.m.captionBar(), "captionBar");
        lw lwVarSystemInsets = aVar.systemInsets(vthVar, vth.m.displayCutout(), "displayCutout");
        this.b = lwVarSystemInsets;
        lw lwVarSystemInsets2 = aVar.systemInsets(vthVar, vth.m.ime(), "ime");
        this.c = lwVarSystemInsets2;
        lw lwVarSystemInsets3 = aVar.systemInsets(vthVar, vth.m.mandatorySystemGestures(), "mandatorySystemGestures");
        this.d = lwVarSystemInsets3;
        this.e = aVar.systemInsets(vthVar, vth.m.navigationBars(), "navigationBars");
        this.f = aVar.systemInsets(vthVar, vth.m.statusBars(), "statusBars");
        lw lwVarSystemInsets4 = aVar.systemInsets(vthVar, vth.m.systemBars(), "systemBars");
        this.g = lwVarSystemInsets4;
        lw lwVarSystemInsets5 = aVar.systemInsets(vthVar, vth.m.systemGestures(), "systemGestures");
        this.h = lwVarSystemInsets5;
        lw lwVarSystemInsets6 = aVar.systemInsets(vthVar, vth.m.tappableElement(), "tappableElement");
        this.i = lwVarSystemInsets6;
        qah qahVarValueInsets = zvh.ValueInsets((vthVar == null || (displayCutout = vthVar.getDisplayCutout()) == null || (waterfallInsets = displayCutout.getWaterfallInsets()) == null) ? yr7.e : waterfallInsets, "waterfall");
        this.j = qahVarValueInsets;
        ysh yshVarUnion = jvh.union(jvh.union(lwVarSystemInsets4, lwVarSystemInsets2), lwVarSystemInsets);
        this.k = yshVarUnion;
        ysh yshVarUnion2 = jvh.union(jvh.union(jvh.union(lwVarSystemInsets6, lwVarSystemInsets3), lwVarSystemInsets5), qahVarValueInsets);
        this.l = yshVarUnion2;
        this.m = jvh.union(yshVarUnion, yshVarUnion2);
        this.n = aVar.valueInsetsIgnoringVisibility(vthVar, vth.m.captionBar(), "captionBarIgnoringVisibility");
        this.o = aVar.valueInsetsIgnoringVisibility(vthVar, vth.m.navigationBars(), "navigationBarsIgnoringVisibility");
        this.p = aVar.valueInsetsIgnoringVisibility(vthVar, vth.m.statusBars(), "statusBarsIgnoringVisibility");
        this.q = aVar.valueInsetsIgnoringVisibility(vthVar, vth.m.systemBars(), "systemBarsIgnoringVisibility");
        this.r = aVar.valueInsetsIgnoringVisibility(vthVar, vth.m.tappableElement(), "tappableElementIgnoringVisibility");
        this.s = aVar.valueInsetsIgnoringVisibility(vthVar, vth.m.ime(), "imeAnimationTarget");
        this.t = aVar.valueInsetsIgnoringVisibility(vthVar, vth.m.ime(), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.u = bool != null ? bool.booleanValue() : true;
        this.w = new bs7(this);
    }
}
