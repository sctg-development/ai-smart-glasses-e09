package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class l0c<T> extends ivd implements ak5, v8f {
    public static final List<szf> e = Arrays.asList(new tz(), new y0d());
    public final qzf b;
    public final Object a = new Object();
    public volatile Collection<T> c = null;
    public volatile kvd d = new a();

    public class a implements kvd {
        public a() {
        }

        @Override // defpackage.kvd
        public void finished() {
        }

        @Override // defpackage.kvd
        public void schedule(Runnable runnable) {
            runnable.run();
        }
    }

    public class b extends yff {
        public final /* synthetic */ rud a;

        public b(rud rudVar) {
            this.a = rudVar;
        }

        @Override // defpackage.yff
        public void evaluate() {
            l0c.this.runChildren(this.a);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ Object a;
        public final /* synthetic */ rud b;

        public c(Object obj, rud rudVar) {
            this.a = obj;
            this.b = rudVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            l0c.this.l(this.a, this.b);
        }
    }

    public class d implements Comparator<T> {
        public final /* synthetic */ e9f a;

        public d(e9f e9fVar) {
            this.a = e9fVar;
        }

        @Override // java.util.Comparator
        public int compare(T t, T t2) {
            return this.a.compare(l0c.this.g(t), l0c.this.g(t2));
        }
    }

    public l0c(Class<?> cls) throws wo7 {
        this.b = f(cls);
        validate();
    }

    private void applyValidators(List<Throwable> list) {
        if (getTestClass().getJavaClass() != null) {
            Iterator<szf> it = e.iterator();
            while (it.hasNext()) {
                list.addAll(it.next().validateTestClass(getTestClass()));
            }
        }
    }

    private boolean areAllChildrenIgnored() {
        Iterator<T> it = getFilteredChildren().iterator();
        while (it.hasNext()) {
            if (!k(it.next())) {
                return false;
            }
        }
        return true;
    }

    private Comparator<? super T> comparator(e9f e9fVar) {
        return new d(e9fVar);
    }

    private Collection<T> getFilteredChildren() {
        if (this.c == null) {
            synchronized (this.a) {
                try {
                    if (this.c == null) {
                        this.c = Collections.unmodifiableCollection(h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runChildren(rud rudVar) {
        kvd kvdVar = this.d;
        try {
            Iterator<T> it = getFilteredChildren().iterator();
            while (it.hasNext()) {
                kvdVar.schedule(new c(it.next(), rudVar));
            }
            kvdVar.finished();
        } catch (Throwable th) {
            kvdVar.finished();
            throw th;
        }
    }

    private boolean shouldRun(sj5 sj5Var, T t) {
        return sj5Var.shouldRun(g(t));
    }

    private void validate() throws wo7 {
        ArrayList arrayList = new ArrayList();
        e(arrayList);
        if (!arrayList.isEmpty()) {
            throw new wo7(arrayList);
        }
    }

    private void validateClassRules(List<Throwable> list) {
        fud.d.validate(getTestClass(), list);
        fud.f.validate(getTestClass(), list);
    }

    private yff withClassRules(yff yffVar) {
        List<e0g> listD = d();
        return listD.isEmpty() ? yffVar : new xud(yffVar, listD, getDescription());
    }

    public yff b(rud rudVar) {
        return new b(rudVar);
    }

    public yff c(rud rudVar) {
        yff yffVarB = b(rudVar);
        return !areAllChildrenIgnored() ? withClassRules(o(p(yffVarB))) : yffVarB;
    }

    public List<e0g> d() {
        List<e0g> annotatedMethodValues = this.b.getAnnotatedMethodValues(null, zy1.class, e0g.class);
        annotatedMethodValues.addAll(this.b.getAnnotatedFieldValues(null, zy1.class, e0g.class));
        return annotatedMethodValues;
    }

    public void e(List<Throwable> list) {
        n(iv0.class, true, list);
        n(ni.class, true, list);
        validateClassRules(list);
        applyValidators(list);
    }

    public qzf f(Class<?> cls) {
        return new qzf(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ak5
    public void filter(sj5 sj5Var) throws gxa {
        synchronized (this.a) {
            ArrayList arrayList = new ArrayList(getFilteredChildren());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (shouldRun(sj5Var, next)) {
                    try {
                        sj5Var.apply(next);
                    } catch (gxa unused) {
                        it.remove();
                    }
                } else {
                    it.remove();
                }
            }
            this.c = Collections.unmodifiableCollection(arrayList);
            if (this.c.isEmpty()) {
                throw new gxa();
            }
        }
    }

    public abstract j04 g(T t);

    @Override // defpackage.ivd, defpackage.g04
    public j04 getDescription() {
        j04 j04VarCreateSuiteDescription = j04.createSuiteDescription(i(), j());
        Iterator<T> it = getFilteredChildren().iterator();
        while (it.hasNext()) {
            j04VarCreateSuiteDescription.addChild(g(it.next()));
        }
        return j04VarCreateSuiteDescription;
    }

    public final qzf getTestClass() {
        return this.b;
    }

    public abstract List<T> h();

    public String i() {
        return this.b.getName();
    }

    public Annotation[] j() {
        return this.b.getAnnotations();
    }

    public boolean k(T t) {
        return false;
    }

    public abstract void l(T t, rud rudVar);

    public final void m(yff yffVar, j04 j04Var, rud rudVar) {
        cn4 cn4Var = new cn4(rudVar, j04Var);
        cn4Var.fireTestStarted();
        try {
            try {
                yffVar.evaluate();
            } catch (Throwable th) {
                cn4Var.fireTestFinished();
                throw th;
            }
        } catch (b90 e2) {
            cn4Var.addFailedAssumption(e2);
        } catch (Throwable th2) {
            cn4Var.addFailure(th2);
        }
        cn4Var.fireTestFinished();
    }

    public void n(Class<? extends Annotation> cls, boolean z, List<Throwable> list) {
        Iterator<ek6> it = getTestClass().getAnnotatedMethods(cls).iterator();
        while (it.hasNext()) {
            it.next().validatePublicVoidNoArg(z, list);
        }
    }

    public yff o(yff yffVar) {
        List<ek6> annotatedMethods = this.b.getAnnotatedMethods(ni.class);
        return annotatedMethods.isEmpty() ? yffVar : new jud(yffVar, annotatedMethods, null);
    }

    public yff p(yff yffVar) {
        List<ek6> annotatedMethods = this.b.getAnnotatedMethods(iv0.class);
        return annotatedMethods.isEmpty() ? yffVar : new oud(yffVar, annotatedMethods, null);
    }

    @Override // defpackage.ivd
    public void run(rud rudVar) {
        cn4 cn4Var = new cn4(rudVar, getDescription());
        try {
            c(rudVar).evaluate();
        } catch (b90 e2) {
            cn4Var.addFailedAssumption(e2);
        } catch (uhf e3) {
            throw e3;
        } catch (Throwable th) {
            cn4Var.addFailure(th);
        }
    }

    public void setScheduler(kvd kvdVar) {
        this.d = kvdVar;
    }

    @Override // defpackage.v8f
    public void sort(e9f e9fVar) {
        synchronized (this.a) {
            try {
                Iterator<T> it = getFilteredChildren().iterator();
                while (it.hasNext()) {
                    e9fVar.apply(it.next());
                }
                ArrayList arrayList = new ArrayList(getFilteredChildren());
                Collections.sort(arrayList, comparator(e9fVar));
                this.c = Collections.unmodifiableCollection(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
