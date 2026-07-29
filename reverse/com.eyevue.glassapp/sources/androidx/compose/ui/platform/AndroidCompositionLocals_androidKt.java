package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import defpackage.ah8;
import defpackage.bg8;
import defpackage.bkd;
import defpackage.dm6;
import defpackage.dp4;
import defpackage.dza;
import defpackage.edf;
import defpackage.f3e;
import defpackage.g09;
import defpackage.gm6;
import defpackage.i8e;
import defpackage.jm2;
import defpackage.jqa;
import defpackage.js8;
import defpackage.k1b;
import defpackage.k94;
import defpackage.kj7;
import defpackage.m3e;
import defpackage.m94;
import defpackage.o7f;
import defpackage.oad;
import defpackage.p9f;
import defpackage.qm2;
import defpackage.qz3;
import defpackage.rk2;
import defpackage.sk2;
import defpackage.u1h;
import defpackage.uzc;
import defpackage.vn2;
import defpackage.wk2;
import defpackage.wm6;
import defpackage.y84;
import defpackage.yn2;
import defpackage.yv;
import defpackage.yzc;
import defpackage.z84;
import defpackage.znd;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidCompositionLocals.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,207:1\n1223#2,6:208\n1223#2,6:214\n1223#2,6:220\n1223#2,6:226\n1223#2,6:232\n1223#2,6:239\n1223#2,6:245\n1223#2,6:251\n1223#2,6:257\n1223#2,3:263\n1226#2,3:267\n1223#2,6:270\n1223#2,6:276\n77#3:238\n1#4:266\n81#5:282\n107#5,2:283\n*S KotlinDebug\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt\n*L\n97#1:208,6\n101#1:214,6\n103#1:220,6\n108#1:226,6\n111#1:232,6\n143#1:239,6\n144#1:245,6\n159#1:251,6\n174#1:257,6\n175#1:263,3\n175#1:267,3\n178#1:270,6\n195#1:276,6\n120#1:238\n97#1:282\n97#1:283,2\n*E\n"})
public final class AndroidCompositionLocals_androidKt {

    @dza
    public static final uzc<Configuration> a = vn2.compositionLocalOf$default(null, a.a, 1, null);

    @dza
    public static final uzc<Context> b = vn2.staticCompositionLocalOf(b.a);

    @dza
    public static final uzc<kj7> c = vn2.staticCompositionLocalOf(c.a);

    @dza
    public static final uzc<znd> d = vn2.staticCompositionLocalOf(d.a);

    @dza
    public static final uzc<m3e> e = vn2.staticCompositionLocalOf(e.a);

    @dza
    public static final uzc<View> f = vn2.staticCompositionLocalOf(f.a);

    public static final class a extends ah8 implements dm6<Configuration> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Configuration invoke() {
            AndroidCompositionLocals_androidKt.noLocalProvidedFor("LocalConfiguration");
            throw new bg8();
        }
    }

    public static final class b extends ah8 implements dm6<Context> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Context invoke() {
            AndroidCompositionLocals_androidKt.noLocalProvidedFor("LocalContext");
            throw new bg8();
        }
    }

    public static final class c extends ah8 implements dm6<kj7> {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final kj7 invoke() {
            AndroidCompositionLocals_androidKt.noLocalProvidedFor("LocalImageVectorCache");
            throw new bg8();
        }
    }

    public static final class d extends ah8 implements dm6<znd> {
        public static final d a = new d();

        public d() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final znd invoke() {
            AndroidCompositionLocals_androidKt.noLocalProvidedFor("LocalResourceIdCache");
            throw new bg8();
        }
    }

    public static final class e extends ah8 implements dm6<m3e> {
        public static final e a = new e();

        public e() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final m3e invoke() {
            AndroidCompositionLocals_androidKt.noLocalProvidedFor("LocalSavedStateRegistryOwner");
            throw new bg8();
        }
    }

    public static final class f extends ah8 implements dm6<View> {
        public static final f a = new f();

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final View invoke() {
            AndroidCompositionLocals_androidKt.noLocalProvidedFor("LocalView");
            throw new bg8();
        }
    }

    public static final class g extends ah8 implements gm6<Configuration, u1h> {
        public final /* synthetic */ jqa<Configuration> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(jqa<Configuration> jqaVar) {
            super(1);
            this.a = jqaVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Configuration configuration) {
            invoke2(configuration);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Configuration configuration) {
            AndroidCompositionLocals_androidKt.ProvideAndroidCompositionLocals$lambda$2(this.a, new Configuration(configuration));
        }
    }

    @p9f({"SMAP\nAndroidCompositionLocals.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,207:1\n64#2,5:208\n*S KotlinDebug\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1\n*L\n112#1:208,5\n*E\n"})
    public static final class h extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ k94 a;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1\n*L\n1#1,497:1\n113#2,2:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ k94 a;

            public a(k94 k94Var) {
                this.a = k94Var;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.dispose();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(k94 k94Var) {
            super(1);
            this.a = k94Var;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            return new a(this.a);
        }
    }

    public static final class i extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ AndroidComposeView a;
        public final /* synthetic */ yv b;
        public final /* synthetic */ wm6<jm2, Integer, u1h> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(AndroidComposeView androidComposeView, yv yvVar, wm6<? super jm2, ? super Integer, u1h> wm6Var) {
            super(2);
            this.a = androidComposeView;
            this.b = yvVar;
            this.c = wm6Var;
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
                qm2.traceEventStart(1471621628, i, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals.<anonymous> (AndroidCompositionLocals.android.kt:131)");
            }
            yn2.ProvideCommonCompositionLocals(this.a, this.b, this.c, jm2Var, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class j extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ AndroidComposeView a;
        public final /* synthetic */ wm6<jm2, Integer, u1h> b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(AndroidComposeView androidComposeView, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i) {
            super(2);
            this.a = androidComposeView;
            this.b = wm6Var;
            this.c = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            AndroidCompositionLocals_androidKt.ProvideAndroidCompositionLocals(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1));
        }
    }

    @p9f({"SMAP\nAndroidCompositionLocals.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainImageVectorCache$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,207:1\n64#2,5:208\n*S KotlinDebug\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainImageVectorCache$1$1\n*L\n197#1:208,5\n*E\n"})
    public static final class k extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ l b;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainImageVectorCache$1$1\n*L\n1#1,497:1\n198#2,2:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ Context a;
            public final /* synthetic */ l b;

            public a(Context context, l lVar) {
                this.a = context;
                this.b = lVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.getApplicationContext().unregisterComponentCallbacks(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Context context, l lVar) {
            super(1);
            this.a = context;
            this.b = lVar;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            this.a.getApplicationContext().registerComponentCallbacks(this.b);
            return new a(this.a, this.b);
        }
    }

    public static final class l implements ComponentCallbacks2 {
        public final /* synthetic */ Configuration a;
        public final /* synthetic */ kj7 b;

        public l(Configuration configuration, kj7 kj7Var) {
            this.a = configuration;
            this.b = kj7Var;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@dza Configuration configuration) {
            this.b.prune(this.a.updateFrom(configuration));
            this.a.setTo(configuration);
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.b.clear();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i) {
            this.b.clear();
        }
    }

    @p9f({"SMAP\nAndroidCompositionLocals.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,207:1\n64#2,5:208\n*S KotlinDebug\n*F\n+ 1 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1\n*L\n161#1:208,5\n*E\n"})
    public static final class m extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ n b;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidCompositionLocals.android.kt\nandroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1\n*L\n1#1,497:1\n162#2,2:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ Context a;
            public final /* synthetic */ n b;

            public a(Context context, n nVar) {
                this.a = context;
                this.b = nVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.getApplicationContext().unregisterComponentCallbacks(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Context context, n nVar) {
            super(1);
            this.a = context;
            this.b = nVar;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            this.a.getApplicationContext().registerComponentCallbacks(this.b);
            return new a(this.a, this.b);
        }
    }

    public static final class n implements ComponentCallbacks2 {
        public final /* synthetic */ znd a;

        public n(znd zndVar) {
            this.a = zndVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@dza Configuration configuration) {
            this.a.clear();
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.a.clear();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i) {
            this.a.clear();
        }
    }

    @sk2(scheme = "[0[0]]")
    @rk2
    public static final void ProvideAndroidCompositionLocals(@dza AndroidComposeView androidComposeView, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1396852028);
        if ((i2 & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changedInstance(androidComposeView) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1396852028, i3, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals (AndroidCompositionLocals.android.kt:91)");
            }
            Context context = androidComposeView.getContext();
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            jm2.a aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                objRememberedValue = o7f.mutableStateOf$default(new Configuration(context.getResources().getConfiguration()), null, 2, null);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jqa jqaVar = (jqa) objRememberedValue;
            Object objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == aVar.getEmpty()) {
                objRememberedValue2 = new g(jqaVar);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            androidComposeView.setConfigurationChangeObserver((gm6) objRememberedValue2);
            Object objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == aVar.getEmpty()) {
                objRememberedValue3 = new yv(context);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            yv yvVar = (yv) objRememberedValue3;
            AndroidComposeView.b viewTreeOwners = androidComposeView.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == aVar.getEmpty()) {
                objRememberedValue4 = m94.DisposableSaveableStateRegistry(androidComposeView, viewTreeOwners.getSavedStateRegistryOwner());
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            k94 k94Var = (k94) objRememberedValue4;
            u1h u1hVar = u1h.a;
            boolean zChangedInstance = jm2VarStartRestartGroup.changedInstance(k94Var);
            Object objRememberedValue5 = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue5 == aVar.getEmpty()) {
                objRememberedValue5 = new h(k94Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            dp4.DisposableEffect(u1hVar, (gm6<? super z84, ? extends y84>) objRememberedValue5, jm2VarStartRestartGroup, 6);
            vn2.CompositionLocalProvider((yzc<?>[]) new yzc[]{a.provides(ProvideAndroidCompositionLocals$lambda$1(jqaVar)), b.provides(context), g09.getLocalLifecycleOwner().provides(viewTreeOwners.getLifecycleOwner()), e.provides(viewTreeOwners.getSavedStateRegistryOwner()), f3e.getLocalSaveableStateRegistry().provides(k94Var), f.provides(androidComposeView.getView()), c.provides(obtainImageVectorCache(context, ProvideAndroidCompositionLocals$lambda$1(jqaVar), jm2VarStartRestartGroup, 0)), d.provides(obtainResourceIdCache(context, jm2VarStartRestartGroup, 0)), yn2.getLocalProvidableScrollCaptureInProgress().provides(Boolean.valueOf(((Boolean) jm2VarStartRestartGroup.consume(yn2.getLocalScrollCaptureInProgress())).booleanValue() | androidComposeView.getScrollCaptureInProgress$ui_release()))}, wk2.rememberComposableLambda(1471621628, true, new i(androidComposeView, yvVar, wm6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, yzc.i | 48);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new j(androidComposeView, wm6Var, i2));
        }
    }

    private static final Configuration ProvideAndroidCompositionLocals$lambda$1(jqa<Configuration> jqaVar) {
        return jqaVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProvideAndroidCompositionLocals$lambda$2(jqa<Configuration> jqaVar, Configuration configuration) {
        jqaVar.setValue(configuration);
    }

    @dza
    public static final uzc<Configuration> getLocalConfiguration() {
        return a;
    }

    @dza
    public static final uzc<Context> getLocalContext() {
        return b;
    }

    @dza
    public static final uzc<kj7> getLocalImageVectorCache() {
        return c;
    }

    @dza
    public static final uzc<js8> getLocalLifecycleOwner() {
        return g09.getLocalLifecycleOwner();
    }

    @qz3(message = "Moved to lifecycle-runtime-compose library in androidx.lifecycle.compose package.", replaceWith = @bkd(expression = "androidx.lifecycle.compose.LocalLifecycleOwner", imports = {}))
    public static /* synthetic */ void getLocalLifecycleOwner$annotations() {
    }

    @dza
    public static final uzc<znd> getLocalResourceIdCache() {
        return d;
    }

    @dza
    public static final uzc<m3e> getLocalSavedStateRegistryOwner() {
        return e;
    }

    @dza
    public static final uzc<View> getLocalView() {
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void noLocalProvidedFor(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    @edf
    @rk2
    private static final kj7 obtainImageVectorCache(Context context, Configuration configuration, jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-485908294, i2, -1, "androidx.compose.ui.platform.obtainImageVectorCache (AndroidCompositionLocals.android.kt:172)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            objRememberedValue = new kj7();
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        kj7 kj7Var = (kj7) objRememberedValue;
        Object objRememberedValue2 = jm2Var.rememberedValue();
        Object obj = objRememberedValue2;
        if (objRememberedValue2 == aVar.getEmpty()) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            jm2Var.updateRememberedValue(configuration2);
            obj = configuration2;
        }
        Configuration configuration3 = (Configuration) obj;
        Object objRememberedValue3 = jm2Var.rememberedValue();
        if (objRememberedValue3 == aVar.getEmpty()) {
            objRememberedValue3 = new l(configuration3, kj7Var);
            jm2Var.updateRememberedValue(objRememberedValue3);
        }
        l lVar = (l) objRememberedValue3;
        boolean zChangedInstance = jm2Var.changedInstance(context);
        Object objRememberedValue4 = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue4 == aVar.getEmpty()) {
            objRememberedValue4 = new k(context, lVar);
            jm2Var.updateRememberedValue(objRememberedValue4);
        }
        dp4.DisposableEffect(kj7Var, (gm6<? super z84, ? extends y84>) objRememberedValue4, jm2Var, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return kj7Var;
    }

    @edf
    @rk2
    private static final znd obtainResourceIdCache(Context context, jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1348507246, i2, -1, "androidx.compose.ui.platform.obtainResourceIdCache (AndroidCompositionLocals.android.kt:141)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            objRememberedValue = new znd();
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        znd zndVar = (znd) objRememberedValue;
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = new n(zndVar);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        n nVar = (n) objRememberedValue2;
        boolean zChangedInstance = jm2Var.changedInstance(context);
        Object objRememberedValue3 = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue3 == aVar.getEmpty()) {
            objRememberedValue3 = new m(context, nVar);
            jm2Var.updateRememberedValue(objRememberedValue3);
        }
        dp4.DisposableEffect(zndVar, (gm6<? super z84, ? extends y84>) objRememberedValue3, jm2Var, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return zndVar;
    }
}
