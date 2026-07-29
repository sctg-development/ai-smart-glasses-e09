package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class eyc extends kyc implements qc8 {
    public eyc() {
    }

    @Override // defpackage.hm1
    public vb8 computeReflected() {
        return sdd.property0(this);
    }

    @Override // defpackage.qc8
    @nxe(version = "1.1")
    public Object getDelegate() {
        return ((qc8) getReflected()).getDelegate();
    }

    @Override // defpackage.dm6
    public Object invoke() {
        return get();
    }

    @nxe(version = "1.1")
    public eyc(Object obj) {
        super(obj);
    }

    @Override // defpackage.pc8
    public qc8.b getGetter() {
        return ((qc8) getReflected()).getGetter();
    }

    @nxe(version = "1.4")
    public eyc(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
