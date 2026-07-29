package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nOnTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnTimeout.kt\nkotlinx/coroutines/selects/OnTimeout\n+ 2 Runnable.kt\nkotlinx/coroutines/RunnableKt\n*L\n1#1,62:1\n13#2:63\n*S KotlinDebug\n*F\n+ 1 OnTimeout.kt\nkotlinx/coroutines/selects/OnTimeout\n*L\n52#1:63\n*E\n"})
public final class ynb {
    public final long a;

    @p9f({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 OnTimeout.kt\nkotlinx/coroutines/selects/OnTimeout\n*L\n1#1,13:1\n53#2,2:14\n*E\n"})
    public static final class a implements Runnable {
        public final /* synthetic */ oce a;
        public final /* synthetic */ ynb b;

        public a(oce oceVar, ynb ynbVar) {
            this.a = oceVar;
            this.b = ynbVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.trySelect(this.b, u1h.a);
        }
    }

    public /* synthetic */ class b extends eo6 implements an6<ynb, oce<?>, Object, u1h> {
        public static final b a = new b();

        public b() {
            super(3, ynb.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(ynb ynbVar, oce<?> oceVar, Object obj) {
            invoke2(ynbVar, oceVar, obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ynb ynbVar, oce<?> oceVar, Object obj) {
            ynbVar.register(oceVar, obj);
        }
    }

    public ynb(long j) {
        this.a = j;
    }

    public static /* synthetic */ void getSelectClause$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void register(oce<?> oceVar, Object obj) {
        if (this.a <= 0) {
            oceVar.selectInRegistrationPhase(u1h.a);
            return;
        }
        a aVar = new a(oceVar, this);
        t08.checkNotNull(oceVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        nce nceVar = (nce) oceVar;
        y03 context = nceVar.getContext();
        nceVar.disposeOnCompletion(qw3.getDelay(context).invokeOnTimeout(this.a, aVar, context));
    }

    @dza
    public final gce getSelectClause() {
        b bVar = b.a;
        t08.checkNotNull(bVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new hce(this, (an6) kug.beforeCheckcastToFunctionOfArity(bVar, 3), null, 4, null);
    }
}
