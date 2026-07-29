package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class mk8<E> extends ae<E> {

    @dza
    public uy2<? super u1h> e;

    public /* synthetic */ class a extends eo6 implements an6<mk8<?>, oce<?>, Object, u1h> {
        public static final a a = new a();

        public a() {
            super(3, mk8.class, "onSendRegFunction", "onSendRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(mk8<?> mk8Var, oce<?> oceVar, Object obj) throws Throwable {
            invoke2(mk8Var, oceVar, obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(mk8<?> mk8Var, oce<?> oceVar, Object obj) throws Throwable {
            mk8Var.onSendRegFunction(oceVar, obj);
        }
    }

    public mk8(@dza y03 y03Var, @dza zr1<E> zr1Var, @dza wm6<? super ce<E>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        super(y03Var, zr1Var, false);
        this.e = v08.createCoroutineUnintercepted(wm6Var, this, this);
    }

    public static /* synthetic */ void getOnSend$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSendRegFunction(oce<?> oceVar, Object obj) throws Throwable {
        m();
        super.getOnSend().getRegFunc().invoke(this, oceVar, obj);
    }

    @Override // defpackage.cs1, defpackage.pfe
    public boolean close(@k1b Throwable th) {
        boolean zClose = super.close(th);
        start();
        return zClose;
    }

    @Override // defpackage.cs1, defpackage.pfe
    @dza
    public kce<E, pfe<E>> getOnSend() {
        a aVar = a.a;
        t08.checkNotNull(aVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new lce(this, (an6) kug.beforeCheckcastToFunctionOfArity(aVar, 3), super.getOnSend().getProcessResFunc(), null, 8, null);
    }

    @Override // defpackage.b78
    public void m() throws Throwable {
        to1.startCoroutineCancellable(this.e, this);
    }

    @Override // defpackage.cs1, defpackage.pfe
    @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @bkd(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e) {
        start();
        return super.offer(e);
    }

    @Override // defpackage.cs1, defpackage.pfe
    @k1b
    public Object send(E e, @dza uy2<? super u1h> uy2Var) {
        start();
        Object objSend = super.send(e, uy2Var);
        return objSend == w08.getCOROUTINE_SUSPENDED() ? objSend : u1h.a;
    }

    @Override // defpackage.cs1, defpackage.pfe
    @dza
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo1088trySendJP2dKIU(E e) {
        start();
        return super.mo1088trySendJP2dKIU(e);
    }
}
