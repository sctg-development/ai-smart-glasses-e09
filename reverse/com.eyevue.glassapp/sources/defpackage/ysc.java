package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPressInteraction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PressInteraction.kt\nandroidx/compose/foundation/interaction/PressInteractionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,99:1\n1223#2,6:100\n1223#2,6:106\n*S KotlinDebug\n*F\n+ 1 PressInteraction.kt\nandroidx/compose/foundation/interaction/PressInteractionKt\n*L\n85#1:100,6\n86#1:106,6\n*E\n"})
public final class ysc {

    @si3(c = "androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1$1", f = "PressInteraction.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ ww7 b;
        public final /* synthetic */ jqa<Boolean> c;

        /* JADX INFO: renamed from: ysc$a$a, reason: collision with other inner class name */
        public static final class C0804a<T> implements dv5 {
            public final /* synthetic */ List<xsc.b> a;
            public final /* synthetic */ jqa<Boolean> b;

            public C0804a(List<xsc.b> list, jqa<Boolean> jqaVar) {
                this.a = list;
                this.b = jqaVar;
            }

            @Override // defpackage.dv5
            public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
                return emit((vw7) obj, (uy2<? super u1h>) uy2Var);
            }

            @k1b
            public final Object emit(@dza vw7 vw7Var, @dza uy2<? super u1h> uy2Var) {
                if (vw7Var instanceof xsc.b) {
                    this.a.add(vw7Var);
                } else if (vw7Var instanceof xsc.c) {
                    this.a.remove(((xsc.c) vw7Var).getPress());
                } else if (vw7Var instanceof xsc.a) {
                    this.a.remove(((xsc.a) vw7Var).getPress());
                }
                this.b.setValue(fb1.boxBoolean(!this.a.isEmpty()));
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ww7 ww7Var, jqa<Boolean> jqaVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = ww7Var;
            this.c = jqaVar;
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
                ArrayList arrayList = new ArrayList();
                iu5<vw7> interactions = this.b.getInteractions();
                C0804a c0804a = new C0804a(arrayList, this.c);
                this.a = 1;
                if (interactions.collect(c0804a, this) == coroutine_suspended) {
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

    @dza
    @rk2
    public static final bff<Boolean> collectIsPressedAsState(@dza ww7 ww7Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1692965168, i, -1, "androidx.compose.foundation.interaction.collectIsPressedAsState (PressInteraction.kt:83)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            objRememberedValue = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        jqa jqaVar = (jqa) objRememberedValue;
        int i2 = i & 14;
        boolean z = ((i2 ^ 6) > 4 && jm2Var.changed(ww7Var)) || (i & 6) == 4;
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (z || objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = new a(ww7Var, jqaVar, null);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        dp4.LaunchedEffect(ww7Var, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2Var, i2);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return jqaVar;
    }
}
