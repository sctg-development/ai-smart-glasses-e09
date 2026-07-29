package defpackage;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes7.dex */
public class g58 extends ivd implements ak5, v8f {
    public volatile ozf a;

    public static final class b implements wzf {
        public final rud a;

        private j04 asDescription(ozf ozfVar) {
            return ozfVar instanceof g04 ? ((g04) ozfVar).getDescription() : j04.createTestDescription(getEffectiveClass(ozfVar), getName(ozfVar));
        }

        private Class<? extends ozf> getEffectiveClass(ozf ozfVar) {
            return ozfVar.getClass();
        }

        private String getName(ozf ozfVar) {
            return ozfVar instanceof pzf ? ((pzf) ozfVar).getName() : ozfVar.toString();
        }

        @Override // defpackage.wzf
        public void addError(ozf ozfVar, Throwable th) {
            this.a.fireTestFailure(new he5(asDescription(ozfVar), th));
        }

        @Override // defpackage.wzf
        public void addFailure(ozf ozfVar, q80 q80Var) {
            addError(ozfVar, q80Var);
        }

        @Override // defpackage.wzf
        public void endTest(ozf ozfVar) {
            this.a.fireTestFinished(asDescription(ozfVar));
        }

        @Override // defpackage.wzf
        public void startTest(ozf ozfVar) {
            this.a.fireTestStarted(asDescription(ozfVar));
        }

        private b(rud rudVar) {
            this.a = rudVar;
        }
    }

    public g58(Class<?> cls) {
        this(new m0g(cls.asSubclass(pzf.class)));
    }

    private static String createSuiteDescription(m0g m0gVar) {
        int iCountTestCases = m0gVar.countTestCases();
        return String.format("TestSuite with %s tests%s", Integer.valueOf(iCountTestCases), iCountTestCases == 0 ? "" : String.format(" [example: %s]", m0gVar.testAt(0)));
    }

    private static Annotation[] getAnnotations(pzf pzfVar) {
        try {
            return pzfVar.getClass().getMethod(pzfVar.getName(), null).getDeclaredAnnotations();
        } catch (NoSuchMethodException | SecurityException unused) {
            return new Annotation[0];
        }
    }

    private ozf getTest() {
        return this.a;
    }

    private static j04 makeDescription(ozf ozfVar) {
        if (ozfVar instanceof pzf) {
            pzf pzfVar = (pzf) ozfVar;
            return j04.createTestDescription(pzfVar.getClass(), pzfVar.getName(), getAnnotations(pzfVar));
        }
        if (!(ozfVar instanceof m0g)) {
            if (ozfVar instanceof g04) {
                return ((g04) ozfVar).getDescription();
            }
            return ozfVar instanceof uzf ? makeDescription(((uzf) ozfVar).getTest()) : j04.createSuiteDescription(ozfVar.getClass());
        }
        m0g m0gVar = (m0g) ozfVar;
        j04 j04VarCreateSuiteDescription = j04.createSuiteDescription(m0gVar.getName() == null ? createSuiteDescription(m0gVar) : m0gVar.getName(), new Annotation[0]);
        int iTestCount = m0gVar.testCount();
        for (int i = 0; i < iTestCount; i++) {
            j04VarCreateSuiteDescription.addChild(makeDescription(m0gVar.testAt(i)));
        }
        return j04VarCreateSuiteDescription;
    }

    private void setTest(ozf ozfVar) {
        this.a = ozfVar;
    }

    public wzf createAdaptingListener(rud rudVar) {
        return new b(rudVar);
    }

    @Override // defpackage.ak5
    public void filter(sj5 sj5Var) throws gxa {
        if (getTest() instanceof ak5) {
            ((ak5) getTest()).filter(sj5Var);
            return;
        }
        if (getTest() instanceof m0g) {
            m0g m0gVar = (m0g) getTest();
            m0g m0gVar2 = new m0g(m0gVar.getName());
            int iTestCount = m0gVar.testCount();
            for (int i = 0; i < iTestCount; i++) {
                ozf ozfVarTestAt = m0gVar.testAt(i);
                if (sj5Var.shouldRun(makeDescription(ozfVarTestAt))) {
                    m0gVar2.addTest(ozfVarTestAt);
                }
            }
            setTest(m0gVar2);
            if (m0gVar2.testCount() == 0) {
                throw new gxa();
            }
        }
    }

    @Override // defpackage.ivd, defpackage.g04
    public j04 getDescription() {
        return makeDescription(getTest());
    }

    @Override // defpackage.ivd
    public void run(rud rudVar) {
        d0g d0gVar = new d0g();
        d0gVar.addListener(createAdaptingListener(rudVar));
        getTest().run(d0gVar);
    }

    @Override // defpackage.v8f
    public void sort(e9f e9fVar) {
        if (getTest() instanceof v8f) {
            ((v8f) getTest()).sort(e9fVar);
        }
    }

    public g58(ozf ozfVar) {
        setTest(ozfVar);
    }
}
