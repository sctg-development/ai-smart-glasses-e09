package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class w45 implements e0g {
    public final x45 a = new x45();
    public String b = "Expected test to throw %s";

    public class a extends yff {
        public final yff a;

        public a(yff yffVar) {
            this.a = yffVar;
        }

        @Override // defpackage.yff
        public void evaluate() throws Throwable {
            try {
                this.a.evaluate();
                if (w45.this.isAnyExceptionExpected()) {
                    w45.this.failDueToMissingException();
                }
            } catch (Throwable th) {
                w45.this.handleException(th);
            }
        }
    }

    private w45() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void failDueToMissingException() throws AssertionError {
        m80.fail(missingExceptionMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleException(Throwable th) throws Throwable {
        if (!isAnyExceptionExpected()) {
            throw th;
        }
        m80.assertThat(th, this.a.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAnyExceptionExpected() {
        return this.a.c();
    }

    private String missingExceptionMessage() {
        return String.format(this.b, ckf.toString(this.a.b()));
    }

    public static w45 none() {
        return new w45();
    }

    @Override // defpackage.e0g
    public yff apply(yff yffVar, j04 j04Var) {
        return new a(yffVar);
    }

    public void expect(oi9<?> oi9Var) {
        this.a.a(oi9Var);
    }

    public void expectCause(oi9<? extends Throwable> oi9Var) {
        expect(s9g.hasCause(oi9Var));
    }

    public void expectMessage(String str) {
        expectMessage(f03.containsString(str));
    }

    @Deprecated
    public w45 handleAssertionErrors() {
        return this;
    }

    @Deprecated
    public w45 handleAssumptionViolatedExceptions() {
        return this;
    }

    public w45 reportMissingExceptionWithMessage(String str) {
        this.b = str;
        return this;
    }

    public void expect(Class<? extends Throwable> cls) {
        expect(f03.instanceOf(cls));
    }

    public void expectMessage(oi9<String> oi9Var) {
        expect(u9g.hasMessage(oi9Var));
    }
}
