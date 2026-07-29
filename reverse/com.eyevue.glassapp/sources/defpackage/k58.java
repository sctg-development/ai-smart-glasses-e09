package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class k58 extends ivd implements ak5, v8f {
    public final List<Method> a = d();
    public rzf b;

    public class a implements Runnable {
        public final /* synthetic */ rud a;

        public a(rud rudVar) {
            this.a = rudVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            k58.this.g(this.a);
        }
    }

    public class b implements Comparator<Method> {
        public final /* synthetic */ e9f a;

        public b(e9f e9fVar) {
            this.a = e9fVar;
        }

        @Override // java.util.Comparator
        public int compare(Method method, Method method2) {
            return this.a.compare(k58.this.f(method), k58.this.f(method2));
        }
    }

    public k58(Class<?> cls) throws xo7 {
        this.b = new rzf(cls);
        validate();
    }

    private void testAborted(rud rudVar, j04 j04Var, Throwable th) {
        rudVar.fireTestStarted(j04Var);
        rudVar.fireTestFailure(new he5(j04Var, th));
        rudVar.fireTestFinished(j04Var);
    }

    public Annotation[] a() {
        return this.b.getJavaClass().getAnnotations();
    }

    public String b() {
        return c().getName();
    }

    public rzf c() {
        return this.b;
    }

    public Object createTest() throws Exception {
        return c().getConstructor().newInstance(null);
    }

    public List<Method> d() {
        return this.b.getTestMethods();
    }

    public void e(Method method, rud rudVar) {
        j04 j04VarF = f(method);
        try {
            new lea(createTest(), j(method), rudVar, j04VarF).run();
        } catch (InvocationTargetException e) {
            testAborted(rudVar, j04VarF, e.getCause());
        } catch (Exception e2) {
            testAborted(rudVar, j04VarF, e2);
        }
    }

    public j04 f(Method method) {
        return j04.createTestDescription(c().getJavaClass(), i(method), h(method));
    }

    @Override // defpackage.ak5
    public void filter(sj5 sj5Var) throws gxa {
        Iterator<Method> it = this.a.iterator();
        while (it.hasNext()) {
            if (!sj5Var.shouldRun(f(it.next()))) {
                it.remove();
            }
        }
        if (this.a.isEmpty()) {
            throw new gxa();
        }
    }

    public void g(rud rudVar) {
        Iterator<Method> it = this.a.iterator();
        while (it.hasNext()) {
            e(it.next(), rudVar);
        }
    }

    @Override // defpackage.ivd, defpackage.g04
    public j04 getDescription() {
        j04 j04VarCreateSuiteDescription = j04.createSuiteDescription(b(), a());
        Iterator<Method> it = this.a.iterator();
        while (it.hasNext()) {
            j04VarCreateSuiteDescription.addChild(f(it.next()));
        }
        return j04VarCreateSuiteDescription;
    }

    public Annotation[] h(Method method) {
        return method.getAnnotations();
    }

    public String i(Method method) {
        return method.getName();
    }

    public xzf j(Method method) {
        return new xzf(method, this.b);
    }

    @Override // defpackage.ivd
    public void run(rud rudVar) {
        new yy1(rudVar, this.b, getDescription(), new a(rudVar)).runProtected();
    }

    @Override // defpackage.v8f
    public void sort(e9f e9fVar) {
        Collections.sort(this.a, new b(e9fVar));
    }

    public void validate() throws xo7 {
        rea reaVar = new rea(this.b);
        reaVar.validateMethodsForDefaultRunner();
        reaVar.assertValid();
    }
}
