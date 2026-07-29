package defpackage;

import androidx.media3.common.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class vo7 extends bx1 {
    public final cx1 j;
    public cx1.b k;

    @l1b
    public ex1 l;
    public long m;
    public volatile boolean n;

    public vo7(hg3 hg3Var, qg3 qg3Var, a aVar, int i, @l1b Object obj, cx1 cx1Var) {
        super(hg3Var, qg3Var, 2, aVar, i, obj, ij1.b, ij1.b);
        this.j = cx1Var;
    }

    @Override // pz8.e
    public void cancelLoad() {
        this.n = true;
    }

    @l1b
    public ex1 getChunkIndex() {
        return this.l;
    }

    public void init(cx1.b bVar) {
        this.k = bVar;
    }

    @Override // pz8.e
    public void load() throws IOException {
        if (this.m == 0) {
            this.j.init(this.k, ij1.b, ij1.b);
        }
        try {
            qg3 qg3VarSubrange = this.b.subrange(this.m);
            bhf bhfVar = this.i;
            np3 np3Var = new np3(bhfVar, qg3VarSubrange.g, bhfVar.open(qg3VarSubrange));
            while (!this.n && this.j.read(np3Var)) {
                try {
                } catch (Throwable th) {
                    this.m = np3Var.getPosition() - this.b.g;
                    this.l = this.j.getChunkIndex();
                    throw th;
                }
            }
            this.m = np3Var.getPosition() - this.b.g;
            this.l = this.j.getChunkIndex();
            pg3.closeQuietly(this.i);
        } catch (Throwable th2) {
            pg3.closeQuietly(this.i);
            throw th2;
        }
    }
}
