package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ugg {
    public final int a;
    public final tgg[] b;
    public int c;

    public ugg(tgg... tggVarArr) {
        this.b = tggVarArr;
        this.a = tggVarArr.length;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ugg.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.b, ((ugg) obj).b);
    }

    @l1b
    public tgg get(int i) {
        return this.b[i];
    }

    public tgg[] getAll() {
        return (tgg[]) this.b.clone();
    }

    public int hashCode() {
        if (this.c == 0) {
            this.c = 527 + Arrays.hashCode(this.b);
        }
        return this.c;
    }
}
