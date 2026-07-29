package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueReferences\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1#2:220\n*E\n"})
@krf
public final class jz1<T> extends ClassValue<hqa<T>> {

    public static final class a implements dm6<T> {
        public final /* synthetic */ dm6<T> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(dm6<? extends T> dm6Var) {
            this.a = dm6Var;
        }

        @Override // defpackage.dm6
        public final T invoke() {
            return this.a.invoke();
        }
    }

    @Override // java.lang.ClassValue
    @dza
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public hqa<T> computeValue(@dza Class<?> cls) {
        t08.checkNotNullParameter(cls, "type");
        return new hqa<>();
    }

    public final T getOrSet(@dza Class<?> cls, @dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(cls, "key");
        t08.checkNotNullParameter(dm6Var, "factory");
        Object obj = get(cls);
        t08.checkNotNullExpressionValue(obj, "get(...)");
        hqa hqaVar = (hqa) obj;
        T t = hqaVar.a.get();
        return t != null ? t : (T) hqaVar.getOrSetWithLock(new a(dm6Var));
    }

    public final boolean isStored(@dza Class<?> cls) {
        t08.checkNotNullParameter(cls, "key");
        return ((hqa) get(cls)).a.get() != null;
    }
}
