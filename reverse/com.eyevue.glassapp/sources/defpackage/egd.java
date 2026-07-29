package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nRememberSaveable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberSaveable.kt\nandroidx/compose/runtime/saveable/RememberSaveableKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,274:1\n77#2:275\n1223#3,6:276\n1223#3,6:282\n*S KotlinDebug\n*F\n+ 1 RememberSaveable.kt\nandroidx/compose/runtime/saveable/RememberSaveableKt\n*L\n82#1:275\n84#1:276,6\n94#1:282,6\n*E\n"})
public final class egd {
    public static final int a = 36;

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> extends ah8 implements wm6<q3e, jqa<T>, jqa<Object>> {
        public final /* synthetic */ o3e<T, Object> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(o3e<T, Object> o3eVar) {
            super(2);
            this.a = o3eVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final jqa<Object> invoke(@dza q3e q3eVar, @dza jqa<T> jqaVar) {
            if (!(jqaVar instanceof g7f)) {
                throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
            }
            Object objSave = this.a.save(q3eVar, jqaVar.getValue());
            if (objSave == null) {
                return null;
            }
            h7f<T> policy = ((g7f) jqaVar).getPolicy();
            t08.checkNotNull(policy, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>");
            return j7f.mutableStateOf(objSave, policy);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class b<T> extends ah8 implements gm6<jqa<Object>, jqa<T>> {
        public final /* synthetic */ o3e<T, Object> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(o3e<T, Object> o3eVar) {
            super(1);
            this.a = o3eVar;
        }

        @Override // defpackage.gm6
        @k1b
        public final jqa<T> invoke(@dza jqa<Object> jqaVar) {
            T tRestore;
            if (!(jqaVar instanceof g7f)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (jqaVar.getValue() != null) {
                o3e<T, Object> o3eVar = this.a;
                Object value = jqaVar.getValue();
                t08.checkNotNull(value);
                tRestore = o3eVar.restore(value);
            } else {
                tRestore = null;
            }
            h7f<T> policy = ((g7f) jqaVar).getPolicy();
            t08.checkNotNull(policy, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver$lambda$3?>");
            jqa<T> jqaVarMutableStateOf = j7f.mutableStateOf(tRestore, policy);
            t08.checkNotNull(jqaVarMutableStateOf, "null cannot be cast to non-null type androidx.compose.runtime.MutableState<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver$lambda$3>");
            return jqaVarMutableStateOf;
        }
    }

    public static final class c extends ah8 implements dm6<u1h> {
        public final /* synthetic */ z2e<T> a;
        public final /* synthetic */ o3e<T, ? extends Object> b;
        public final /* synthetic */ d3e c;
        public final /* synthetic */ String d;
        public final /* synthetic */ T e;
        public final /* synthetic */ Object[] f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(z2e<T> z2eVar, o3e<T, ? extends Object> o3eVar, d3e d3eVar, String str, T t, Object[] objArr) {
            super(0);
            this.a = z2eVar;
            this.b = o3eVar;
            this.c = d3eVar;
            this.d = str;
            this.e = t;
            this.f = objArr;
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
            this.a.update(this.b, this.c, this.d, this.e, this.f);
        }
    }

    @dza
    public static final String generateCannotBeSavedErrorMessage(@dza Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    private static final <T> o3e<jqa<T>, jqa<Object>> mutableStateSaver(o3e<T, ? extends Object> o3eVar) {
        t08.checkNotNull(o3eVar, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver, kotlin.Any>");
        return p3e.Saver(new a(o3eVar), new b(o3eVar));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r14v9 ??, still in use, count: 1, list:
          (r14v9 ?? I:java.lang.Object) from 0x00c8: INVOKE (r13v0 ?? I:jm2), (r14v9 ?? I:java.lang.Object) INTERFACE call: jm2.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:24)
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
    public static final <T> T rememberSaveable(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r14v9 ??, still in use, count: 1, list:
          (r14v9 ?? I:java.lang.Object) from 0x00c8: INVOKE (r13v0 ?? I:jm2), (r14v9 ?? I:java.lang.Object) INTERFACE call: jm2.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:24)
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
    public static final void requireCanBeSaved(d3e d3eVar, Object obj) {
        String strGenerateCannotBeSavedErrorMessage;
        if (obj == null || d3eVar.canBeSaved(obj)) {
            return;
        }
        if (obj instanceof g7f) {
            g7f g7fVar = (g7f) obj;
            if (g7fVar.getPolicy() == j7f.neverEqualPolicy() || g7fVar.getPolicy() == j7f.structuralEqualityPolicy() || g7fVar.getPolicy() == j7f.referentialEqualityPolicy()) {
                strGenerateCannotBeSavedErrorMessage = "MutableState containing " + g7fVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
            } else {
                strGenerateCannotBeSavedErrorMessage = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
            }
        } else {
            strGenerateCannotBeSavedErrorMessage = generateCannotBeSavedErrorMessage(obj);
        }
        throw new IllegalArgumentException(strGenerateCannotBeSavedErrorMessage);
    }

    @dza
    @rk2
    /* JADX INFO: renamed from: rememberSaveable, reason: collision with other method in class */
    public static final <T> jqa<T> m1681rememberSaveable(@dza Object[] objArr, @dza o3e<T, ? extends Object> o3eVar, @k1b String str, @dza dm6<? extends jqa<T>> dm6Var, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        String str2 = str;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-202053668, i, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:127)");
        }
        jqa<T> jqaVar = (jqa) rememberSaveable(Arrays.copyOf(objArr, objArr.length), mutableStateSaver(o3eVar), str2, (dm6) dm6Var, jm2Var, i & 8064, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return jqaVar;
    }
}
