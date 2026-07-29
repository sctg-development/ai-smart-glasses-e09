package defpackage;

import java.net.URI;

/* JADX INFO: loaded from: classes6.dex */
public class zra extends asa {
    public yra.d a;

    public zra(yra.d dVar) {
        this.a = dVar;
    }

    @Override // defpackage.asa
    public boolean b() {
        return true;
    }

    @Override // yra.d
    public String getDefaultScheme() {
        return this.a.getDefaultScheme();
    }

    @Override // yra.d
    public yra newNameResolver(URI uri, yra.b bVar) {
        return this.a.newNameResolver(uri, bVar);
    }

    @Override // defpackage.asa
    public int priority() {
        return 5;
    }
}
