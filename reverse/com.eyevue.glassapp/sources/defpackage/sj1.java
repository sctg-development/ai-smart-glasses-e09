package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class sj1 extends oj1 implements Iterable<qj1> {

    public class a implements Iterator {
        public sj1 a;
        public int b = 0;

        public a(sj1 sj1Var) {
            this.a = sj1Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b < this.a.size();
        }

        @Override // java.util.Iterator
        public Object next() {
            qj1 qj1Var = (qj1) this.a.C.get(this.b);
            this.b++;
            return qj1Var;
        }
    }

    public sj1(char[] cArr) {
        super(cArr);
    }

    public static sj1 allocate(char[] cArr) {
        return new sj1(cArr);
    }

    @Override // java.lang.Iterable
    public Iterator<qj1> iterator() {
        return new a(this);
    }

    public String toFormattedJSON() {
        return toFormattedJSON(0, 0);
    }

    @Override // defpackage.pj1
    public String toJSON() {
        StringBuilder sb = new StringBuilder(b() + "{ ");
        boolean z = true;
        for (pj1 pj1Var : this.C) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(pj1Var.toJSON());
        }
        sb.append(" }");
        return sb.toString();
    }

    @Override // defpackage.pj1
    public String toFormattedJSON(int i, int i2) {
        StringBuilder sb = new StringBuilder(b());
        sb.append("{\n");
        boolean z = true;
        for (pj1 pj1Var : this.C) {
            if (z) {
                z = false;
            } else {
                sb.append(",\n");
            }
            sb.append(pj1Var.toFormattedJSON(pj1.m + i, i2 - 1));
        }
        sb.append("\n");
        a(sb, i);
        sb.append(qqh.e);
        return sb.toString();
    }
}
