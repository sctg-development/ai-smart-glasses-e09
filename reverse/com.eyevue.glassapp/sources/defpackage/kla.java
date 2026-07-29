package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@ks2
public class kla implements ss2, hla, tu2<Integer> {
    public Integer a;
    public final c4b<Integer> b;
    public final qhe c = new qhe();

    public class a implements tqc<Throwable> {
        public a() {
        }

        @Override // defpackage.tqc
        public boolean test(Throwable th) {
            return (th instanceof i31) && ((i31) th).getBleGattOperationType() == j31.l;
        }
    }

    @jp7
    public kla(vwd vwdVar, @esa(tr2.c.b) int i) {
        this.b = vwdVar.getOnMtuChanged().retry(new a());
        this.a = Integer.valueOf(i);
    }

    @Override // defpackage.hla
    public int getMtu() {
        return this.a.intValue();
    }

    @Override // defpackage.ss2
    public void onConnectionSubscribed() {
        this.c.set(this.b.subscribe(this, io6.emptyConsumer()));
    }

    @Override // defpackage.ss2
    public void onConnectionUnsubscribed() {
        this.c.dispose();
    }

    @Override // defpackage.tu2
    public void accept(Integer num) {
        this.a = num;
    }
}
