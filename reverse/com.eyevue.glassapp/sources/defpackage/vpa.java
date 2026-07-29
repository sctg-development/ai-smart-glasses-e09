package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class vpa extends zpa implements lc8 {
    public vpa() {
    }

    @Override // defpackage.hm1
    public vb8 computeReflected() {
        return sdd.mutableProperty1(this);
    }

    @Override // defpackage.rc8
    @nxe(version = "1.1")
    public Object getDelegate(Object obj) {
        return ((lc8) getReflected()).getDelegate(obj);
    }

    @Override // defpackage.gm6
    public Object invoke(Object obj) {
        return get(obj);
    }

    @nxe(version = "1.1")
    public vpa(Object obj) {
        super(obj);
    }

    @Override // defpackage.pc8
    public rc8.b getGetter() {
        return ((lc8) getReflected()).getGetter();
    }

    @Override // defpackage.jc8
    public lc8.b getSetter() {
        return ((lc8) getReflected()).getSetter();
    }

    @nxe(version = "1.4")
    public vpa(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
