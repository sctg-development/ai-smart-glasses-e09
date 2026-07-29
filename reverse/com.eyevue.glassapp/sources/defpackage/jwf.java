package defpackage;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public abstract class jwf implements vxa {
    public abstract void a(ovf ovfVar);

    public abstract void b(qvf qvfVar);

    public abstract void c(rvf rvfVar);

    public abstract void d(ewf ewfVar);

    public abstract void e(kwf kwfVar);

    @Override // defpackage.vxa
    public Set<Class<? extends jxa>> getNodeTypes() {
        return new HashSet(Arrays.asList(ovf.class, ewf.class, qvf.class, kwf.class, rvf.class));
    }

    @Override // defpackage.vxa
    public void render(jxa jxaVar) {
        if (jxaVar instanceof ovf) {
            a((ovf) jxaVar);
            return;
        }
        if (jxaVar instanceof ewf) {
            d((ewf) jxaVar);
            return;
        }
        if (jxaVar instanceof qvf) {
            b((qvf) jxaVar);
        } else if (jxaVar instanceof kwf) {
            e((kwf) jxaVar);
        } else if (jxaVar instanceof rvf) {
            c((rvf) jxaVar);
        }
    }
}
