package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class wpa extends vpa {
    public wpa(ac8 ac8Var, String str, String str2) {
        super(hm1.NO_RECEIVER, ((jy1) ac8Var).getJClass(), str, str2, !(ac8Var instanceof wb8) ? 1 : 0);
    }

    public Object get(Object obj) {
        return getGetter().call(obj);
    }

    public void set(Object obj, Object obj2) {
        getSetter().call(obj, obj2);
    }

    @nxe(version = "1.4")
    public wpa(Class cls, String str, String str2, int i) {
        super(hm1.NO_RECEIVER, cls, str, str2, i);
    }

    @nxe(version = "1.4")
    public wpa(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
