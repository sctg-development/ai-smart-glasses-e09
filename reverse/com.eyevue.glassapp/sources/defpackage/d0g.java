package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class d0g {
    public List<vzf> a = new ArrayList();
    public List<vzf> b = new ArrayList();
    public List<wzf> c = new ArrayList();
    public int d = 0;
    public boolean e = false;

    public class a implements nyc {
        public final /* synthetic */ pzf a;

        public a(pzf pzfVar) throws Throwable {
            this.a = pzfVar;
        }

        @Override // defpackage.nyc
        public void protect() throws Throwable {
            this.a.runBare();
        }
    }

    private synchronized List<wzf> cloneListeners() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.c);
        return arrayList;
    }

    public void a(pzf pzfVar) {
        startTest(pzfVar);
        runProtected(pzfVar, new a(pzfVar));
        endTest(pzfVar);
    }

    public synchronized void addError(ozf ozfVar, Throwable th) {
        this.b.add(new vzf(ozfVar, th));
        Iterator<wzf> it = cloneListeners().iterator();
        while (it.hasNext()) {
            it.next().addError(ozfVar, th);
        }
    }

    public synchronized void addFailure(ozf ozfVar, q80 q80Var) {
        this.a.add(new vzf(ozfVar, q80Var));
        Iterator<wzf> it = cloneListeners().iterator();
        while (it.hasNext()) {
            it.next().addFailure(ozfVar, q80Var);
        }
    }

    public synchronized void addListener(wzf wzfVar) {
        this.c.add(wzfVar);
    }

    public void endTest(ozf ozfVar) {
        Iterator<wzf> it = cloneListeners().iterator();
        while (it.hasNext()) {
            it.next().endTest(ozfVar);
        }
    }

    public synchronized int errorCount() {
        return this.b.size();
    }

    public synchronized Enumeration<vzf> errors() {
        return Collections.enumeration(this.b);
    }

    public synchronized int failureCount() {
        return this.a.size();
    }

    public synchronized Enumeration<vzf> failures() {
        return Collections.enumeration(this.a);
    }

    public synchronized void removeListener(wzf wzfVar) {
        this.c.remove(wzfVar);
    }

    public synchronized int runCount() {
        return this.d;
    }

    public void runProtected(ozf ozfVar, nyc nycVar) {
        try {
            nycVar.protect();
        } catch (ThreadDeath e) {
            throw e;
        } catch (q80 e2) {
            addFailure(ozfVar, e2);
        } catch (Throwable th) {
            addError(ozfVar, th);
        }
    }

    public synchronized boolean shouldStop() {
        return this.e;
    }

    public void startTest(ozf ozfVar) {
        int iCountTestCases = ozfVar.countTestCases();
        synchronized (this) {
            this.d += iCountTestCases;
        }
        Iterator<wzf> it = cloneListeners().iterator();
        while (it.hasNext()) {
            it.next().startTest(ozfVar);
        }
    }

    public synchronized void stop() {
        this.e = true;
    }

    public synchronized boolean wasSuccessful() {
        return failureCount() == 0 && errorCount() == 0;
    }
}
