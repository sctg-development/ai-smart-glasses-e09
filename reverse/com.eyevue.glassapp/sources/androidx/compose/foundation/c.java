package androidx.compose.foundation;

import defpackage.afe;
import defpackage.ah8;
import defpackage.akc;
import defpackage.cea;
import defpackage.ckc;
import defpackage.dfe;
import defpackage.dkc;
import defpackage.dm6;
import defpackage.do2;
import defpackage.dp4;
import defpackage.dza;
import defpackage.enc;
import defpackage.exf;
import defpackage.fnc;
import defpackage.ftg;
import defpackage.glc;
import defpackage.gm6;
import defpackage.gu1;
import defpackage.hm2;
import defpackage.i8e;
import defpackage.iu0;
import defpackage.iy9;
import defpackage.j5h;
import defpackage.jm2;
import defpackage.jpd;
import defpackage.k1b;
import defpackage.ll0;
import defpackage.ll2;
import defpackage.mu;
import defpackage.nl2;
import defpackage.oad;
import defpackage.of1;
import defpackage.okc;
import defpackage.om;
import defpackage.oo3;
import defpackage.opd;
import defpackage.p9f;
import defpackage.pee;
import defpackage.qm2;
import defpackage.r13;
import defpackage.rk2;
import defpackage.s13;
import defpackage.si3;
import defpackage.sk2;
import defpackage.t08;
import defpackage.tqa;
import defpackage.tr4;
import defpackage.u1h;
import defpackage.u55;
import defpackage.ukf;
import defpackage.uq9;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wa1;
import defpackage.wd6;
import defpackage.wk2;
import defpackage.wm6;
import defpackage.wn2;
import defpackage.wy8;
import defpackage.y84;
import defpackage.yrf;
import defpackage.z84;
import defpackage.zkc;
import defpackage.zrf;
import java.util.List;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBasicTooltip.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.android.kt\nandroidx/compose/foundation/BasicTooltip_androidKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,222:1\n488#2:223\n487#2,4:224\n491#2,2:231\n495#2:237\n488#2:285\n487#2,4:286\n491#2,2:293\n495#2:299\n1223#3,3:228\n1226#3,3:234\n1223#3,6:279\n1223#3,3:290\n1226#3,3:296\n1223#3,6:340\n487#4:233\n487#4:295\n71#5:238\n67#5,7:239\n74#5:274\n78#5:278\n71#5:300\n68#5,6:301\n74#5:335\n78#5:339\n78#6,6:246\n85#6,4:261\n89#6,2:271\n93#6:277\n78#6,6:307\n85#6,4:322\n89#6,2:332\n93#6:338\n368#7,9:252\n377#7:273\n378#7,2:275\n368#7,9:313\n377#7:334\n378#7,2:336\n4032#8,6:265\n4032#8,6:326\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.android.kt\nandroidx/compose/foundation/BasicTooltip_androidKt\n*L\n76#1:223\n76#1:224,4\n76#1:231,2\n76#1:237\n109#1:285\n109#1:286,4\n109#1:293,2\n109#1:299\n76#1:228,3\n76#1:234,3\n96#1:279,6\n109#1:290,3\n109#1:296,3\n129#1:340,6\n76#1:233\n109#1:295\n77#1:238\n77#1:239,7\n77#1:274\n77#1:278\n111#1:300\n111#1:301,6\n111#1:335\n111#1:339\n77#1:246,6\n77#1:261,4\n77#1:271,2\n77#1:277\n111#1:307,6\n111#1:322,4\n111#1:332,2\n111#1:338\n77#1:252,9\n77#1:273\n77#1:275,2\n111#1:313,9\n111#1:334\n111#1:336,2\n77#1:265,6\n111#1:326,6\n*E\n"})
public final class c {

    @p9f({"SMAP\nBasicTooltip.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.android.kt\nandroidx/compose/foundation/BasicTooltip_androidKt$BasicTooltipBox$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,222:1\n64#2,5:223\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.android.kt\nandroidx/compose/foundation/BasicTooltip_androidKt$BasicTooltipBox$2$1\n*L\n97#1:223,5\n*E\n"})
    public static final class a extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ iu0 a;

        /* JADX INFO: renamed from: androidx.compose.foundation.c$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 BasicTooltip.android.kt\nandroidx/compose/foundation/BasicTooltip_androidKt$BasicTooltipBox$2$1\n*L\n1#1,497:1\n97#2:498\n*E\n"})
        public static final class C0038a implements y84 {
            public final /* synthetic */ iu0 a;

            public C0038a(iu0 iu0Var) {
                this.a = iu0Var;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.onDispose();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(iu0 iu0Var) {
            super(1);
            this.a = iu0Var;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            return new C0038a(this.a);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ int F;
        public final /* synthetic */ enc a;
        public final /* synthetic */ wm6<jm2, Integer, u1h> b;
        public final /* synthetic */ iu0 c;
        public final /* synthetic */ androidx.compose.ui.e d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ wm6<jm2, Integer, u1h> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(enc encVar, wm6<? super jm2, ? super Integer, u1h> wm6Var, iu0 iu0Var, androidx.compose.ui.e eVar, boolean z, boolean z2, wm6<? super jm2, ? super Integer, u1h> wm6Var2, int i, int i2) {
            super(2);
            this.a = encVar;
            this.b = wm6Var;
            this.c = iu0Var;
            this.d = eVar;
            this.e = z;
            this.f = z2;
            this.m = wm6Var2;
            this.C = i;
            this.F = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            c.BasicTooltipBox(this.a, this.b, this.c, this.d, this.e, this.f, this.m, jm2Var, oad.updateChangedFlags(this.C | 1), this.F);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.c$c, reason: collision with other inner class name */
    public static final class C0039c extends ah8 implements dm6<u1h> {
        public final /* synthetic */ iu0 a;
        public final /* synthetic */ r13 b;

        /* JADX INFO: renamed from: androidx.compose.foundation.c$c$a */
        @si3(c = "androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$1$1$1", f = "BasicTooltip.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ iu0 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(iu0 iu0Var, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = iu0Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                this.b.dismiss();
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0039c(iu0 iu0Var, r13 r13Var) {
            super(0);
            this.a = iu0Var;
            this.b = r13Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.a.isVisible()) {
                of1.launch$default(this.b, null, null, new a(this.a, null), 3, null);
            }
        }
    }

    @p9f({"SMAP\nBasicTooltip.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.android.kt\nandroidx/compose/foundation/BasicTooltip_androidKt$TooltipPopup$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,222:1\n1223#2,6:223\n71#3:229\n68#3,6:230\n74#3:264\n78#3:268\n78#4,6:236\n85#4,4:251\n89#4,2:261\n93#4:267\n368#5,9:242\n377#5:263\n378#5,2:265\n4032#6,6:255\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.android.kt\nandroidx/compose/foundation/BasicTooltip_androidKt$TooltipPopup$2\n*L\n137#1:223,6\n136#1:229\n136#1:230,6\n136#1:264\n136#1:268\n136#1:236,6\n136#1:251,4\n136#1:261,2\n136#1:267\n136#1:242,9\n136#1:263\n136#1:265,2\n136#1:255,6\n*E\n"})
    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ String a;
        public final /* synthetic */ wm6<jm2, Integer, u1h> b;

        public static final class a extends ah8 implements gm6<dfe, u1h> {
            public final /* synthetic */ String a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(1);
                this.a = str;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
                invoke2(dfeVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza dfe dfeVar) {
                afe.m126setLiveRegionhR3wRGc(dfeVar, wy8.b.m5157getAssertive0phEisY());
                afe.setPaneTitle(dfeVar, this.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, wm6<? super jm2, ? super Integer, u1h> wm6Var) {
            super(2);
            this.a = str;
            this.b = wm6Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1147839433, i, -1, "androidx.compose.foundation.TooltipPopup.<anonymous> (BasicTooltip.android.kt:135)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.m0;
            boolean zChanged = jm2Var.changed(this.a);
            String str = this.a;
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new a(str);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            androidx.compose.ui.e eVarSemantics$default = pee.semantics$default(aVar, false, (gm6) objRememberedValue, 1, null);
            wm6<jm2, Integer, u1h> wm6Var = this.b;
            iy9 iy9VarMaybeCachedBoxMeasurePolicy = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
            int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var, 0);
            wn2 currentCompositionLocalMap = jm2Var.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2Var, eVarSemantics$default);
            hm2.a aVar2 = hm2.p;
            dm6<hm2> constructor = aVar2.getConstructor();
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
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy, aVar2.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar2.getSetResolvedCompositionLocals());
            wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar2.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar2.getSetModifier());
            androidx.compose.foundation.layout.e eVar = androidx.compose.foundation.layout.e.a;
            wm6Var.invoke(jm2Var, 0);
            jm2Var.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class e extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ enc a;
        public final /* synthetic */ iu0 b;
        public final /* synthetic */ r13 c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ wm6<jm2, Integer, u1h> e;
        public final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(enc encVar, iu0 iu0Var, r13 r13Var, boolean z, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i) {
            super(2);
            this.a = encVar;
            this.b = iu0Var;
            this.c = r13Var;
            this.d = z;
            this.e = wm6Var;
            this.f = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            c.TooltipPopup(this.a, this.b, this.c, this.d, this.e, jm2Var, oad.updateChangedFlags(this.f | 1));
        }
    }

    public static final class f extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ iu0 b;
        public final /* synthetic */ androidx.compose.ui.e c;
        public final /* synthetic */ wm6<jm2, Integer, u1h> d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(boolean z, iu0 iu0Var, androidx.compose.ui.e eVar, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i, int i2) {
            super(2);
            this.a = z;
            this.b = iu0Var;
            this.c = eVar;
            this.d = wm6Var;
            this.e = i;
            this.f = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            c.WrappedAnchor(this.a, this.b, this.c, this.d, jm2Var, oad.updateChangedFlags(this.e | 1), this.f);
        }
    }

    public static final class g extends ah8 implements gm6<dfe, u1h> {
        public final /* synthetic */ String a;
        public final /* synthetic */ r13 b;
        public final /* synthetic */ iu0 c;

        public static final class a extends ah8 implements dm6<Boolean> {
            public final /* synthetic */ r13 a;
            public final /* synthetic */ iu0 b;

            /* JADX INFO: renamed from: androidx.compose.foundation.c$g$a$a, reason: collision with other inner class name */
            @si3(c = "androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1$1$1", f = "BasicTooltip.android.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0040a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ iu0 b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0040a(iu0 iu0Var, uy2<? super C0040a> uy2Var) {
                    super(2, uy2Var);
                    this.b = iu0Var;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new C0040a(this.b, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((C0040a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        iu0 iu0Var = this.b;
                        this.a = 1;
                        if (iu0.show$default(iu0Var, null, this, 1, null) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(r13 r13Var, iu0 iu0Var) {
                super(0);
                this.a = r13Var;
                this.b = iu0Var;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Boolean invoke() {
                of1.launch$default(this.a, null, null, new C0040a(this.b, null), 3, null);
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, r13 r13Var, iu0 iu0Var) {
            super(1);
            this.a = str;
            this.b = r13Var;
            this.c = iu0Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
            invoke2(dfeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dfe dfeVar) {
            afe.onLongClick(dfeVar, this.a, new a(this.b, this.c));
        }
    }

    @si3(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1", f = "BasicTooltip.android.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ iu0 c;

        @si3(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1", f = "BasicTooltip.android.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ zkc c;
            public final /* synthetic */ iu0 d;

            /* JADX INFO: renamed from: androidx.compose.foundation.c$h$a$a, reason: collision with other inner class name */
            @si3(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1", f = "BasicTooltip.android.kt", i = {0, 0, 0, 1, 1}, l = {158, 164, ftg.N}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "pass", "longPressTimeout", "$this$awaitEachGesture", "pass"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1"})
            public static final class C0041a extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
                public Object a;
                public long b;
                public int c;
                public /* synthetic */ Object d;
                public final /* synthetic */ r13 e;
                public final /* synthetic */ iu0 f;

                /* JADX INFO: renamed from: androidx.compose.foundation.c$h$a$a$a, reason: collision with other inner class name */
                @si3(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$1", f = "BasicTooltip.android.kt", i = {}, l = {uq9.A1}, m = "invokeSuspend", n = {}, s = {})
                public static final class C0042a extends jpd implements wm6<ll0, uy2<? super okc>, Object> {
                    public int a;
                    public /* synthetic */ Object b;
                    public final /* synthetic */ ckc c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0042a(ckc ckcVar, uy2<? super C0042a> uy2Var) {
                        super(2, uy2Var);
                        this.c = ckcVar;
                    }

                    @Override // defpackage.wo0
                    @dza
                    public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                        C0042a c0042a = new C0042a(this.c, uy2Var);
                        c0042a.b = obj;
                        return c0042a;
                    }

                    @Override // defpackage.wm6
                    @k1b
                    public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super okc> uy2Var) {
                        return ((C0042a) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
                    }

                    @Override // defpackage.wo0
                    @k1b
                    public final Object invokeSuspend(@dza Object obj) {
                        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                        int i = this.a;
                        if (i == 0) {
                            opd.throwOnFailure(obj);
                            ll0 ll0Var = (ll0) this.b;
                            ckc ckcVar = this.c;
                            this.a = 1;
                            obj = exf.waitForUpOrCancellation(ll0Var, ckcVar, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            opd.throwOnFailure(obj);
                        }
                        return obj;
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.foundation.c$h$a$a$b */
                @si3(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$2", f = "BasicTooltip.android.kt", i = {}, l = {cea.F}, m = "invokeSuspend", n = {}, s = {})
                public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                    public int a;
                    public final /* synthetic */ iu0 b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(iu0 iu0Var, uy2<? super b> uy2Var) {
                        super(2, uy2Var);
                        this.b = iu0Var;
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
                            iu0 iu0Var = this.b;
                            tqa tqaVar = tqa.UserInput;
                            this.a = 1;
                            if (iu0Var.show(tqaVar, this) == coroutine_suspended) {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0041a(r13 r13Var, iu0 iu0Var, uy2<? super C0041a> uy2Var) {
                    super(2, uy2Var);
                    this.e = r13Var;
                    this.f = iu0Var;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    C0041a c0041a = new C0041a(this.e, this.f, uy2Var);
                    c0041a.d = obj;
                    return c0041a;
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((C0041a) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
                }

                /* JADX WARN: Code duplicated, block: B:28:0x00b8 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:31:0x00c6 A[LOOP:0: B:30:0x00c4->B:31:0x00c6, LOOP_END] */
                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    long longPressTimeoutMillis;
                    ckc ckcVar;
                    Object objAwaitFirstDown$default;
                    ll0 ll0Var;
                    ckc ckcVar2;
                    Object objAwaitPointerEvent;
                    List<okc> changes;
                    int size;
                    int i;
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i2 = this.c;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            long j = this.b;
                            ckc ckcVar3 = (ckc) this.a;
                            ll0 ll0Var2 = (ll0) this.d;
                            opd.throwOnFailure(obj);
                            longPressTimeoutMillis = j;
                            ckcVar = ckcVar3;
                            ll0Var = ll0Var2;
                            objAwaitFirstDown$default = obj;
                        } else if (i2 == 2) {
                            ckcVar2 = (ckc) this.a;
                            ll0Var = (ll0) this.d;
                            try {
                                opd.throwOnFailure(obj);
                            } catch (dkc unused) {
                                of1.launch$default(this.e, null, null, new b(this.f, null), 3, null);
                                this.d = null;
                                this.a = null;
                                this.c = 3;
                                objAwaitPointerEvent = ll0Var.awaitPointerEvent(ckcVar2, this);
                                if (objAwaitPointerEvent == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                changes = ((akc) objAwaitPointerEvent).getChanges();
                                size = changes.size();
                                for (i = 0; i < size; i++) {
                                    changes.get(i).consume();
                                }
                            }
                        } else {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            opd.throwOnFailure(obj);
                            objAwaitPointerEvent = obj;
                            changes = ((akc) objAwaitPointerEvent).getChanges();
                            size = changes.size();
                            while (i < size) {
                                changes.get(i).consume();
                            }
                        }
                        return u1h.a;
                    }
                    opd.throwOnFailure(obj);
                    ll0 ll0Var3 = (ll0) this.d;
                    longPressTimeoutMillis = ll0Var3.getViewConfiguration().getLongPressTimeoutMillis();
                    ckcVar = ckc.Initial;
                    this.d = ll0Var3;
                    this.a = ckcVar;
                    this.b = longPressTimeoutMillis;
                    this.c = 1;
                    objAwaitFirstDown$default = exf.awaitFirstDown$default(ll0Var3, false, ckcVar, this, 1, null);
                    if (objAwaitFirstDown$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ll0Var = ll0Var3;
                    int iM3609getTypeT8wyACA = ((okc) objAwaitFirstDown$default).m3609getTypeT8wyACA();
                    glc.a aVar = glc.b;
                    if (glc.m1969equalsimpl0(iM3609getTypeT8wyACA, aVar.m1976getTouchT8wyACA()) || glc.m1969equalsimpl0(iM3609getTypeT8wyACA, aVar.m1975getStylusT8wyACA())) {
                        try {
                            C0042a c0042a = new C0042a(ckcVar, null);
                            this.d = ll0Var;
                            this.a = ckcVar;
                            this.c = 2;
                            if (ll0Var.withTimeout(longPressTimeoutMillis, c0042a, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (dkc unused2) {
                            ckcVar2 = ckcVar;
                            of1.launch$default(this.e, null, null, new b(this.f, null), 3, null);
                            this.d = null;
                            this.a = null;
                            this.c = 3;
                            objAwaitPointerEvent = ll0Var.awaitPointerEvent(ckcVar2, this);
                            if (objAwaitPointerEvent == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            changes = ((akc) objAwaitPointerEvent).getChanges();
                            size = changes.size();
                            while (i < size) {
                                changes.get(i).consume();
                            }
                        }
                    }
                    return u1h.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(zkc zkcVar, iu0 iu0Var, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = zkcVar;
                this.d = iu0Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, this.d, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    r13 r13Var = (r13) this.b;
                    zkc zkcVar = this.c;
                    C0041a c0041a = new C0041a(r13Var, this.d, null);
                    this.a = 1;
                    if (wd6.awaitEachGesture(zkcVar, c0041a, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(iu0 iu0Var, uy2<? super h> uy2Var) {
            super(2, uy2Var);
            this.c = iu0Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            h hVar = new h(this.c, uy2Var);
            hVar.b = obj;
            return hVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((h) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                a aVar = new a((zkc) this.b, this.c, null);
                this.a = 1;
                if (s13.coroutineScope(aVar, this) == coroutine_suspended) {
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

    @si3(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2", f = "BasicTooltip.android.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {})
    public static final class i extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ iu0 c;

        @si3(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2$1", f = "BasicTooltip.android.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ zkc c;
            public final /* synthetic */ iu0 d;

            /* JADX INFO: renamed from: androidx.compose.foundation.c$i$a$a, reason: collision with other inner class name */
            @si3(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2$1$1", f = "BasicTooltip.android.kt", i = {0, 0}, l = {185}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "pass"}, s = {"L$0", "L$1"})
            public static final class C0043a extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
                public Object a;
                public int b;
                public /* synthetic */ Object c;
                public final /* synthetic */ r13 d;
                public final /* synthetic */ iu0 e;

                /* JADX INFO: renamed from: androidx.compose.foundation.c$i$a$a$a, reason: collision with other inner class name */
                @si3(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2$1$1$1", f = "BasicTooltip.android.kt", i = {}, l = {190}, m = "invokeSuspend", n = {}, s = {})
                public static final class C0044a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                    public int a;
                    public final /* synthetic */ iu0 b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0044a(iu0 iu0Var, uy2<? super C0044a> uy2Var) {
                        super(2, uy2Var);
                        this.b = iu0Var;
                    }

                    @Override // defpackage.wo0
                    @dza
                    public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                        return new C0044a(this.b, uy2Var);
                    }

                    @Override // defpackage.wm6
                    @k1b
                    public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                        return ((C0044a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                    }

                    @Override // defpackage.wo0
                    @k1b
                    public final Object invokeSuspend(@dza Object obj) {
                        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                        int i = this.a;
                        if (i == 0) {
                            opd.throwOnFailure(obj);
                            iu0 iu0Var = this.b;
                            tqa tqaVar = tqa.UserInput;
                            this.a = 1;
                            if (iu0Var.show(tqaVar, this) == coroutine_suspended) {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0043a(r13 r13Var, iu0 iu0Var, uy2<? super C0043a> uy2Var) {
                    super(2, uy2Var);
                    this.d = r13Var;
                    this.e = iu0Var;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    C0043a c0043a = new C0043a(this.d, this.e, uy2Var);
                    c0043a.c = obj;
                    return c0043a;
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((C0043a) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
                }

                /* JADX WARN: Code duplicated, block: B:11:0x0035 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:14:0x0053  */
                /* JADX WARN: Code duplicated, block: B:16:0x0063  */
                /* JADX WARN: Code duplicated, block: B:17:0x0075  */
                /* JADX WARN: Code duplicated, block: B:19:0x007f  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // defpackage.wo0
                @defpackage.k1b
                public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r13) {
                    /*
                        r12 = this;
                        java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                        int r1 = r12.b
                        r2 = 1
                        if (r1 == 0) goto L1f
                        if (r1 != r2) goto L17
                        java.lang.Object r1 = r12.a
                        ckc r1 = (defpackage.ckc) r1
                        java.lang.Object r3 = r12.c
                        ll0 r3 = (defpackage.ll0) r3
                        defpackage.opd.throwOnFailure(r13)
                        goto L36
                    L17:
                        java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r13.<init>(r0)
                        throw r13
                    L1f:
                        defpackage.opd.throwOnFailure(r13)
                        java.lang.Object r13 = r12.c
                        ll0 r13 = (defpackage.ll0) r13
                        ckc r1 = defpackage.ckc.Main
                        r3 = r13
                    L29:
                        r12.c = r3
                        r12.a = r1
                        r12.b = r2
                        java.lang.Object r13 = r3.awaitPointerEvent(r1, r12)
                        if (r13 != r0) goto L36
                        return r0
                    L36:
                        akc r13 = (defpackage.akc) r13
                        java.util.List r4 = r13.getChanges()
                        r5 = 0
                        java.lang.Object r4 = r4.get(r5)
                        okc r4 = (defpackage.okc) r4
                        int r4 = r4.m3609getTypeT8wyACA()
                        glc$a r5 = defpackage.glc.b
                        int r5 = r5.m1974getMouseT8wyACA()
                        boolean r4 = defpackage.glc.m1969equalsimpl0(r4, r5)
                        if (r4 == 0) goto L29
                        int r13 = r13.m175getType7fucELk()
                        ekc$a r4 = defpackage.ekc.b
                        int r5 = r4.m1690getEnter7fucELk()
                        boolean r5 = defpackage.ekc.m1686equalsimpl0(r13, r5)
                        if (r5 == 0) goto L75
                        r13 r6 = r12.d
                        androidx.compose.foundation.c$i$a$a$a r9 = new androidx.compose.foundation.c$i$a$a$a
                        iu0 r13 = r12.e
                        r4 = 0
                        r9.<init>(r13, r4)
                        r10 = 3
                        r11 = 0
                        r7 = 0
                        r8 = 0
                        defpackage.mf1.launch$default(r6, r7, r8, r9, r10, r11)
                        goto L29
                    L75:
                        int r4 = r4.m1691getExit7fucELk()
                        boolean r13 = defpackage.ekc.m1686equalsimpl0(r13, r4)
                        if (r13 == 0) goto L29
                        iu0 r13 = r12.e
                        r13.dismiss()
                        goto L29
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.c.i.a.C0043a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(zkc zkcVar, iu0 iu0Var, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = zkcVar;
                this.d = iu0Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, this.d, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    r13 r13Var = (r13) this.b;
                    zkc zkcVar = this.c;
                    C0043a c0043a = new C0043a(r13Var, this.d, null);
                    this.a = 1;
                    if (zkcVar.awaitPointerEventScope(c0043a, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(iu0 iu0Var, uy2<? super i> uy2Var) {
            super(2, uy2Var);
            this.c = iu0Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            i iVar = new i(this.c, uy2Var);
            iVar.b = obj;
            return iVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((i) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                a aVar = new a((zkc) this.b, this.c, null);
                this.a = 1;
                if (s13.coroutineScope(aVar, this) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:101:0x0146  */
    /* JADX WARN: Code duplicated, block: B:104:0x0152  */
    /* JADX WARN: Code duplicated, block: B:105:0x0156  */
    /* JADX WARN: Code duplicated, block: B:108:0x0175  */
    /* JADX WARN: Code duplicated, block: B:110:0x0183  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:118:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:121:0x0202  */
    /* JADX WARN: Code duplicated, block: B:123:0x0208  */
    /* JADX WARN: Code duplicated, block: B:126:0x021f  */
    /* JADX WARN: Code duplicated, block: B:130:0x022c  */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:89:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:98:0x010c  */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @rk2
    @u55
    public static final void BasicTooltipBox(@dza enc encVar, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @dza iu0 iu0Var, @k1b androidx.compose.ui.e eVar, boolean z, boolean z2, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var2, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        androidx.compose.ui.e eVar2;
        int i5;
        boolean z3;
        int i6;
        int i7;
        boolean z4;
        int i8;
        int i9;
        int i10;
        androidx.compose.ui.e eVar3;
        boolean z5;
        Object objRememberedValue;
        jm2.a aVar;
        r13 coroutineScope;
        int currentCompositeKeyHash;
        dm6<hm2> constructor;
        jm2 jm2VarM2420constructorimpl;
        wm6<hm2, Integer, u1h> setCompositeKeyHash;
        boolean z6;
        boolean z7;
        Object objRememberedValue2;
        androidx.compose.ui.e eVar4;
        boolean z8;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-868234445);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(encVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= jm2VarStartRestartGroup.changed(iu0Var) ? 256 : 128;
        }
        int i11 = i3 & 8;
        if (i11 == 0) {
            if ((i2 & gu1.l) == 0) {
                eVar2 = eVar;
                i4 |= jm2VarStartRestartGroup.changed(eVar2) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    z3 = z;
                    if (jm2VarStartRestartGroup.changed(z3)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    if ((196608 & i2) == 0) {
                        z4 = z2;
                        if (jm2VarStartRestartGroup.changed(z4)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                    if ((i3 & 64) != 0) {
                        if ((i2 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(wm6Var2)) {
                                i9 = 1048576;
                            } else {
                                i9 = 524288;
                            }
                            i4 |= i9;
                        }
                        i10 = i4;
                        if ((599187 & i10) == 599186 || !jm2VarStartRestartGroup.getSkipping()) {
                            if (i11 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i5 != 0) {
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                            if (i7 != 0) {
                                z4 = true;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                            }
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            aVar = jm2.a;
                            if (objRememberedValue == aVar.getEmpty()) {
                                do2 do2Var = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                                jm2VarStartRestartGroup.updateRememberedValue(do2Var);
                                objRememberedValue = do2Var;
                            }
                            coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.m0;
                            iy9 iy9VarMaybeCachedBoxMeasurePolicy = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                            wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                            androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar2);
                            hm2.a aVar3 = hm2.p;
                            constructor = aVar3.getConstructor();
                            if (jm2VarStartRestartGroup.getApplier() == null) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startReusableNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(constructor);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy, aVar3.getSetMeasurePolicy());
                            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar3.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = aVar3.getSetCompositeKeyHash();
                            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar3.getSetModifier());
                            androidx.compose.foundation.layout.e eVar5 = androidx.compose.foundation.layout.e.a;
                            if (iu0Var.isVisible()) {
                                jm2VarStartRestartGroup.startReplaceGroup(136814616);
                                int i12 = i10 >> 3;
                                z6 = false;
                                TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i12 & 112) | (i12 & 7168) | ((i10 << 9) & 57344));
                                jm2VarStartRestartGroup.endReplaceGroup();
                            } else {
                                z6 = false;
                                jm2VarStartRestartGroup.startReplaceGroup(137044295);
                                jm2VarStartRestartGroup.endReplaceGroup();
                            }
                            int i13 = i10 >> 3;
                            WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i13 & 112) | (i13 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                            jm2VarStartRestartGroup.endNode();
                            z7 = (i10 & androidx.mediarouter.media.j.b) != 256 ? z6 : true;
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (z7 || objRememberedValue2 == aVar.getEmpty()) {
                                objRememberedValue2 = new a(iu0Var);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar4 = eVar3;
                            z8 = z4;
                            z3 = z5;
                        } else {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar4 = eVar2;
                            z8 = z4;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
                        }
                    }
                    i4 |= 1572864;
                    i10 = i4;
                    if ((599187 & i10) == 599186) {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            do2 do2Var2 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var2);
                            objRememberedValue = do2Var2;
                        }
                        coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                        androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.m0;
                        iy9 iy9VarMaybeCachedBoxMeasurePolicy2 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap2 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier2 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar4);
                        hm2.a aVar5 = hm2.p;
                        constructor = aVar5.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy2, aVar5.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap2, aVar5.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar5.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier2, aVar5.getSetModifier());
                        androidx.compose.foundation.layout.e eVar6 = androidx.compose.foundation.layout.e.a;
                        if (iu0Var.isVisible()) {
                            jm2VarStartRestartGroup.startReplaceGroup(136814616);
                            int i14 = i10 >> 3;
                            z6 = false;
                            TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i14 & 112) | (i14 & 7168) | ((i10 << 9) & 57344));
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            z6 = false;
                            jm2VarStartRestartGroup.startReplaceGroup(137044295);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        int i15 = i10 >> 3;
                        WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i15 & 112) | (i15 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                        jm2VarStartRestartGroup.endNode();
                        if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z7) {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        z8 = z4;
                        z3 = z5;
                    } else {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            do2 do2Var3 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var3);
                            objRememberedValue = do2Var3;
                        }
                        coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                        androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.m0;
                        iy9 iy9VarMaybeCachedBoxMeasurePolicy3 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap3 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier3 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar6);
                        hm2.a aVar7 = hm2.p;
                        constructor = aVar7.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy3, aVar7.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap3, aVar7.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar7.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier3, aVar7.getSetModifier());
                        androidx.compose.foundation.layout.e eVar7 = androidx.compose.foundation.layout.e.a;
                        if (iu0Var.isVisible()) {
                            jm2VarStartRestartGroup.startReplaceGroup(136814616);
                            int i16 = i10 >> 3;
                            z6 = false;
                            TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i16 & 112) | (i16 & 7168) | ((i10 << 9) & 57344));
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            z6 = false;
                            jm2VarStartRestartGroup.startReplaceGroup(137044295);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        int i17 = i10 >> 3;
                        WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i17 & 112) | (i17 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                        jm2VarStartRestartGroup.endNode();
                        if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z7) {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        z8 = z4;
                        z3 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
                    }
                }
                i4 |= androidx.profileinstaller.d.c.k;
                z4 = z2;
                if ((i3 & 64) != 0) {
                    if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(wm6Var2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i4 |= i9;
                    }
                    i10 = i4;
                    if ((599187 & i10) == 599186) {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            do2 do2Var4 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var4);
                            objRememberedValue = do2Var4;
                        }
                        coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                        androidx.compose.ui.e.a aVar8 = androidx.compose.ui.e.m0;
                        iy9 iy9VarMaybeCachedBoxMeasurePolicy4 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap4 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier4 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar8);
                        hm2.a aVar9 = hm2.p;
                        constructor = aVar9.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy4, aVar9.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap4, aVar9.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar9.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier4, aVar9.getSetModifier());
                        androidx.compose.foundation.layout.e eVar8 = androidx.compose.foundation.layout.e.a;
                        if (iu0Var.isVisible()) {
                            jm2VarStartRestartGroup.startReplaceGroup(136814616);
                            int i18 = i10 >> 3;
                            z6 = false;
                            TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i18 & 112) | (i18 & 7168) | ((i10 << 9) & 57344));
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            z6 = false;
                            jm2VarStartRestartGroup.startReplaceGroup(137044295);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        int i19 = i10 >> 3;
                        WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i19 & 112) | (i19 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                        jm2VarStartRestartGroup.endNode();
                        if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z7) {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        z8 = z4;
                        z3 = z5;
                    } else {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            do2 do2Var5 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var5);
                            objRememberedValue = do2Var5;
                        }
                        coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                        androidx.compose.ui.e.a aVar10 = androidx.compose.ui.e.m0;
                        iy9 iy9VarMaybeCachedBoxMeasurePolicy5 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap5 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier5 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar10);
                        hm2.a aVar11 = hm2.p;
                        constructor = aVar11.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy5, aVar11.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap5, aVar11.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar11.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier5, aVar11.getSetModifier());
                        androidx.compose.foundation.layout.e eVar9 = androidx.compose.foundation.layout.e.a;
                        if (iu0Var.isVisible()) {
                            jm2VarStartRestartGroup.startReplaceGroup(136814616);
                            int i110 = i10 >> 3;
                            z6 = false;
                            TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i110 & 112) | (i110 & 7168) | ((i10 << 9) & 57344));
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            z6 = false;
                            jm2VarStartRestartGroup.startReplaceGroup(137044295);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        int i111 = i10 >> 3;
                        WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i111 & 112) | (i111 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                        jm2VarStartRestartGroup.endNode();
                        if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z7) {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        z8 = z4;
                        z3 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
                    }
                }
                i4 |= 1572864;
                i10 = i4;
                if ((599187 & i10) == 599186) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        do2 do2Var6 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var6);
                        objRememberedValue = do2Var6;
                    }
                    coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                    androidx.compose.ui.e.a aVar12 = androidx.compose.ui.e.m0;
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy6 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap6 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier6 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar12);
                    hm2.a aVar13 = hm2.p;
                    constructor = aVar13.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy6, aVar13.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap6, aVar13.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar13.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier6, aVar13.getSetModifier());
                    androidx.compose.foundation.layout.e eVar10 = androidx.compose.foundation.layout.e.a;
                    if (iu0Var.isVisible()) {
                        jm2VarStartRestartGroup.startReplaceGroup(136814616);
                        int i112 = i10 >> 3;
                        z6 = false;
                        TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i112 & 112) | (i112 & 7168) | ((i10 << 9) & 57344));
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        z6 = false;
                        jm2VarStartRestartGroup.startReplaceGroup(137044295);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    int i113 = i10 >> 3;
                    WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i113 & 112) | (i113 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                    jm2VarStartRestartGroup.endNode();
                    if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z7) {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    z8 = z4;
                    z3 = z5;
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        do2 do2Var7 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var7);
                        objRememberedValue = do2Var7;
                    }
                    coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                    androidx.compose.ui.e.a aVar14 = androidx.compose.ui.e.m0;
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy7 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap7 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier7 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar14);
                    hm2.a aVar15 = hm2.p;
                    constructor = aVar15.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy7, aVar15.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap7, aVar15.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar15.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier7, aVar15.getSetModifier());
                    androidx.compose.foundation.layout.e eVar11 = androidx.compose.foundation.layout.e.a;
                    if (iu0Var.isVisible()) {
                        jm2VarStartRestartGroup.startReplaceGroup(136814616);
                        int i114 = i10 >> 3;
                        z6 = false;
                        TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i114 & 112) | (i114 & 7168) | ((i10 << 9) & 57344));
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        z6 = false;
                        jm2VarStartRestartGroup.startReplaceGroup(137044295);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    int i115 = i10 >> 3;
                    WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i115 & 112) | (i115 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                    jm2VarStartRestartGroup.endNode();
                    if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z7) {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    z8 = z4;
                    z3 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            z3 = z;
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    z4 = z2;
                    if (jm2VarStartRestartGroup.changed(z4)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((i3 & 64) != 0) {
                    if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(wm6Var2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i4 |= i9;
                    }
                    i10 = i4;
                    if ((599187 & i10) == 599186) {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            do2 do2Var8 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var8);
                            objRememberedValue = do2Var8;
                        }
                        coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                        androidx.compose.ui.e.a aVar16 = androidx.compose.ui.e.m0;
                        iy9 iy9VarMaybeCachedBoxMeasurePolicy8 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap8 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier8 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar16);
                        hm2.a aVar17 = hm2.p;
                        constructor = aVar17.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy8, aVar17.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap8, aVar17.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar17.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier8, aVar17.getSetModifier());
                        androidx.compose.foundation.layout.e eVar12 = androidx.compose.foundation.layout.e.a;
                        if (iu0Var.isVisible()) {
                            jm2VarStartRestartGroup.startReplaceGroup(136814616);
                            int i116 = i10 >> 3;
                            z6 = false;
                            TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i116 & 112) | (i116 & 7168) | ((i10 << 9) & 57344));
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            z6 = false;
                            jm2VarStartRestartGroup.startReplaceGroup(137044295);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        int i117 = i10 >> 3;
                        WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i117 & 112) | (i117 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                        jm2VarStartRestartGroup.endNode();
                        if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z7) {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        z8 = z4;
                        z3 = z5;
                    } else {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            do2 do2Var9 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var9);
                            objRememberedValue = do2Var9;
                        }
                        coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                        androidx.compose.ui.e.a aVar18 = androidx.compose.ui.e.m0;
                        iy9 iy9VarMaybeCachedBoxMeasurePolicy9 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap9 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier9 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar18);
                        hm2.a aVar19 = hm2.p;
                        constructor = aVar19.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy9, aVar19.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap9, aVar19.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar19.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier9, aVar19.getSetModifier());
                        androidx.compose.foundation.layout.e eVar13 = androidx.compose.foundation.layout.e.a;
                        if (iu0Var.isVisible()) {
                            jm2VarStartRestartGroup.startReplaceGroup(136814616);
                            int i118 = i10 >> 3;
                            z6 = false;
                            TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i118 & 112) | (i118 & 7168) | ((i10 << 9) & 57344));
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            z6 = false;
                            jm2VarStartRestartGroup.startReplaceGroup(137044295);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        int i119 = i10 >> 3;
                        WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i119 & 112) | (i119 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                        jm2VarStartRestartGroup.endNode();
                        if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z7) {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        z8 = z4;
                        z3 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
                    }
                }
                i4 |= 1572864;
                i10 = i4;
                if ((599187 & i10) == 599186) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        do2 do2Var10 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var10);
                        objRememberedValue = do2Var10;
                    }
                    coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                    androidx.compose.ui.e.a aVar110 = androidx.compose.ui.e.m0;
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy10 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap10 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier10 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar110);
                    hm2.a aVar111 = hm2.p;
                    constructor = aVar111.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy10, aVar111.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap10, aVar111.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar111.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier10, aVar111.getSetModifier());
                    androidx.compose.foundation.layout.e eVar14 = androidx.compose.foundation.layout.e.a;
                    if (iu0Var.isVisible()) {
                        jm2VarStartRestartGroup.startReplaceGroup(136814616);
                        int i1110 = i10 >> 3;
                        z6 = false;
                        TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i1110 & 112) | (i1110 & 7168) | ((i10 << 9) & 57344));
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        z6 = false;
                        jm2VarStartRestartGroup.startReplaceGroup(137044295);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    int i1111 = i10 >> 3;
                    WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i1111 & 112) | (i1111 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                    jm2VarStartRestartGroup.endNode();
                    if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z7) {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    z8 = z4;
                    z3 = z5;
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        do2 do2Var11 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var11);
                        objRememberedValue = do2Var11;
                    }
                    coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                    androidx.compose.ui.e.a aVar112 = androidx.compose.ui.e.m0;
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy11 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap11 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier11 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar112);
                    hm2.a aVar113 = hm2.p;
                    constructor = aVar113.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy11, aVar113.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap11, aVar113.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar113.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier11, aVar113.getSetModifier());
                    androidx.compose.foundation.layout.e eVar15 = androidx.compose.foundation.layout.e.a;
                    if (iu0Var.isVisible()) {
                        jm2VarStartRestartGroup.startReplaceGroup(136814616);
                        int i1112 = i10 >> 3;
                        z6 = false;
                        TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i1112 & 112) | (i1112 & 7168) | ((i10 << 9) & 57344));
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        z6 = false;
                        jm2VarStartRestartGroup.startReplaceGroup(137044295);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    int i1113 = i10 >> 3;
                    WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i1113 & 112) | (i1113 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                    jm2VarStartRestartGroup.endNode();
                    if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z7) {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    z8 = z4;
                    z3 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            z4 = z2;
            if ((i3 & 64) != 0) {
                if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i4 |= i9;
                }
                i10 = i4;
                if ((599187 & i10) == 599186) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        do2 do2Var12 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var12);
                        objRememberedValue = do2Var12;
                    }
                    coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                    androidx.compose.ui.e.a aVar114 = androidx.compose.ui.e.m0;
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy12 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap12 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier12 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar114);
                    hm2.a aVar115 = hm2.p;
                    constructor = aVar115.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy12, aVar115.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap12, aVar115.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar115.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier12, aVar115.getSetModifier());
                    androidx.compose.foundation.layout.e eVar16 = androidx.compose.foundation.layout.e.a;
                    if (iu0Var.isVisible()) {
                        jm2VarStartRestartGroup.startReplaceGroup(136814616);
                        int i1114 = i10 >> 3;
                        z6 = false;
                        TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i1114 & 112) | (i1114 & 7168) | ((i10 << 9) & 57344));
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        z6 = false;
                        jm2VarStartRestartGroup.startReplaceGroup(137044295);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    int i1115 = i10 >> 3;
                    WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i1115 & 112) | (i1115 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                    jm2VarStartRestartGroup.endNode();
                    if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z7) {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    z8 = z4;
                    z3 = z5;
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        do2 do2Var13 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var13);
                        objRememberedValue = do2Var13;
                    }
                    coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                    androidx.compose.ui.e.a aVar116 = androidx.compose.ui.e.m0;
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy13 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap13 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier13 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar116);
                    hm2.a aVar117 = hm2.p;
                    constructor = aVar117.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy13, aVar117.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap13, aVar117.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar117.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier13, aVar117.getSetModifier());
                    androidx.compose.foundation.layout.e eVar17 = androidx.compose.foundation.layout.e.a;
                    if (iu0Var.isVisible()) {
                        jm2VarStartRestartGroup.startReplaceGroup(136814616);
                        int i1116 = i10 >> 3;
                        z6 = false;
                        TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i1116 & 112) | (i1116 & 7168) | ((i10 << 9) & 57344));
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        z6 = false;
                        jm2VarStartRestartGroup.startReplaceGroup(137044295);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    int i1117 = i10 >> 3;
                    WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i1117 & 112) | (i1117 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                    jm2VarStartRestartGroup.endNode();
                    if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z7) {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    z8 = z4;
                    z3 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
                }
            }
            i4 |= 1572864;
            i10 = i4;
            if ((599187 & i10) == 599186) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    do2 do2Var14 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var14);
                    objRememberedValue = do2Var14;
                }
                coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                androidx.compose.ui.e.a aVar118 = androidx.compose.ui.e.m0;
                iy9 iy9VarMaybeCachedBoxMeasurePolicy14 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap14 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier14 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar118);
                hm2.a aVar119 = hm2.p;
                constructor = aVar119.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy14, aVar119.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap14, aVar119.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar119.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier14, aVar119.getSetModifier());
                androidx.compose.foundation.layout.e eVar18 = androidx.compose.foundation.layout.e.a;
                if (iu0Var.isVisible()) {
                    jm2VarStartRestartGroup.startReplaceGroup(136814616);
                    int i1118 = i10 >> 3;
                    z6 = false;
                    TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i1118 & 112) | (i1118 & 7168) | ((i10 << 9) & 57344));
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    z6 = false;
                    jm2VarStartRestartGroup.startReplaceGroup(137044295);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                int i1119 = i10 >> 3;
                WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i1119 & 112) | (i1119 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                jm2VarStartRestartGroup.endNode();
                if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z7) {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                z8 = z4;
                z3 = z5;
            } else {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    do2 do2Var15 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var15);
                    objRememberedValue = do2Var15;
                }
                coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                androidx.compose.ui.e.a aVar1110 = androidx.compose.ui.e.m0;
                iy9 iy9VarMaybeCachedBoxMeasurePolicy15 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap15 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier15 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar1110);
                hm2.a aVar1111 = hm2.p;
                constructor = aVar1111.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy15, aVar1111.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap15, aVar1111.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar1111.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier15, aVar1111.getSetModifier());
                androidx.compose.foundation.layout.e eVar19 = androidx.compose.foundation.layout.e.a;
                if (iu0Var.isVisible()) {
                    jm2VarStartRestartGroup.startReplaceGroup(136814616);
                    int i11110 = i10 >> 3;
                    z6 = false;
                    TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i11110 & 112) | (i11110 & 7168) | ((i10 << 9) & 57344));
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    z6 = false;
                    jm2VarStartRestartGroup.startReplaceGroup(137044295);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                int i11111 = i10 >> 3;
                WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i11111 & 112) | (i11111 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                jm2VarStartRestartGroup.endNode();
                if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z7) {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                z8 = z4;
                z3 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
            }
        }
        i4 |= gu1.l;
        eVar2 = eVar;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                z3 = z;
                if (jm2VarStartRestartGroup.changed(z3)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    z4 = z2;
                    if (jm2VarStartRestartGroup.changed(z4)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                if ((i3 & 64) != 0) {
                    if ((i2 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(wm6Var2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i4 |= i9;
                    }
                    i10 = i4;
                    if ((599187 & i10) == 599186) {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            do2 do2Var16 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var16);
                            objRememberedValue = do2Var16;
                        }
                        coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                        androidx.compose.ui.e.a aVar1112 = androidx.compose.ui.e.m0;
                        iy9 iy9VarMaybeCachedBoxMeasurePolicy16 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap16 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier16 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar1112);
                        hm2.a aVar1113 = hm2.p;
                        constructor = aVar1113.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy16, aVar1113.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap16, aVar1113.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar1113.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier16, aVar1113.getSetModifier());
                        androidx.compose.foundation.layout.e eVar110 = androidx.compose.foundation.layout.e.a;
                        if (iu0Var.isVisible()) {
                            jm2VarStartRestartGroup.startReplaceGroup(136814616);
                            int i11112 = i10 >> 3;
                            z6 = false;
                            TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i11112 & 112) | (i11112 & 7168) | ((i10 << 9) & 57344));
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            z6 = false;
                            jm2VarStartRestartGroup.startReplaceGroup(137044295);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        int i11113 = i10 >> 3;
                        WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i11113 & 112) | (i11113 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                        jm2VarStartRestartGroup.endNode();
                        if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z7) {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        z8 = z4;
                        z3 = z5;
                    } else {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        aVar = jm2.a;
                        if (objRememberedValue == aVar.getEmpty()) {
                            do2 do2Var17 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                            jm2VarStartRestartGroup.updateRememberedValue(do2Var17);
                            objRememberedValue = do2Var17;
                        }
                        coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                        androidx.compose.ui.e.a aVar1114 = androidx.compose.ui.e.m0;
                        iy9 iy9VarMaybeCachedBoxMeasurePolicy17 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap17 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier17 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar1114);
                        hm2.a aVar1115 = hm2.p;
                        constructor = aVar1115.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy17, aVar1115.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap17, aVar1115.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar1115.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier17, aVar1115.getSetModifier());
                        androidx.compose.foundation.layout.e eVar111 = androidx.compose.foundation.layout.e.a;
                        if (iu0Var.isVisible()) {
                            jm2VarStartRestartGroup.startReplaceGroup(136814616);
                            int i11114 = i10 >> 3;
                            z6 = false;
                            TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i11114 & 112) | (i11114 & 7168) | ((i10 << 9) & 57344));
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            z6 = false;
                            jm2VarStartRestartGroup.startReplaceGroup(137044295);
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        int i11115 = i10 >> 3;
                        WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i11115 & 112) | (i11115 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                        jm2VarStartRestartGroup.endNode();
                        if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                        }
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z7) {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new a(iu0Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        z8 = z4;
                        z3 = z5;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
                    }
                }
                i4 |= 1572864;
                i10 = i4;
                if ((599187 & i10) == 599186) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        do2 do2Var18 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var18);
                        objRememberedValue = do2Var18;
                    }
                    coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                    androidx.compose.ui.e.a aVar1116 = androidx.compose.ui.e.m0;
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy18 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap18 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier18 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar1116);
                    hm2.a aVar1117 = hm2.p;
                    constructor = aVar1117.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy18, aVar1117.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap18, aVar1117.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar1117.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier18, aVar1117.getSetModifier());
                    androidx.compose.foundation.layout.e eVar112 = androidx.compose.foundation.layout.e.a;
                    if (iu0Var.isVisible()) {
                        jm2VarStartRestartGroup.startReplaceGroup(136814616);
                        int i11116 = i10 >> 3;
                        z6 = false;
                        TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i11116 & 112) | (i11116 & 7168) | ((i10 << 9) & 57344));
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        z6 = false;
                        jm2VarStartRestartGroup.startReplaceGroup(137044295);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    int i11117 = i10 >> 3;
                    WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i11117 & 112) | (i11117 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                    jm2VarStartRestartGroup.endNode();
                    if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z7) {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    z8 = z4;
                    z3 = z5;
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        do2 do2Var19 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var19);
                        objRememberedValue = do2Var19;
                    }
                    coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                    androidx.compose.ui.e.a aVar1118 = androidx.compose.ui.e.m0;
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy19 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap19 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier19 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar1118);
                    hm2.a aVar1119 = hm2.p;
                    constructor = aVar1119.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy19, aVar1119.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap19, aVar1119.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar1119.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier19, aVar1119.getSetModifier());
                    androidx.compose.foundation.layout.e eVar113 = androidx.compose.foundation.layout.e.a;
                    if (iu0Var.isVisible()) {
                        jm2VarStartRestartGroup.startReplaceGroup(136814616);
                        int i11118 = i10 >> 3;
                        z6 = false;
                        TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i11118 & 112) | (i11118 & 7168) | ((i10 << 9) & 57344));
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        z6 = false;
                        jm2VarStartRestartGroup.startReplaceGroup(137044295);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    int i11119 = i10 >> 3;
                    WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i11119 & 112) | (i11119 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                    jm2VarStartRestartGroup.endNode();
                    if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z7) {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    z8 = z4;
                    z3 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
                }
            }
            i4 |= androidx.profileinstaller.d.c.k;
            z4 = z2;
            if ((i3 & 64) != 0) {
                if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i4 |= i9;
                }
                i10 = i4;
                if ((599187 & i10) == 599186) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        do2 do2Var110 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var110);
                        objRememberedValue = do2Var110;
                    }
                    coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                    androidx.compose.ui.e.a aVar11110 = androidx.compose.ui.e.m0;
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy110 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap110 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier110 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar11110);
                    hm2.a aVar11111 = hm2.p;
                    constructor = aVar11111.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy110, aVar11111.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap110, aVar11111.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar11111.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier110, aVar11111.getSetModifier());
                    androidx.compose.foundation.layout.e eVar114 = androidx.compose.foundation.layout.e.a;
                    if (iu0Var.isVisible()) {
                        jm2VarStartRestartGroup.startReplaceGroup(136814616);
                        int i111110 = i10 >> 3;
                        z6 = false;
                        TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i111110 & 112) | (i111110 & 7168) | ((i10 << 9) & 57344));
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        z6 = false;
                        jm2VarStartRestartGroup.startReplaceGroup(137044295);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    int i111111 = i10 >> 3;
                    WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i111111 & 112) | (i111111 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                    jm2VarStartRestartGroup.endNode();
                    if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z7) {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    z8 = z4;
                    z3 = z5;
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        do2 do2Var111 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var111);
                        objRememberedValue = do2Var111;
                    }
                    coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                    androidx.compose.ui.e.a aVar11112 = androidx.compose.ui.e.m0;
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy111 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap111 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier111 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar11112);
                    hm2.a aVar11113 = hm2.p;
                    constructor = aVar11113.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy111, aVar11113.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap111, aVar11113.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar11113.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier111, aVar11113.getSetModifier());
                    androidx.compose.foundation.layout.e eVar115 = androidx.compose.foundation.layout.e.a;
                    if (iu0Var.isVisible()) {
                        jm2VarStartRestartGroup.startReplaceGroup(136814616);
                        int i111112 = i10 >> 3;
                        z6 = false;
                        TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i111112 & 112) | (i111112 & 7168) | ((i10 << 9) & 57344));
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        z6 = false;
                        jm2VarStartRestartGroup.startReplaceGroup(137044295);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    int i111113 = i10 >> 3;
                    WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i111113 & 112) | (i111113 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                    jm2VarStartRestartGroup.endNode();
                    if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z7) {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    z8 = z4;
                    z3 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
                }
            }
            i4 |= 1572864;
            i10 = i4;
            if ((599187 & i10) == 599186) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    do2 do2Var112 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var112);
                    objRememberedValue = do2Var112;
                }
                coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                androidx.compose.ui.e.a aVar11114 = androidx.compose.ui.e.m0;
                iy9 iy9VarMaybeCachedBoxMeasurePolicy112 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap112 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier112 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar11114);
                hm2.a aVar11115 = hm2.p;
                constructor = aVar11115.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy112, aVar11115.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap112, aVar11115.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar11115.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier112, aVar11115.getSetModifier());
                androidx.compose.foundation.layout.e eVar116 = androidx.compose.foundation.layout.e.a;
                if (iu0Var.isVisible()) {
                    jm2VarStartRestartGroup.startReplaceGroup(136814616);
                    int i111114 = i10 >> 3;
                    z6 = false;
                    TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i111114 & 112) | (i111114 & 7168) | ((i10 << 9) & 57344));
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    z6 = false;
                    jm2VarStartRestartGroup.startReplaceGroup(137044295);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                int i111115 = i10 >> 3;
                WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i111115 & 112) | (i111115 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                jm2VarStartRestartGroup.endNode();
                if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z7) {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                z8 = z4;
                z3 = z5;
            } else {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    do2 do2Var113 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var113);
                    objRememberedValue = do2Var113;
                }
                coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                androidx.compose.ui.e.a aVar11116 = androidx.compose.ui.e.m0;
                iy9 iy9VarMaybeCachedBoxMeasurePolicy113 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap113 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier113 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar11116);
                hm2.a aVar11117 = hm2.p;
                constructor = aVar11117.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy113, aVar11117.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap113, aVar11117.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar11117.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier113, aVar11117.getSetModifier());
                androidx.compose.foundation.layout.e eVar117 = androidx.compose.foundation.layout.e.a;
                if (iu0Var.isVisible()) {
                    jm2VarStartRestartGroup.startReplaceGroup(136814616);
                    int i111116 = i10 >> 3;
                    z6 = false;
                    TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i111116 & 112) | (i111116 & 7168) | ((i10 << 9) & 57344));
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    z6 = false;
                    jm2VarStartRestartGroup.startReplaceGroup(137044295);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                int i111117 = i10 >> 3;
                WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i111117 & 112) | (i111117 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                jm2VarStartRestartGroup.endNode();
                if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z7) {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                z8 = z4;
                z3 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        z3 = z;
        i7 = i3 & 32;
        if (i7 != 0) {
            if ((196608 & i2) == 0) {
                z4 = z2;
                if (jm2VarStartRestartGroup.changed(z4)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
            if ((i3 & 64) != 0) {
                if ((i2 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i4 |= i9;
                }
                i10 = i4;
                if ((599187 & i10) == 599186) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        do2 do2Var114 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var114);
                        objRememberedValue = do2Var114;
                    }
                    coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                    androidx.compose.ui.e.a aVar11118 = androidx.compose.ui.e.m0;
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy114 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap114 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier114 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar11118);
                    hm2.a aVar11119 = hm2.p;
                    constructor = aVar11119.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy114, aVar11119.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap114, aVar11119.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar11119.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier114, aVar11119.getSetModifier());
                    androidx.compose.foundation.layout.e eVar118 = androidx.compose.foundation.layout.e.a;
                    if (iu0Var.isVisible()) {
                        jm2VarStartRestartGroup.startReplaceGroup(136814616);
                        int i111118 = i10 >> 3;
                        z6 = false;
                        TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i111118 & 112) | (i111118 & 7168) | ((i10 << 9) & 57344));
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        z6 = false;
                        jm2VarStartRestartGroup.startReplaceGroup(137044295);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    int i111119 = i10 >> 3;
                    WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i111119 & 112) | (i111119 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                    jm2VarStartRestartGroup.endNode();
                    if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z7) {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    z8 = z4;
                    z3 = z5;
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    aVar = jm2.a;
                    if (objRememberedValue == aVar.getEmpty()) {
                        do2 do2Var115 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                        jm2VarStartRestartGroup.updateRememberedValue(do2Var115);
                        objRememberedValue = do2Var115;
                    }
                    coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                    androidx.compose.ui.e.a aVar111110 = androidx.compose.ui.e.m0;
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy115 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap115 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier115 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar111110);
                    hm2.a aVar111111 = hm2.p;
                    constructor = aVar111111.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy115, aVar111111.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap115, aVar111111.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar111111.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier115, aVar111111.getSetModifier());
                    androidx.compose.foundation.layout.e eVar119 = androidx.compose.foundation.layout.e.a;
                    if (iu0Var.isVisible()) {
                        jm2VarStartRestartGroup.startReplaceGroup(136814616);
                        int i1111110 = i10 >> 3;
                        z6 = false;
                        TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i1111110 & 112) | (i1111110 & 7168) | ((i10 << 9) & 57344));
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        z6 = false;
                        jm2VarStartRestartGroup.startReplaceGroup(137044295);
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    int i1111111 = i10 >> 3;
                    WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i1111111 & 112) | (i1111111 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                    jm2VarStartRestartGroup.endNode();
                    if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                    }
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z7) {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new a(iu0Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    z8 = z4;
                    z3 = z5;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
                }
            }
            i4 |= 1572864;
            i10 = i4;
            if ((599187 & i10) == 599186) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    do2 do2Var116 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var116);
                    objRememberedValue = do2Var116;
                }
                coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                androidx.compose.ui.e.a aVar111112 = androidx.compose.ui.e.m0;
                iy9 iy9VarMaybeCachedBoxMeasurePolicy116 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap116 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier116 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar111112);
                hm2.a aVar111113 = hm2.p;
                constructor = aVar111113.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy116, aVar111113.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap116, aVar111113.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar111113.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier116, aVar111113.getSetModifier());
                androidx.compose.foundation.layout.e eVar1110 = androidx.compose.foundation.layout.e.a;
                if (iu0Var.isVisible()) {
                    jm2VarStartRestartGroup.startReplaceGroup(136814616);
                    int i1111112 = i10 >> 3;
                    z6 = false;
                    TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i1111112 & 112) | (i1111112 & 7168) | ((i10 << 9) & 57344));
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    z6 = false;
                    jm2VarStartRestartGroup.startReplaceGroup(137044295);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                int i1111113 = i10 >> 3;
                WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i1111113 & 112) | (i1111113 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                jm2VarStartRestartGroup.endNode();
                if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z7) {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                z8 = z4;
                z3 = z5;
            } else {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    do2 do2Var117 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var117);
                    objRememberedValue = do2Var117;
                }
                coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                androidx.compose.ui.e.a aVar111114 = androidx.compose.ui.e.m0;
                iy9 iy9VarMaybeCachedBoxMeasurePolicy117 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap117 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier117 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar111114);
                hm2.a aVar111115 = hm2.p;
                constructor = aVar111115.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy117, aVar111115.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap117, aVar111115.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar111115.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier117, aVar111115.getSetModifier());
                androidx.compose.foundation.layout.e eVar1111 = androidx.compose.foundation.layout.e.a;
                if (iu0Var.isVisible()) {
                    jm2VarStartRestartGroup.startReplaceGroup(136814616);
                    int i1111114 = i10 >> 3;
                    z6 = false;
                    TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i1111114 & 112) | (i1111114 & 7168) | ((i10 << 9) & 57344));
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    z6 = false;
                    jm2VarStartRestartGroup.startReplaceGroup(137044295);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                int i1111115 = i10 >> 3;
                WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i1111115 & 112) | (i1111115 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                jm2VarStartRestartGroup.endNode();
                if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z7) {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                z8 = z4;
                z3 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
            }
        }
        i4 |= androidx.profileinstaller.d.c.k;
        z4 = z2;
        if ((i3 & 64) != 0) {
            if ((i2 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(wm6Var2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i4 |= i9;
            }
            i10 = i4;
            if ((599187 & i10) == 599186) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    do2 do2Var118 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var118);
                    objRememberedValue = do2Var118;
                }
                coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                androidx.compose.ui.e.a aVar111116 = androidx.compose.ui.e.m0;
                iy9 iy9VarMaybeCachedBoxMeasurePolicy118 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap118 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier118 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar111116);
                hm2.a aVar111117 = hm2.p;
                constructor = aVar111117.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy118, aVar111117.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap118, aVar111117.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar111117.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier118, aVar111117.getSetModifier());
                androidx.compose.foundation.layout.e eVar1112 = androidx.compose.foundation.layout.e.a;
                if (iu0Var.isVisible()) {
                    jm2VarStartRestartGroup.startReplaceGroup(136814616);
                    int i1111116 = i10 >> 3;
                    z6 = false;
                    TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i1111116 & 112) | (i1111116 & 7168) | ((i10 << 9) & 57344));
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    z6 = false;
                    jm2VarStartRestartGroup.startReplaceGroup(137044295);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                int i1111117 = i10 >> 3;
                WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i1111117 & 112) | (i1111117 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                jm2VarStartRestartGroup.endNode();
                if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z7) {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                z8 = z4;
                z3 = z5;
            } else {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                aVar = jm2.a;
                if (objRememberedValue == aVar.getEmpty()) {
                    do2 do2Var119 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                    jm2VarStartRestartGroup.updateRememberedValue(do2Var119);
                    objRememberedValue = do2Var119;
                }
                coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
                androidx.compose.ui.e.a aVar111118 = androidx.compose.ui.e.m0;
                iy9 iy9VarMaybeCachedBoxMeasurePolicy119 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap119 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier119 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar111118);
                hm2.a aVar111119 = hm2.p;
                constructor = aVar111119.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy119, aVar111119.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap119, aVar111119.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar111119.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier119, aVar111119.getSetModifier());
                androidx.compose.foundation.layout.e eVar1113 = androidx.compose.foundation.layout.e.a;
                if (iu0Var.isVisible()) {
                    jm2VarStartRestartGroup.startReplaceGroup(136814616);
                    int i1111118 = i10 >> 3;
                    z6 = false;
                    TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i1111118 & 112) | (i1111118 & 7168) | ((i10 << 9) & 57344));
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    z6 = false;
                    jm2VarStartRestartGroup.startReplaceGroup(137044295);
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                int i1111119 = i10 >> 3;
                WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i1111119 & 112) | (i1111119 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
                jm2VarStartRestartGroup.endNode();
                if ((i10 & androidx.mediarouter.media.j.b) != 256) {
                }
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z7) {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new a(iu0Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                z8 = z4;
                z3 = z5;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
            }
        }
        i4 |= 1572864;
        i10 = i4;
        if ((599187 & i10) == 599186) {
            if (i11 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                z5 = true;
            } else {
                z5 = z3;
            }
            if (i7 != 0) {
                z4 = true;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
            }
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                do2 do2Var1110 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                jm2VarStartRestartGroup.updateRememberedValue(do2Var1110);
                objRememberedValue = do2Var1110;
            }
            coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
            androidx.compose.ui.e.a aVar1111110 = androidx.compose.ui.e.m0;
            iy9 iy9VarMaybeCachedBoxMeasurePolicy1110 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap1110 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier1110 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar1111110);
            hm2.a aVar1111111 = hm2.p;
            constructor = aVar1111111.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy1110, aVar1111111.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap1110, aVar1111111.getSetResolvedCompositionLocals());
            setCompositeKeyHash = aVar1111111.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier1110, aVar1111111.getSetModifier());
            androidx.compose.foundation.layout.e eVar1114 = androidx.compose.foundation.layout.e.a;
            if (iu0Var.isVisible()) {
                jm2VarStartRestartGroup.startReplaceGroup(136814616);
                int i11111110 = i10 >> 3;
                z6 = false;
                TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i11111110 & 112) | (i11111110 & 7168) | ((i10 << 9) & 57344));
                jm2VarStartRestartGroup.endReplaceGroup();
            } else {
                z6 = false;
                jm2VarStartRestartGroup.startReplaceGroup(137044295);
                jm2VarStartRestartGroup.endReplaceGroup();
            }
            int i11111111 = i10 >> 3;
            WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i11111111 & 112) | (i11111111 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
            jm2VarStartRestartGroup.endNode();
            if ((i10 & androidx.mediarouter.media.j.b) != 256) {
            }
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (z7) {
                objRememberedValue2 = new a(iu0Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new a(iu0Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            z8 = z4;
            z3 = z5;
        } else {
            if (i11 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                z5 = true;
            } else {
                z5 = z3;
            }
            if (i7 != 0) {
                z4 = true;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-868234445, i10, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
            }
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                do2 do2Var1111 = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                jm2VarStartRestartGroup.updateRememberedValue(do2Var1111);
                objRememberedValue = do2Var1111;
            }
            coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
            androidx.compose.ui.e.a aVar1111112 = androidx.compose.ui.e.m0;
            iy9 iy9VarMaybeCachedBoxMeasurePolicy1111 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap1111 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier1111 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, aVar1111112);
            hm2.a aVar1111113 = hm2.p;
            constructor = aVar1111113.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy1111, aVar1111113.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap1111, aVar1111113.getSetResolvedCompositionLocals());
            setCompositeKeyHash = aVar1111113.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier1111, aVar1111113.getSetModifier());
            androidx.compose.foundation.layout.e eVar1115 = androidx.compose.foundation.layout.e.a;
            if (iu0Var.isVisible()) {
                jm2VarStartRestartGroup.startReplaceGroup(136814616);
                int i11111112 = i10 >> 3;
                z6 = false;
                TooltipPopup(encVar, iu0Var, coroutineScope, z5, wm6Var, jm2VarStartRestartGroup, (i10 & 14) | (i11111112 & 112) | (i11111112 & 7168) | ((i10 << 9) & 57344));
                jm2VarStartRestartGroup.endReplaceGroup();
            } else {
                z6 = false;
                jm2VarStartRestartGroup.startReplaceGroup(137044295);
                jm2VarStartRestartGroup.endReplaceGroup();
            }
            int i11111113 = i10 >> 3;
            WrappedAnchor(z4, iu0Var, eVar3, wm6Var2, jm2VarStartRestartGroup, ((i10 >> 15) & 14) | (i11111113 & 112) | (i11111113 & androidx.mediarouter.media.j.b) | ((i10 >> 9) & 7168), 0);
            jm2VarStartRestartGroup.endNode();
            if ((i10 & androidx.mediarouter.media.j.b) != 256) {
            }
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (z7) {
                objRememberedValue2 = new a(iu0Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new a(iu0Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            dp4.DisposableEffect(iu0Var, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, (i10 >> 6) & 14);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            z8 = z4;
            z3 = z5;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(encVar, wm6Var, iu0Var, eVar4, z3, z8, wm6Var2, i2, i3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void TooltipPopup(enc encVar, iu0 iu0Var, r13 r13Var, boolean z, wm6<? super jm2, ? super Integer, u1h> wm6Var, jm2 jm2Var, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-73658727);
        if ((i2 & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(encVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(iu0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(r13Var) ? 256 : 128;
        }
        if ((i2 & gu1.l) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-73658727, i3, -1, "androidx.compose.foundation.TooltipPopup (BasicTooltip.android.kt:124)");
            }
            String strStringResource = ukf.stringResource(R.string.tooltip_description, jm2VarStartRestartGroup, 0);
            boolean zChangedInstance = jm2VarStartRestartGroup.changedInstance(r13Var) | ((i3 & 112) == 32);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new C0039c(iu0Var, r13Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mu.Popup(encVar, (dm6) objRememberedValue, new fnc(z, false, false, false, 14, (oo3) null), wk2.rememberComposableLambda(-1147839433, true, new d(strStringResource, wm6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i3 & 14) | gu1.l, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new e(encVar, iu0Var, r13Var, z, wm6Var, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void WrappedAnchor(boolean z, iu0 iu0Var, androidx.compose.ui.e eVar, wm6<? super jm2, ? super Integer, u1h> wm6Var, jm2 jm2Var, int i2, int i3) {
        int i4;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1712976033);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changed(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= jm2VarStartRestartGroup.changed(iu0Var) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= jm2VarStartRestartGroup.changed(eVar) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= gu1.l;
        } else if ((i2 & gu1.l) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i5 != 0) {
                eVar = androidx.compose.ui.e.m0;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1712976033, i4, -1, "androidx.compose.foundation.WrappedAnchor (BasicTooltip.android.kt:107)");
            }
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                do2 do2Var = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
                jm2VarStartRestartGroup.updateRememberedValue(do2Var);
                objRememberedValue = do2Var;
            }
            androidx.compose.ui.e eVarAnchorSemantics = anchorSemantics(handleGestures(eVar, z, iu0Var), ukf.stringResource(R.string.tooltip_label, jm2VarStartRestartGroup, 0), z, iu0Var, ((do2) objRememberedValue).getCoroutineScope());
            iy9 iy9VarMaybeCachedBoxMeasurePolicy = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
            int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarAnchorSemantics);
            hm2.a aVar = hm2.p;
            dm6<hm2> constructor = aVar.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy, aVar.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
            wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
            androidx.compose.foundation.layout.e eVar2 = androidx.compose.foundation.layout.e.a;
            wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i4 >> 9) & 14));
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        androidx.compose.ui.e eVar3 = eVar;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new f(z, iu0Var, eVar3, wm6Var, i2, i3));
        }
    }

    private static final androidx.compose.ui.e anchorSemantics(androidx.compose.ui.e eVar, String str, boolean z, iu0 iu0Var, r13 r13Var) {
        return z ? pee.semantics(eVar, true, new g(str, r13Var, iu0Var)) : eVar;
    }

    private static final androidx.compose.ui.e handleGestures(androidx.compose.ui.e eVar, boolean z, iu0 iu0Var) {
        return z ? zrf.pointerInput(zrf.pointerInput(eVar, iu0Var, new h(iu0Var, null)), iu0Var, new i(iu0Var, null)) : eVar;
    }
}
