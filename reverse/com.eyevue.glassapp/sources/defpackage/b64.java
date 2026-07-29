package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class b64 {
    public static final Object i = new Object();
    public static final Object j = new Object();
    public static final Object k = new Object();
    public static final Object l = new Object();
    public static final Object m = new Object();
    public static final Object n = new Object();
    public final int a;
    public int b;
    public int c;
    public float d;
    public int e;
    public String f;
    public Object g;
    public boolean h;

    public enum a {
        FIXED,
        WRAP,
        MATCH_PARENT,
        MATCH_CONSTRAINT
    }

    private b64() {
        this.a = -2;
        this.b = 0;
        this.c = Integer.MAX_VALUE;
        this.d = 1.0f;
        this.e = 0;
        this.f = null;
        this.g = j;
        this.h = false;
    }

    public static b64 Fixed(int i2) {
        b64 b64Var = new b64(i);
        b64Var.fixed(i2);
        return b64Var;
    }

    public static b64 Parent() {
        return new b64(l);
    }

    public static b64 Percent(Object obj, float f) {
        b64 b64Var = new b64(m);
        b64Var.percent(obj, f);
        return b64Var;
    }

    public static b64 Ratio(String str) {
        b64 b64Var = new b64(n);
        b64Var.ratio(str);
        return b64Var;
    }

    public static b64 Spread() {
        return new b64(k);
    }

    public static b64 Suggested(int i2) {
        b64 b64Var = new b64();
        b64Var.suggested(i2);
        return b64Var;
    }

    public static b64 Wrap() {
        return new b64(j);
    }

    public int a() {
        return this.e;
    }

    public void apply(yef yefVar, iu2 iu2Var, int i2) {
        String str = this.f;
        if (str != null) {
            iu2Var.setDimensionRatio(str);
        }
        int i3 = 2;
        if (i2 == 0) {
            if (this.h) {
                iu2Var.setHorizontalDimensionBehaviour(iu2.b.MATCH_CONSTRAINT);
                Object obj = this.g;
                if (obj == j) {
                    i3 = 1;
                } else if (obj != m) {
                    i3 = 0;
                }
                iu2Var.setHorizontalMatchStyle(i3, this.b, this.c, this.d);
                return;
            }
            int i4 = this.b;
            if (i4 > 0) {
                iu2Var.setMinWidth(i4);
            }
            int i5 = this.c;
            if (i5 < Integer.MAX_VALUE) {
                iu2Var.setMaxWidth(i5);
            }
            Object obj2 = this.g;
            if (obj2 == j) {
                iu2Var.setHorizontalDimensionBehaviour(iu2.b.WRAP_CONTENT);
                return;
            }
            if (obj2 == l) {
                iu2Var.setHorizontalDimensionBehaviour(iu2.b.MATCH_PARENT);
                return;
            } else {
                if (obj2 == null) {
                    iu2Var.setHorizontalDimensionBehaviour(iu2.b.FIXED);
                    iu2Var.setWidth(this.e);
                    return;
                }
                return;
            }
        }
        if (this.h) {
            iu2Var.setVerticalDimensionBehaviour(iu2.b.MATCH_CONSTRAINT);
            Object obj3 = this.g;
            if (obj3 == j) {
                i3 = 1;
            } else if (obj3 != m) {
                i3 = 0;
            }
            iu2Var.setVerticalMatchStyle(i3, this.b, this.c, this.d);
            return;
        }
        int i6 = this.b;
        if (i6 > 0) {
            iu2Var.setMinHeight(i6);
        }
        int i7 = this.c;
        if (i7 < Integer.MAX_VALUE) {
            iu2Var.setMaxHeight(i7);
        }
        Object obj4 = this.g;
        if (obj4 == j) {
            iu2Var.setVerticalDimensionBehaviour(iu2.b.WRAP_CONTENT);
            return;
        }
        if (obj4 == l) {
            iu2Var.setVerticalDimensionBehaviour(iu2.b.MATCH_PARENT);
        } else if (obj4 == null) {
            iu2Var.setVerticalDimensionBehaviour(iu2.b.FIXED);
            iu2Var.setHeight(this.e);
        }
    }

    public void b(int i2) {
        this.h = false;
        this.g = null;
        this.e = i2;
    }

    public boolean equalsFixedValue(int i2) {
        return this.g == null && this.e == i2;
    }

    public b64 fixed(Object obj) {
        this.g = obj;
        if (obj instanceof Integer) {
            this.e = ((Integer) obj).intValue();
            this.g = null;
        }
        return this;
    }

    public b64 max(int i2) {
        if (this.c >= 0) {
            this.c = i2;
        }
        return this;
    }

    public b64 min(int i2) {
        if (i2 >= 0) {
            this.b = i2;
        }
        return this;
    }

    public b64 percent(Object obj, float f) {
        this.d = f;
        return this;
    }

    public b64 ratio(String str) {
        this.f = str;
        return this;
    }

    public b64 suggested(int i2) {
        this.h = true;
        if (i2 >= 0) {
            this.c = i2;
        }
        return this;
    }

    public b64 min(Object obj) {
        if (obj == j) {
            this.b = -2;
        }
        return this;
    }

    public static b64 Fixed(Object obj) {
        b64 b64Var = new b64(i);
        b64Var.fixed(obj);
        return b64Var;
    }

    public static b64 Suggested(Object obj) {
        b64 b64Var = new b64();
        b64Var.suggested(obj);
        return b64Var;
    }

    public b64 max(Object obj) {
        Object obj2 = j;
        if (obj == obj2 && this.h) {
            this.g = obj2;
            this.c = Integer.MAX_VALUE;
        }
        return this;
    }

    public b64 suggested(Object obj) {
        this.g = obj;
        this.h = true;
        return this;
    }

    public b64 fixed(int i2) {
        this.g = null;
        this.e = i2;
        return this;
    }

    private b64(Object obj) {
        this.a = -2;
        this.b = 0;
        this.c = Integer.MAX_VALUE;
        this.d = 1.0f;
        this.e = 0;
        this.f = null;
        this.h = false;
        this.g = obj;
    }
}
