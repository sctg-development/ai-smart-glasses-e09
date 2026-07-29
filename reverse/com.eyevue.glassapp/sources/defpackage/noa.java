package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes6.dex */
@e9g
public final class noa extends e27 {
    public final ConcurrentMap<String, rke> a = new ConcurrentHashMap();

    @i1b
    public rke addService(rke rkeVar) {
        return this.a.put(rkeVar.getServiceDescriptor().getName(), rkeVar);
    }

    @Override // defpackage.e27
    @h55("https://github.com/grpc/grpc-java/issues/2222")
    public List<rke> getServices() {
        return Collections.unmodifiableList(new ArrayList(this.a.values()));
    }

    @Override // defpackage.e27
    @i1b
    public oke<?, ?> lookupMethod(String str, @i1b String str2) {
        rke rkeVar;
        String strExtractFullServiceName = hea.extractFullServiceName(str);
        if (strExtractFullServiceName == null || (rkeVar = this.a.get(strExtractFullServiceName)) == null) {
            return null;
        }
        return rkeVar.getMethod(str);
    }

    public boolean removeService(rke rkeVar) {
        return this.a.remove(rkeVar.getServiceDescriptor().getName(), rkeVar);
    }

    @i1b
    public rke addService(j01 j01Var) {
        return addService(j01Var.bindService());
    }
}
