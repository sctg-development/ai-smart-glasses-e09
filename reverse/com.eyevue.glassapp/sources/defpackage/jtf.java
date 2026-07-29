package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@qud.a
public final class jtf extends qud {
    public final qud a;
    public final Object b;

    public jtf(qud qudVar, Object obj) {
        this.a = qudVar;
        this.b = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jtf) {
            return this.a.equals(((jtf) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.qud
    public void testAssumptionFailure(he5 he5Var) {
        synchronized (this.b) {
            this.a.testAssumptionFailure(he5Var);
        }
    }

    @Override // defpackage.qud
    public void testFailure(he5 he5Var) throws Exception {
        synchronized (this.b) {
            this.a.testFailure(he5Var);
        }
    }

    @Override // defpackage.qud
    public void testFinished(j04 j04Var) throws Exception {
        synchronized (this.b) {
            this.a.testFinished(j04Var);
        }
    }

    @Override // defpackage.qud
    public void testIgnored(j04 j04Var) throws Exception {
        synchronized (this.b) {
            this.a.testIgnored(j04Var);
        }
    }

    @Override // defpackage.qud
    public void testRunFinished(mpd mpdVar) throws Exception {
        synchronized (this.b) {
            this.a.testRunFinished(mpdVar);
        }
    }

    @Override // defpackage.qud
    public void testRunStarted(j04 j04Var) throws Exception {
        synchronized (this.b) {
            this.a.testRunStarted(j04Var);
        }
    }

    @Override // defpackage.qud
    public void testStarted(j04 j04Var) throws Exception {
        synchronized (this.b) {
            this.a.testStarted(j04Var);
        }
    }

    public String toString() {
        return this.a.toString() + " (with synchronization wrapper)";
    }
}
