package defpackage;

import androidx.compose.ui.c;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextFieldCursor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCursor.kt\nandroidx/compose/foundation/text/TextFieldCursorKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,102:1\n148#2:103\n*S KotlinDebug\n*F\n+ 1 TextFieldCursor.kt\nandroidx/compose/foundation/text/TextFieldCursorKt\n*L\n96#1:103\n*E\n"})
public final class j2g {

    @dza
    public static final my<Float> a = ny.m3521infiniteRepeatable9IiC70o$default(ny.keyframes(b.a), null, 0, 6, null);
    public static final float b = yf4.m5426constructorimpl(2);

    @p9f({"SMAP\nTextFieldCursor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCursor.kt\nandroidx/compose/foundation/text/TextFieldCursorKt$cursor$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,102:1\n1223#2,6:103\n1223#2,6:111\n1223#2,6:117\n702#3:109\n77#4:110\n*S KotlinDebug\n*F\n+ 1 TextFieldCursor.kt\nandroidx/compose/foundation/text/TextFieldCursorKt$cursor$1\n*L\n46#1:103,6\n54#1:111,6\n57#1:117,6\n48#1:109\n52#1:110\n*E\n"})
    public static final class a extends ah8 implements an6<e, jm2, Integer, e> {
        public final /* synthetic */ qc1 a;
        public final /* synthetic */ dr8 b;
        public final /* synthetic */ v3g c;
        public final /* synthetic */ pib d;

        /* JADX INFO: renamed from: j2g$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1$1", f = "TextFieldCursor.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0436a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ ha3 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0436a(ha3 ha3Var, uy2<? super C0436a> uy2Var) {
                super(2, uy2Var);
                this.b = ha3Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new C0436a(this.b, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0436a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    ha3 ha3Var = this.b;
                    this.a = 1;
                    if (ha3Var.snapToVisibleAndAnimate(this) == coroutine_suspended) {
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

        public static final class b extends ah8 implements gm6<lv2, u1h> {
            public final /* synthetic */ ha3 a;
            public final /* synthetic */ pib b;
            public final /* synthetic */ v3g c;
            public final /* synthetic */ dr8 d;
            public final /* synthetic */ qc1 e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ha3 ha3Var, pib pibVar, v3g v3gVar, dr8 dr8Var, qc1 qc1Var) {
                super(1);
                this.a = ha3Var;
                this.b = pibVar;
                this.c = v3gVar;
                this.d = dr8Var;
                this.e = qc1Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(lv2 lv2Var) {
                invoke2(lv2Var);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza lv2 lv2Var) {
                ocd ocdVar;
                d5g value;
                lv2Var.drawContent();
                float cursorAlpha = this.a.getCursorAlpha();
                if (cursorAlpha == 0.0f) {
                    return;
                }
                int iOriginalToTransformed = this.b.originalToTransformed(e6g.m1553getStartimpl(this.c.m4833getSelectiond9O1mEE()));
                e5g layoutResult = this.d.getLayoutResult();
                if (layoutResult == null || (value = layoutResult.getValue()) == null || (ocdVar = value.getCursorRect(iOriginalToTransformed)) == null) {
                    ocdVar = new ocd(0.0f, 0.0f, 0.0f, 0.0f);
                }
                float fMo648toPx0680j_4 = lv2Var.mo648toPx0680j_4(j2g.getDefaultCursorThickness());
                float f = fMo648toPx0680j_4 / 2;
                float fCoerceAtLeast = y6d.coerceAtLeast(y6d.coerceAtMost(ocdVar.getLeft() + f, v3f.m4818getWidthimpl(lv2Var.mo4389getSizeNHjbRc()) - f), f);
                wh4.m5061drawLine1RTmtNc$default(lv2Var, this.e, oib.Offset(fCoerceAtLeast, ocdVar.getTop()), oib.Offset(fCoerceAtLeast, ocdVar.getBottom()), fMo648toPx0680j_4, 0, null, cursorAlpha, null, 0, 432, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(qc1 qc1Var, dr8 dr8Var, v3g v3gVar, pib pibVar) {
            super(3);
            this.a = qc1Var;
            this.b = dr8Var;
            this.c = v3gVar;
            this.d = pibVar;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ e invoke(e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v15 ??, still in use, count: 1, list:
              (r11v15 ?? I:java.lang.Object) from 0x00d3: INVOKE (r10v0 ?? I:jm2), (r11v15 ?? I:java.lang.Object) INTERFACE call: jm2.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:23)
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
        public final androidx.compose.ui.e invoke(
        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v15 ??, still in use, count: 1, list:
              (r11v15 ?? I:java.lang.Object) from 0x00d3: INVOKE (r10v0 ?? I:jm2), (r11v15 ?? I:java.lang.Object) INTERFACE call: jm2.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:23)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ??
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
            	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:320)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:297)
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
    }

    public static final class b extends ah8 implements gm6<uf8.b<Float>, u1h> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(uf8.b<Float> bVar) {
            invoke2(bVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza uf8.b<Float> bVar) {
            bVar.setDurationMillis(1000);
            Float fValueOf = Float.valueOf(1.0f);
            bVar.at(fValueOf, 0);
            bVar.at(fValueOf, 499);
            Float fValueOf2 = Float.valueOf(0.0f);
            bVar.at(fValueOf2, 500);
            bVar.at(fValueOf2, 999);
        }
    }

    @dza
    public static final e cursor(@dza e eVar, @dza dr8 dr8Var, @dza v3g v3gVar, @dza pib pibVar, @dza qc1 qc1Var, boolean z) {
        return z ? c.composed$default(eVar, null, new a(qc1Var, dr8Var, v3gVar, pibVar), 1, null) : eVar;
    }

    public static final float getDefaultCursorThickness() {
        return b;
    }
}
