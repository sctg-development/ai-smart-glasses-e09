package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class rlf extends qlf {
    @qz3(level = uz3.WARNING, message = "Use append(value: Any?) instead", replaceWith = @bkd(expression = "append(value = obj)", imports = {}))
    @bq7
    private static final StringBuilder append(StringBuilder sb, Object obj) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(obj);
        return sb;
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append('\n');
        return sb;
    }

    @bq7
    private static final String buildString(gm6<? super StringBuilder, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        StringBuilder sb = new StringBuilder();
        gm6Var.invoke(sb);
        return sb.toString();
    }

    @dza
    public static final StringBuilder append(@dza StringBuilder sb, @dza String... strArr) {
        t08.checkNotNullParameter(sb, "<this>");
        t08.checkNotNullParameter(strArr, "value");
        for (String str : strArr) {
            sb.append(str);
        }
        return sb;
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb, CharSequence charSequence) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(charSequence);
        sb.append('\n');
        return sb;
    }

    @bq7
    @nxe(version = "1.1")
    private static final String buildString(int i, gm6<? super StringBuilder, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        StringBuilder sb = new StringBuilder(i);
        gm6Var.invoke(sb);
        return sb.toString();
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb, String str) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(str);
        sb.append('\n');
        return sb;
    }

    @dza
    public static final StringBuilder append(@dza StringBuilder sb, @dza Object... objArr) {
        t08.checkNotNullParameter(sb, "<this>");
        t08.checkNotNullParameter(objArr, "value");
        for (Object obj : objArr) {
            sb.append(obj);
        }
        return sb;
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb, Object obj) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(obj);
        sb.append('\n');
        return sb;
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb, char[] cArr) {
        t08.checkNotNullParameter(sb, "<this>");
        t08.checkNotNullParameter(cArr, "value");
        sb.append(cArr);
        sb.append('\n');
        return sb;
    }

    @qz3(level = uz3.ERROR, message = "Use appendRange instead.", replaceWith = @bkd(expression = "this.appendRange(str, offset, offset + len)", imports = {}))
    @bq7
    private static final StringBuilder append(StringBuilder sb, char[] cArr, int i, int i2) {
        t08.checkNotNullParameter(sb, "<this>");
        t08.checkNotNullParameter(cArr, "str");
        throw new bza(null, 1, null);
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb, char c) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(c);
        sb.append('\n');
        return sb;
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb, boolean z) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(z);
        sb.append('\n');
        return sb;
    }
}
