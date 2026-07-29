package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@ks2
@fpd({fpd.a.LIBRARY_GROUP})
public class fla implements i4c {
    public final jwd a;
    public final int b;

    @jp7
    public fla(jwd jwdVar, @esa(tr2.c.a) int i) {
        this.a = jwdVar;
        this.b = i;
    }

    @Override // defpackage.i4c
    public int getPayloadSizeLimit() {
        return this.a.getMtu() - this.b;
    }
}
