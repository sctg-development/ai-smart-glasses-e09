package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class xpa extends zpa implements mc8 {
    public xpa() {
    }

    @Override // defpackage.hm1
    public vb8 computeReflected() {
        return sdd.mutableProperty2(this);
    }

    @Override // defpackage.sc8
    @nxe(version = "1.1")
    public Object getDelegate(Object obj, Object obj2) {
        return ((mc8) getReflected()).getDelegate(obj, obj2);
    }

    @Override // defpackage.wm6
    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }

    @nxe(version = "1.4")
    public xpa(Class cls, String str, String str2, int i) {
        super(hm1.NO_RECEIVER, cls, str, str2, i);
    }

    @Override // defpackage.pc8
    public sc8.b getGetter() {
        return ((mc8) getReflected()).getGetter();
    }

    @Override // defpackage.jc8
    public mc8.b getSetter() {
        return ((mc8) getReflected()).getSetter();
    }
}
