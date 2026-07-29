package defpackage;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class rz4 {
    @nxe(version = "1.1")
    @m77
    public static void addSuppressed(@dza Throwable th, @dza Throwable th2) throws IllegalAccessException, InvocationTargetException {
        t08.checkNotNullParameter(th, "<this>");
        t08.checkNotNullParameter(th2, "exception");
        if (th != th2) {
            bgc.a.addSuppressed(th, th2);
        }
    }

    @dza
    public static final StackTraceElement[] getStackTrace(@dza Throwable th) {
        t08.checkNotNullParameter(th, "<this>");
        StackTraceElement[] stackTrace = th.getStackTrace();
        t08.checkNotNull(stackTrace);
        return stackTrace;
    }

    public static /* synthetic */ void getStackTrace$annotations(Throwable th) {
    }

    @dza
    public static final List<Throwable> getSuppressedExceptions(@dza Throwable th) {
        t08.checkNotNullParameter(th, "<this>");
        return bgc.a.getSuppressed(th);
    }

    @nxe(version = "1.4")
    public static /* synthetic */ void getSuppressedExceptions$annotations(Throwable th) {
    }

    @bq7
    private static final void printStackTrace(Throwable th) {
        t08.checkNotNullParameter(th, "<this>");
        th.printStackTrace();
    }

    @dza
    @nxe(version = "1.4")
    public static final String stackTraceToString(@dza Throwable th) {
        t08.checkNotNullParameter(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @bq7
    private static final void printStackTrace(Throwable th, PrintWriter printWriter) {
        t08.checkNotNullParameter(th, "<this>");
        t08.checkNotNullParameter(printWriter, "writer");
        th.printStackTrace(printWriter);
    }

    @bq7
    private static final void printStackTrace(Throwable th, PrintStream printStream) {
        t08.checkNotNullParameter(th, "<this>");
        t08.checkNotNullParameter(printStream, "stream");
        th.printStackTrace(printStream);
    }
}
