package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class ypa extends xpa {
    public ypa(ac8 ac8Var, String str, String str2) {
        super(((jy1) ac8Var).getJClass(), str, str2, !(ac8Var instanceof wb8) ? 1 : 0);
    }

    @Override // defpackage.sc8
    public Object get(Object obj, Object obj2) {
        return getGetter().call(obj, obj2);
    }

    @Override // defpackage.mc8
    public void set(Object obj, Object obj2, Object obj3) {
        getSetter().call(obj, obj2, obj3);
    }

    @nxe(version = "1.4")
    public ypa(Class cls, String str, String str2, int i) {
        super(cls, str, str2, i);
    }
}
