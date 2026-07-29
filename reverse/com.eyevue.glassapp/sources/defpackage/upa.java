package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class upa extends tpa {
    public upa(ac8 ac8Var, String str, String str2) {
        super(hm1.NO_RECEIVER, ((jy1) ac8Var).getJClass(), str, str2, !(ac8Var instanceof wb8) ? 1 : 0);
    }

    public Object get() {
        return getGetter().call(new Object[0]);
    }

    public void set(Object obj) {
        getSetter().call(obj);
    }

    @nxe(version = "1.4")
    public upa(Class cls, String str, String str2, int i) {
        super(hm1.NO_RECEIVER, cls, str, str2, i);
    }

    @nxe(version = "1.4")
    public upa(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
