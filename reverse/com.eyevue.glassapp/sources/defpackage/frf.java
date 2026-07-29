package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class frf {

    @dza
    public static final a j = new a(null);
    public static final Pattern k = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");

    @dza
    public final String a;
    public boolean b;

    @k1b
    public String[] c;

    @k1b
    public String d;

    @k1b
    public Object[] e;

    @k1b
    public String f;

    @k1b
    public String g;

    @k1b
    public String h;

    @k1b
    public String i;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final frf builder(@dza String str) {
            t08.checkNotNullParameter(str, "tableName");
            return new frf(str, null);
        }

        private a() {
        }
    }

    public /* synthetic */ frf(String str, oo3 oo3Var) {
        this(str);
    }

    private final void appendClause(StringBuilder sb, String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return;
        }
        sb.append(str);
        sb.append(str2);
    }

    private final void appendColumns(StringBuilder sb, String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(' ');
    }

    @lb8
    @dza
    public static final frf builder(@dza String str) {
        return j.builder(str);
    }

    @dza
    public final frf columns(@k1b String[] strArr) {
        this.c = strArr;
        return this;
    }

    @dza
    public final erf create() {
        String str;
        String str2 = this.f;
        if ((str2 == null || str2.length() == 0) && (str = this.g) != null && str.length() != 0) {
            throw new IllegalArgumentException("HAVING clauses are only permitted when using a groupBy clause");
        }
        StringBuilder sb = new StringBuilder(120);
        sb.append("SELECT ");
        if (this.b) {
            sb.append("DISTINCT ");
        }
        String[] strArr = this.c;
        if (strArr == null || strArr.length == 0) {
            sb.append("* ");
        } else {
            t08.checkNotNull(strArr);
            appendColumns(sb, strArr);
        }
        sb.append("FROM ");
        sb.append(this.a);
        appendClause(sb, " WHERE ", this.d);
        appendClause(sb, " GROUP BY ", this.f);
        appendClause(sb, " HAVING ", this.g);
        appendClause(sb, " ORDER BY ", this.h);
        appendClause(sb, " LIMIT ", this.i);
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return new hxe(string, this.e);
    }

    @dza
    public final frf distinct() {
        this.b = true;
        return this;
    }

    @dza
    public final frf groupBy(@k1b String str) {
        this.f = str;
        return this;
    }

    @dza
    public final frf having(@k1b String str) {
        this.g = str;
        return this;
    }

    @dza
    public final frf limit(@dza String str) {
        t08.checkNotNullParameter(str, "limit");
        boolean zMatches = k.matcher(str).matches();
        if (str.length() == 0 || zMatches) {
            this.i = str;
            return this;
        }
        throw new IllegalArgumentException(("invalid LIMIT clauses:" + str).toString());
    }

    @dza
    public final frf orderBy(@k1b String str) {
        this.h = str;
        return this;
    }

    @dza
    public final frf selection(@k1b String str, @k1b Object[] objArr) {
        this.d = str;
        this.e = objArr;
        return this;
    }

    private frf(String str) {
        this.a = str;
    }
}
