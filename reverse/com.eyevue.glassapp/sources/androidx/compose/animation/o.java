package androidx.compose.animation;

import androidx.compose.animation.o;
import androidx.compose.ui.layout.t;
import defpackage.ah8;
import defpackage.an6;
import defpackage.cqa;
import defpackage.cz3;
import defpackage.dl5;
import defpackage.dm6;
import defpackage.do2;
import defpackage.dp4;
import defpackage.dza;
import defpackage.en6;
import defpackage.fy9;
import defpackage.gj8;
import defpackage.gm6;
import defpackage.hm2;
import defpackage.i8e;
import defpackage.iy9;
import defpackage.j5h;
import defpackage.jm2;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.k65;
import defpackage.kk8;
import defpackage.ku2;
import defpackage.lkh;
import defpackage.ll2;
import defpackage.lv2;
import defpackage.mm8;
import defpackage.mq8;
import defpackage.n4f;
import defpackage.nl2;
import defpackage.ny;
import defpackage.oad;
import defpackage.ocd;
import defpackage.om;
import defpackage.p9f;
import defpackage.pcf;
import defpackage.qm2;
import defpackage.r13;
import defpackage.ri8;
import defpackage.rk2;
import defpackage.rw2;
import defpackage.sk2;
import defpackage.t08;
import defpackage.t7f;
import defpackage.ti8;
import defpackage.tr4;
import defpackage.u1h;
import defpackage.ua1;
import defpackage.w1c;
import defpackage.wa1;
import defpackage.wk2;
import defpackage.wm6;
import defpackage.wn2;
import defpackage.y84;
import defpackage.z84;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1337:1\n863#2:1338\n863#2:1340\n1#3:1339\n1#3:1341\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt\n*L\n1302#1:1338\n1303#1:1340\n1302#1:1339\n1303#1:1341\n*E\n"})
public final class o {
    public static final boolean f = false;

    @dza
    public static final dm6<Boolean> a = b.a;

    @dza
    public static final pcf<ocd> b = ny.spring$default(0.0f, 400.0f, lkh.getVisibilityThreshold(ocd.e), 1, null);

    @dza
    public static final m.a c = new c();

    @dza
    public static final wm6<ti8, cz3, w1c> d = a.a;

    @dza
    public static final ua1 e = new ua1() { // from class: jre
        @Override // defpackage.ua1
        public final dl5 transform(ocd ocdVar, ocd ocdVar2) {
            return o.DefaultBoundsTransform$lambda$0(ocdVar, ocdVar2);
        }
    };

    @dza
    public static final kk8 g = mm8.lazy(mq8.NONE, (dm6) f.a);

    @dza
    public static final cqa<rw2, cqa<om, j>> h = new cqa<>(0, 1, null);

    public static final class a extends ah8 implements wm6 {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Void invoke(@dza ti8 ti8Var, @dza cz3 cz3Var) {
            return null;
        }
    }

    public static final class b extends ah8 implements dm6<Boolean> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    public static final class c implements m.a {
        @Override // androidx.compose.animation.m.a
        @k1b
        public w1c getClipPath(@dza m.d dVar, @dza ocd ocdVar, @dza ti8 ti8Var, @dza cz3 cz3Var) {
            m.d parentSharedContentState = dVar.getParentSharedContentState();
            if (parentSharedContentState != null) {
                return parentSharedContentState.getClipPathInOverlay();
            }
            return null;
        }
    }

    @p9f({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt$SharedTransitionLayout$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1337:1\n68#2,6:1338\n74#2:1372\n78#2:1377\n78#3,11:1344\n91#3:1376\n456#4,8:1355\n464#4,3:1369\n467#4,3:1373\n3737#5,6:1363\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt$SharedTransitionLayout$1\n*L\n116#1:1338,6\n116#1:1372\n116#1:1377\n116#1:1344,11\n116#1:1376\n116#1:1355,8\n116#1:1369,3\n116#1:1373,3\n116#1:1363,6\n*E\n"})
    public static final class d extends ah8 implements en6<m, androidx.compose.ui.e, jm2, Integer, u1h> {
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ an6<m, jm2, Integer, u1h> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(androidx.compose.ui.e eVar, an6<? super m, ? super jm2, ? super Integer, u1h> an6Var) {
            super(4);
            this.a = eVar;
            this.b = an6Var;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(m mVar, androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            invoke(mVar, eVar, jm2Var, num.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(@dza m mVar, @dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            int i2;
            if ((i & 6) == 0) {
                i2 = (jm2Var.changed(mVar) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= jm2Var.changed(eVar) ? 32 : 16;
            }
            if ((i2 & BuiltinOperator.BUCKETIZE) == 146 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-130587847, i2, -1, "androidx.compose.animation.SharedTransitionLayout.<anonymous> (SharedTransitionScope.kt:115)");
            }
            androidx.compose.ui.e eVarThen = this.a.then(eVar);
            an6<m, jm2, Integer, u1h> an6Var = this.b;
            jm2Var.startReplaceableGroup(733328855);
            iy9 iy9VarRememberBoxMeasurePolicy = wa1.rememberBoxMeasurePolicy(om.a.getTopStart(), false, jm2Var, 0);
            jm2Var.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var, 0);
            wn2 currentCompositionLocalMap = jm2Var.getCurrentCompositionLocalMap();
            hm2.a aVar = hm2.p;
            dm6<hm2> constructor = aVar.getConstructor();
            an6<n4f<hm2>, jm2, Integer, u1h> an6VarModifierMaterializerOf = gj8.modifierMaterializerOf(eVarThen);
            if (jm2Var.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2Var.startReusableNode();
            if (jm2Var.getInserting()) {
                jm2Var.createNode(constructor);
            } else {
                jm2Var.useNode();
            }
            jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2Var);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRememberBoxMeasurePolicy, aVar.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
            wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            an6VarModifierMaterializerOf.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2Var)), jm2Var, 0);
            jm2Var.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.e eVar2 = androidx.compose.foundation.layout.e.a;
            an6Var.invoke(mVar, jm2Var, Integer.valueOf(i2 & 14));
            jm2Var.endReplaceableGroup();
            jm2Var.endNode();
            jm2Var.endReplaceableGroup();
            jm2Var.endReplaceableGroup();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class e extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ an6<m, jm2, Integer, u1h> b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(androidx.compose.ui.e eVar, an6<? super m, ? super jm2, ? super Integer, u1h> an6Var, int i, int i2) {
            super(2);
            this.a = eVar;
            this.b = an6Var;
            this.c = i;
            this.d = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            o.SharedTransitionLayout(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1), this.d);
        }
    }

    @p9f({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt$SharedTransitionObserver$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1337:1\n1#2:1338\n*E\n"})
    public static final class f extends ah8 implements dm6<t7f> {
        public static final f a = new f();

        public static final class a extends ah8 implements gm6<dm6<? extends u1h>, u1h> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(dm6<? extends u1h> dm6Var) {
                invoke2((dm6<u1h>) dm6Var);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza dm6<u1h> dm6Var) {
                dm6Var.invoke();
            }
        }

        public f() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final t7f invoke() {
            t7f t7fVar = new t7f(a.a);
            t7fVar.start();
            return t7fVar;
        }
    }

    @p9f({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt$SharedTransitionScope$1\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n*L\n1#1,1337:1\n488#2:1338\n487#2,4:1339\n491#2,2:1346\n495#2:1352\n1223#3,3:1343\n1226#3,3:1349\n1223#3,6:1353\n1223#3,6:1359\n1223#3,6:1365\n1223#3,6:1371\n487#4:1348\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt$SharedTransitionScope$1\n*L\n141#1:1338\n141#1:1339,4\n141#1:1346,2\n141#1:1352\n141#1:1343,3\n141#1:1349,3\n142#1:1353,6\n145#1:1359,6\n159#1:1365,6\n164#1:1371,6\n141#1:1348\n*E\n"})
    public static final class g extends ah8 implements an6<androidx.compose.ui.layout.k, jm2, Integer, u1h> {
        public final /* synthetic */ en6<m, androidx.compose.ui.e, jm2, Integer, u1h> a;

        public static final class a extends ah8 implements an6<androidx.compose.ui.layout.n, fy9, ku2, jy9> {
            public final /* synthetic */ n a;

            /* JADX INFO: renamed from: androidx.compose.animation.o$g$a$a, reason: collision with other inner class name */
            public static final class C0036a extends ah8 implements gm6<t.a, u1h> {
                public final /* synthetic */ androidx.compose.ui.layout.n a;
                public final /* synthetic */ n b;
                public final /* synthetic */ t c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0036a(androidx.compose.ui.layout.n nVar, n nVar2, t tVar) {
                    super(1);
                    this.a = nVar;
                    this.b = nVar2;
                    this.c = tVar;
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                    invoke2(aVar);
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@dza t.a aVar) {
                    ri8 coordinates = aVar.getCoordinates();
                    if (coordinates != null) {
                        if (this.a.isLookingAhead()) {
                            this.b.setNullableLookaheadRoot$animation_release(coordinates);
                        } else {
                            this.b.setRoot$animation_release(coordinates);
                        }
                    }
                    t.a.place$default(aVar, this.c, 0, 0, 0.0f, 4, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(n nVar) {
                super(3);
                this.a = nVar;
            }

            @Override // defpackage.an6
            public /* bridge */ /* synthetic */ jy9 invoke(androidx.compose.ui.layout.n nVar, fy9 fy9Var, ku2 ku2Var) {
                return m241invoke3p2s80s(nVar, fy9Var, ku2Var.m2968unboximpl());
            }

            @dza
            /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
            public final jy9 m241invoke3p2s80s(@dza androidx.compose.ui.layout.n nVar, @dza fy9 fy9Var, long j) {
                t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j);
                return androidx.compose.ui.layout.n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new C0036a(nVar, this.a, tVarMo1911measureBRTryo0), 4, null);
            }
        }

        public static final class b extends ah8 implements gm6<lv2, u1h> {
            public final /* synthetic */ n a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(n nVar) {
                super(1);
                this.a = nVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(lv2 lv2Var) {
                invoke2(lv2Var);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza lv2 lv2Var) {
                lv2Var.drawContent();
                this.a.drawInOverlay$animation_release(lv2Var);
            }
        }

        @p9f({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt$SharedTransitionScope$1$3$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,1337:1\n64#2,5:1338\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt$SharedTransitionScope$1$3$1\n*L\n165#1:1338,5\n*E\n"})
        public static final class c extends ah8 implements gm6<z84, y84> {
            public final /* synthetic */ n a;

            @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeKt$SharedTransitionScope$1$3$1\n*L\n1#1,497:1\n166#2,2:498\n*E\n"})
            public static final class a implements y84 {
                public final /* synthetic */ n a;

                public a(n nVar) {
                    this.a = nVar;
                }

                @Override // defpackage.y84
                public void dispose() {
                    o.getSharedTransitionObserver().clear(this.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(n nVar) {
                super(1);
                this.a = nVar;
            }

            @Override // defpackage.gm6
            @dza
            public final y84 invoke(@dza z84 z84Var) {
                return new a(this.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(en6<? super m, ? super androidx.compose.ui.e, ? super jm2, ? super Integer, u1h> en6Var) {
            super(3);
            this.a = en6Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.layout.k kVar, jm2 jm2Var, Integer num) {
            invoke(kVar, jm2Var, num.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(@dza androidx.compose.ui.layout.k kVar, @k1b jm2 jm2Var, int i) {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-863967934, i, -1, "androidx.compose.animation.SharedTransitionScope.<anonymous> (SharedTransitionScope.kt:140)");
            }
            Object objRememberedValue = jm2Var.rememberedValue();
            jm2.a aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                do2 do2Var = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2Var));
                jm2Var.updateRememberedValue(do2Var);
                objRememberedValue = do2Var;
            }
            r13 coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
            Object objRememberedValue2 = jm2Var.rememberedValue();
            if (objRememberedValue2 == aVar.getEmpty()) {
                objRememberedValue2 = new n(kVar, coroutineScope);
                jm2Var.updateRememberedValue(objRememberedValue2);
            }
            n nVar = (n) objRememberedValue2;
            en6<m, androidx.compose.ui.e, jm2, Integer, u1h> en6Var = this.a;
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.m0;
            Object objRememberedValue3 = jm2Var.rememberedValue();
            if (objRememberedValue3 == aVar.getEmpty()) {
                objRememberedValue3 = new a(nVar);
                jm2Var.updateRememberedValue(objRememberedValue3);
            }
            androidx.compose.ui.e eVarLayout = androidx.compose.ui.layout.h.layout(aVar2, (an6) objRememberedValue3);
            Object objRememberedValue4 = jm2Var.rememberedValue();
            if (objRememberedValue4 == aVar.getEmpty()) {
                objRememberedValue4 = new b(nVar);
                jm2Var.updateRememberedValue(objRememberedValue4);
            }
            en6Var.invoke(nVar, androidx.compose.ui.draw.a.drawWithContent(eVarLayout, (gm6) objRememberedValue4), jm2Var, 6);
            u1h u1hVar = u1h.a;
            Object objRememberedValue5 = jm2Var.rememberedValue();
            if (objRememberedValue5 == aVar.getEmpty()) {
                objRememberedValue5 = new c(nVar);
                jm2Var.updateRememberedValue(objRememberedValue5);
            }
            dp4.DisposableEffect(u1hVar, (gm6<? super z84, ? extends y84>) objRememberedValue5, jm2Var, 54);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class h extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ en6<m, androidx.compose.ui.e, jm2, Integer, u1h> a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(en6<? super m, ? super androidx.compose.ui.e, ? super jm2, ? super Integer, u1h> en6Var, int i) {
            super(2);
            this.a = en6Var;
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            o.SharedTransitionScope(this.a, jm2Var, oad.updateChangedFlags(this.b | 1));
        }
    }

    public static final class i extends ah8 implements gm6<androidx.compose.ui.graphics.c, u1h> {
        public final /* synthetic */ dm6<Boolean> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(dm6<Boolean> dm6Var) {
            super(1);
            this.a = dm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.graphics.c cVar) {
            invoke2(cVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza androidx.compose.ui.graphics.c cVar) {
            cVar.setClip(this.a.invoke().booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dl5 DefaultBoundsTransform$lambda$0(ocd ocdVar, ocd ocdVar2) {
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k65
    public static final j ScaleToBoundsCached(rw2 rw2Var, om omVar) {
        if (!getShouldCache(rw2Var) || !getShouldCache(omVar)) {
            return new j(rw2Var, omVar);
        }
        cqa<rw2, cqa<om, j>> cqaVar = h;
        cqa<om, j> cqaVar2 = cqaVar.get(rw2Var);
        if (cqaVar2 == null) {
            cqaVar2 = new cqa<>(0, 1, null);
            cqaVar.set(rw2Var, cqaVar2);
        }
        cqa<om, j> cqaVar3 = cqaVar2;
        j jVar = cqaVar3.get(omVar);
        if (jVar == null) {
            jVar = new j(rw2Var, omVar);
            cqaVar3.set(omVar, jVar);
        }
        return jVar;
    }

    @k65
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void SharedTransitionLayout(@k1b androidx.compose.ui.e eVar, @dza an6<? super m, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(2043053727);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(an6Var) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i5 != 0) {
                eVar = androidx.compose.ui.e.m0;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(2043053727, i4, -1, "androidx.compose.animation.SharedTransitionLayout (SharedTransitionScope.kt:111)");
            }
            SharedTransitionScope(wk2.rememberComposableLambda(-130587847, true, new d(eVar, an6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new e(eVar, an6Var, i2, i3));
        }
    }

    @k65
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void SharedTransitionScope(@dza en6<? super m, ? super androidx.compose.ui.e, ? super jm2, ? super Integer, u1h> en6Var, @k1b jm2 jm2Var, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-2093217917);
        if ((i2 & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changedInstance(en6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-2093217917, i3, -1, "androidx.compose.animation.SharedTransitionScope (SharedTransitionScope.kt:138)");
            }
            androidx.compose.ui.layout.m.LookaheadScope(wk2.rememberComposableLambda(-863967934, true, new g(en6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new h(en6Var, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e createContentScaleModifier(androidx.compose.ui.e eVar, j jVar, dm6<Boolean> dm6Var) {
        return eVar.then(t08.areEqual(jVar.getContentScale(), rw2.a.getCrop()) ? androidx.compose.ui.graphics.b.graphicsLayer(androidx.compose.ui.e.m0, new i(dm6Var)) : androidx.compose.ui.e.m0).then(new SkipToLookaheadElement(jVar, dm6Var));
    }

    @k65
    private static /* synthetic */ void getCachedScaleToBoundsImplMap$annotations() {
    }

    @k65
    private static /* synthetic */ void getDefaultBoundsTransform$annotations() {
    }

    @k65
    private static /* synthetic */ void getParentClip$annotations() {
    }

    @dza
    public static final t7f getSharedTransitionObserver() {
        return (t7f) g.getValue();
    }

    private static final boolean getShouldCache(om omVar) {
        om.a aVar = om.a;
        return omVar == aVar.getTopStart() || omVar == aVar.getTopCenter() || omVar == aVar.getTopEnd() || omVar == aVar.getCenterStart() || omVar == aVar.getCenter() || omVar == aVar.getCenterEnd() || omVar == aVar.getBottomStart() || omVar == aVar.getBottomCenter() || omVar == aVar.getBottomEnd();
    }

    private static final boolean getShouldCache(rw2 rw2Var) {
        rw2.a aVar = rw2.a;
        return rw2Var == aVar.getFillWidth() || rw2Var == aVar.getFillHeight() || rw2Var == aVar.getFillBounds() || rw2Var == aVar.getFit() || rw2Var == aVar.getCrop() || rw2Var == aVar.getNone() || rw2Var == aVar.getInside();
    }
}
