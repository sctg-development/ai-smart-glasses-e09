package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nArrayPools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayPools.kt\nkotlinx/serialization/json/internal/ByteArrayPoolBase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
public class kh1 {

    @dza
    public final a60<byte[]> a = new a60<>();
    public int b;

    public final void a(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "array");
        synchronized (this) {
            try {
                if (this.b + bArr.length < w60.a) {
                    this.b += bArr.length / 2;
                    this.a.addLast(bArr);
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @dza
    public final byte[] b(int i) {
        byte[] bArrRemoveLastOrNull;
        synchronized (this) {
            bArrRemoveLastOrNull = this.a.removeLastOrNull();
            if (bArrRemoveLastOrNull != null) {
                this.b -= bArrRemoveLastOrNull.length / 2;
            } else {
                bArrRemoveLastOrNull = null;
            }
        }
        return bArrRemoveLastOrNull == null ? new byte[i] : bArrRemoveLastOrNull;
    }
}
