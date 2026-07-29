package defpackage;

import androidx.mediarouter.media.j;
import androidx.profileinstaller.d;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import po7.a;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,364:1\n1223#2,6:365\n1223#2,6:371\n1223#2,6:377\n1223#2,6:383\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt\n*L\n46#1:365,6\n263#1:371,6\n269#1:377,6\n281#1:383,6\n*E\n"})
public final class qo7 {

    public static final class a extends ah8 implements dm6<u1h> {
        public final /* synthetic */ T a;
        public final /* synthetic */ po7.a<T, V> b;
        public final /* synthetic */ T c;
        public final /* synthetic */ oo7<T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(T t, po7.a<T, V> aVar, T t2, oo7<T> oo7Var) {
            super(0);
            this.a = t;
            this.b = aVar;
            this.c = t2;
            this.d = oo7Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (t08.areEqual(this.a, this.b.getInitialValue$animation_core_release()) && t08.areEqual(this.c, this.b.getTargetValue$animation_core_release())) {
                return;
            }
            this.b.updateValues$animation_core_release(this.a, this.c, this.d);
        }
    }

    @p9f({"SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt$animateValue$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,364:1\n64#2,5:365\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt$animateValue$2$1\n*L\n283#1:365,5\n*E\n"})
    public static final class b extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ po7 a;
        public final /* synthetic */ po7.a<T, V> b;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt$animateValue$2$1\n*L\n1#1,497:1\n284#2,2:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ po7 a;
            public final /* synthetic */ po7.a b;

            public a(po7 po7Var, po7.a aVar) {
                this.a = po7Var;
                this.b = aVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.removeAnimation$animation_core_release(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(po7 po7Var, po7.a<T, V> aVar) {
            super(1);
            this.a = po7Var;
            this.b = aVar;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            this.a.addAnimation$animation_core_release(this.b);
            return new a(this.a, this.b);
        }
    }

    @dza
    @rk2
    public static final bff<Float> animateFloat(@dza po7 po7Var, float f, float f2, @dza oo7<Float> oo7Var, @k1b String str, @k1b jm2 jm2Var, int i, int i2) {
        String str2 = (i2 & 8) != 0 ? "FloatAnimation" : str;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-644770905, i, -1, "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:316)");
        }
        int i3 = i << 3;
        bff<Float> bffVarAnimateValue = animateValue(po7Var, Float.valueOf(f), Float.valueOf(f2), ibh.getVectorConverter(ns5.a), oo7Var, str2, jm2Var, (i & zn.b0) | (57344 & i3) | (i3 & 458752), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValue;
    }

    @dza
    @rk2
    public static final <T, V extends wy> bff<T> animateValue(@dza po7 po7Var, T t, T t2, @dza wtg<T, V> wtgVar, @dza oo7<T> oo7Var, @k1b String str, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 16) != 0) {
            str = "ValueAnimation";
        }
        String str2 = str;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1062847727, i, -1, "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:260)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            objRememberedValue = po7Var.new a(t, t2, wtgVar, oo7Var, str2);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        po7.a aVar2 = (po7.a) objRememberedValue;
        boolean z = true;
        boolean z2 = ((((i & 112) ^ 48) > 32 && jm2Var.changedInstance(t)) || (i & 48) == 32) | ((((i & j.b) ^ 384) > 256 && jm2Var.changedInstance(t2)) || (i & 384) == 256);
        if ((((57344 & i) ^ CpioConstants.C_ISBLK) <= 16384 || !jm2Var.changedInstance(oo7Var)) && (i & CpioConstants.C_ISBLK) != 16384) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (z3 || objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = new a(t, aVar2, t2, oo7Var);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        dp4.SideEffect((dm6) objRememberedValue2, jm2Var, 0);
        boolean zChangedInstance = jm2Var.changedInstance(po7Var);
        Object objRememberedValue3 = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue3 == aVar.getEmpty()) {
            objRememberedValue3 = new b(po7Var, aVar2);
            jm2Var.updateRememberedValue(objRememberedValue3);
        }
        dp4.DisposableEffect(aVar2, (gm6<? super z84, ? extends y84>) objRememberedValue3, jm2Var, 6);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return aVar2;
    }

    @dza
    @rk2
    public static final po7 rememberInfiniteTransition(@k1b String str, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            str = "InfiniteTransition";
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1013651573, i, -1, "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:44)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        if (objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new po7(str);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        po7 po7Var = (po7) objRememberedValue;
        po7Var.run$animation_core_release(jm2Var, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return po7Var;
    }

    @qz3(level = uz3.HIDDEN, message = "animateFloat APIs now have a new label parameter added.")
    @rk2
    public static final /* synthetic */ bff animateFloat(po7 po7Var, float f, float f2, oo7 oo7Var, jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(469472752, i, -1, "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:356)");
        }
        bff<Float> bffVarAnimateFloat = animateFloat(po7Var, f, f2, oo7Var, "FloatAnimation", jm2Var, (i & 14) | CpioConstants.C_ISBLK | (i & 112) | (i & j.b) | (i & 7168), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateFloat;
    }

    @qz3(level = uz3.HIDDEN, message = "rememberInfiniteTransition APIs now have a new label parameter added.")
    @rk2
    public static final /* synthetic */ po7 rememberInfiniteTransition(jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-840193660, i, -1, "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:323)");
        }
        po7 po7VarRememberInfiniteTransition = rememberInfiniteTransition("InfiniteTransition", jm2Var, 6, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return po7VarRememberInfiniteTransition;
    }

    @qz3(level = uz3.HIDDEN, message = "animateValue APIs now have a new label parameter added.")
    @rk2
    public static final /* synthetic */ bff animateValue(po7 po7Var, Object obj, Object obj2, wtg wtgVar, oo7 oo7Var, jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1695411770, i, -1, "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:337)");
        }
        int i2 = (i >> 3) & 8;
        bff bffVarAnimateValue = animateValue(po7Var, obj, obj2, wtgVar, oo7Var, "ValueAnimation", jm2Var, (i & 14) | d.c.k | (i2 << 3) | (i & 112) | (i2 << 6) | (i & j.b) | (i & 7168) | (i & 57344), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValue;
    }
}
