package defpackage;

import androidx.compose.foundation.layout.y;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyStaggeredGridMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasurePolicy.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasurePolicyKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,169:1\n1223#2,6:170\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasurePolicy.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasurePolicyKt\n*L\n51#1:170,6\n*E\n"})
public final class sp8 {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[xqb.values().length];
            try {
                iArr[xqb.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xqb.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasurePolicy.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,169:1\n50#2:170\n50#2:171\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasurePolicy.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1\n*L\n92#1:170\n95#1:171\n*E\n"})
    public static final class b extends ah8 implements wm6<en8, ku2, up8> {
        public final /* synthetic */ r13 C;
        public final /* synthetic */ ex6 F;
        public final /* synthetic */ fq8 a;
        public final /* synthetic */ xqb b;
        public final /* synthetic */ em8 c;
        public final /* synthetic */ dm6<ip8> d;
        public final /* synthetic */ cub e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ float m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(fq8 fq8Var, xqb xqbVar, em8 em8Var, dm6<? extends ip8> dm6Var, cub cubVar, boolean z, float f, r13 r13Var, ex6 ex6Var) {
            super(2);
            this.a = fq8Var;
            this.b = xqbVar;
            this.c = em8Var;
            this.d = dm6Var;
            this.e = cubVar;
            this.f = z;
            this.m = f;
            this.C = r13Var;
            this.F = ex6Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ up8 invoke(en8 en8Var, ku2 ku2Var) {
            return m4424invoke0kLqBqw(en8Var, ku2Var.m2968unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
        public final up8 m4424invoke0kLqBqw(@dza en8 en8Var, long j) {
            hdb.m2157attachToScopeimpl(this.a.m1848getMeasurementScopeInvalidatorzYiylxw$foundation_release());
            cw1.m1108checkScrollableContainerConstraintsK40F9xA(j, this.b);
            dq8 dq8VarMo1084invoke0kLqBqw = this.c.mo1084invoke0kLqBqw(en8Var, j);
            boolean z = this.b == xqb.Vertical;
            ip8 ip8VarInvoke = this.d.invoke();
            int iMo642roundToPx0680j_4 = en8Var.mo642roundToPx0680j_4(sp8.beforePadding(this.e, this.b, this.f, en8Var.getLayoutDirection()));
            int iMo642roundToPx0680j_5 = en8Var.mo642roundToPx0680j_4(sp8.afterPadding(this.e, this.b, this.f, en8Var.getLayoutDirection()));
            int iMo642roundToPx0680j_6 = en8Var.mo642roundToPx0680j_4(sp8.startPadding(this.e, this.b, en8Var.getLayoutDirection()));
            int iM2961getMaxHeightimpl = ((z ? ku2.m2961getMaxHeightimpl(j) : ku2.m2962getMaxWidthimpl(j)) - iMo642roundToPx0680j_4) - iMo642roundToPx0680j_5;
            long jIntOffset = z ? hu7.IntOffset(iMo642roundToPx0680j_6, iMo642roundToPx0680j_4) : hu7.IntOffset(iMo642roundToPx0680j_4, iMo642roundToPx0680j_6);
            cub cubVar = this.e;
            int iMo642roundToPx0680j_7 = en8Var.mo642roundToPx0680j_4(yf4.m5426constructorimpl(y.calculateStartPadding(cubVar, en8Var.getLayoutDirection()) + y.calculateEndPadding(cubVar, en8Var.getLayoutDirection())));
            cub cubVar2 = this.e;
            boolean z2 = z;
            up8 up8VarM4191measureStaggeredGridXtK8cYQ = rp8.m4191measureStaggeredGridXtK8cYQ(en8Var, this.a, um8.calculateLazyLayoutPinnedIndices(ip8VarInvoke, this.a.getPinnedItems$foundation_release(), this.a.getBeyondBoundsInfo$foundation_release()), ip8VarInvoke, dq8VarMo1084invoke0kLqBqw, ku2.m2953copyZbe2FdA$default(j, nu2.m3483constrainWidthK40F9xA(j, iMo642roundToPx0680j_7), 0, nu2.m3482constrainHeightK40F9xA(j, en8Var.mo642roundToPx0680j_4(yf4.m5426constructorimpl(cubVar2.mo1098calculateTopPaddingD9Ej5fM() + cubVar2.mo1095calculateBottomPaddingD9Ej5fM()))), 0, 10, null), z2, this.f, jIntOffset, iM2961getMaxHeightimpl, en8Var.mo642roundToPx0680j_4(this.m), iMo642roundToPx0680j_4, iMo642roundToPx0680j_5, this.C, this.F);
            fq8.applyMeasureResult$foundation_release$default(this.a, up8VarM4191measureStaggeredGridXtK8cYQ, false, 2, null);
            return up8VarM4191measureStaggeredGridXtK8cYQ;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float afterPadding(cub cubVar, xqb xqbVar, boolean z, ti8 ti8Var) {
        int i = a.a[xqbVar.ordinal()];
        if (i == 1) {
            return z ? cubVar.mo1098calculateTopPaddingD9Ej5fM() : cubVar.mo1095calculateBottomPaddingD9Ej5fM();
        }
        if (i == 2) {
            return z ? y.calculateStartPadding(cubVar, ti8Var) : y.calculateEndPadding(cubVar, ti8Var);
        }
        throw new ixa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float beforePadding(cub cubVar, xqb xqbVar, boolean z, ti8 ti8Var) {
        int i = a.a[xqbVar.ordinal()];
        if (i == 1) {
            return z ? cubVar.mo1095calculateBottomPaddingD9Ej5fM() : cubVar.mo1098calculateTopPaddingD9Ej5fM();
        }
        if (i == 2) {
            return z ? y.calculateEndPadding(cubVar, ti8Var) : y.calculateStartPadding(cubVar, ti8Var);
        }
        throw new ixa();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v4 ??, still in use, count: 1, list:
          (r1v4 ?? I:java.lang.Object) from 0x00f7: INVOKE (r25v0 ?? I:jm2), (r1v4 ?? I:java.lang.Object) INTERFACE call: jm2.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    @defpackage.dza
    @defpackage.rk2
    /* JADX INFO: renamed from: rememberStaggeredGridMeasurePolicy-qKj4JfE, reason: not valid java name */
    public static final defpackage.wm6<defpackage.en8, defpackage.ku2, defpackage.up8> m4423rememberStaggeredGridMeasurePolicyqKj4JfE(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v4 ??, still in use, count: 1, list:
          (r1v4 ?? I:java.lang.Object) from 0x00f7: INVOKE (r25v0 ?? I:jm2), (r1v4 ?? I:java.lang.Object) INTERFACE call: jm2.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
        */

    /* JADX INFO: Access modifiers changed from: private */
    public static final float startPadding(cub cubVar, xqb xqbVar, ti8 ti8Var) {
        int i = a.a[xqbVar.ordinal()];
        if (i == 1) {
            return y.calculateStartPadding(cubVar, ti8Var);
        }
        if (i == 2) {
            return cubVar.mo1098calculateTopPaddingD9Ej5fM();
        }
        throw new ixa();
    }
}
