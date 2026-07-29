package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.r;
import androidx.compose.ui.layout.t;
import androidx.compose.ui.window.PopupLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,980:1\n1223#2,6:981\n1223#2,6:991\n1223#2,6:997\n1223#2,6:1003\n1223#2,6:1009\n1223#2,6:1015\n1223#2,6:1021\n1223#2,6:1027\n77#3:987\n77#3:988\n77#3:989\n77#3:990\n78#4,6:1033\n85#4,4:1048\n89#4,2:1058\n93#4:1063\n78#4,6:1064\n85#4,4:1079\n89#4,2:1089\n93#4:1094\n368#5,9:1039\n377#5,3:1060\n368#5,9:1070\n377#5,3:1091\n4032#6,6:1052\n4032#6,6:1083\n81#7:1095\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n*L\n270#1:981,6\n311#1:991,6\n339#1:997,6\n354#1:1003,6\n363#1:1009,6\n375#1:1015,6\n388#1:1021,6\n396#1:1027,6\n304#1:987\n305#1:988\n306#1:989\n307#1:990\n385#1:1033,6\n385#1:1048,4\n385#1:1058,2\n385#1:1063\n438#1:1064,6\n438#1:1079,4\n438#1:1089,2\n438#1:1094\n385#1:1039,9\n385#1:1060,3\n438#1:1070,9\n438#1:1091,3\n385#1:1052,6\n438#1:1083,6\n309#1:1095\n*E\n"})
public final class mu {
    public static final int a = 262144;

    @dza
    public static final uzc<String> b = vn2.compositionLocalOf$default(null, a.a, 1, null);

    public static final class a extends ah8 implements dm6<String> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final String invoke() {
            return "DEFAULT_TEST_TAG";
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ om a;
        public final /* synthetic */ long b;
        public final /* synthetic */ dm6<u1h> c;
        public final /* synthetic */ fnc d;
        public final /* synthetic */ wm6<jm2, Integer, u1h> e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(om omVar, long j, dm6<u1h> dm6Var, fnc fncVar, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i, int i2) {
            super(2);
            this.a = omVar;
            this.b = j;
            this.c = dm6Var;
            this.d = fncVar;
            this.e = wm6Var;
            this.f = i;
            this.m = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            mu.m3307PopupK5zGePQ(this.a, this.b, this.c, this.d, this.e, jm2Var, oad.updateChangedFlags(this.f | 1), this.m);
        }
    }

    @p9f({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,980:1\n64#2,5:981\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n*L\n347#1:981,5\n*E\n"})
    public static final class c extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ PopupLayout a;
        public final /* synthetic */ dm6<u1h> b;
        public final /* synthetic */ fnc c;
        public final /* synthetic */ String d;
        public final /* synthetic */ ti8 e;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n*L\n1#1,497:1\n348#2,4:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ PopupLayout a;

            public a(PopupLayout popupLayout) {
                this.a = popupLayout;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.disposeComposition();
                this.a.dismiss();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PopupLayout popupLayout, dm6<u1h> dm6Var, fnc fncVar, String str, ti8 ti8Var) {
            super(1);
            this.a = popupLayout;
            this.b = dm6Var;
            this.c = fncVar;
            this.d = str;
            this.e = ti8Var;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            this.a.show();
            this.a.updateParameters(this.b, this.c, this.d, this.e);
            return new a(this.a);
        }
    }

    public static final class d extends ah8 implements dm6<u1h> {
        public final /* synthetic */ PopupLayout a;
        public final /* synthetic */ dm6<u1h> b;
        public final /* synthetic */ fnc c;
        public final /* synthetic */ String d;
        public final /* synthetic */ ti8 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PopupLayout popupLayout, dm6<u1h> dm6Var, fnc fncVar, String str, ti8 ti8Var) {
            super(0);
            this.a = popupLayout;
            this.b = dm6Var;
            this.c = fncVar;
            this.d = str;
            this.e = ti8Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.updateParameters(this.b, this.c, this.d, this.e);
        }
    }

    @p9f({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,980:1\n64#2,5:981\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n*L\n366#1:981,5\n*E\n"})
    public static final class e extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ PopupLayout a;
        public final /* synthetic */ enc b;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n*L\n1#1,497:1\n366#2:498\n*E\n"})
        public static final class a implements y84 {
            @Override // defpackage.y84
            public void dispose() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PopupLayout popupLayout, enc encVar) {
            super(1);
            this.a = popupLayout;
            this.b = encVar;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            this.a.setPositionProvider(this.b);
            this.a.updatePosition();
            return new a();
        }
    }

    @si3(c = "androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1", f = "AndroidPopup.android.kt", i = {0}, l = {377}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
    public static final class f extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ PopupLayout c;

        public static final class a extends ah8 implements gm6<Long, u1h> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(Long l) {
                invoke(l.longValue());
                return u1h.a;
            }

            public final void invoke(long j) {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(PopupLayout popupLayout, uy2<? super f> uy2Var) {
            super(2, uy2Var);
            this.c = popupLayout;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            f fVar = new f(this.c, uy2Var);
            fVar.b = obj;
            return fVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((f) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0029  */
        /* JADX WARN: Code duplicated, block: B:13:0x0035 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0033 -> B:14:0x0036). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r3.a
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r1 = r3.b
                r13 r1 = (defpackage.r13) r1
                defpackage.opd.throwOnFailure(r4)
                goto L36
            L13:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L1b:
                defpackage.opd.throwOnFailure(r4)
                java.lang.Object r4 = r3.b
                r13 r4 = (defpackage.r13) r4
                r1 = r4
            L23:
                boolean r4 = defpackage.s13.isActive(r1)
                if (r4 == 0) goto L3c
                mu$f$a r4 = mu.f.a.a
                r3.b = r1
                r3.a = r2
                java.lang.Object r4 = defpackage.no7.withInfiniteAnimationFrameNanos(r4, r3)
                if (r4 != r0) goto L36
                return r0
            L36:
                androidx.compose.ui.window.PopupLayout r4 = r3.c
                r4.pollForLocationOnScreenChange()
                goto L23
            L3c:
                u1h r4 = defpackage.u1h.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: mu.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class g extends ah8 implements gm6<ri8, u1h> {
        public final /* synthetic */ PopupLayout a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(PopupLayout popupLayout) {
            super(1);
            this.a = popupLayout;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ri8 ri8Var) {
            invoke2(ri8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ri8 ri8Var) {
            ri8 parentLayoutCoordinates = ri8Var.getParentLayoutCoordinates();
            t08.checkNotNull(parentLayoutCoordinates);
            this.a.updateParentLayoutCoordinates(parentLayoutCoordinates);
        }
    }

    public static final class h implements iy9 {
        public final /* synthetic */ PopupLayout a;
        public final /* synthetic */ ti8 b;

        public static final class a extends ah8 implements gm6<t.a, u1h> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                invoke2(aVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza t.a aVar) {
            }
        }

        public h(PopupLayout popupLayout, ti8 ti8Var) {
            this.a = popupLayout;
            this.b = ti8Var;
        }

        @Override // defpackage.iy9
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
            this.a.setParentLayoutDirection(this.b);
            return n.layout$default(nVar, 0, 0, null, a.a, 4, null);
        }
    }

    public static final class i extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ enc a;
        public final /* synthetic */ dm6<u1h> b;
        public final /* synthetic */ fnc c;
        public final /* synthetic */ wm6<jm2, Integer, u1h> d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(enc encVar, dm6<u1h> dm6Var, fnc fncVar, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i, int i2) {
            super(2);
            this.a = encVar;
            this.b = dm6Var;
            this.c = fncVar;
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
            mu.Popup(this.a, this.b, this.c, this.d, jm2Var, oad.updateChangedFlags(this.e | 1), this.f);
        }
    }

    public static final class j extends ah8 implements dm6<UUID> {
        public static final j a = new j();

        public j() {
            super(0);
        }

        @Override // defpackage.dm6
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    @p9f({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$popupLayout$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,980:1\n1223#2,6:981\n437#3,2:987\n465#3:1020\n78#4,6:989\n85#4,4:1004\n89#4,2:1014\n93#4:1019\n368#5,9:995\n377#5,3:1016\n4032#6,6:1008\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$popupLayout$1$1$1\n*L\n326#1:981,6\n322#1:987,2\n322#1:1020\n322#1:989,6\n322#1:1004,4\n322#1:1014,2\n322#1:1019\n322#1:995,9\n322#1:1016,3\n322#1:1008,6\n*E\n"})
    public static final class k extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ PopupLayout a;
        public final /* synthetic */ bff<wm6<jm2, Integer, u1h>> b;

        public static final class a extends ah8 implements gm6<dfe, u1h> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
                invoke2(dfeVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza dfe dfeVar) {
                afe.popup(dfeVar);
            }
        }

        public static final class b extends ah8 implements gm6<xu7, u1h> {
            public final /* synthetic */ PopupLayout a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(PopupLayout popupLayout) {
                super(1);
                this.a = popupLayout;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(xu7 xu7Var) {
                m3308invokeozmzZPI(xu7Var.m5252unboximpl());
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
            public final void m3308invokeozmzZPI(long j) {
                this.a.m729setPopupContentSizefhxjrPA(xu7.m5240boximpl(j));
                this.a.updatePosition();
            }
        }

        public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
            public final /* synthetic */ bff<wm6<jm2, Integer, u1h>> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(bff<? extends wm6<? super jm2, ? super Integer, u1h>> bffVar) {
                super(2);
                this.a = bffVar;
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
                    qm2.traceEventStart(606497925, i, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:332)");
                }
                mu.Popup$lambda$1(this.a).invoke(jm2Var, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(PopupLayout popupLayout, bff<? extends wm6<? super jm2, ? super Integer, u1h>> bffVar) {
            super(2);
            this.a = popupLayout;
            this.b = bffVar;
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
                qm2.traceEventStart(1302892335, i, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:321)");
            }
            androidx.compose.ui.e eVarSemantics$default = pee.semantics$default(androidx.compose.ui.e.m0, false, a.a, 1, null);
            boolean zChangedInstance = jm2Var.changedInstance(this.a);
            PopupLayout popupLayout = this.a;
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new b(popupLayout);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            androidx.compose.ui.e eVarAlpha = jn.alpha(r.onSizeChanged(eVarSemantics$default, (gm6) objRememberedValue), this.a.getCanCalculatePosition() ? 1.0f : 0.0f);
            uk2 uk2VarRememberComposableLambda = wk2.rememberComposableLambda(606497925, true, new c(this.b), jm2Var, 54);
            m mVar = m.a;
            int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var, 0);
            wn2 currentCompositionLocalMap = jm2Var.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2Var, eVarAlpha);
            hm2.a aVar = hm2.p;
            dm6<hm2> constructor = aVar.getConstructor();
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
            j5h.m2427setimpl(jm2VarM2420constructorimpl, mVar, aVar.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
            wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
            uk2VarRememberComposableLambda.invoke(jm2Var, 6);
            jm2Var.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class l extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ String a;
        public final /* synthetic */ wm6<jm2, Integer, u1h> b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(String str, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i) {
            super(2);
            this.a = str;
            this.b = wm6Var;
            this.c = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            mu.PopupTestTag(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1));
        }
    }

    @p9f({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$SimpleStack$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,980:1\n151#2,3:981\n33#2,4:984\n154#2,2:988\n38#2:990\n156#2:991\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$SimpleStack$1\n*L\n448#1:981,3\n448#1:984,4\n448#1:988,2\n448#1:990\n448#1:991\n*E\n"})
    public static final class m implements iy9 {
        public static final m a = new m();

        @p9f({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$SimpleStack$1$1\n*L\n1#1,980:1\n*E\n"})
        public static final class a extends ah8 implements gm6<t.a, u1h> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                invoke2(aVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza t.a aVar) {
            }
        }

        @p9f({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$SimpleStack$1$2\n*L\n1#1,980:1\n*E\n"})
        public static final class b extends ah8 implements gm6<t.a, u1h> {
            public final /* synthetic */ t a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(t tVar) {
                super(1);
                this.a = tVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                invoke2(aVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza t.a aVar) {
                t.a.placeRelative$default(aVar, this.a, 0, 0, 0.0f, 4, null);
            }
        }

        @p9f({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$SimpleStack$1$3\n*L\n1#1,980:1\n*E\n"})
        public static final class c extends ah8 implements gm6<t.a, u1h> {
            public final /* synthetic */ List<t> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(List<? extends t> list) {
                super(1);
                this.a = list;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                invoke2(aVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza t.a aVar) {
                int lastIndex = t82.getLastIndex(this.a);
                if (lastIndex < 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    t.a.placeRelative$default(aVar, this.a.get(i), 0, 0, 0.0f, 4, null);
                    if (i == lastIndex) {
                        return;
                    } else {
                        i++;
                    }
                }
            }
        }

        @Override // defpackage.iy9
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
            int i;
            int i2;
            int size = list.size();
            if (size == 0) {
                return n.layout$default(nVar, 0, 0, null, a.a, 4, null);
            }
            int i3 = 0;
            if (size == 1) {
                t tVarMo1911measureBRTryo0 = list.get(0).mo1911measureBRTryo0(j);
                return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new b(tVarMo1911measureBRTryo0), 4, null);
            }
            ArrayList arrayList = new ArrayList(list.size());
            int size2 = list.size();
            for (int i4 = 0; i4 < size2; i4++) {
                arrayList.add(list.get(i4).mo1911measureBRTryo0(j));
            }
            int lastIndex = t82.getLastIndex(arrayList);
            if (lastIndex >= 0) {
                int iMax = 0;
                int iMax2 = 0;
                while (true) {
                    t tVar = (t) arrayList.get(i3);
                    iMax = Math.max(iMax, tVar.getWidth());
                    iMax2 = Math.max(iMax2, tVar.getHeight());
                    if (i3 == lastIndex) {
                        break;
                    }
                    i3++;
                }
                i = iMax;
                i2 = iMax2;
            } else {
                i = 0;
                i2 = 0;
            }
            return n.layout$default(nVar, i, i2, null, new c(arrayList), 4, null);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r1v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v20 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v21 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r2v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r40v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r40v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v2 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @defpackage.sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @defpackage.rk2
    public static final void Popup(@defpackage.dza defpackage.enc r35, @defpackage.k1b defpackage.dm6<defpackage.u1h> r36, @defpackage.k1b defpackage.fnc r37, @defpackage.dza defpackage.wm6<? super defpackage.jm2, ? super java.lang.Integer, defpackage.u1h> r38, @defpackage.k1b defpackage.jm2 r39, int r40, int r41) {
        /*
            Method dump skipped, instruction units count: 770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu.Popup(enc, dm6, fnc, wm6, jm2, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wm6<jm2, Integer, u1h> Popup$lambda$1(bff<? extends wm6<? super jm2, ? super Integer, u1h>> bffVar) {
        return (wm6) bffVar.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0106  */
    /* JADX WARN: Code duplicated, block: B:93:0x0126  */
    /* JADX WARN: Code duplicated, block: B:97:0x0133  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    /* JADX INFO: renamed from: Popup-K5zGePQ, reason: not valid java name */
    public static final void m3307PopupK5zGePQ(@k1b om omVar, long j2, @k1b dm6<u1h> dm6Var, @k1b fnc fncVar, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        om omVar2;
        int i4;
        long jIntOffset;
        int i5;
        dm6<u1h> dm6Var2;
        int i6;
        int i7;
        fnc fncVar2;
        int i8;
        int i9;
        om topStart;
        oo3 oo3Var;
        dm6<u1h> dm6Var3;
        fnc fncVar3;
        boolean z;
        boolean z2;
        Object objRememberedValue;
        dm6<u1h> dm6Var4;
        fnc fncVar4;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(295309329);
        int i10 = i3 & 1;
        if (i10 != 0) {
            i4 = i2 | 6;
            omVar2 = omVar;
        } else if ((i2 & 6) == 0) {
            omVar2 = omVar;
            i4 = (jm2VarStartRestartGroup.changed(omVar2) ? 4 : 2) | i2;
        } else {
            omVar2 = omVar;
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 == 0) {
            if ((i2 & 48) == 0) {
                jIntOffset = j2;
                i4 |= jm2VarStartRestartGroup.changed(jIntOffset) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    dm6Var2 = dm6Var;
                    if (jm2VarStartRestartGroup.changedInstance(dm6Var2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & gu1.l) == 0) {
                        fncVar2 = fncVar;
                        if (jm2VarStartRestartGroup.changed(fncVar2)) {
                            i8 = 2048;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    if ((i3 & 16) != 0) {
                        if ((i2 & CpioConstants.C_ISBLK) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i4 |= i9;
                        }
                        if ((i4 & 9363) == 9362 || !jm2VarStartRestartGroup.getSkipping()) {
                            if (i10 != 0) {
                                topStart = om.a.getTopStart();
                            } else {
                                topStart = omVar2;
                            }
                            if (i11 != 0) {
                                jIntOffset = hu7.IntOffset(0, 0);
                            }
                            oo3Var = null;
                            if (i5 != 0) {
                                dm6Var3 = null;
                            } else {
                                dm6Var3 = dm6Var2;
                            }
                            if (i7 != 0) {
                                fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                            } else {
                                fncVar3 = fncVar2;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                            }
                            if ((i4 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            z2 = z | ((i4 & 112) == 32);
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (z2 || objRememberedValue == jm2.a.getEmpty()) {
                                objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            long j3 = jIntOffset;
                            Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            jIntOffset = j3;
                            dm6Var4 = dm6Var3;
                            fncVar4 = fncVar3;
                        } else {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            topStart = omVar2;
                            dm6Var4 = dm6Var2;
                            fncVar4 = fncVar2;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
                        }
                    }
                    i4 |= CpioConstants.C_ISBLK;
                    if ((i4 & 9363) == 9362) {
                        if (i10 != 0) {
                            topStart = om.a.getTopStart();
                        } else {
                            topStart = omVar2;
                        }
                        if (i11 != 0) {
                            jIntOffset = hu7.IntOffset(0, 0);
                        }
                        oo3Var = null;
                        if (i5 != 0) {
                            dm6Var3 = null;
                        } else {
                            dm6Var3 = dm6Var2;
                        }
                        if (i7 != 0) {
                            fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                        } else {
                            fncVar3 = fncVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i4 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 = z | ((i4 & 112) == 32);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        long j4 = jIntOffset;
                        Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        jIntOffset = j4;
                        dm6Var4 = dm6Var3;
                        fncVar4 = fncVar3;
                    } else {
                        if (i10 != 0) {
                            topStart = om.a.getTopStart();
                        } else {
                            topStart = omVar2;
                        }
                        if (i11 != 0) {
                            jIntOffset = hu7.IntOffset(0, 0);
                        }
                        oo3Var = null;
                        if (i5 != 0) {
                            dm6Var3 = null;
                        } else {
                            dm6Var3 = dm6Var2;
                        }
                        if (i7 != 0) {
                            fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                        } else {
                            fncVar3 = fncVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i4 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 = z | ((i4 & 112) == 32);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        long j5 = jIntOffset;
                        Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        jIntOffset = j5;
                        dm6Var4 = dm6Var3;
                        fncVar4 = fncVar3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
                    }
                }
                i4 |= gu1.l;
                fncVar2 = fncVar;
                if ((i3 & 16) != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 9363) == 9362) {
                        if (i10 != 0) {
                            topStart = om.a.getTopStart();
                        } else {
                            topStart = omVar2;
                        }
                        if (i11 != 0) {
                            jIntOffset = hu7.IntOffset(0, 0);
                        }
                        oo3Var = null;
                        if (i5 != 0) {
                            dm6Var3 = null;
                        } else {
                            dm6Var3 = dm6Var2;
                        }
                        if (i7 != 0) {
                            fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                        } else {
                            fncVar3 = fncVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i4 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 = z | ((i4 & 112) == 32);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        long j6 = jIntOffset;
                        Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        jIntOffset = j6;
                        dm6Var4 = dm6Var3;
                        fncVar4 = fncVar3;
                    } else {
                        if (i10 != 0) {
                            topStart = om.a.getTopStart();
                        } else {
                            topStart = omVar2;
                        }
                        if (i11 != 0) {
                            jIntOffset = hu7.IntOffset(0, 0);
                        }
                        oo3Var = null;
                        if (i5 != 0) {
                            dm6Var3 = null;
                        } else {
                            dm6Var3 = dm6Var2;
                        }
                        if (i7 != 0) {
                            fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                        } else {
                            fncVar3 = fncVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i4 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 = z | ((i4 & 112) == 32);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        long j7 = jIntOffset;
                        Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        jIntOffset = j7;
                        dm6Var4 = dm6Var3;
                        fncVar4 = fncVar3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                if ((i4 & 9363) == 9362) {
                    if (i10 != 0) {
                        topStart = om.a.getTopStart();
                    } else {
                        topStart = omVar2;
                    }
                    if (i11 != 0) {
                        jIntOffset = hu7.IntOffset(0, 0);
                    }
                    oo3Var = null;
                    if (i5 != 0) {
                        dm6Var3 = null;
                    } else {
                        dm6Var3 = dm6Var2;
                    }
                    if (i7 != 0) {
                        fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                    } else {
                        fncVar3 = fncVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | ((i4 & 112) == 32);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    long j8 = jIntOffset;
                    Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    jIntOffset = j8;
                    dm6Var4 = dm6Var3;
                    fncVar4 = fncVar3;
                } else {
                    if (i10 != 0) {
                        topStart = om.a.getTopStart();
                    } else {
                        topStart = omVar2;
                    }
                    if (i11 != 0) {
                        jIntOffset = hu7.IntOffset(0, 0);
                    }
                    oo3Var = null;
                    if (i5 != 0) {
                        dm6Var3 = null;
                    } else {
                        dm6Var3 = dm6Var2;
                    }
                    if (i7 != 0) {
                        fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                    } else {
                        fncVar3 = fncVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | ((i4 & 112) == 32);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    long j9 = jIntOffset;
                    Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    jIntOffset = j9;
                    dm6Var4 = dm6Var3;
                    fncVar4 = fncVar3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
                }
            }
            i4 |= 384;
            dm6Var2 = dm6Var;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & gu1.l) == 0) {
                    fncVar2 = fncVar;
                    if (jm2VarStartRestartGroup.changed(fncVar2)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                if ((i3 & 16) != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 9363) == 9362) {
                        if (i10 != 0) {
                            topStart = om.a.getTopStart();
                        } else {
                            topStart = omVar2;
                        }
                        if (i11 != 0) {
                            jIntOffset = hu7.IntOffset(0, 0);
                        }
                        oo3Var = null;
                        if (i5 != 0) {
                            dm6Var3 = null;
                        } else {
                            dm6Var3 = dm6Var2;
                        }
                        if (i7 != 0) {
                            fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                        } else {
                            fncVar3 = fncVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i4 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 = z | ((i4 & 112) == 32);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        long j10 = jIntOffset;
                        Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        jIntOffset = j10;
                        dm6Var4 = dm6Var3;
                        fncVar4 = fncVar3;
                    } else {
                        if (i10 != 0) {
                            topStart = om.a.getTopStart();
                        } else {
                            topStart = omVar2;
                        }
                        if (i11 != 0) {
                            jIntOffset = hu7.IntOffset(0, 0);
                        }
                        oo3Var = null;
                        if (i5 != 0) {
                            dm6Var3 = null;
                        } else {
                            dm6Var3 = dm6Var2;
                        }
                        if (i7 != 0) {
                            fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                        } else {
                            fncVar3 = fncVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i4 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 = z | ((i4 & 112) == 32);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        long j11 = jIntOffset;
                        Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        jIntOffset = j11;
                        dm6Var4 = dm6Var3;
                        fncVar4 = fncVar3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                if ((i4 & 9363) == 9362) {
                    if (i10 != 0) {
                        topStart = om.a.getTopStart();
                    } else {
                        topStart = omVar2;
                    }
                    if (i11 != 0) {
                        jIntOffset = hu7.IntOffset(0, 0);
                    }
                    oo3Var = null;
                    if (i5 != 0) {
                        dm6Var3 = null;
                    } else {
                        dm6Var3 = dm6Var2;
                    }
                    if (i7 != 0) {
                        fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                    } else {
                        fncVar3 = fncVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | ((i4 & 112) == 32);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    long j12 = jIntOffset;
                    Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    jIntOffset = j12;
                    dm6Var4 = dm6Var3;
                    fncVar4 = fncVar3;
                } else {
                    if (i10 != 0) {
                        topStart = om.a.getTopStart();
                    } else {
                        topStart = omVar2;
                    }
                    if (i11 != 0) {
                        jIntOffset = hu7.IntOffset(0, 0);
                    }
                    oo3Var = null;
                    if (i5 != 0) {
                        dm6Var3 = null;
                    } else {
                        dm6Var3 = dm6Var2;
                    }
                    if (i7 != 0) {
                        fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                    } else {
                        fncVar3 = fncVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | ((i4 & 112) == 32);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    long j13 = jIntOffset;
                    Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    jIntOffset = j13;
                    dm6Var4 = dm6Var3;
                    fncVar4 = fncVar3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            fncVar2 = fncVar;
            if ((i3 & 16) != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i4 & 9363) == 9362) {
                    if (i10 != 0) {
                        topStart = om.a.getTopStart();
                    } else {
                        topStart = omVar2;
                    }
                    if (i11 != 0) {
                        jIntOffset = hu7.IntOffset(0, 0);
                    }
                    oo3Var = null;
                    if (i5 != 0) {
                        dm6Var3 = null;
                    } else {
                        dm6Var3 = dm6Var2;
                    }
                    if (i7 != 0) {
                        fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                    } else {
                        fncVar3 = fncVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | ((i4 & 112) == 32);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    long j14 = jIntOffset;
                    Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    jIntOffset = j14;
                    dm6Var4 = dm6Var3;
                    fncVar4 = fncVar3;
                } else {
                    if (i10 != 0) {
                        topStart = om.a.getTopStart();
                    } else {
                        topStart = omVar2;
                    }
                    if (i11 != 0) {
                        jIntOffset = hu7.IntOffset(0, 0);
                    }
                    oo3Var = null;
                    if (i5 != 0) {
                        dm6Var3 = null;
                    } else {
                        dm6Var3 = dm6Var2;
                    }
                    if (i7 != 0) {
                        fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                    } else {
                        fncVar3 = fncVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | ((i4 & 112) == 32);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    long j15 = jIntOffset;
                    Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    jIntOffset = j15;
                    dm6Var4 = dm6Var3;
                    fncVar4 = fncVar3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            if ((i4 & 9363) == 9362) {
                if (i10 != 0) {
                    topStart = om.a.getTopStart();
                } else {
                    topStart = omVar2;
                }
                if (i11 != 0) {
                    jIntOffset = hu7.IntOffset(0, 0);
                }
                oo3Var = null;
                if (i5 != 0) {
                    dm6Var3 = null;
                } else {
                    dm6Var3 = dm6Var2;
                }
                if (i7 != 0) {
                    fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                } else {
                    fncVar3 = fncVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | ((i4 & 112) == 32);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                long j16 = jIntOffset;
                Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                jIntOffset = j16;
                dm6Var4 = dm6Var3;
                fncVar4 = fncVar3;
            } else {
                if (i10 != 0) {
                    topStart = om.a.getTopStart();
                } else {
                    topStart = omVar2;
                }
                if (i11 != 0) {
                    jIntOffset = hu7.IntOffset(0, 0);
                }
                oo3Var = null;
                if (i5 != 0) {
                    dm6Var3 = null;
                } else {
                    dm6Var3 = dm6Var2;
                }
                if (i7 != 0) {
                    fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                } else {
                    fncVar3 = fncVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | ((i4 & 112) == 32);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                long j17 = jIntOffset;
                Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                jIntOffset = j17;
                dm6Var4 = dm6Var3;
                fncVar4 = fncVar3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
            }
        }
        i4 |= 48;
        jIntOffset = j2;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                dm6Var2 = dm6Var;
                if (jm2VarStartRestartGroup.changedInstance(dm6Var2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & gu1.l) == 0) {
                    fncVar2 = fncVar;
                    if (jm2VarStartRestartGroup.changed(fncVar2)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                if ((i3 & 16) != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 9363) == 9362) {
                        if (i10 != 0) {
                            topStart = om.a.getTopStart();
                        } else {
                            topStart = omVar2;
                        }
                        if (i11 != 0) {
                            jIntOffset = hu7.IntOffset(0, 0);
                        }
                        oo3Var = null;
                        if (i5 != 0) {
                            dm6Var3 = null;
                        } else {
                            dm6Var3 = dm6Var2;
                        }
                        if (i7 != 0) {
                            fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                        } else {
                            fncVar3 = fncVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i4 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 = z | ((i4 & 112) == 32);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        long j18 = jIntOffset;
                        Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        jIntOffset = j18;
                        dm6Var4 = dm6Var3;
                        fncVar4 = fncVar3;
                    } else {
                        if (i10 != 0) {
                            topStart = om.a.getTopStart();
                        } else {
                            topStart = omVar2;
                        }
                        if (i11 != 0) {
                            jIntOffset = hu7.IntOffset(0, 0);
                        }
                        oo3Var = null;
                        if (i5 != 0) {
                            dm6Var3 = null;
                        } else {
                            dm6Var3 = dm6Var2;
                        }
                        if (i7 != 0) {
                            fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                        } else {
                            fncVar3 = fncVar2;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i4 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 = z | ((i4 & 112) == 32);
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z2) {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        long j19 = jIntOffset;
                        Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        jIntOffset = j19;
                        dm6Var4 = dm6Var3;
                        fncVar4 = fncVar3;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                if ((i4 & 9363) == 9362) {
                    if (i10 != 0) {
                        topStart = om.a.getTopStart();
                    } else {
                        topStart = omVar2;
                    }
                    if (i11 != 0) {
                        jIntOffset = hu7.IntOffset(0, 0);
                    }
                    oo3Var = null;
                    if (i5 != 0) {
                        dm6Var3 = null;
                    } else {
                        dm6Var3 = dm6Var2;
                    }
                    if (i7 != 0) {
                        fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                    } else {
                        fncVar3 = fncVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | ((i4 & 112) == 32);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    long j110 = jIntOffset;
                    Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    jIntOffset = j110;
                    dm6Var4 = dm6Var3;
                    fncVar4 = fncVar3;
                } else {
                    if (i10 != 0) {
                        topStart = om.a.getTopStart();
                    } else {
                        topStart = omVar2;
                    }
                    if (i11 != 0) {
                        jIntOffset = hu7.IntOffset(0, 0);
                    }
                    oo3Var = null;
                    if (i5 != 0) {
                        dm6Var3 = null;
                    } else {
                        dm6Var3 = dm6Var2;
                    }
                    if (i7 != 0) {
                        fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                    } else {
                        fncVar3 = fncVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | ((i4 & 112) == 32);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    long j111 = jIntOffset;
                    Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    jIntOffset = j111;
                    dm6Var4 = dm6Var3;
                    fncVar4 = fncVar3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
                }
            }
            i4 |= gu1.l;
            fncVar2 = fncVar;
            if ((i3 & 16) != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i4 & 9363) == 9362) {
                    if (i10 != 0) {
                        topStart = om.a.getTopStart();
                    } else {
                        topStart = omVar2;
                    }
                    if (i11 != 0) {
                        jIntOffset = hu7.IntOffset(0, 0);
                    }
                    oo3Var = null;
                    if (i5 != 0) {
                        dm6Var3 = null;
                    } else {
                        dm6Var3 = dm6Var2;
                    }
                    if (i7 != 0) {
                        fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                    } else {
                        fncVar3 = fncVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | ((i4 & 112) == 32);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    long j112 = jIntOffset;
                    Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    jIntOffset = j112;
                    dm6Var4 = dm6Var3;
                    fncVar4 = fncVar3;
                } else {
                    if (i10 != 0) {
                        topStart = om.a.getTopStart();
                    } else {
                        topStart = omVar2;
                    }
                    if (i11 != 0) {
                        jIntOffset = hu7.IntOffset(0, 0);
                    }
                    oo3Var = null;
                    if (i5 != 0) {
                        dm6Var3 = null;
                    } else {
                        dm6Var3 = dm6Var2;
                    }
                    if (i7 != 0) {
                        fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                    } else {
                        fncVar3 = fncVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | ((i4 & 112) == 32);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    long j113 = jIntOffset;
                    Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    jIntOffset = j113;
                    dm6Var4 = dm6Var3;
                    fncVar4 = fncVar3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            if ((i4 & 9363) == 9362) {
                if (i10 != 0) {
                    topStart = om.a.getTopStart();
                } else {
                    topStart = omVar2;
                }
                if (i11 != 0) {
                    jIntOffset = hu7.IntOffset(0, 0);
                }
                oo3Var = null;
                if (i5 != 0) {
                    dm6Var3 = null;
                } else {
                    dm6Var3 = dm6Var2;
                }
                if (i7 != 0) {
                    fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                } else {
                    fncVar3 = fncVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | ((i4 & 112) == 32);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                long j114 = jIntOffset;
                Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                jIntOffset = j114;
                dm6Var4 = dm6Var3;
                fncVar4 = fncVar3;
            } else {
                if (i10 != 0) {
                    topStart = om.a.getTopStart();
                } else {
                    topStart = omVar2;
                }
                if (i11 != 0) {
                    jIntOffset = hu7.IntOffset(0, 0);
                }
                oo3Var = null;
                if (i5 != 0) {
                    dm6Var3 = null;
                } else {
                    dm6Var3 = dm6Var2;
                }
                if (i7 != 0) {
                    fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                } else {
                    fncVar3 = fncVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | ((i4 & 112) == 32);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                long j115 = jIntOffset;
                Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                jIntOffset = j115;
                dm6Var4 = dm6Var3;
                fncVar4 = fncVar3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
            }
        }
        i4 |= 384;
        dm6Var2 = dm6Var;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & gu1.l) == 0) {
                fncVar2 = fncVar;
                if (jm2VarStartRestartGroup.changed(fncVar2)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            if ((i3 & 16) != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i4 & 9363) == 9362) {
                    if (i10 != 0) {
                        topStart = om.a.getTopStart();
                    } else {
                        topStart = omVar2;
                    }
                    if (i11 != 0) {
                        jIntOffset = hu7.IntOffset(0, 0);
                    }
                    oo3Var = null;
                    if (i5 != 0) {
                        dm6Var3 = null;
                    } else {
                        dm6Var3 = dm6Var2;
                    }
                    if (i7 != 0) {
                        fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                    } else {
                        fncVar3 = fncVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | ((i4 & 112) == 32);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    long j116 = jIntOffset;
                    Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    jIntOffset = j116;
                    dm6Var4 = dm6Var3;
                    fncVar4 = fncVar3;
                } else {
                    if (i10 != 0) {
                        topStart = om.a.getTopStart();
                    } else {
                        topStart = omVar2;
                    }
                    if (i11 != 0) {
                        jIntOffset = hu7.IntOffset(0, 0);
                    }
                    oo3Var = null;
                    if (i5 != 0) {
                        dm6Var3 = null;
                    } else {
                        dm6Var3 = dm6Var2;
                    }
                    if (i7 != 0) {
                        fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                    } else {
                        fncVar3 = fncVar2;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = z | ((i4 & 112) == 32);
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z2) {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    long j117 = jIntOffset;
                    Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    jIntOffset = j117;
                    dm6Var4 = dm6Var3;
                    fncVar4 = fncVar3;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            if ((i4 & 9363) == 9362) {
                if (i10 != 0) {
                    topStart = om.a.getTopStart();
                } else {
                    topStart = omVar2;
                }
                if (i11 != 0) {
                    jIntOffset = hu7.IntOffset(0, 0);
                }
                oo3Var = null;
                if (i5 != 0) {
                    dm6Var3 = null;
                } else {
                    dm6Var3 = dm6Var2;
                }
                if (i7 != 0) {
                    fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                } else {
                    fncVar3 = fncVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | ((i4 & 112) == 32);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                long j118 = jIntOffset;
                Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                jIntOffset = j118;
                dm6Var4 = dm6Var3;
                fncVar4 = fncVar3;
            } else {
                if (i10 != 0) {
                    topStart = om.a.getTopStart();
                } else {
                    topStart = omVar2;
                }
                if (i11 != 0) {
                    jIntOffset = hu7.IntOffset(0, 0);
                }
                oo3Var = null;
                if (i5 != 0) {
                    dm6Var3 = null;
                } else {
                    dm6Var3 = dm6Var2;
                }
                if (i7 != 0) {
                    fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                } else {
                    fncVar3 = fncVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | ((i4 & 112) == 32);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                long j119 = jIntOffset;
                Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                jIntOffset = j119;
                dm6Var4 = dm6Var3;
                fncVar4 = fncVar3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
            }
        }
        i4 |= gu1.l;
        fncVar2 = fncVar;
        if ((i3 & 16) != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            }
            if ((i4 & 9363) == 9362) {
                if (i10 != 0) {
                    topStart = om.a.getTopStart();
                } else {
                    topStart = omVar2;
                }
                if (i11 != 0) {
                    jIntOffset = hu7.IntOffset(0, 0);
                }
                oo3Var = null;
                if (i5 != 0) {
                    dm6Var3 = null;
                } else {
                    dm6Var3 = dm6Var2;
                }
                if (i7 != 0) {
                    fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                } else {
                    fncVar3 = fncVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | ((i4 & 112) == 32);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                long j1110 = jIntOffset;
                Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                jIntOffset = j1110;
                dm6Var4 = dm6Var3;
                fncVar4 = fncVar3;
            } else {
                if (i10 != 0) {
                    topStart = om.a.getTopStart();
                } else {
                    topStart = omVar2;
                }
                if (i11 != 0) {
                    jIntOffset = hu7.IntOffset(0, 0);
                }
                oo3Var = null;
                if (i5 != 0) {
                    dm6Var3 = null;
                } else {
                    dm6Var3 = dm6Var2;
                }
                if (i7 != 0) {
                    fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
                } else {
                    fncVar3 = fncVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = z | ((i4 & 112) == 32);
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z2) {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                long j1111 = jIntOffset;
                Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                jIntOffset = j1111;
                dm6Var4 = dm6Var3;
                fncVar4 = fncVar3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        if ((i4 & 9363) == 9362) {
            if (i10 != 0) {
                topStart = om.a.getTopStart();
            } else {
                topStart = omVar2;
            }
            if (i11 != 0) {
                jIntOffset = hu7.IntOffset(0, 0);
            }
            oo3Var = null;
            if (i5 != 0) {
                dm6Var3 = null;
            } else {
                dm6Var3 = dm6Var2;
            }
            if (i7 != 0) {
                fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
            } else {
                fncVar3 = fncVar2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
            }
            if ((i4 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            z2 = z | ((i4 & 112) == 32);
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z2) {
                objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            long j1112 = jIntOffset;
            Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jIntOffset = j1112;
            dm6Var4 = dm6Var3;
            fncVar4 = fncVar3;
        } else {
            if (i10 != 0) {
                topStart = om.a.getTopStart();
            } else {
                topStart = omVar2;
            }
            if (i11 != 0) {
                jIntOffset = hu7.IntOffset(0, 0);
            }
            oo3Var = null;
            if (i5 != 0) {
                dm6Var3 = null;
            } else {
                dm6Var3 = dm6Var2;
            }
            if (i7 != 0) {
                fncVar3 = new fnc(false, false, false, false, 15, (oo3) null);
            } else {
                fncVar3 = fncVar2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(295309329, i4, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
            }
            if ((i4 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            z2 = z | ((i4 & 112) == 32);
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z2) {
                objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new vm(topStart, jIntOffset, oo3Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            long j1113 = jIntOffset;
            Popup((vm) objRememberedValue, dm6Var3, fncVar3, wm6Var, jm2VarStartRestartGroup, (i4 >> 3) & 8176, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jIntOffset = j1113;
            dm6Var4 = dm6Var3;
            fncVar4 = fncVar3;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(topStart, jIntOffset, dm6Var4, fncVar4, wm6Var, i2, i3));
        }
    }

    @sk2(scheme = "[0[0]]")
    @rk2
    public static final void PopupTestTag(@dza String str, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-498879600);
        if ((i2 & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(str) ? 4 : 2) | i2;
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
                qm2.traceEventStart(-498879600, i3, -1, "androidx.compose.ui.window.PopupTestTag (AndroidPopup.android.kt:428)");
            }
            vn2.CompositionLocalProvider(b.provides(str), wm6Var, jm2VarStartRestartGroup, (i3 & 112) | yzc.i);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new l(str, wm6Var, i2));
        }
    }

    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    private static final void SimpleStack(androidx.compose.ui.e eVar, wm6<? super jm2, ? super Integer, u1h> wm6Var, jm2 jm2Var, int i2) {
        m mVar = m.a;
        int i3 = ((i2 << 3) & 112) | ((i2 >> 3) & 14) | 384;
        int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var, 0);
        wn2 currentCompositionLocalMap = jm2Var.getCurrentCompositionLocalMap();
        androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2Var, eVar);
        hm2.a aVar = hm2.p;
        dm6<hm2> constructor = aVar.getConstructor();
        int i4 = ((i3 << 6) & androidx.mediarouter.media.j.b) | 6;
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
        j5h.m2427setimpl(jm2VarM2420constructorimpl, mVar, aVar.getSetMeasurePolicy());
        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
        wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
        if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
        wm6Var.invoke(jm2Var, Integer.valueOf((i4 >> 6) & 14));
        jm2Var.endNode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int createFlags(boolean z, dbe dbeVar, boolean z2) {
        int i2 = !z ? 262152 : 262144;
        if (dbeVar == dbe.SecureOn) {
            i2 |= 8192;
        }
        return !z2 ? i2 | 512 : i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int flagsWithSecureFlagInherited(fnc fncVar, boolean z) {
        if (fncVar.getInheritSecurePolicy$ui_release() && z) {
            return fncVar.getFlags$ui_release() | 8192;
        }
        return (!fncVar.getInheritSecurePolicy$ui_release() || z) ? fncVar.getFlags$ui_release() : fncVar.getFlags$ui_release() & (-8193);
    }

    @dza
    public static final uzc<String> getLocalPopupTestTag() {
        return b;
    }

    public static final boolean isFlagSecureEnabled(@dza View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }

    @c0g
    public static final boolean isPopupLayout(@dza View view, @k1b String str) {
        return (view instanceof PopupLayout) && (str == null || t08.areEqual(str, ((PopupLayout) view).getTestTag()));
    }

    public static /* synthetic */ boolean isPopupLayout$default(View view, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        return isPopupLayout(view, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ru7 toIntBounds(Rect rect) {
        return new ru7(rect.left, rect.top, rect.right, rect.bottom);
    }
}
