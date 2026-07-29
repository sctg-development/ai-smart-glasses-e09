package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class gyc extends kyc implements rc8 {
    public gyc() {
    }

    @Override // defpackage.hm1
    public vb8 computeReflected() {
        return sdd.property1(this);
    }

    @Override // defpackage.rc8
    @nxe(version = "1.1")
    public Object getDelegate(Object obj) {
        return ((rc8) getReflected()).getDelegate(obj);
    }

    @Override // defpackage.gm6
    public Object invoke(Object obj) {
        return get(obj);
    }

    @nxe(version = "1.1")
    public gyc(Object obj) {
        super(obj);
    }

    @Override // defpackage.pc8
    public rc8.b getGetter() {
        return ((rc8) getReflected()).getGetter();
    }

    @nxe(version = "1.4")
    public gyc(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
