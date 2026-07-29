package defpackage;

import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "ConsoleKt")
public final class nt2 {
    @bq7
    private static final void print(Object obj) {
        System.out.print(obj);
    }

    @bq7
    private static final void println(Object obj) {
        System.out.println(obj);
    }

    @k1b
    public static final String readLine() {
        pt8 pt8Var = pt8.a;
        InputStream inputStream = System.in;
        t08.checkNotNullExpressionValue(inputStream, "in");
        Charset charsetDefaultCharset = Charset.defaultCharset();
        t08.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
        return pt8Var.readLine(inputStream, charsetDefaultCharset);
    }

    @dza
    @nxe(version = "1.6")
    public static final String readln() {
        String str = readlnOrNull();
        if (str != null) {
            return str;
        }
        throw new j8d("EOF has already been reached");
    }

    @nxe(version = "1.6")
    @k1b
    public static final String readlnOrNull() {
        return readLine();
    }

    @bq7
    private static final void print(int i) {
        System.out.print(i);
    }

    @bq7
    private static final void println(int i) {
        System.out.println(i);
    }

    @bq7
    private static final void print(long j) {
        System.out.print(j);
    }

    @bq7
    private static final void println(long j) {
        System.out.println(j);
    }

    @bq7
    private static final void print(byte b) {
        System.out.print(Byte.valueOf(b));
    }

    @bq7
    private static final void println(byte b) {
        System.out.println(Byte.valueOf(b));
    }

    @bq7
    private static final void print(short s) {
        System.out.print(Short.valueOf(s));
    }

    @bq7
    private static final void println(short s) {
        System.out.println(Short.valueOf(s));
    }

    @bq7
    private static final void print(char c) {
        System.out.print(c);
    }

    @bq7
    private static final void println(char c) {
        System.out.println(c);
    }

    @bq7
    private static final void print(boolean z) {
        System.out.print(z);
    }

    @bq7
    private static final void println(boolean z) {
        System.out.println(z);
    }

    @bq7
    private static final void print(float f) {
        System.out.print(f);
    }

    @bq7
    private static final void println(float f) {
        System.out.println(f);
    }

    @bq7
    private static final void print(double d) {
        System.out.print(d);
    }

    @bq7
    private static final void println(double d) {
        System.out.println(d);
    }

    @bq7
    private static final void print(char[] cArr) {
        t08.checkNotNullParameter(cArr, ax4.h);
        System.out.print(cArr);
    }

    @bq7
    private static final void println(char[] cArr) {
        t08.checkNotNullParameter(cArr, ax4.h);
        System.out.println(cArr);
    }

    @bq7
    private static final void println() {
        System.out.println();
    }
}
