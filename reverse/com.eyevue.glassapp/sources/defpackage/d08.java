package defpackage;

/* JADX INFO: loaded from: classes.dex */
@u55
public interface d08<T> {

    @p9f({"SMAP\nIntervalList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/IntervalList$Interval\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n1#2:223\n*E\n"})
    @ddf(parameters = 1)
    public static final class a<T> {
        public static final int d = 0;
        public final int a;
        public final int b;
        public final T c;

        public a(int i, int i2, T t) {
            this.a = i;
            this.b = i2;
            this.c = t;
            if (i < 0) {
                throw new IllegalArgumentException(("startIndex should be >= 0, but was " + i).toString());
            }
            if (i2 > 0) {
                return;
            }
            throw new IllegalArgumentException(("size should be >0, but was " + i2).toString());
        }

        public final int getSize() {
            return this.b;
        }

        public final int getStartIndex() {
            return this.a;
        }

        public final T getValue() {
            return this.c;
        }
    }

    static /* synthetic */ void forEach$default(d08 d08Var, int i, int i2, gm6 gm6Var, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forEach");
        }
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = d08Var.getSize() - 1;
        }
        d08Var.forEach(i, i2, gm6Var);
    }

    void forEach(int i, int i2, @dza gm6<? super a<? extends T>, u1h> gm6Var);

    @dza
    a<T> get(int i);

    int getSize();
}
