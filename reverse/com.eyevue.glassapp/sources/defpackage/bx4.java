package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class bx4 extends ivd {
    public final List<Throwable> a;
    public final Class<?> b;

    public bx4(Class<?> cls, Throwable th) {
        if (cls == null) {
            throw new NullPointerException("Test class cannot be null");
        }
        this.b = cls;
        this.a = getCauses(th);
    }

    private j04 describeCause(Throwable th) {
        return j04.createTestDescription(this.b, "initializationError");
    }

    private List<Throwable> getCauses(Throwable th) {
        if (th instanceof InvocationTargetException) {
            return getCauses(th.getCause());
        }
        if (th instanceof wo7) {
            return ((wo7) th).getCauses();
        }
        return th instanceof xo7 ? ((xo7) th).getCauses() : Arrays.asList(th);
    }

    private void runCause(Throwable th, rud rudVar) {
        j04 j04VarDescribeCause = describeCause(th);
        rudVar.fireTestStarted(j04VarDescribeCause);
        rudVar.fireTestFailure(new he5(j04VarDescribeCause, th));
        rudVar.fireTestFinished(j04VarDescribeCause);
    }

    @Override // defpackage.ivd, defpackage.g04
    public j04 getDescription() {
        j04 j04VarCreateSuiteDescription = j04.createSuiteDescription(this.b);
        Iterator<Throwable> it = this.a.iterator();
        while (it.hasNext()) {
            j04VarCreateSuiteDescription.addChild(describeCause(it.next()));
        }
        return j04VarCreateSuiteDescription;
    }

    @Override // defpackage.ivd
    public void run(rud rudVar) {
        Iterator<Throwable> it = this.a.iterator();
        while (it.hasNext()) {
            runCause(it.next(), rudVar);
        }
    }
}
