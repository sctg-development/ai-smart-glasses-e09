package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/channels/ChannelsKt__ChannelsKt\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n*L\n1#1,61:1\n529#2,2:62\n*S KotlinDebug\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/channels/ChannelsKt__ChannelsKt\n*L\n37#1:62,2\n*E\n"})
public final /* synthetic */ class xs1 {

    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$sendBlocking$1", f = "Channels.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ pfe<Object> b;
        public final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(pfe<Object> pfeVar, Object obj, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = pfeVar;
            this.c = obj;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new a(this.b, this.c, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                pfe<Object> pfeVar = this.b;
                Object obj2 = this.c;
                this.a = 1;
                if (pfeVar.send(obj2, this) == coroutine_suspended) {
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

    @p9f({"SMAP\nChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/channels/ChannelsKt__ChannelsKt$trySendBlocking$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
    @si3(c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", f = "Channels.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super ts1<? extends u1h>>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ pfe<E> c;
        public final /* synthetic */ E d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(pfe<? super E> pfeVar, E e, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = pfeVar;
            this.d = e;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            b bVar = new b(this.c, this.d, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(r13 r13Var, uy2<? super ts1<u1h>> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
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
        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object objM3125constructorimpl;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    pfe<E> pfeVar = this.c;
                    E e = this.d;
                    lpd.a aVar = lpd.b;
                    this.a = 1;
                    if (pfeVar.send(e, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                objM3125constructorimpl = lpd.m3125constructorimpl(u1h.a);
            } catch (Throwable th) {
                lpd.a aVar2 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
            }
            return ts1.m4511boximpl(lpd.m3132isSuccessimpl(objM3125constructorimpl) ? ts1.b.m4526successJP2dKIU(u1h.a) : ts1.b.m4524closedJP2dKIU(lpd.m3128exceptionOrNullimpl(objM3125constructorimpl)));
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(r13 r13Var, uy2<? super ts1<? extends u1h>> uy2Var) {
            return invoke2(r13Var, (uy2<? super ts1<u1h>>) uy2Var);
        }
    }

    @qz3(level = uz3.HIDDEN, message = "Deprecated in the favour of 'trySendBlocking'. Consider handling the result of 'trySendBlocking' explicitly and rethrow exception if necessary", replaceWith = @bkd(expression = "trySendBlocking(element)", imports = {}))
    public static final /* synthetic */ void sendBlocking(pfe pfeVar, Object obj) throws InterruptedException {
        if (ts1.m4521isSuccessimpl(pfeVar.mo1088trySendJP2dKIU(obj))) {
            return;
        }
        nf1.runBlocking$default(null, new a(pfeVar, obj, null), 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <E> Object trySendBlocking(@dza pfe<? super E> pfeVar, E e) {
        Object objMo1088trySendJP2dKIU = pfeVar.mo1088trySendJP2dKIU(e);
        if (objMo1088trySendJP2dKIU instanceof ts1.c) {
            return ((ts1) nf1.runBlocking$default(null, new b(pfeVar, e, null), 1, null)).m4523unboximpl();
        }
        return ts1.b.m4526successJP2dKIU(u1h.a);
    }
}
