package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class pg1 implements bg1 {
    public final fb4 a;
    public final v7f b;
    public final boolean c;
    public final List<String> d;

    public pg1(fb4 fb4Var, v7f v7fVar, boolean z, List<String> list) {
        this.a = fb4Var;
        this.b = v7fVar;
        this.c = z;
        this.d = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        pg1 pg1Var = (pg1) obj;
        if (this.c == pg1Var.c && this.a.equals(pg1Var.a) && this.b.equals(pg1Var.b)) {
            return this.d.equals(pg1Var.d);
        }
        return false;
    }

    public boolean exists() {
        return this.c;
    }

    public fb4 getKey() {
        return this.a;
    }

    public List<String> getQueries() {
        return this.d;
    }

    public v7f getReadTime() {
        return this.b;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + (this.c ? 1 : 0)) * 31) + this.d.hashCode();
    }
}
