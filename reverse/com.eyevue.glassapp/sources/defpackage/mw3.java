package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nDeferredTargetAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeferredTargetAnimation.kt\nandroidx/compose/animation/core/DeferredTargetAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n81#2:92\n107#2,2:93\n1#3:95\n*S KotlinDebug\n*F\n+ 1 DeferredTargetAnimation.kt\nandroidx/compose/animation/core/DeferredTargetAnimation\n*L\n53#1:92\n53#1:93,2\n*E\n"})
@ddf(parameters = 0)
@d55
public final class mw3<T, V extends wy> {
    public static final int d = 8;

    @dza
    public final wtg<T, V> a;

    @dza
    public final jqa b = o7f.mutableStateOf$default(null, null, 2, null);

    @k1b
    public qw<T, V> c;

    @si3(c = "androidx.compose.animation.core.DeferredTargetAnimation$updateTarget$1", f = "DeferredTargetAnimation.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ qw<T, V> b;
        public final /* synthetic */ mw3<T, V> c;
        public final /* synthetic */ T d;
        public final /* synthetic */ dl5<T> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(qw<T, V> qwVar, mw3<T, V> mw3Var, T t, dl5<T> dl5Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = qwVar;
            this.c = mw3Var;
            this.d = t;
            this.e = dl5Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new a(this.b, this.c, this.d, this.e, uy2Var);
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
                if (!t08.areEqual(this.b.getTargetValue(), this.c.get_pendingTarget())) {
                    qw<T, V> qwVar = this.b;
                    T t = this.d;
                    dl5<T> dl5Var = this.e;
                    this.a = 1;
                    if (qw.animateTo$default(qwVar, t, dl5Var, null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public mw3(@dza wtg<T, V> wtgVar) {
        this.a = wtgVar;
    }

    private final T getTarget() {
        qw<T, V> qwVar = this.c;
        if (qwVar != null) {
            return qwVar.getTargetValue();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T get_pendingTarget() {
        return this.b.getValue();
    }

    private final void set_pendingTarget(T t) {
        this.b.setValue(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object updateTarget$default(mw3 mw3Var, Object obj, r13 r13Var, dl5 dl5Var, int i, Object obj2) {
        if ((i & 4) != 0) {
            dl5Var = ny.spring$default(0.0f, 0.0f, null, 7, null);
        }
        return mw3Var.updateTarget(obj, r13Var, dl5Var);
    }

    @k1b
    public final T getPendingTarget() {
        return get_pendingTarget();
    }

    public final boolean isIdle() {
        qw<T, V> qwVar;
        return t08.areEqual(get_pendingTarget(), getTarget()) && ((qwVar = this.c) == null || !qwVar.isRunning());
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 ??, still in use, count: 1, list:
          (r0v4 ?? I:qw<T, V extends wy>) from 0x0016: IPUT (r0v4 ?? I:qw<T, V extends wy>), (r14v0 'this' ?? I:mw3 A[IMMUTABLE_TYPE, THIS]) mw3.c qw
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final T updateTarget(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 ??, still in use, count: 1, list:
          (r0v4 ?? I:qw<T, V extends wy>) from 0x0016: IPUT (r0v4 ?? I:qw<T, V extends wy>), (r14v0 'this' ?? I:mw3 A[IMMUTABLE_TYPE, THIS]) mw3.c qw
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
}
