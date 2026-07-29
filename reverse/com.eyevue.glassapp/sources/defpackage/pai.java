package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class pai implements ete {
    public final List<String> a;

    public pai(List<String> list) {
        this.a = list;
    }

    @Override // defpackage.ete
    public final List<String> getSignInMethods() {
        return this.a;
    }
}
