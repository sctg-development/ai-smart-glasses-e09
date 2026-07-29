package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class tpa extends zpa implements kc8 {
    public tpa() {
    }

    @Override // defpackage.hm1
    public vb8 computeReflected() {
        return sdd.mutableProperty0(this);
    }

    @Override // defpackage.qc8
    @nxe(version = "1.1")
    public Object getDelegate() {
        return ((kc8) getReflected()).getDelegate();
    }

    @Override // defpackage.dm6
    public Object invoke() {
        return get();
    }

    @nxe(version = "1.1")
    public tpa(Object obj) {
        super(obj);
    }

    @Override // defpackage.pc8
    public qc8.b getGetter() {
        return ((kc8) getReflected()).getGetter();
    }

    @Override // defpackage.jc8
    public kc8.b getSetter() {
        return ((kc8) getReflected()).getSetter();
    }

    @nxe(version = "1.4")
    public tpa(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
