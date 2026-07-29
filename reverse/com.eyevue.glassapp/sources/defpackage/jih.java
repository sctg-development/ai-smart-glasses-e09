package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class jih<R> implements nog<R> {
    public final qih.a a;
    public qih<R> b;

    public jih(qih.a aVar) {
        this.a = aVar;
    }

    @Override // defpackage.nog
    public jog<R> build(ig3 ig3Var, boolean z) {
        if (ig3Var == ig3.MEMORY_CACHE || !z) {
            return hxa.get();
        }
        if (this.b == null) {
            this.b = new qih<>(this.a);
        }
        return this.b;
    }
}
