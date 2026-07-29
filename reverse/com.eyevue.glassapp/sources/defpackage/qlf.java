package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nStringBuilderJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringBuilderJVM.kt\nkotlin/text/StringsKt__StringBuilderJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,417:1\n1#2:418\n*E\n"})
public class qlf extends plf {
    @bq7
    @nxe(version = "1.9")
    private static final StringBuilder append(StringBuilder sb, byte b) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append((int) b);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return sb;
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb, StringBuffer stringBuffer) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(stringBuffer);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        return sb;
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendRange(StringBuilder sb, char[] cArr, int i, int i2) {
        t08.checkNotNullParameter(sb, "<this>");
        t08.checkNotNullParameter(cArr, "value");
        sb.append(cArr, i, i2 - i);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return sb;
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine()", imports = {}))
    @dza
    @tz3(errorSince = "2.1", warningSince = "1.4")
    public static final Appendable appendln(@dza Appendable appendable) throws IOException {
        t08.checkNotNullParameter(appendable, "<this>");
        Appendable appendableAppend = appendable.append(zuf.b);
        t08.checkNotNullExpressionValue(appendableAppend, "append(...)");
        return appendableAppend;
    }

    @dza
    @nxe(version = "1.3")
    public static final StringBuilder clear(@dza StringBuilder sb) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.setLength(0);
        return sb;
    }

    public static /* synthetic */ void d(StringBuilder sb, char[] cArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = sb.length();
        }
        t08.checkNotNullParameter(sb, "<this>");
        t08.checkNotNullParameter(cArr, FirebaseAnalytics.d.z);
        sb.getChars(i2, i3, cArr, i);
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder deleteAt(StringBuilder sb, int i) {
        t08.checkNotNullParameter(sb, "<this>");
        StringBuilder sbDeleteCharAt = sb.deleteCharAt(i);
        t08.checkNotNullExpressionValue(sbDeleteCharAt, "deleteCharAt(...)");
        return sbDeleteCharAt;
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder deleteRange(StringBuilder sb, int i, int i2) {
        t08.checkNotNullParameter(sb, "<this>");
        StringBuilder sbDelete = sb.delete(i, i2);
        t08.checkNotNullExpressionValue(sbDelete, "delete(...)");
        return sbDelete;
    }

    @bq7
    @nxe(version = "1.9")
    private static final StringBuilder insert(StringBuilder sb, int i, byte b) {
        t08.checkNotNullParameter(sb, "<this>");
        StringBuilder sbInsert = sb.insert(i, (int) b);
        t08.checkNotNullExpressionValue(sbInsert, "insert(...)");
        return sbInsert;
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder insertRange(StringBuilder sb, int i, char[] cArr, int i2, int i3) {
        t08.checkNotNullParameter(sb, "<this>");
        t08.checkNotNullParameter(cArr, "value");
        StringBuilder sbInsert = sb.insert(i, cArr, i2, i3 - i2);
        t08.checkNotNullExpressionValue(sbInsert, "insert(...)");
        return sbInsert;
    }

    @bq7
    private static final void set(StringBuilder sb, int i, char c) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.setCharAt(i, c);
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder setRange(StringBuilder sb, int i, int i2, String str) {
        t08.checkNotNullParameter(sb, "<this>");
        t08.checkNotNullParameter(str, "value");
        StringBuilder sbReplace = sb.replace(i, i2, str);
        t08.checkNotNullExpressionValue(sbReplace, "replace(...)");
        return sbReplace;
    }

    @bq7
    @nxe(version = "1.4")
    private static final void toCharArray(StringBuilder sb, char[] cArr, int i, int i2, int i3) {
        t08.checkNotNullParameter(sb, "<this>");
        t08.checkNotNullParameter(cArr, FirebaseAnalytics.d.z);
        sb.getChars(i2, i3, cArr, i);
    }

    @bq7
    @nxe(version = "1.9")
    private static final StringBuilder append(StringBuilder sb, short s) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append((int) s);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return sb;
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb, StringBuilder sb2) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append((CharSequence) sb2);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        return sb;
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendRange(StringBuilder sb, CharSequence charSequence, int i, int i2) {
        t08.checkNotNullParameter(sb, "<this>");
        t08.checkNotNullParameter(charSequence, "value");
        sb.append(charSequence, i, i2);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return sb;
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final Appendable appendln(Appendable appendable, CharSequence charSequence) throws IOException {
        t08.checkNotNullParameter(appendable, "<this>");
        Appendable appendableAppend = appendable.append(charSequence);
        t08.checkNotNullExpressionValue(appendableAppend, "append(...)");
        return appendln(appendableAppend);
    }

    @bq7
    @nxe(version = "1.9")
    private static final StringBuilder insert(StringBuilder sb, int i, short s) {
        t08.checkNotNullParameter(sb, "<this>");
        StringBuilder sbInsert = sb.insert(i, (int) s);
        t08.checkNotNullExpressionValue(sbInsert, "insert(...)");
        return sbInsert;
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder insertRange(StringBuilder sb, int i, CharSequence charSequence, int i2, int i3) {
        t08.checkNotNullParameter(sb, "<this>");
        t08.checkNotNullParameter(charSequence, "value");
        StringBuilder sbInsert = sb.insert(i, charSequence, i2, i3);
        t08.checkNotNullExpressionValue(sbInsert, "insert(...)");
        return sbInsert;
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb, int i) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(i);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        return sb;
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final Appendable appendln(Appendable appendable, char c) throws IOException {
        t08.checkNotNullParameter(appendable, "<this>");
        Appendable appendableAppend = appendable.append(c);
        t08.checkNotNullExpressionValue(appendableAppend, "append(...)");
        return appendln(appendableAppend);
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb, short s) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append((int) s);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        return sb;
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine()", imports = {}))
    @dza
    @tz3(errorSince = "2.1", warningSince = "1.4")
    public static final StringBuilder appendln(@dza StringBuilder sb) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(zuf.b);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return sb;
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb, byte b) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append((int) b);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        return sb;
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final StringBuilder appendln(StringBuilder sb, StringBuffer stringBuffer) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(stringBuffer);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return appendln(sb);
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb, long j) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(j);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        return sb;
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final StringBuilder appendln(StringBuilder sb, CharSequence charSequence) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(charSequence);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return appendln(sb);
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb, float f) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(f);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        return sb;
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final StringBuilder appendln(StringBuilder sb, String str) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(str);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return appendln(sb);
    }

    @bq7
    @nxe(version = "1.4")
    private static final StringBuilder appendLine(StringBuilder sb, double d) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(d);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        return sb;
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final StringBuilder appendln(StringBuilder sb, Object obj) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(obj);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return appendln(sb);
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final StringBuilder appendln(StringBuilder sb, StringBuilder sb2) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append((CharSequence) sb2);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return appendln(sb);
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final StringBuilder appendln(StringBuilder sb, char[] cArr) {
        t08.checkNotNullParameter(sb, "<this>");
        t08.checkNotNullParameter(cArr, "value");
        sb.append(cArr);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return appendln(sb);
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final StringBuilder appendln(StringBuilder sb, char c) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(c);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return appendln(sb);
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final StringBuilder appendln(StringBuilder sb, boolean z) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(z);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return appendln(sb);
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final StringBuilder appendln(StringBuilder sb, int i) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(i);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return appendln(sb);
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final StringBuilder appendln(StringBuilder sb, short s) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append((int) s);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return appendln(sb);
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final StringBuilder appendln(StringBuilder sb, byte b) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append((int) b);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return appendln(sb);
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final StringBuilder appendln(StringBuilder sb, long j) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(j);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return appendln(sb);
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final StringBuilder appendln(StringBuilder sb, float f) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(f);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return appendln(sb);
    }

    @qz3(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @bkd(expression = "appendLine(value)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.4")
    private static final StringBuilder appendln(StringBuilder sb, double d) {
        t08.checkNotNullParameter(sb, "<this>");
        sb.append(d);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return appendln(sb);
    }
}
