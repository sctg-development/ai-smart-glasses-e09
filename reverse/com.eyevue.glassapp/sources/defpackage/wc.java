package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nActivityResultRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/compose/ActivityResultRegistryKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,161:1\n25#2:162\n25#2:169\n955#3,6:163\n955#3,6:170\n*S KotlinDebug\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/compose/ActivityResultRegistryKt\n*L\n97#1:162\n98#1:169\n97#1:163,6\n98#1:170,6\n*E\n"})
public final class wc {

    @p9f({"SMAP\nActivityResultRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/compose/ActivityResultRegistryKt$rememberLauncherForActivityResult$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,161:1\n62#2,5:162\n*S KotlinDebug\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/compose/ActivityResultRegistryKt$rememberLauncherForActivityResult$1\n*L\n108#1:162,5\n*E\n"})
    public static final class a extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ sc<I> a;
        public final /* synthetic */ uc b;
        public final /* synthetic */ String c;
        public final /* synthetic */ mc<I, O> d;
        public final /* synthetic */ bff<gm6<O, u1h>> e;

        /* JADX INFO: renamed from: wc$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ActivityResultRegistry.kt\nandroidx/activity/compose/ActivityResultRegistryKt$rememberLauncherForActivityResult$1\n*L\n1#1,483:1\n109#2,2:484\n*E\n"})
        public static final class C0759a implements y84 {
            public final /* synthetic */ sc a;

            public C0759a(sc scVar) {
                this.a = scVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.unregister();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(sc<I> scVar, uc ucVar, String str, mc<I, O> mcVar, bff<? extends gm6<? super O, u1h>> bffVar) {
            super(1);
            this.a = scVar;
            this.b = ucVar;
            this.c = str;
            this.d = mcVar;
            this.e = bffVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(bff bffVar, Object obj) {
            ((gm6) bffVar.getValue()).invoke(obj);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            sc<I> scVar = this.a;
            uc ucVar = this.b;
            String str = this.c;
            mc<I, O> mcVar = this.d;
            final bff<gm6<O, u1h>> bffVar = this.e;
            scVar.setLauncher((rc<I>) ucVar.register(str, mcVar, new gc() { // from class: vc
                @Override // defpackage.gc
                public final void onActivityResult(Object obj) {
                    wc.a.invoke$lambda$0(bffVar, obj);
                }
            }));
            return new C0759a(this.a);
        }
    }

    public static final class b extends ah8 implements dm6<String> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final String invoke() {
            return UUID.randomUUID().toString();
        }
    }

    @dza
    @rk2
    public static final <I, O> ge9<I, O> rememberLauncherForActivityResult(@dza mc<I, O> mcVar, @dza gm6<? super O, u1h> gm6Var, @k1b jm2 jm2Var, int i) {
        jm2Var.startReplaceableGroup(-1408504823);
        bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(mcVar, jm2Var, 8);
        bff bffVarRememberUpdatedState2 = j7f.rememberUpdatedState(gm6Var, jm2Var, (i >> 3) & 14);
        String str = (String) egd.rememberSaveable(new Object[0], (o3e) null, (String) null, (dm6) b.a, jm2Var, 3080, 6);
        xc current = wz8.a.getCurrent(jm2Var, 6);
        if (current == null) {
            throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
        }
        uc activityResultRegistry = current.getActivityResultRegistry();
        jm2Var.startReplaceableGroup(-3687241);
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            objRememberedValue = new sc();
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        jm2Var.endReplaceableGroup();
        sc scVar = (sc) objRememberedValue;
        jm2Var.startReplaceableGroup(-3687241);
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = new ge9(scVar, bffVarRememberUpdatedState);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        jm2Var.endReplaceableGroup();
        ge9<I, O> ge9Var = (ge9) objRememberedValue2;
        dp4.DisposableEffect(activityResultRegistry, str, mcVar, new a(scVar, activityResultRegistry, str, mcVar, bffVarRememberUpdatedState2), jm2Var, 520);
        jm2Var.endReplaceableGroup();
        return ge9Var;
    }
}
