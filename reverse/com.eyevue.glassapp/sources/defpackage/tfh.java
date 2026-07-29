package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class tfh {
    public final sih a;
    public final List<vs8> b;

    public tfh(sih sihVar, List<vs8> list) {
        this.a = sihVar;
        this.b = list;
    }

    public List<vs8> getLimboChanges() {
        return this.b;
    }

    public sih getSnapshot() {
        return this.a;
    }
}
