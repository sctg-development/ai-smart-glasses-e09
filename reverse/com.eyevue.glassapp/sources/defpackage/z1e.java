package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class z1e {

    @dza
    public static final an6<dv5<Object>, Object, uy2<? super u1h>, Object> a;

    public /* synthetic */ class a extends eo6 implements an6<dv5<? super Object>, Object, uy2<? super u1h>, Object>, wrf {
        public static final a a = new a();

        public a() {
            super(3, dv5.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(dv5<Object> dv5Var, Object obj, uy2<? super u1h> uy2Var) {
            return dv5Var.emit(obj, uy2Var);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Object invoke(dv5<? super Object> dv5Var, Object obj, uy2<? super u1h> uy2Var) {
            return invoke2((dv5<Object>) dv5Var, obj, uy2Var);
        }
    }

    static {
        a aVar = a.a;
        t08.checkNotNull(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        a = (an6) kug.beforeCheckcastToFunctionOfArity(aVar, 3);
    }

    private static /* synthetic */ void getEmitFun$annotations() {
    }
}
