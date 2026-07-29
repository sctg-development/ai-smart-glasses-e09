package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
@Deprecated
public final class iuc implements hg3.a {
    public final hg3.a a;
    public final muc b;
    public final int c;

    public iuc(hg3.a aVar, muc mucVar, int i) {
        this.a = aVar;
        this.b = mucVar;
        this.c = i;
    }

    @Override // hg3.a
    public huc createDataSource() {
        return new huc(this.a.createDataSource(), this.b, this.c);
    }
}
