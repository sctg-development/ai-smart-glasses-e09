package defpackage;

import com.blankj.utilcode.util.f;
import java.io.PrintStream;
import java.text.NumberFormat;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes7.dex */
public class qpd implements wzf {
    public PrintStream a;
    public int b = 0;

    public qpd(PrintStream printStream) {
        this.a = printStream;
    }

    public String a(long j) {
        return NumberFormat.getInstance().format(j / 1000.0d);
    }

    @Override // defpackage.wzf
    public void addError(ozf ozfVar, Throwable th) {
        getWriter().print(b15.S4);
    }

    @Override // defpackage.wzf
    public void addFailure(ozf ozfVar, q80 q80Var) {
        getWriter().print("F");
    }

    public synchronized void b(d0g d0gVar, long j) {
        i(j);
        f(d0gVar);
        g(d0gVar);
        h(d0gVar);
    }

    public void c(vzf vzfVar, int i) {
        getWriter().print(i + ") " + vzfVar.failedTest());
    }

    public void d(vzf vzfVar) {
        getWriter().print(ks0.getFilteredTrace(vzfVar.trace()));
    }

    public void e(Enumeration<vzf> enumeration, int i, String str) {
        if (i == 0) {
            return;
        }
        if (i == 1) {
            getWriter().println("There was " + i + f.z + str + j9h.c);
        } else {
            getWriter().println("There were " + i + f.z + str + "s:");
        }
        int i2 = 1;
        while (enumeration.hasMoreElements()) {
            printDefect(enumeration.nextElement(), i2);
            i2++;
        }
    }

    @Override // defpackage.wzf
    public void endTest(ozf ozfVar) {
    }

    public void f(d0g d0gVar) {
        e(d0gVar.errors(), d0gVar.errorCount(), "error");
    }

    public void g(d0g d0gVar) {
        e(d0gVar.failures(), d0gVar.failureCount(), "failure");
    }

    public PrintStream getWriter() {
        return this.a;
    }

    public void h(d0g d0gVar) {
        if (d0gVar.wasSuccessful()) {
            getWriter().println();
            getWriter().print("OK");
            PrintStream writer = getWriter();
            StringBuilder sb = new StringBuilder();
            sb.append(" (");
            sb.append(d0gVar.runCount());
            sb.append(" test");
            sb.append(d0gVar.runCount() == 1 ? "" : w32.h);
            sb.append(wja.d);
            writer.println(sb.toString());
        } else {
            getWriter().println();
            getWriter().println("FAILURES!!!");
            getWriter().println("Tests run: " + d0gVar.runCount() + ",  Failures: " + d0gVar.failureCount() + ",  Errors: " + d0gVar.errorCount());
        }
        getWriter().println();
    }

    public void i(long j) {
        getWriter().println();
        getWriter().println("Time: " + a(j));
    }

    public void j() {
        getWriter().println();
        getWriter().println("<RETURN> to continue");
    }

    public void printDefect(vzf vzfVar, int i) {
        c(vzfVar, i);
        d(vzfVar);
    }

    @Override // defpackage.wzf
    public void startTest(ozf ozfVar) {
        getWriter().print(".");
        int i = this.b;
        this.b = i + 1;
        if (i >= 40) {
            getWriter().println();
            this.b = 0;
        }
    }
}
