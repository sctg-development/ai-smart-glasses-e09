package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class pj1 {
    public static int f = 80;
    public static int m = 2;
    public final char[] a;
    public long b = -1;
    public long c = Long.MAX_VALUE;
    public oj1 d;
    public int e;

    public pj1(char[] cArr) {
        this.a = cArr;
    }

    public void a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(' ');
        }
    }

    public String b() {
        if (!tj1.d) {
            return "";
        }
        return c() + " -> ";
    }

    public String c() {
        String string = getClass().toString();
        return string.substring(string.lastIndexOf(46) + 1);
    }

    public String content() {
        String str = new String(this.a);
        long j = this.c;
        if (j != Long.MAX_VALUE) {
            long j2 = this.b;
            if (j >= j2) {
                return str.substring((int) j2, ((int) j) + 1);
            }
        }
        long j3 = this.b;
        return str.substring((int) j3, ((int) j3) + 1);
    }

    public pj1 getContainer() {
        return this.d;
    }

    public long getEnd() {
        return this.c;
    }

    public float getFloat() {
        if (this instanceof rj1) {
            return ((rj1) this).getFloat();
        }
        return Float.NaN;
    }

    public int getInt() {
        if (this instanceof rj1) {
            return ((rj1) this).getInt();
        }
        return 0;
    }

    public int getLine() {
        return this.e;
    }

    public long getStart() {
        return this.b;
    }

    public boolean isDone() {
        return this.c != Long.MAX_VALUE;
    }

    public boolean isStarted() {
        return this.b > -1;
    }

    public boolean notStarted() {
        return this.b == -1;
    }

    public void setContainer(oj1 oj1Var) {
        this.d = oj1Var;
    }

    public void setEnd(long j) {
        if (this.c != Long.MAX_VALUE) {
            return;
        }
        this.c = j;
        if (tj1.d) {
            System.out.println("closing " + hashCode() + " -> " + this);
        }
        oj1 oj1Var = this.d;
        if (oj1Var != null) {
            oj1Var.add(this);
        }
    }

    public void setLine(int i) {
        this.e = i;
    }

    public void setStart(long j) {
        this.b = j;
    }

    public String toFormattedJSON(int i, int i2) {
        return "";
    }

    public String toJSON() {
        return "";
    }

    public String toString() {
        long j = this.b;
        long j2 = this.c;
        if (j > j2 || j2 == Long.MAX_VALUE) {
            return getClass() + " (INVALID, " + this.b + "-" + this.c + wja.d;
        }
        return c() + " (" + this.b + " : " + this.c + ") <<" + new String(this.a).substring((int) this.b, ((int) this.c) + 1) + ">>";
    }
}
