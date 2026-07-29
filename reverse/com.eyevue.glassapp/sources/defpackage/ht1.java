package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nArrayPools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayPools.kt\nkotlinx/serialization/json/internal/CharArrayPoolBase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
public class ht1 {

    @dza
    public final a60<char[]> a = new a60<>();
    public int b;

    public final void a(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "array");
        synchronized (this) {
            try {
                if (this.b + cArr.length < w60.a) {
                    this.b += cArr.length;
                    this.a.addLast(cArr);
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @dza
    public final char[] b(int i) {
        char[] cArrRemoveLastOrNull;
        synchronized (this) {
            cArrRemoveLastOrNull = this.a.removeLastOrNull();
            if (cArrRemoveLastOrNull != null) {
                this.b -= cArrRemoveLastOrNull.length;
            } else {
                cArrRemoveLastOrNull = null;
            }
        }
        return cArrRemoveLastOrNull == null ? new char[i] : cArrRemoveLastOrNull;
    }
}
