package defpackage;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class m41 extends l0c<ek6> {
    public final ConcurrentHashMap<ek6, j04> f;

    public class a extends xdd {
        public a() throws Exception {
        }

        @Override // defpackage.xdd
        public Object a() throws Throwable {
            return m41.this.createTest();
        }
    }

    public m41(Class<?> cls) throws wo7 {
        super(cls);
        this.f = new ConcurrentHashMap<>();
    }

    private boolean expectsException(nzf nzfVar) {
        return getExpectedException(nzfVar) != null;
    }

    private Class<? extends Throwable> getExpectedException(nzf nzfVar) {
        if (nzfVar == null || nzfVar.expected() == nzf.a.class) {
            return null;
        }
        return nzfVar.expected();
    }

    private List<mea> getMethodRules(Object obj) {
        return w(obj);
    }

    private long getTimeout(nzf nzfVar) {
        if (nzfVar == null) {
            return 0L;
        }
        return nzfVar.timeout();
    }

    private boolean hasOneConstructor() {
        return getTestClass().getJavaClass().getConstructors().length == 1;
    }

    private void validateMethods(List<Throwable> list) {
        fud.g.validate(getTestClass(), list);
    }

    private yff withMethodRules(ek6 ek6Var, List<e0g> list, Object obj, yff yffVar) {
        for (mea meaVar : getMethodRules(obj)) {
            if (!list.contains(meaVar)) {
                yffVar = meaVar.apply(yffVar, ek6Var, obj);
            }
        }
        return yffVar;
    }

    private yff withRules(ek6 ek6Var, Object obj, yff yffVar) {
        List<e0g> listS = s(obj);
        return withTestRules(ek6Var, listS, withMethodRules(ek6Var, listS, obj, yffVar));
    }

    private yff withTestRules(ek6 ek6Var, List<e0g> list, yff yffVar) {
        return list.isEmpty() ? yffVar : new xud(yffVar, list, g(ek6Var));
    }

    public void A(List<Throwable> list) {
        fud.e.validate(getTestClass(), list);
    }

    @Deprecated
    public void B(List<Throwable> list) {
        n(mi.class, false, list);
        n(hv0.class, false, list);
        E(list);
        if (q().size() == 0) {
            list.add(new Exception("No runnable methods"));
        }
    }

    public void C(List<Throwable> list) {
        if (getTestClass().isANonStaticInnerClass()) {
            list.add(new Exception("The inner class " + getTestClass().getName() + " is not static."));
        }
    }

    public void D(List<Throwable> list) {
        if (hasOneConstructor()) {
            return;
        }
        list.add(new Exception("Test class should have exactly one public constructor"));
    }

    public void E(List<Throwable> list) {
        n(nzf.class, false, list);
    }

    public void F(List<Throwable> list) {
        if (getTestClass().isANonStaticInnerClass() || !hasOneConstructor() || getTestClass().getOnlyConstructor().getParameterTypes().length == 0) {
            return;
        }
        list.add(new Exception("Test class should have exactly one public zero-argument constructor"));
    }

    public yff G(ek6 ek6Var, Object obj, yff yffVar) {
        List<ek6> annotatedMethods = getTestClass().getAnnotatedMethods(mi.class);
        return annotatedMethods.isEmpty() ? yffVar : new jud(yffVar, annotatedMethods, obj);
    }

    public yff H(ek6 ek6Var, Object obj, yff yffVar) {
        List<ek6> annotatedMethods = getTestClass().getAnnotatedMethods(hv0.class);
        return annotatedMethods.isEmpty() ? yffVar : new oud(yffVar, annotatedMethods, obj);
    }

    @Deprecated
    public yff I(ek6 ek6Var, Object obj, yff yffVar) {
        long timeout = getTimeout((nzf) ek6Var.getAnnotation(nzf.class));
        return timeout <= 0 ? yffVar : de5.builder().withTimeout(timeout, TimeUnit.MILLISECONDS).build(yffVar);
    }

    public Object createTest() throws Exception {
        return getTestClass().getOnlyConstructor().newInstance(null);
    }

    @Override // defpackage.l0c
    public void e(List<Throwable> list) {
        super.e(list);
        C(list);
        z(list);
        B(list);
        A(list);
        validateMethods(list);
    }

    @Override // defpackage.l0c
    public List<ek6> h() {
        return q();
    }

    public yff methodBlock(ek6 ek6Var) {
        try {
            Object objRun = new a().run();
            return withRules(ek6Var, objRun, G(ek6Var, objRun, H(ek6Var, objRun, I(ek6Var, objRun, v(ek6Var, objRun, u(ek6Var, objRun))))));
        } catch (Throwable th) {
            return new ce5(th);
        }
    }

    public List<ek6> q() {
        return getTestClass().getAnnotatedMethods(nzf.class);
    }

    @Override // defpackage.l0c
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public j04 g(ek6 ek6Var) {
        j04 j04Var = this.f.get(ek6Var);
        if (j04Var != null) {
            return j04Var;
        }
        j04 j04VarCreateTestDescription = j04.createTestDescription(getTestClass().getJavaClass(), y(ek6Var), ek6Var.getAnnotations());
        this.f.putIfAbsent(ek6Var, j04VarCreateTestDescription);
        return j04VarCreateTestDescription;
    }

    public List<e0g> s(Object obj) {
        List<e0g> annotatedMethodValues = getTestClass().getAnnotatedMethodValues(obj, dud.class, e0g.class);
        annotatedMethodValues.addAll(getTestClass().getAnnotatedFieldValues(obj, dud.class, e0g.class));
        return annotatedMethodValues;
    }

    @Override // defpackage.l0c
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public boolean k(ek6 ek6Var) {
        return ek6Var.getAnnotation(te7.class) != null;
    }

    public yff u(ek6 ek6Var, Object obj) {
        return new e28(ek6Var, obj);
    }

    public yff v(ek6 ek6Var, Object obj, yff yffVar) {
        nzf nzfVar = (nzf) ek6Var.getAnnotation(nzf.class);
        return expectsException(nzfVar) ? new u45(yffVar, getExpectedException(nzfVar)) : yffVar;
    }

    public List<mea> w(Object obj) {
        List<mea> annotatedMethodValues = getTestClass().getAnnotatedMethodValues(obj, dud.class, mea.class);
        annotatedMethodValues.addAll(getTestClass().getAnnotatedFieldValues(obj, dud.class, mea.class));
        return annotatedMethodValues;
    }

    @Override // defpackage.l0c
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void l(ek6 ek6Var, rud rudVar) {
        j04 j04VarG = g(ek6Var);
        if (k(ek6Var)) {
            rudVar.fireTestIgnored(j04VarG);
        } else {
            m(methodBlock(ek6Var), j04VarG, rudVar);
        }
    }

    public String y(ek6 ek6Var) {
        return ek6Var.getName();
    }

    public void z(List<Throwable> list) {
        D(list);
        F(list);
    }
}
