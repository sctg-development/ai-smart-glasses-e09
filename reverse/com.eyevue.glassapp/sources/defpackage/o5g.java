package defpackage;

import java.io.PrintStream;
import java.text.NumberFormat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class o5g extends qud {
    public final PrintStream a;

    public o5g(r58 r58Var) {
        this(r58Var.out());
    }

    private PrintStream getWriter() {
        return this.a;
    }

    public String a(long j) {
        return NumberFormat.getInstance().format(j / 1000.0d);
    }

    public void b(he5 he5Var, String str) {
        getWriter().println(str + ") " + he5Var.getTestHeader());
        getWriter().print(he5Var.getTrace());
    }

    public void c(mpd mpdVar) {
        List<he5> failures = mpdVar.getFailures();
        if (failures.size() == 0) {
            return;
        }
        int i = 1;
        if (failures.size() == 1) {
            getWriter().println("There was " + failures.size() + " failure:");
        } else {
            getWriter().println("There were " + failures.size() + " failures:");
        }
        Iterator<he5> it = failures.iterator();
        while (it.hasNext()) {
            b(it.next(), "" + i);
            i++;
        }
    }

    public void d(mpd mpdVar) {
        if (mpdVar.wasSuccessful()) {
            getWriter().println();
            getWriter().print("OK");
            PrintStream writer = getWriter();
            StringBuilder sb = new StringBuilder();
            sb.append(" (");
            sb.append(mpdVar.getRunCount());
            sb.append(" test");
            sb.append(mpdVar.getRunCount() == 1 ? "" : w32.h);
            sb.append(wja.d);
            writer.println(sb.toString());
        } else {
            getWriter().println();
            getWriter().println("FAILURES!!!");
            getWriter().println("Tests run: " + mpdVar.getRunCount() + ",  Failures: " + mpdVar.getFailureCount());
        }
        getWriter().println();
    }

    public void e(long j) {
        getWriter().println();
        getWriter().println("Time: " + a(j));
    }

    @Override // defpackage.qud
    public void testFailure(he5 he5Var) {
        this.a.append('E');
    }

    @Override // defpackage.qud
    public void testIgnored(j04 j04Var) {
        this.a.append('I');
    }

    @Override // defpackage.qud
    public void testRunFinished(mpd mpdVar) {
        e(mpdVar.getRunTime());
        c(mpdVar);
        d(mpdVar);
    }

    @Override // defpackage.qud
    public void testStarted(j04 j04Var) {
        this.a.append(jo7.c);
    }

    public o5g(PrintStream printStream) {
        this.a = printStream;
    }
}
