package androidx.compose.animation;

import androidx.compose.ui.layout.t;
import defpackage.ah8;
import defpackage.an6;
import defpackage.cqa;
import defpackage.cz3;
import defpackage.dm6;
import defpackage.dza;
import defpackage.edf;
import defpackage.fi8;
import defpackage.gm6;
import defpackage.hog;
import defpackage.hu;
import defpackage.ibh;
import defpackage.j7f;
import defpackage.jm2;
import defpackage.jqa;
import defpackage.k1b;
import defpackage.k65;
import defpackage.kug;
import defpackage.lpe;
import defpackage.lqa;
import defpackage.lv2;
import defpackage.o7f;
import defpackage.ocd;
import defpackage.of1;
import defpackage.oog;
import defpackage.opd;
import defpackage.p7f;
import defpackage.p9f;
import defpackage.qm2;
import defpackage.r13;
import defpackage.ri8;
import defpackage.rk2;
import defpackage.sa1;
import defpackage.si3;
import defpackage.sqe;
import defpackage.t08;
import defpackage.ti8;
import defpackage.tx;
import defpackage.u1h;
import defpackage.ua1;
import defpackage.uy2;
import defpackage.vy;
import defpackage.w08;
import defpackage.w1c;
import defpackage.wd2;
import defpackage.wm6;
import defpackage.wrb;
import defpackage.x82;
import defpackage.yrf;
import defpackage.yu4;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1337:1\n81#2:1338\n107#2,2:1339\n1223#3,6:1341\n1223#3,6:1429\n440#4:1347\n391#4,4:1348\n363#4,6:1352\n373#4,3:1359\n376#4,2:1363\n396#4:1365\n441#4,2:1366\n397#4:1368\n379#4,6:1369\n398#4:1375\n443#4:1376\n391#4,4:1377\n363#4,6:1381\n373#4,3:1388\n376#4,2:1392\n396#4,2:1394\n379#4,6:1396\n398#4:1402\n391#4,4:1403\n363#4,6:1407\n373#4,3:1414\n376#4,2:1418\n396#4,2:1420\n379#4,6:1422\n398#4:1428\n1810#5:1358\n1672#5:1362\n1810#5:1387\n1672#5:1391\n1810#5:1413\n1672#5:1417\n1002#6,2:1435\n350#6,7:1443\n33#7,6:1437\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl\n*L\n706#1:1338\n706#1:1339,2\n913#1:1341,6\n1033#1:1429,6\n929#1:1347\n929#1:1348,4\n929#1:1352,6\n929#1:1359,3\n929#1:1363,2\n929#1:1365\n929#1:1366,2\n929#1:1368\n929#1:1369,6\n929#1:1375\n929#1:1376\n935#1:1377,4\n935#1:1381,6\n935#1:1388,3\n935#1:1392,2\n935#1:1394,2\n935#1:1396,6\n935#1:1402\n940#1:1403,4\n940#1:1407,6\n940#1:1414,3\n940#1:1418,2\n940#1:1420,2\n940#1:1422,6\n940#1:1428\n929#1:1358\n929#1:1362\n935#1:1387\n935#1:1391\n940#1:1413\n940#1:1417\n1080#1:1435,2\n1119#1:1443,7\n1085#1:1437,6\n*E\n"})
@k65
@edf
public final class n implements m, androidx.compose.ui.layout.k {
    public static final int H = 0;

    @dza
    public final r13 a;
    public final /* synthetic */ androidx.compose.ui.layout.k b;
    public ri8 f;

    @k1b
    public ri8 m;

    @dza
    public final jqa c = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    @dza
    public final dm6<u1h> d = new c();

    @dza
    public final gm6<m, u1h> e = new k();

    @dza
    public final p7f<fi8> C = j7f.mutableStateListOf();

    @dza
    public final cqa<Object, sqe> F = new cqa<>(0, 1, null);

    public static final class a implements m.a {

        @dza
        public final lpe a;

        @dza
        public final w1c b = hu.Path();

        public a(@dza lpe lpeVar) {
            this.a = lpeVar;
        }

        @Override // androidx.compose.animation.m.a
        @dza
        public w1c getClipPath(@dza m.d dVar, @dza ocd ocdVar, @dza ti8 ti8Var, @dza cz3 cz3Var) {
            this.b.reset();
            wrb.addOutline(this.b, this.a.mo3047createOutlinePq9zytI(ocdVar.m3560getSizeNHjbRc(), ti8Var, cz3Var));
            this.b.mo785translatek4lQ0M(ocdVar.m3562getTopLeftF1C5BW0());
            return this.b;
        }

        @dza
        public final lpe getClipShape() {
            return this.a;
        }
    }

    @p9f({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl\n*L\n1#1,328:1\n1081#2,3:329\n*E\n"})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            fi8 fi8Var = (fi8) t;
            fi8 fi8Var2 = (fi8) t2;
            return wd2.compareValues(Float.valueOf((fi8Var.getZIndex() == 0.0f && (fi8Var instanceof l) && ((l) fi8Var).getParentState() == null) ? -1.0f : fi8Var.getZIndex()), Float.valueOf((fi8Var2.getZIndex() == 0.0f && (fi8Var2 instanceof l) && ((l) fi8Var2).getParentState() == null) ? -1.0f : fi8Var2.getZIndex()));
        }
    }

    @p9f({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$observeAnimatingBlock$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1337:1\n440#2:1338\n391#2,4:1339\n363#2,6:1343\n373#2,3:1350\n376#2,2:1354\n396#2:1356\n441#2,2:1357\n397#2:1359\n379#2,6:1360\n398#2:1366\n443#2:1367\n1810#3:1349\n1672#3:1353\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$observeAnimatingBlock$1\n*L\n919#1:1338\n919#1:1339,4\n919#1:1343,6\n919#1:1350,3\n919#1:1354,2\n919#1:1356\n919#1:1357,2\n919#1:1359\n919#1:1360,6\n919#1:1366\n919#1:1367\n919#1:1349\n919#1:1353\n*E\n"})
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
            cqa cqaVar = n.this.F;
            Object[] objArr = cqaVar.b;
            Object[] objArr2 = cqaVar.c;
            long[] jArr = cqaVar.a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            if (((sqe) objArr2[i4]).isAnimating()) {
                                return;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i == length) {
                    return;
                } else {
                    i++;
                }
            }
        }
    }

    @si3(c = "androidx.compose.animation.SharedTransitionScopeImpl$onStateRemoved$1$1", f = "SharedTransitionScope.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ sqe b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(sqe sqeVar, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.b = sqeVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new d(this.b, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            if (this.b.getStates().isEmpty()) {
                this.b.getScope().F.remove(this.b.getKey());
            }
            return u1h.a;
        }
    }

    public static final class e extends ah8 implements gm6<yu4, Boolean> {
        public static final e a = new e();

        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza yu4 yu4Var) {
            return Boolean.valueOf(yu4Var == yu4.Visible);
        }
    }

    @p9f({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$sharedBounds$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1337:1\n1223#2,6:1338\n1223#2,6:1344\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$sharedBounds$2\n*L\n780#1:1338,6\n785#1:1344,6\n*E\n"})
    public static final class f extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ tx a;
        public final /* synthetic */ androidx.compose.animation.g b;
        public final /* synthetic */ androidx.compose.animation.h c;
        public final /* synthetic */ m.d d;
        public final /* synthetic */ m.c e;

        public static final class a extends ah8 implements dm6<Boolean> {
            public final /* synthetic */ m.d a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(m.d dVar) {
                super(0);
                this.a = dVar;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Boolean invoke() {
                return Boolean.valueOf(this.a.isMatchFound());
            }
        }

        public static final class b extends ah8 implements dm6<Boolean> {
            public final /* synthetic */ m.d a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(m.d dVar) {
                super(0);
                this.a = dVar;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Boolean invoke() {
                return Boolean.valueOf(this.a.isMatchFound());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(tx txVar, androidx.compose.animation.g gVar, androidx.compose.animation.h hVar, m.d dVar, m.c cVar) {
            super(3);
            this.a = txVar;
            this.b = gVar;
            this.c = hVar;
            this.d = dVar;
            this.e = cVar;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            androidx.compose.ui.e eVarCreateContentScaleModifier;
            jm2Var.startReplaceGroup(-419341573);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-419341573, i, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBounds.<anonymous> (SharedTransitionScope.kt:770)");
            }
            hog<yu4> transition = this.a.getTransition();
            androidx.compose.animation.g gVar = this.b;
            androidx.compose.animation.h hVar = this.c;
            boolean zChangedInstance = jm2Var.changedInstance(this.d);
            m.d dVar = this.d;
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new a(dVar);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            androidx.compose.ui.e eVarCreateModifier = androidx.compose.animation.f.createModifier(transition, gVar, hVar, (dm6) objRememberedValue, "enter/exit for " + this.d.getKey(), jm2Var, 0, 0);
            if (this.e instanceof androidx.compose.animation.j) {
                jm2Var.startReplaceGroup(-805247216);
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.m0;
                androidx.compose.animation.j jVar = (androidx.compose.animation.j) this.e;
                boolean zChangedInstance2 = jm2Var.changedInstance(this.d);
                m.d dVar2 = this.d;
                Object objRememberedValue2 = jm2Var.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == jm2.a.getEmpty()) {
                    objRememberedValue2 = new b(dVar2);
                    jm2Var.updateRememberedValue(objRememberedValue2);
                }
                eVarCreateContentScaleModifier = o.createContentScaleModifier(aVar, jVar, (dm6) objRememberedValue2);
                jm2Var.endReplaceGroup();
            } else {
                jm2Var.startReplaceGroup(-804630006);
                jm2Var.endReplaceGroup();
                eVarCreateContentScaleModifier = androidx.compose.ui.e.m0;
            }
            androidx.compose.ui.e eVarThen = eVarCreateModifier.then(eVarCreateContentScaleModifier);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarThen;
        }
    }

    @p9f({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$sharedBoundsImpl$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1337:1\n1223#2,6:1338\n1223#2,6:1346\n1223#2,6:1355\n1223#2,6:1362\n1811#3,2:1344\n1813#3,3:1352\n1#4:1361\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$sharedBoundsImpl$1\n*L\n971#1:1338,6\n975#1:1346,6\n980#1:1355,6\n998#1:1362,6\n975#1:1344,2\n975#1:1352,3\n*E\n"})
    public static final class g extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ float C;
        public final /* synthetic */ boolean F;
        public final /* synthetic */ ua1 H;
        public final /* synthetic */ m.d a;
        public final /* synthetic */ hog<T> b;
        public final /* synthetic */ gm6<T, Boolean> c;
        public final /* synthetic */ n d;
        public final /* synthetic */ m.b e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ m.a m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(m.d dVar, hog<T> hogVar, gm6<? super T, Boolean> gm6Var, n nVar, m.b bVar, boolean z, m.a aVar, float f, boolean z2, ua1 ua1Var) {
            super(3);
            this.a = dVar;
            this.b = hogVar;
            this.c = gm6Var;
            this.d = nVar;
            this.e = bVar;
            this.f = z;
            this.m = aVar;
            this.C = f;
            this.F = z2;
            this.H = ua1Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            hog hogVarRememberTransition;
            jm2Var.startReplaceGroup(-1843478929);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1843478929, i, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous> (SharedTransitionScope.kt:968)");
            }
            Object key = this.a.getKey();
            jm2Var.startMovableGroup(-359675295, key);
            n nVar = this.d;
            Object objRememberedValue = jm2Var.rememberedValue();
            jm2.a aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                objRememberedValue = nVar.sharedElementsFor(key);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            sqe sqeVar = (sqe) objRememberedValue;
            jm2Var.startMovableGroup(-359672306, this.b);
            boolean z = false;
            if (this.b != 0) {
                jm2Var.startReplaceGroup(1735101820);
                hog<T> hogVar = this.b;
                String string = key.toString();
                gm6<T, Boolean> gm6Var = this.c;
                boolean zChanged = jm2Var.changed(hogVar);
                Object objRememberedValue2 = jm2Var.rememberedValue();
                if (zChanged || objRememberedValue2 == aVar.getEmpty()) {
                    objRememberedValue2 = hogVar.getCurrentState();
                    jm2Var.updateRememberedValue(objRememberedValue2);
                }
                if (hogVar.isSeeking()) {
                    objRememberedValue2 = hogVar.getCurrentState();
                }
                jm2Var.startReplaceGroup(1329676753);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1329676753, 0, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SharedTransitionScope.kt:974)");
                }
                Boolean boolInvoke = gm6Var.invoke((T) objRememberedValue2);
                boolInvoke.booleanValue();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                jm2Var.endReplaceGroup();
                Object targetState = hogVar.getTargetState();
                jm2Var.startReplaceGroup(1329676753);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1329676753, 0, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SharedTransitionScope.kt:974)");
                }
                Boolean boolInvoke2 = gm6Var.invoke((T) targetState);
                boolInvoke2.booleanValue();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                jm2Var.endReplaceGroup();
                hogVarRememberTransition = oog.createChildTransitionInternal(hogVar, boolInvoke, boolInvoke2, string, jm2Var, 0);
                jm2Var.endReplaceGroup();
            } else {
                jm2Var.startReplaceGroup(1735245009);
                gm6<T, Boolean> gm6Var2 = this.c;
                t08.checkNotNull(gm6Var2, "null cannot be cast to non-null type kotlin.Function1<kotlin.Unit, kotlin.Boolean>");
                Boolean bool = (Boolean) ((gm6) kug.beforeCheckcastToFunctionOfArity(gm6Var2, 1)).invoke(u1h.a);
                boolean zBooleanValue = bool.booleanValue();
                Object objRememberedValue3 = jm2Var.rememberedValue();
                if (objRememberedValue3 == aVar.getEmpty()) {
                    if (sqeVar.getCurrentBounds() == null) {
                        z = zBooleanValue;
                    } else if (!zBooleanValue) {
                        z = true;
                    }
                    objRememberedValue3 = new lqa(Boolean.valueOf(z));
                    jm2Var.updateRememberedValue(objRememberedValue3);
                }
                lqa lqaVar = (lqa) objRememberedValue3;
                lqaVar.setTargetState$animation_core_release(bool);
                hogVarRememberTransition = oog.rememberTransition(lqaVar, null, jm2Var, lqa.e, 2);
                jm2Var.endReplaceGroup();
            }
            hog hogVar2 = hogVarRememberTransition;
            jm2Var.startMovableGroup(-359633642, Boolean.valueOf(this.d.isTransitionActive()));
            hog<Boolean>.a<ocd, vy> aVarCreateDeferredAnimation = oog.createDeferredAnimation(hogVar2, ibh.getVectorConverter(ocd.e), null, jm2Var, 0, 2);
            jm2Var.endMovableGroup();
            boolean zChanged2 = jm2Var.changed(hogVar2);
            n nVar2 = this.d;
            ua1 ua1Var = this.H;
            Object objRememberedValue4 = jm2Var.rememberedValue();
            if (zChanged2 || objRememberedValue4 == aVar.getEmpty()) {
                objRememberedValue4 = new sa1(nVar2, hogVar2, aVarCreateDeferredAnimation, ua1Var);
                jm2Var.updateRememberedValue(objRememberedValue4);
            }
            sa1 sa1Var = (sa1) objRememberedValue4;
            sa1Var.updateAnimation(aVarCreateDeferredAnimation, this.H);
            jm2Var.endMovableGroup();
            l lVarRememberSharedElementState = this.d.rememberSharedElementState(sqeVar, sa1Var, this.e, this.f, this.a, this.m, this.C, this.F, jm2Var, 0);
            jm2Var.endMovableGroup();
            androidx.compose.ui.e eVarThen = eVar.then(new SharedBoundsNodeElement(lVarRememberSharedElementState));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarThen;
        }
    }

    public static final class h extends ah8 implements gm6<u1h, Boolean> {
        public final /* synthetic */ boolean a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z) {
            super(1);
            this.a = z;
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza u1h u1hVar) {
            return Boolean.valueOf(this.a);
        }
    }

    public static final class i extends ah8 implements gm6<yu4, Boolean> {
        public static final i a = new i();

        public i() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza yu4 yu4Var) {
            return Boolean.valueOf(yu4Var == yu4.Visible);
        }
    }

    public static final class j extends ah8 implements gm6<u1h, Boolean> {
        public final /* synthetic */ boolean a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z) {
            super(1);
            this.a = z;
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza u1h u1hVar) {
            return Boolean.valueOf(this.a);
        }
    }

    public static final class k extends ah8 implements gm6<m, u1h> {
        public k() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(m mVar) {
            invoke2(mVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza m mVar) {
            n.this.updateTransitionActiveness();
        }
    }

    public n(@dza androidx.compose.ui.layout.k kVar, @dza r13 r13Var) {
        this.a = r13Var;
        this.b = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @rk2
    public final l rememberSharedElementState(sqe sqeVar, sa1 sa1Var, m.b bVar, boolean z, m.d dVar, m.a aVar, float f2, boolean z2, jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(2066772852, i2, -1, "androidx.compose.animation.SharedTransitionScopeImpl.rememberSharedElementState (SharedTransitionScope.kt:1032)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        if (objRememberedValue == jm2.a.getEmpty()) {
            l lVar = new l(sqeVar, sa1Var, bVar, z, aVar, z2, dVar, f2);
            jm2Var.updateRememberedValue(lVar);
            objRememberedValue = lVar;
        }
        l lVar2 = (l) objRememberedValue;
        dVar.setInternalState$animation_release(lVar2);
        lVar2.setSharedElement(sqeVar);
        lVar2.setRenderOnlyWhenVisible(z);
        lVar2.setBoundsAnimation(sa1Var);
        lVar2.setPlaceHolderSize(bVar);
        lVar2.setOverlayClip(aVar);
        lVar2.setZIndex(f2);
        lVar2.setRenderInOverlayDuringTransition(z2);
        lVar2.setUserState(dVar);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return lVar2;
    }

    private void setTransitionActive(boolean z) {
        this.c.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> androidx.compose.ui.e sharedBoundsImpl(androidx.compose.ui.e eVar, m.d dVar, hog<T> hogVar, gm6<? super T, Boolean> gm6Var, ua1 ua1Var, m.b bVar, boolean z, boolean z2, float f2, m.a aVar) {
        return androidx.compose.ui.c.composed$default(eVar, null, new g(dVar, hogVar, gm6Var, this, bVar, z, aVar, f2, z2, ua1Var), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final sqe sharedElementsFor(Object obj) {
        sqe sqeVar = this.F.get(obj);
        if (sqeVar != null) {
            return sqeVar;
        }
        sqe sqeVar2 = new sqe(obj, this);
        this.F.set(obj, sqeVar2);
        return sqeVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[LOOP:0: B:5:0x0018->B:17:0x0050, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0 A[LOOP:2: B:26:0x006d->B:36:0x00a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3 A[EDGE_INSN: B:63:0x00a3->B:37:0x00a3 BREAK  A[LOOP:2: B:26:0x006d->B:36:0x00a0], SYNTHETIC] */
    public final void updateTransitionActiveness() {
        boolean z;
        cqa<Object, sqe> cqaVar = this.F;
        Object[] objArr = cqaVar.b;
        Object[] objArr2 = cqaVar.c;
        long[] jArr = cqaVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            z = false;
            break;
        }
        int i2 = 0;
        loop0: while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((j2 & 255) < 128) {
                        int i5 = (i2 << 3) + i4;
                        Object obj = objArr[i5];
                        if (((sqe) objArr2[i5]).isAnimating()) {
                            z = true;
                            break loop0;
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 == 8) {
                    if (i2 == length) {
                        i2++;
                    }
                }
                z = false;
                break;
            }
            if (i2 == length) {
                z = false;
                break;
            }
            i2++;
        }
        if (z != isTransitionActive()) {
            setTransitionActive(z);
            if (!z) {
                cqa<Object, sqe> cqaVar2 = this.F;
                Object[] objArr3 = cqaVar2.b;
                Object[] objArr4 = cqaVar2.c;
                long[] jArr2 = cqaVar2.a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j3 = jArr2[i6];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i6 != length2) {
                                break;
                                break;
                            }
                            i6++;
                        } else {
                            int i7 = 8 - ((~(i6 - length2)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((j3 & 255) < 128) {
                                    int i9 = (i6 << 3) + i8;
                                    Object obj2 = objArr3[i9];
                                    ((sqe) objArr4[i9]).onSharedTransitionFinished();
                                }
                                j3 >>= 8;
                            }
                            if (i7 != 8) {
                                break;
                            } else if (i6 != length2) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                    }
                }
            }
        }
        cqa<Object, sqe> cqaVar3 = this.F;
        Object[] objArr5 = cqaVar3.b;
        Object[] objArr6 = cqaVar3.c;
        long[] jArr3 = cqaVar3.a;
        int length3 = jArr3.length - 2;
        if (length3 >= 0) {
            int i10 = 0;
            while (true) {
                long j4 = jArr3[i10];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length3)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((j4 & 255) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj3 = objArr5[i13];
                            ((sqe) objArr6[i13]).updateMatch();
                        }
                        j4 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length3) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        o.getSharedTransitionObserver().observeReads(this, this.e, this.d);
    }

    @Override // androidx.compose.animation.m
    @dza
    public m.a OverlayClip(@dza lpe lpeVar) {
        return new a(lpeVar);
    }

    public final void drawInOverlay$animation_release(@dza lv2 lv2Var) {
        p7f<fi8> p7fVar = this.C;
        if (p7fVar.size() > 1) {
            x82.sortWith(p7fVar, new b());
        }
        p7f<fi8> p7fVar2 = this.C;
        int size = p7fVar2.size();
        for (int i2 = 0; i2 < size; i2++) {
            p7fVar2.get(i2).drawInOverlay(lv2Var);
        }
    }

    @dza
    public final r13 getCoroutineScope() {
        return this.a;
    }

    @dza
    public final ri8 getLookaheadRoot$animation_release() {
        ri8 ri8Var = this.m;
        if (ri8Var != null) {
            return ri8Var;
        }
        throw new IllegalArgumentException("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
    }

    @Override // androidx.compose.ui.layout.k
    @dza
    public ri8 getLookaheadScopeCoordinates(@dza t.a aVar) {
        return this.b.getLookaheadScopeCoordinates(aVar);
    }

    @k1b
    public final ri8 getNullableLookaheadRoot$animation_release() {
        return this.m;
    }

    @dza
    public final ri8 getRoot$animation_release() {
        ri8 ri8Var = this.f;
        if (ri8Var != null) {
            return ri8Var;
        }
        t08.throwUninitializedPropertyAccessException("root");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.animation.m
    public boolean isTransitionActive() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // androidx.compose.ui.layout.k
    /* JADX INFO: renamed from: localLookaheadPositionOf-au-aQtc, reason: not valid java name */
    public long mo240localLookaheadPositionOfauaQtc(@dza ri8 ri8Var, @dza ri8 ri8Var2, long j2, boolean z) {
        return this.b.mo240localLookaheadPositionOfauaQtc(ri8Var, ri8Var2, j2, z);
    }

    public final void onLayerRendererCreated$animation_release(@dza fi8 fi8Var) {
        this.C.add(fi8Var);
    }

    public final void onLayerRendererRemoved$animation_release(@dza fi8 fi8Var) {
        this.C.remove(fi8Var);
    }

    public final void onStateAdded$animation_release(@dza l lVar) {
        sqe sharedElement = lVar.getSharedElement();
        sharedElement.addState(lVar);
        this.e.invoke(this);
        o.getSharedTransitionObserver().observeReads(sharedElement.getScope(), this.e, this.d);
        Iterator<fi8> it = this.C.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            fi8 next = it.next();
            l lVar2 = next instanceof l ? (l) next : null;
            if (t08.areEqual(lVar2 != null ? lVar2.getSharedElement() : null, lVar.getSharedElement())) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == this.C.size() - 1 || i2 == -1) {
            this.C.add(lVar);
        } else {
            this.C.add(i2 + 1, lVar);
        }
    }

    public final void onStateRemoved$animation_release(@dza l lVar) {
        sqe sharedElement = lVar.getSharedElement();
        sharedElement.removeState(lVar);
        this.e.invoke(this);
        o.getSharedTransitionObserver().observeReads(sharedElement.getScope(), this.e, this.d);
        this.C.remove(lVar);
        if (sharedElement.getStates().isEmpty()) {
            of1.launch$default(sharedElement.getScope().a, null, null, new d(sharedElement, null), 3, null);
        }
    }

    @Override // androidx.compose.animation.m
    @dza
    @rk2
    public m.d rememberSharedContentState(@dza Object obj, @k1b jm2 jm2Var, int i2) {
        jm2Var.startReplaceGroup(799702514);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(799702514, i2, -1, "androidx.compose.animation.SharedTransitionScopeImpl.rememberSharedContentState (SharedTransitionScope.kt:912)");
        }
        boolean zChanged = jm2Var.changed(obj);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new m.d(obj);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        m.d dVar = (m.d) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        jm2Var.endReplaceGroup();
        return dVar;
    }

    @Override // androidx.compose.animation.m
    @dza
    public androidx.compose.ui.e renderInSharedTransitionScopeOverlay(@dza androidx.compose.ui.e eVar, @dza dm6<Boolean> dm6Var, float f2, @dza wm6<? super ti8, ? super cz3, ? extends w1c> wm6Var) {
        return eVar.then(new RenderInTransitionOverlayNodeElement(this, dm6Var, f2, wm6Var));
    }

    public final void setNullableLookaheadRoot$animation_release(@k1b ri8 ri8Var) {
        this.m = ri8Var;
    }

    public final void setRoot$animation_release(@dza ri8 ri8Var) {
        this.f = ri8Var;
    }

    @Override // androidx.compose.animation.m
    @dza
    public androidx.compose.ui.e sharedBounds(@dza androidx.compose.ui.e eVar, @dza m.d dVar, @dza tx txVar, @dza androidx.compose.animation.g gVar, @dza androidx.compose.animation.h hVar, @dza ua1 ua1Var, @dza m.c cVar, @dza m.b bVar, boolean z, float f2, @dza m.a aVar) {
        return androidx.compose.ui.c.composed$default(sharedBoundsImpl(eVar, dVar, txVar.getTransition(), e.a, ua1Var, bVar, false, z, f2, aVar), null, new f(txVar, gVar, hVar, dVar, cVar), 1, null);
    }

    @dza
    public final androidx.compose.ui.e sharedBoundsWithCallerManagedVisibility$animation_release(@dza androidx.compose.ui.e eVar, @dza m.d dVar, boolean z, @dza ua1 ua1Var, @dza m.b bVar, boolean z2, float f2, @dza m.a aVar) {
        return sharedBoundsImpl(eVar, dVar, null, new h(z), ua1Var, bVar, false, z2, f2, aVar);
    }

    @Override // androidx.compose.animation.m
    @dza
    public androidx.compose.ui.e sharedElement(@dza androidx.compose.ui.e eVar, @dza m.d dVar, @dza tx txVar, @dza ua1 ua1Var, @dza m.b bVar, boolean z, float f2, @dza m.a aVar) {
        return sharedBoundsImpl(eVar, dVar, txVar.getTransition(), i.a, ua1Var, bVar, true, z, f2, aVar);
    }

    @Override // androidx.compose.animation.m
    @dza
    public androidx.compose.ui.e sharedElementWithCallerManagedVisibility(@dza androidx.compose.ui.e eVar, @dza m.d dVar, boolean z, @dza ua1 ua1Var, @dza m.b bVar, boolean z2, float f2, @dza m.a aVar) {
        return sharedBoundsImpl(eVar, dVar, null, new j(z), ua1Var, bVar, true, z2, f2, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.animation.m
    @dza
    public androidx.compose.ui.e skipToLookaheadSize(@dza androidx.compose.ui.e eVar) {
        return eVar.then(new SkipToLookaheadElement(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
    }

    @Override // androidx.compose.ui.layout.k
    @dza
    public ri8 toLookaheadCoordinates(@dza ri8 ri8Var) {
        return this.b.toLookaheadCoordinates(ri8Var);
    }
}
