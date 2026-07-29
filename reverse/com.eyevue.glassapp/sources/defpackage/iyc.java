package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class iyc extends kyc implements sc8 {
    public iyc() {
    }

    @Override // defpackage.hm1
    public vb8 computeReflected() {
        return sdd.property2(this);
    }

    @Override // defpackage.sc8
    @nxe(version = "1.1")
    public Object getDelegate(Object obj, Object obj2) {
        return ((sc8) getReflected()).getDelegate(obj, obj2);
    }

    @Override // defpackage.wm6
    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }

    @nxe(version = "1.4")
    public iyc(Class cls, String str, String str2, int i) {
        super(hm1.NO_RECEIVER, cls, str, str2, i);
    }

    @Override // defpackage.pc8
    public sc8.b getGetter() {
        return ((sc8) getReflected()).getGetter();
    }
}
