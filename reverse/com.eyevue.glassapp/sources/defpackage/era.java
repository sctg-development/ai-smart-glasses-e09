package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class era {
    public final v7f a;
    public final List<fah> b;

    public era(v7f v7fVar, List<fah> list) {
        this.a = (v7f) dqc.checkNotNull(v7fVar);
        this.b = list;
    }

    public List<fah> getTransformResults() {
        return this.b;
    }

    public v7f getVersion() {
        return this.a;
    }
}
