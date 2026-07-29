package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface ls1<E> {

    public static final class a {

        /* JADX INFO: renamed from: ls1$a$a, reason: collision with other inner class name */
        @si3(c = "kotlinx.coroutines.channels.ChannelIterator$DefaultImpls", f = "Channel.kt", i = {0}, l = {svg.e.r}, m = v85.b, n = {"$this"}, s = {"L$0"})
        public static final class C0511a<E> extends xy2 {
            public Object a;
            public /* synthetic */ Object b;
            public int c;

            public C0511a(uy2<? super C0511a> uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                this.b = obj;
                this.c |= Integer.MIN_VALUE;
                return a.next(null, this);
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @fb8(name = v85.b)
        @qz3(level = uz3.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        public static /* synthetic */ Object next(ls1 ls1Var, uy2 uy2Var) {
            C0511a c0511a;
            if (uy2Var instanceof C0511a) {
                c0511a = (C0511a) uy2Var;
                int i = c0511a.c;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0511a.c = i - Integer.MIN_VALUE;
                } else {
                    c0511a = new C0511a(uy2Var);
                }
            } else {
                c0511a = new C0511a(uy2Var);
            }
            Object objHasNext = c0511a.b;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = c0511a.c;
            if (i2 == 0) {
                opd.throwOnFailure(objHasNext);
                c0511a.a = ls1Var;
                c0511a.c = 1;
                objHasNext = ls1Var.hasNext(c0511a);
                if (objHasNext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ls1Var = (ls1) c0511a.a;
                opd.throwOnFailure(objHasNext);
            }
            if (((Boolean) objHasNext).booleanValue()) {
                return ls1Var.next();
            }
            throw new n32(ws1.a);
        }
    }

    @k1b
    Object hasNext(@dza uy2<? super Boolean> uy2Var);

    E next();

    @fb8(name = v85.b)
    @qz3(level = uz3.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
    /* synthetic */ Object next(uy2 uy2Var);
}
