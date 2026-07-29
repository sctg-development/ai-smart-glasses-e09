package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class daa implements vf1 {
    public final Map<String, ig1> a = new HashMap();
    public final Map<String, ksa> b = new HashMap();

    @Override // defpackage.vf1
    @l1b
    public ig1 getBundleMetadata(String str) {
        return this.a.get(str);
    }

    @Override // defpackage.vf1
    @l1b
    public ksa getNamedQuery(String str) {
        return this.b.get(str);
    }

    @Override // defpackage.vf1
    public void saveBundleMetadata(ig1 ig1Var) {
        this.a.put(ig1Var.getBundleId(), ig1Var);
    }

    @Override // defpackage.vf1
    public void saveNamedQuery(ksa ksaVar) {
        this.b.put(ksaVar.getName(), ksaVar);
    }
}
