package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class y94<T> implements iu5<T> {

    @dza
    public final iu5<T> a;

    @dza
    @cb8
    public final gm6<T, Object> b;

    @dza
    @cb8
    public final wm6<Object, Object, Boolean> c;

    public static final class a<T> implements dv5 {
        public final /* synthetic */ y94<T> a;
        public final /* synthetic */ gdd.h<Object> b;
        public final /* synthetic */ dv5<T> c;

        /* JADX INFO: renamed from: y94$a$a, reason: collision with other inner class name */
        @si3(c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", f = "Distinct.kt", i = {}, l = {73}, m = "emit", n = {}, s = {})
        public static final class C0795a extends xy2 {
            public /* synthetic */ Object a;
            public final /* synthetic */ a<T> b;
            public int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0795a(a<? super T> aVar, uy2<? super C0795a> uy2Var) {
                super(uy2Var);
                this.b = aVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.c |= Integer.MIN_VALUE;
                return this.b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(y94<T> y94Var, gdd.h<Object> hVar, dv5<? super T> dv5Var) {
            this.a = y94Var;
            this.b = hVar;
            this.c = dv5Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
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
        @Override // defpackage.dv5
        public final Object emit(T t, uy2<? super u1h> uy2Var) {
            C0795a c0795a;
            if (uy2Var instanceof C0795a) {
                c0795a = (C0795a) uy2Var;
                int i = c0795a.c;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0795a.c = i - Integer.MIN_VALUE;
                } else {
                    c0795a = new C0795a(this, uy2Var);
                }
            } else {
                c0795a = new C0795a(this, uy2Var);
            }
            Object obj = c0795a.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = c0795a.c;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                T t2 = (T) this.a.b.invoke(t);
                Object obj2 = this.b.a;
                if (obj2 != d1b.a && this.a.c.invoke(obj2, t2).booleanValue()) {
                    return u1h.a;
                }
                this.b.a = t2;
                dv5<T> dv5Var = this.c;
                c0795a.c = 1;
                if (dv5Var.emit(t, c0795a) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y94(@dza iu5<? extends T> iu5Var, @dza gm6<? super T, ? extends Object> gm6Var, @dza wm6<Object, Object, Boolean> wm6Var) {
        this.a = iu5Var;
        this.b = gm6Var;
        this.c = wm6Var;
    }

    @Override // defpackage.iu5
    @k1b
    public Object collect(@dza dv5<? super T> dv5Var, @dza uy2<? super u1h> uy2Var) {
        gdd.h hVar = new gdd.h();
        hVar.a = (T) d1b.a;
        Object objCollect = this.a.collect(new a(this, hVar, dv5Var), uy2Var);
        return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
    }
}
