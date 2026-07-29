package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class xj1 extends pj1 {
    public int C;
    public b F;
    public char[] H;
    public char[] L;
    public char[] M;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.TRUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.FALSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum b {
        UNKNOWN,
        TRUE,
        FALSE,
        NULL
    }

    public xj1(char[] cArr) {
        super(cArr);
        this.C = 0;
        this.F = b.UNKNOWN;
        this.H = "true".toCharArray();
        this.L = "false".toCharArray();
        this.M = "null".toCharArray();
    }

    public static pj1 allocate(char[] cArr) {
        return new xj1(cArr);
    }

    public boolean getBoolean() throws uj1 {
        b bVar = this.F;
        if (bVar == b.TRUE) {
            return true;
        }
        if (bVar == b.FALSE) {
            return false;
        }
        throw new uj1("this token is not a boolean: <" + content() + ">", this);
    }

    public b getType() {
        return this.F;
    }

    public boolean isNull() throws uj1 {
        if (this.F == b.NULL) {
            return true;
        }
        throw new uj1("this token is not a null: <" + content() + ">", this);
    }

    @Override // defpackage.pj1
    public String toFormattedJSON(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        a(sb, i);
        sb.append(content());
        return sb.toString();
    }

    @Override // defpackage.pj1
    public String toJSON() {
        if (!tj1.d) {
            return content();
        }
        return "<" + content() + ">";
    }

    public boolean validate(char c, long j) {
        int i = a.a[this.F.ordinal()];
        boolean z = false;
        if (i == 1) {
            char[] cArr = this.H;
            int i2 = this.C;
            z = cArr[i2] == c;
            if (z && i2 + 1 == cArr.length) {
                setEnd(j);
            }
        } else if (i == 2) {
            char[] cArr2 = this.L;
            int i3 = this.C;
            z = cArr2[i3] == c;
            if (z && i3 + 1 == cArr2.length) {
                setEnd(j);
            }
        } else if (i == 3) {
            char[] cArr3 = this.M;
            int i4 = this.C;
            z = cArr3[i4] == c;
            if (z && i4 + 1 == cArr3.length) {
                setEnd(j);
            }
        } else if (i == 4) {
            char[] cArr4 = this.H;
            int i5 = this.C;
            if (cArr4[i5] == c) {
                this.F = b.TRUE;
            } else if (this.L[i5] == c) {
                this.F = b.FALSE;
            } else if (this.M[i5] == c) {
                this.F = b.NULL;
            }
            z = true;
        }
        this.C++;
        return z;
    }
}
