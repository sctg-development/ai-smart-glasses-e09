package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueCache\n+ 2 Caching.kt\nkotlinx/serialization/internal/ClassValueReferences\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n84#2,3:220\n89#2:224\n1#3:223\n*S KotlinDebug\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueCache\n*L\n52#1:220,3\n52#1:224\n52#1:223\n*E\n"})
public final class fz1<T> implements aje<T> {

    @dza
    public final gm6<wb8<?>, tc8<T>> a;

    @dza
    public final jz1<pk1<T>> b;

    @p9f({"SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueReferences$getOrSet$2\n+ 2 Caching.kt\nkotlinx/serialization/internal/ClassValueCache\n*L\n1#1,89:1\n52#2:90\n*E\n"})
    public static final class a implements dm6<T> {
        public final /* synthetic */ wb8 b;

        public a(wb8 wb8Var) {
            this.b = wb8Var;
        }

        @Override // defpackage.dm6
        public final T invoke() {
            return (T) new pk1(fz1.this.getCompute().invoke(this.b));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fz1(@dza gm6<? super wb8<?>, ? extends tc8<T>> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "compute");
        this.a = gm6Var;
        this.b = new jz1<>();
    }

    @Override // defpackage.aje
    @k1b
    public tc8<T> get(@dza wb8<Object> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "key");
        Object obj = this.b.get(pa8.getJavaClass((wb8) wb8Var));
        t08.checkNotNullExpressionValue(obj, "get(...)");
        hqa hqaVar = (hqa) obj;
        T t = hqaVar.a.get();
        if (t == null) {
            t = (T) hqaVar.getOrSetWithLock(new a(wb8Var));
        }
        return t.a;
    }

    @dza
    public final gm6<wb8<?>, tc8<T>> getCompute() {
        return this.a;
    }

    @Override // defpackage.aje
    public boolean isStored(@dza wb8<?> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "key");
        return this.b.isStored(pa8.getJavaClass((wb8) wb8Var));
    }
}
