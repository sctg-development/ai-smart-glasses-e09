package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@a22
public class swd {
    public final Map<String, d14> a;
    public final c0d<d14.a> b;

    @jp7
    public swd(e14 e14Var, c0d<d14.a> c0dVar) {
        this.a = e14Var;
        this.b = c0dVar;
    }

    public nwd getBleDevice(String str) {
        d14 d14Var = this.a.get(str);
        if (d14Var != null) {
            return d14Var.provideDevice();
        }
        synchronized (this.a) {
            try {
                d14 d14Var2 = this.a.get(str);
                if (d14Var2 != null) {
                    return d14Var2.provideDevice();
                }
                d14 d14VarBuild = this.b.get().macAddress(str).build();
                nwd nwdVarProvideDevice = d14VarBuild.provideDevice();
                this.a.put(str, d14VarBuild);
                return nwdVarProvideDevice;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
