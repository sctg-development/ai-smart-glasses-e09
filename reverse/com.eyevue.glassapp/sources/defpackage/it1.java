package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nArrayPools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayPools.kt\nkotlinx/serialization/json/internal/CharArrayPoolBatchSize\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
public final class it1 extends ht1 {

    @dza
    public static final it1 c = new it1();

    private it1() {
    }

    public final void release(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "array");
        if (cArr.length == 16384) {
            a(cArr);
            return;
        }
        throw new IllegalArgumentException(("Inconsistent internal invariant: unexpected array size " + cArr.length).toString());
    }

    @dza
    public final char[] take() {
        return super.b(16384);
    }
}
