package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class e8g extends m41 {

    public static class a extends yff {
        public final ek6 b;
        public final qzf c;
        public int a = 0;
        public List<b90> d = new ArrayList();

        /* JADX INFO: renamed from: e8g$a$a, reason: collision with other inner class name */
        public class C0334a extends m41 {
            public final /* synthetic */ w80 g;

            /* JADX INFO: renamed from: e8g$a$a$a, reason: collision with other inner class name */
            public class C0335a extends yff {
                public final /* synthetic */ yff a;

                public C0335a(yff yffVar) throws Throwable {
                    this.a = yffVar;
                }

                @Override // defpackage.yff
                public void evaluate() throws Throwable {
                    try {
                        this.a.evaluate();
                        a.this.d();
                    } catch (b90 e) {
                        a.this.c(e);
                    } catch (Throwable th) {
                        C0334a c0334a = C0334a.this;
                        a aVar = a.this;
                        aVar.e(th, c0334a.g.getArgumentStrings(aVar.nullsOk()));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0334a(Class cls, w80 w80Var) throws Throwable {
                super(cls);
                this.g = w80Var;
            }

            @Override // defpackage.m41
            public Object createTest() throws Exception {
                Object[] constructorArguments = this.g.getConstructorArguments();
                if (!a.this.nullsOk()) {
                    a90.assumeNotNull(constructorArguments);
                }
                return getTestClass().getOnlyConstructor().newInstance(constructorArguments);
            }

            @Override // defpackage.m41, defpackage.l0c
            public void e(List<Throwable> list) {
            }

            @Override // defpackage.m41
            public yff methodBlock(ek6 ek6Var) {
                return new C0335a(super.methodBlock(ek6Var));
            }

            @Override // defpackage.m41
            public yff u(ek6 ek6Var, Object obj) {
                return a.this.methodCompletesWithParameters(ek6Var, this.g, obj);
            }
        }

        public class b extends yff {
            public final /* synthetic */ w80 a;
            public final /* synthetic */ ek6 b;
            public final /* synthetic */ Object c;

            public b(w80 w80Var, ek6 ek6Var, Object obj) throws Throwable {
                this.a = w80Var;
                this.b = ek6Var;
                this.c = obj;
            }

            @Override // defpackage.yff
            public void evaluate() throws Throwable {
                Object[] methodArguments = this.a.getMethodArguments();
                if (!a.this.nullsOk()) {
                    a90.assumeNotNull(methodArguments);
                }
                this.b.invokeExplosively(this.c, methodArguments);
            }
        }

        public a(ek6 ek6Var, qzf qzfVar) {
            this.b = ek6Var;
            this.c = qzfVar;
        }

        private qzf getTestClass() {
            return this.c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public yff methodCompletesWithParameters(ek6 ek6Var, w80 w80Var, Object obj) {
            return new b(w80Var, ek6Var, obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean nullsOk() {
            f8g f8gVar = (f8g) this.b.getMethod().getAnnotation(f8g.class);
            if (f8gVar == null) {
                return false;
            }
            return f8gVar.nullsAccepted();
        }

        public void c(b90 b90Var) {
            this.d.add(b90Var);
        }

        public void d() {
            this.a++;
        }

        public void e(Throwable th, Object... objArr) throws Throwable {
            if (objArr.length != 0) {
                throw new wyb(th, this.b.getName(), objArr);
            }
            throw th;
        }

        @Override // defpackage.yff
        public void evaluate() throws Throwable {
            f(w80.allUnassigned(this.b.getMethod(), getTestClass()));
            boolean z = this.b.getAnnotation(f8g.class) != null;
            if (this.a == 0 && z) {
                m80.fail("Never found parameters that satisfied method assumptions.  Violated assumptions: " + this.d);
            }
        }

        public void f(w80 w80Var) throws Throwable {
            if (w80Var.isComplete()) {
                g(w80Var);
            } else {
                h(w80Var);
            }
        }

        public void g(w80 w80Var) throws Throwable {
            new C0334a(getTestClass().getJavaClass(), w80Var).methodBlock(this.b).evaluate();
        }

        public void h(w80 w80Var) throws Throwable {
            Iterator<boc> it = w80Var.potentialsForNextUnassigned().iterator();
            while (it.hasNext()) {
                f(w80Var.assignNext(it.next()));
            }
        }
    }

    public e8g(Class<?> cls) throws wo7 {
        super(cls);
    }

    private void validateDataPointFields(List<Throwable> list) {
        for (Field field : getTestClass().getJavaClass().getDeclaredFields()) {
            if (field.getAnnotation(bg3.class) != null || field.getAnnotation(dg3.class) != null) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    list.add(new Error("DataPoint field " + field.getName() + " must be static"));
                }
                if (!Modifier.isPublic(field.getModifiers())) {
                    list.add(new Error("DataPoint field " + field.getName() + " must be public"));
                }
            }
        }
    }

    private void validateDataPointMethods(List<Throwable> list) {
        for (Method method : getTestClass().getJavaClass().getDeclaredMethods()) {
            if (method.getAnnotation(bg3.class) != null || method.getAnnotation(dg3.class) != null) {
                if (!Modifier.isStatic(method.getModifiers())) {
                    list.add(new Error("DataPoint method " + method.getName() + " must be static"));
                }
                if (!Modifier.isPublic(method.getModifiers())) {
                    list.add(new Error("DataPoint method " + method.getName() + " must be public"));
                }
            }
        }
    }

    private void validateParameterSupplier(Class<? extends uyb> cls, List<Throwable> list) {
        Constructor<?>[] constructors = cls.getConstructors();
        if (constructors.length != 1) {
            list.add(new Error("ParameterSupplier " + cls.getName() + " must have only one constructor (either empty or taking only a TestClass)"));
            return;
        }
        Class<?>[] parameterTypes = constructors[0].getParameterTypes();
        if (parameterTypes.length == 0 || parameterTypes[0].equals(qzf.class)) {
            return;
        }
        list.add(new Error("ParameterSupplier " + cls.getName() + " constructor must take either nothing or a single TestClass instance"));
    }

    @Override // defpackage.m41
    public void E(List<Throwable> list) {
        for (ek6 ek6Var : q()) {
            if (ek6Var.getAnnotation(f8g.class) != null) {
                ek6Var.validatePublicVoid(false, list);
                ek6Var.validateNoTypeParametersOnArgs(list);
            } else {
                ek6Var.validatePublicVoidNoArg(false, list);
            }
            Iterator<tyb> it = tyb.signatures(ek6Var.getMethod()).iterator();
            while (it.hasNext()) {
                dzb dzbVar = (dzb) it.next().findDeepAnnotation(dzb.class);
                if (dzbVar != null) {
                    validateParameterSupplier(dzbVar.value(), list);
                }
            }
        }
    }

    @Override // defpackage.m41, defpackage.l0c
    public void e(List<Throwable> list) {
        super.e(list);
        validateDataPointFields(list);
        validateDataPointMethods(list);
    }

    @Override // defpackage.m41
    public yff methodBlock(ek6 ek6Var) {
        return new a(ek6Var, getTestClass());
    }

    @Override // defpackage.m41
    public List<ek6> q() {
        ArrayList arrayList = new ArrayList(super.q());
        List<ek6> annotatedMethods = getTestClass().getAnnotatedMethods(f8g.class);
        arrayList.removeAll(annotatedMethods);
        arrayList.addAll(annotatedMethods);
        return arrayList;
    }

    @Override // defpackage.m41
    public void z(List<Throwable> list) {
        D(list);
    }
}
