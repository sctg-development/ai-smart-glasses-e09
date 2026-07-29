package androidx.compose.foundation;

import android.view.KeyEvent;
import defpackage.ah8;
import defpackage.an6;
import defpackage.asd;
import defpackage.bff;
import defpackage.crg;
import defpackage.dm6;
import defpackage.do7;
import defpackage.drg;
import defpackage.dza;
import defpackage.e9e;
import defpackage.gdd;
import defpackage.gm6;
import defpackage.h7h;
import defpackage.ho7;
import defpackage.j02;
import defpackage.jm2;
import defpackage.js7;
import defpackage.k1b;
import defpackage.kb2;
import defpackage.kd8;
import defpackage.kib;
import defpackage.lb2;
import defpackage.ms7;
import defpackage.of1;
import defpackage.opd;
import defpackage.p9f;
import defpackage.qm2;
import defpackage.r13;
import defpackage.rk2;
import defpackage.sd8;
import defpackage.si3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.u55;
import defpackage.uy2;
import defpackage.voa;
import defpackage.w08;
import defpackage.wd8;
import defpackage.wm6;
import defpackage.xsc;
import defpackage.xw7;
import defpackage.yrf;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,1301:1\n363#1,13:1303\n363#1,13:1317\n135#2:1302\n135#2:1316\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n182#1:1303,13\n336#1:1317,13\n105#1:1302\n242#1:1316\n*E\n"})
public final class d {

    @p9f({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickable$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1301:1\n77#2:1302\n1223#3,6:1303\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickable$2\n*L\n113#1:1302\n120#1:1303,6\n*E\n"})
    public static final class a extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ String b;
        public final /* synthetic */ asd c;
        public final /* synthetic */ dm6<u1h> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, String str, asd asdVar, dm6<u1h> dm6Var) {
            super(3);
            this.a = z;
            this.b = str;
            this.c = asdVar;
            this.d = dm6Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            voa voaVar;
            jm2Var.startReplaceGroup(-756081143);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-756081143, i, -1, "androidx.compose.foundation.clickable.<anonymous> (Clickable.kt:112)");
            }
            do7 do7Var = (do7) jm2Var.consume(androidx.compose.foundation.g.getLocalIndication());
            if (do7Var instanceof ho7) {
                jm2Var.startReplaceGroup(617140216);
                jm2Var.endReplaceGroup();
                voaVar = null;
            } else {
                jm2Var.startReplaceGroup(617248189);
                Object objRememberedValue = jm2Var.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    objRememberedValue = xw7.MutableInteractionSource();
                    jm2Var.updateRememberedValue(objRememberedValue);
                }
                voaVar = (voa) objRememberedValue;
                jm2Var.endReplaceGroup();
            }
            androidx.compose.ui.e eVarM258clickableO2vRcR0 = d.m258clickableO2vRcR0(androidx.compose.ui.e.m0, voaVar, do7Var, this.a, this.b, this.c, this.d);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarM258clickableO2vRcR0;
        }
    }

    @p9f({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,1301:1\n1223#2,6:1302\n186#3,7:1308\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n376#1:1302,6\n*E\n"})
    public static final class b extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ do7 a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ String c;
        public final /* synthetic */ asd d;
        public final /* synthetic */ dm6 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(do7 do7Var, boolean z, String str, asd asdVar, dm6 dm6Var) {
            super(3);
            this.a = do7Var;
            this.b = z;
            this.c = str;
            this.d = asdVar;
            this.e = dm6Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-1525724089);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1525724089, i, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:375)");
            }
            Object objRememberedValue = jm2Var.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = xw7.MutableInteractionSource();
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            voa voaVar = (voa) objRememberedValue;
            androidx.compose.ui.e eVarThen = androidx.compose.foundation.g.indication(androidx.compose.ui.e.m0, voaVar, this.a).then(new ClickableElement(voaVar, null, this.b, this.c, this.d, this.e, null));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarThen;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,178:1\n106#2,6:179\n*E\n"})
    public static final class c extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ String b;
        public final /* synthetic */ asd c;
        public final /* synthetic */ dm6 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, String str, asd asdVar, dm6 dm6Var) {
            super(1);
            this.a = z;
            this.b = str;
            this.c = asdVar;
            this.d = dm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("clickable");
            ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.valueOf(this.a));
            ms7Var.getProperties().set("onClickLabel", this.b);
            ms7Var.getProperties().set("role", this.c);
            ms7Var.getProperties().set("onClick", this.d);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.d$d, reason: collision with other inner class name */
    @p9f({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1301:1\n1223#2,6:1302\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n376#1:1302,6\n*E\n"})
    public static final class C0045d extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ do7 a;
        public final /* synthetic */ wm6<voa, ho7, androidx.compose.ui.e> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0045d(do7 do7Var, wm6<? super voa, ? super ho7, ? extends androidx.compose.ui.e> wm6Var) {
            super(3);
            this.a = do7Var;
            this.b = wm6Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-1525724089);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1525724089, i, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:375)");
            }
            Object objRememberedValue = jm2Var.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = xw7.MutableInteractionSource();
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            voa voaVar = (voa) objRememberedValue;
            androidx.compose.ui.e eVarThen = androidx.compose.foundation.g.indication(androidx.compose.ui.e.m0, voaVar, this.a).then(this.b.invoke(voaVar, null));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarThen;
        }
    }

    @p9f({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$combinedClickable$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1301:1\n77#2:1302\n1223#3,6:1303\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$combinedClickable$2\n*L\n253#1:1302\n260#1:1303,6\n*E\n"})
    public static final class e extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ String b;
        public final /* synthetic */ asd c;
        public final /* synthetic */ String d;
        public final /* synthetic */ dm6<u1h> e;
        public final /* synthetic */ dm6<u1h> f;
        public final /* synthetic */ dm6<u1h> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z, String str, asd asdVar, String str2, dm6<u1h> dm6Var, dm6<u1h> dm6Var2, dm6<u1h> dm6Var3) {
            super(3);
            this.a = z;
            this.b = str;
            this.c = asdVar;
            this.d = str2;
            this.e = dm6Var;
            this.f = dm6Var2;
            this.m = dm6Var3;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            voa voaVar;
            jm2Var.startReplaceGroup(1969174843);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1969174843, i, -1, "androidx.compose.foundation.combinedClickable.<anonymous> (Clickable.kt:252)");
            }
            do7 do7Var = (do7) jm2Var.consume(androidx.compose.foundation.g.getLocalIndication());
            if (do7Var instanceof ho7) {
                jm2Var.startReplaceGroup(-1726989699);
                jm2Var.endReplaceGroup();
                voaVar = null;
            } else {
                jm2Var.startReplaceGroup(-1726881726);
                Object objRememberedValue = jm2Var.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    objRememberedValue = xw7.MutableInteractionSource();
                    jm2Var.updateRememberedValue(objRememberedValue);
                }
                voaVar = (voa) objRememberedValue;
                jm2Var.endReplaceGroup();
            }
            androidx.compose.ui.e eVarM262combinedClickableXVZzFYc = d.m262combinedClickableXVZzFYc(androidx.compose.ui.e.m0, voaVar, do7Var, this.a, this.b, this.c, this.d, this.e, this.f, this.m);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarM262combinedClickableXVZzFYc;
        }
    }

    @p9f({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,1301:1\n1223#2,6:1302\n340#3,10:1308\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n376#1:1302,6\n*E\n"})
    public static final class f extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ dm6 C;
        public final /* synthetic */ do7 a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ String c;
        public final /* synthetic */ asd d;
        public final /* synthetic */ dm6 e;
        public final /* synthetic */ String f;
        public final /* synthetic */ dm6 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(do7 do7Var, boolean z, String str, asd asdVar, dm6 dm6Var, String str2, dm6 dm6Var2, dm6 dm6Var3) {
            super(3);
            this.a = do7Var;
            this.b = z;
            this.c = str;
            this.d = asdVar;
            this.e = dm6Var;
            this.f = str2;
            this.m = dm6Var2;
            this.C = dm6Var3;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-1525724089);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1525724089, i, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:375)");
            }
            Object objRememberedValue = jm2Var.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = xw7.MutableInteractionSource();
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            voa voaVar = (voa) objRememberedValue;
            androidx.compose.ui.e eVarThen = androidx.compose.foundation.g.indication(androidx.compose.ui.e.m0, voaVar, this.a).then(new CombinedClickableElement(voaVar, null, this.b, this.c, this.d, this.e, this.f, this.m, this.C, null));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarThen;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,178:1\n243#2,9:179\n*E\n"})
    public static final class g extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ String b;
        public final /* synthetic */ asd c;
        public final /* synthetic */ dm6 d;
        public final /* synthetic */ dm6 e;
        public final /* synthetic */ dm6 f;
        public final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z, String str, asd asdVar, dm6 dm6Var, dm6 dm6Var2, dm6 dm6Var3, String str2) {
            super(1);
            this.a = z;
            this.b = str;
            this.c = asdVar;
            this.d = dm6Var;
            this.e = dm6Var2;
            this.f = dm6Var3;
            this.m = str2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("combinedClickable");
            ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.valueOf(this.a));
            ms7Var.getProperties().set("onClickLabel", this.b);
            ms7Var.getProperties().set("role", this.c);
            ms7Var.getProperties().set("onClick", this.d);
            ms7Var.getProperties().set("onDoubleClick", this.e);
            ms7Var.getProperties().set("onLongClick", this.f);
            ms7Var.getProperties().set("onLongClickLabel", this.m);
        }
    }

    public static final class h extends ah8 implements gm6<sd8, Boolean> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ Map<kd8, xsc.b> b;
        public final /* synthetic */ bff<kib> c;
        public final /* synthetic */ r13 d;
        public final /* synthetic */ dm6<u1h> e;
        public final /* synthetic */ voa f;

        @si3(c = "androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$1", f = "Clickable.kt", i = {}, l = {h7h.e}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ voa b;
            public final /* synthetic */ xsc.b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(voa voaVar, xsc.b bVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = voaVar;
                this.c = bVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, this.c, uy2Var);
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
                    voa voaVar = this.b;
                    xsc.b bVar = this.c;
                    this.a = 1;
                    if (voaVar.emit(bVar, this) == coroutine_suspended) {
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

        @si3(c = "androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1$2$1", f = "Clickable.kt", i = {}, l = {443}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ voa b;
            public final /* synthetic */ xsc.b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(voa voaVar, xsc.b bVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.b = voaVar;
                this.c = bVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new b(this.b, this.c, uy2Var);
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
                    voa voaVar = this.b;
                    xsc.c cVar = new xsc.c(this.c);
                    this.a = 1;
                    if (voaVar.emit(cVar, this) == coroutine_suspended) {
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
        public h(boolean z, Map<kd8, xsc.b> map, bff<kib> bffVar, r13 r13Var, dm6<u1h> dm6Var, voa voaVar) {
            super(1);
            this.a = z;
            this.b = map;
            this.c = bffVar;
            this.d = r13Var;
            this.e = dm6Var;
            this.f = voaVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(sd8 sd8Var) {
            return m268invokeZmokQxo(sd8Var.m4330unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
        public final Boolean m268invokeZmokQxo(@dza KeyEvent keyEvent) {
            boolean z = false;
            if (this.a && j02.m2406isPressZmokQxo(keyEvent)) {
                if (!this.b.containsKey(kd8.m2592boximpl(wd8.m5024getKeyZmokQxo(keyEvent)))) {
                    xsc.b bVar = new xsc.b(this.c.getValue().m2909unboximpl(), null);
                    this.b.put(kd8.m2592boximpl(wd8.m5024getKeyZmokQxo(keyEvent)), bVar);
                    of1.launch$default(this.d, null, null, new a(this.f, bVar, null), 3, null);
                    z = true;
                }
            } else if (this.a && j02.m2404isClickZmokQxo(keyEvent)) {
                xsc.b bVarRemove = this.b.remove(kd8.m2592boximpl(wd8.m5024getKeyZmokQxo(keyEvent)));
                if (bVarRemove != null) {
                    of1.launch$default(this.d, null, null, new b(this.f, bVarRemove, null), 3, null);
                }
                this.e.invoke();
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    public static final class i extends ah8 implements gm6<crg, Boolean> {
        public final /* synthetic */ gdd.a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(gdd.a aVar) {
            super(1);
            this.a = aVar;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0017  */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza crg crgVar) {
            boolean z;
            gdd.a aVar = this.a;
            if (aVar.a) {
                z = true;
            } else {
                t08.checkNotNull(crgVar, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode");
                if (((e9e) crgVar).getEnabled()) {
                    z = true;
                } else {
                    z = false;
                }
            }
            aVar.a = z;
            return Boolean.valueOf(!this.a.a);
        }
    }

    @dza
    @u55
    /* JADX INFO: renamed from: CombinedClickableNode-nSzSaCc, reason: not valid java name */
    public static final kb2 m257CombinedClickableNodenSzSaCc(@dza dm6<u1h> dm6Var, @k1b String str, @k1b dm6<u1h> dm6Var2, @k1b dm6<u1h> dm6Var3, @k1b voa voaVar, @k1b ho7 ho7Var, boolean z, @k1b String str2, @k1b asd asdVar) {
        return new lb2(dm6Var, str, dm6Var2, dm6Var3, voaVar, ho7Var, z, str2, asdVar, null);
    }

    @dza
    /* JADX INFO: renamed from: clickable-O2vRcR0, reason: not valid java name */
    public static final androidx.compose.ui.e m258clickableO2vRcR0(@dza androidx.compose.ui.e eVar, @k1b voa voaVar, @k1b do7 do7Var, boolean z, @k1b String str, @k1b asd asdVar, @dza dm6<u1h> dm6Var) {
        androidx.compose.ui.e eVarThen;
        if (do7Var instanceof ho7) {
            eVarThen = new ClickableElement(voaVar, (ho7) do7Var, z, str, asdVar, dm6Var, null);
        } else if (do7Var == null) {
            eVarThen = new ClickableElement(voaVar, null, z, str, asdVar, dm6Var, null);
        } else {
            eVarThen = voaVar != null ? androidx.compose.foundation.g.indication(androidx.compose.ui.e.m0, voaVar, do7Var).then(new ClickableElement(voaVar, null, z, str, asdVar, dm6Var, null)) : androidx.compose.ui.c.composed$default(androidx.compose.ui.e.m0, null, new b(do7Var, z, str, asdVar, dm6Var), 1, null);
        }
        return eVar.then(eVarThen);
    }

    /* JADX INFO: renamed from: clickable-O2vRcR0$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m259clickableO2vRcR0$default(androidx.compose.ui.e eVar, voa voaVar, do7 do7Var, boolean z, String str, asd asdVar, dm6 dm6Var, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        return m258clickableO2vRcR0(eVar, voaVar, do7Var, z, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : asdVar, dm6Var);
    }

    @dza
    /* JADX INFO: renamed from: clickable-XHw0xAI, reason: not valid java name */
    public static final androidx.compose.ui.e m260clickableXHw0xAI(@dza androidx.compose.ui.e eVar, boolean z, @k1b String str, @k1b asd asdVar, @dza dm6<u1h> dm6Var) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new c(z, str, asdVar, dm6Var) : js7.getNoInspectorInfo(), new a(z, str, asdVar, dm6Var));
    }

    /* JADX INFO: renamed from: clickable-XHw0xAI$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m261clickableXHw0xAI$default(androidx.compose.ui.e eVar, boolean z, String str, asd asdVar, dm6 dm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            asdVar = null;
        }
        return m260clickableXHw0xAI(eVar, z, str, asdVar, dm6Var);
    }

    @dza
    public static final androidx.compose.ui.e clickableWithIndicationIfNeeded(@dza androidx.compose.ui.e eVar, @k1b voa voaVar, @k1b do7 do7Var, @dza wm6<? super voa, ? super ho7, ? extends androidx.compose.ui.e> wm6Var) {
        androidx.compose.ui.e eVarThen;
        if (do7Var instanceof ho7) {
            eVarThen = wm6Var.invoke(voaVar, do7Var);
        } else if (do7Var == null) {
            eVarThen = wm6Var.invoke(voaVar, null);
        } else {
            eVarThen = voaVar != null ? androidx.compose.foundation.g.indication(androidx.compose.ui.e.m0, voaVar, do7Var).then(wm6Var.invoke(voaVar, null)) : androidx.compose.ui.c.composed$default(androidx.compose.ui.e.m0, null, new C0045d(do7Var, wm6Var), 1, null);
        }
        return eVar.then(eVarThen);
    }

    @dza
    @u55
    /* JADX INFO: renamed from: combinedClickable-XVZzFYc, reason: not valid java name */
    public static final androidx.compose.ui.e m262combinedClickableXVZzFYc(@dza androidx.compose.ui.e eVar, @k1b voa voaVar, @k1b do7 do7Var, boolean z, @k1b String str, @k1b asd asdVar, @k1b String str2, @k1b dm6<u1h> dm6Var, @k1b dm6<u1h> dm6Var2, @dza dm6<u1h> dm6Var3) {
        androidx.compose.ui.e eVarThen;
        if (do7Var instanceof ho7) {
            eVarThen = new CombinedClickableElement(voaVar, (ho7) do7Var, z, str, asdVar, dm6Var3, str2, dm6Var, dm6Var2, null);
        } else if (do7Var == null) {
            eVarThen = new CombinedClickableElement(voaVar, null, z, str, asdVar, dm6Var3, str2, dm6Var, dm6Var2, null);
        } else {
            eVarThen = voaVar != null ? androidx.compose.foundation.g.indication(androidx.compose.ui.e.m0, voaVar, do7Var).then(new CombinedClickableElement(voaVar, null, z, str, asdVar, dm6Var3, str2, dm6Var, dm6Var2, null)) : androidx.compose.ui.c.composed$default(androidx.compose.ui.e.m0, null, new f(do7Var, z, str, asdVar, dm6Var3, str2, dm6Var, dm6Var2), 1, null);
        }
        return eVar.then(eVarThen);
    }

    @dza
    @u55
    /* JADX INFO: renamed from: combinedClickable-cJG_KMw, reason: not valid java name */
    public static final androidx.compose.ui.e m264combinedClickablecJG_KMw(@dza androidx.compose.ui.e eVar, boolean z, @k1b String str, @k1b asd asdVar, @k1b String str2, @k1b dm6<u1h> dm6Var, @k1b dm6<u1h> dm6Var2, @dza dm6<u1h> dm6Var3) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new g(z, str, asdVar, dm6Var3, dm6Var2, dm6Var, str2) : js7.getNoInspectorInfo(), new e(z, str, asdVar, str2, dm6Var, dm6Var2, dm6Var3));
    }

    @dza
    /* JADX INFO: renamed from: genericClickableWithoutGesture-Kqv-Bsg, reason: not valid java name */
    public static final androidx.compose.ui.e m266genericClickableWithoutGestureKqvBsg(@dza androidx.compose.ui.e eVar, @dza voa voaVar, @k1b do7 do7Var, @dza r13 r13Var, @dza Map<kd8, xsc.b> map, @dza bff<kib> bffVar, boolean z, @k1b String str, @k1b asd asdVar, @k1b String str2, @k1b dm6<u1h> dm6Var, @dza dm6<u1h> dm6Var2) {
        return eVar.then(FocusableKt.focusableInNonTouchMode(androidx.compose.foundation.f.hoverable(androidx.compose.foundation.g.indication(genericClickableWithoutGesture_Kqv_Bsg$detectPressAndClickFromKey(new ClickableSemanticsElement(z, asdVar, str2, dm6Var, str, dm6Var2, null), z, map, bffVar, r13Var, dm6Var2, voaVar), voaVar, do7Var), voaVar, z), z, voaVar));
    }

    private static final androidx.compose.ui.e genericClickableWithoutGesture_Kqv_Bsg$detectPressAndClickFromKey(androidx.compose.ui.e eVar, boolean z, Map<kd8, xsc.b> map, bff<kib> bffVar, r13 r13Var, dm6<u1h> dm6Var, voa voaVar) {
        return androidx.compose.ui.input.key.a.onKeyEvent(eVar, new h(z, map, bffVar, r13Var, dm6Var, voaVar));
    }

    public static final boolean hasScrollableContainer(@dza crg crgVar) {
        gdd.a aVar = new gdd.a();
        drg.traverseAncestors(crgVar, e9e.Z, new i(aVar));
        return aVar.a;
    }
}
