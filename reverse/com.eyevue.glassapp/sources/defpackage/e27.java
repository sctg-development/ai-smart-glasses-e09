package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@e9g
public abstract class e27 {
    @h55("https://github.com/grpc/grpc-java/issues/2222")
    public List<rke> getServices() {
        return Collections.emptyList();
    }

    @i1b
    public final oke<?, ?> lookupMethod(String str) {
        return lookupMethod(str, null);
    }

    @i1b
    public abstract oke<?, ?> lookupMethod(String str, @i1b String str2);
}
