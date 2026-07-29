package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class jyc extends iyc {
    public jyc(ac8 ac8Var, String str, String str2) {
        super(((jy1) ac8Var).getJClass(), str, str2, !(ac8Var instanceof wb8) ? 1 : 0);
    }

    @Override // defpackage.sc8
    public Object get(Object obj, Object obj2) {
        return getGetter().call(obj, obj2);
    }

    @nxe(version = "1.4")
    public jyc(Class cls, String str, String str2, int i) {
        super(cls, str, str2, i);
    }
}
