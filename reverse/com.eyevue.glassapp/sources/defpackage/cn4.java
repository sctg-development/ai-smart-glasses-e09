package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class cn4 {
    public final rud a;
    public final j04 b;

    public cn4(rud rudVar, j04 j04Var) {
        this.a = rudVar;
        this.b = j04Var;
    }

    private void addMultipleFailureException(lna lnaVar) {
        Iterator<Throwable> it = lnaVar.getFailures().iterator();
        while (it.hasNext()) {
            addFailure(it.next());
        }
    }

    public void addFailedAssumption(b90 b90Var) {
        this.a.fireTestAssumptionFailed(new he5(this.b, b90Var));
    }

    public void addFailure(Throwable th) {
        if (th instanceof lna) {
            addMultipleFailureException((lna) th);
        } else {
            this.a.fireTestFailure(new he5(this.b, th));
        }
    }

    public void fireTestFinished() {
        this.a.fireTestFinished(this.b);
    }

    public void fireTestIgnored() {
        this.a.fireTestIgnored(this.b);
    }

    public void fireTestStarted() {
        this.a.fireTestStarted(this.b);
    }
}
