package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class hg5 extends tj5 {
    public final b a;
    public final fah b;
    public final yg5 c;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.LESS_THAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.LESS_THAN_OR_EQUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.EQUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.NOT_EQUAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.GREATER_THAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.GREATER_THAN_OR_EQUAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum b {
        LESS_THAN("<"),
        LESS_THAN_OR_EQUAL("<="),
        EQUAL("=="),
        NOT_EQUAL("!="),
        GREATER_THAN(">"),
        GREATER_THAN_OR_EQUAL(">="),
        ARRAY_CONTAINS("array_contains"),
        ARRAY_CONTAINS_ANY("array_contains_any"),
        IN("in"),
        NOT_IN("not_in");

        public final String a;

        b(String str) {
            this.a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.a;
        }
    }

    public hg5(yg5 yg5Var, b bVar, fah fahVar) {
        this.c = yg5Var;
        this.a = bVar;
        this.b = fahVar;
    }

    public static hg5 create(yg5 yg5Var, b bVar, fah fahVar) {
        if (!yg5Var.isKeyField()) {
            if (bVar == b.ARRAY_CONTAINS) {
                return new x50(yg5Var, fahVar);
            }
            if (bVar == b.IN) {
                return new lm7(yg5Var, fahVar);
            }
            if (bVar == b.ARRAY_CONTAINS_ANY) {
                return new w50(yg5Var, fahVar);
            }
            return bVar == b.NOT_IN ? new cza(yg5Var, fahVar) : new hg5(yg5Var, bVar, fahVar);
        }
        if (bVar == b.IN) {
            return new yd8(yg5Var, fahVar);
        }
        if (bVar == b.NOT_IN) {
            return new zd8(yg5Var, fahVar);
        }
        n80.hardAssert((bVar == b.ARRAY_CONTAINS || bVar == b.ARRAY_CONTAINS_ANY) ? false : true, bVar.toString() + "queries don't make sense on document keys", new Object[0]);
        return new xd8(yg5Var, bVar, fahVar);
    }

    public boolean a(int i) {
        switch (a.a[this.a.ordinal()]) {
            case 1:
                return i < 0;
            case 2:
                return i <= 0;
            case 3:
                return i == 0;
            case 4:
                return i != 0;
            case 5:
                return i > 0;
            case 6:
                return i >= 0;
            default:
                throw n80.fail("Unknown FieldFilter operator: %s", this.a);
        }
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof hg5)) {
            return false;
        }
        hg5 hg5Var = (hg5) obj;
        return this.a == hg5Var.a && this.c.equals(hg5Var.c) && this.b.equals(hg5Var.b);
    }

    @Override // defpackage.tj5
    public String getCanonicalId() {
        return getField().canonicalString() + getOperator().toString() + wah.canonicalId(getValue());
    }

    public yg5 getField() {
        return this.c;
    }

    @Override // defpackage.tj5
    public List<tj5> getFilters() {
        return Collections.singletonList(this);
    }

    @Override // defpackage.tj5
    public List<hg5> getFlattenedFilters() {
        return Collections.singletonList(this);
    }

    public b getOperator() {
        return this.a;
    }

    public fah getValue() {
        return this.b;
    }

    public int hashCode() {
        return ((((1147 + this.a.hashCode()) * 31) + this.c.hashCode()) * 31) + this.b.hashCode();
    }

    public boolean isInequality() {
        return Arrays.asList(b.LESS_THAN, b.LESS_THAN_OR_EQUAL, b.GREATER_THAN, b.GREATER_THAN_OR_EQUAL, b.NOT_EQUAL, b.NOT_IN).contains(this.a);
    }

    @Override // defpackage.tj5
    public boolean matches(sa4 sa4Var) {
        fah field = sa4Var.getField(this.c);
        if (this.a == b.NOT_EQUAL) {
            return (field == null || field.hasNullValue() || !a(wah.compare(field, this.b))) ? false : true;
        }
        return field != null && wah.typeOrder(field) == wah.typeOrder(this.b) && a(wah.compare(field, this.b));
    }

    public String toString() {
        return getCanonicalId();
    }
}
