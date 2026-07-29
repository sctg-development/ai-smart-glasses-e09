package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class n41 extends m41 {
    public final Object[] g;
    public final String h;

    public n41(s0g s0gVar) throws wo7 {
        super(s0gVar.getTestClass().getJavaClass());
        this.g = s0gVar.getParameters().toArray(new Object[s0gVar.getParameters().size()]);
        this.h = s0gVar.getName();
    }

    private Object createTestUsingConstructorInjection() throws Exception {
        return getTestClass().getOnlyConstructor().newInstance(this.g);
    }

    private Object createTestUsingFieldInjection() throws Exception {
        List<oj6> annotatedFieldsByParameter = getAnnotatedFieldsByParameter();
        if (annotatedFieldsByParameter.size() != this.g.length) {
            throw new Exception("Wrong number of parameters and @Parameter fields. @Parameter fields counted: " + annotatedFieldsByParameter.size() + ", available parameters: " + this.g.length + ".");
        }
        Object objNewInstance = getTestClass().getJavaClass().newInstance();
        Iterator<oj6> it = annotatedFieldsByParameter.iterator();
        while (it.hasNext()) {
            Field field = it.next().getField();
            int iValue = ((vyb.a) field.getAnnotation(vyb.a.class)).value();
            try {
                field.set(objNewInstance, this.g[iValue]);
            } catch (IllegalArgumentException e) {
                throw new Exception(getTestClass().getName() + ": Trying to set " + field.getName() + " with the value " + this.g[iValue] + " that is not the right type (" + this.g[iValue].getClass().getSimpleName() + " instead of " + field.getType().getSimpleName() + ").", e);
            }
        }
        return objNewInstance;
    }

    private boolean fieldsAreAnnotated() {
        return !getAnnotatedFieldsByParameter().isEmpty();
    }

    private List<oj6> getAnnotatedFieldsByParameter() {
        return getTestClass().getAnnotatedFields(vyb.a.class);
    }

    @Override // defpackage.m41
    public void A(List<Throwable> list) {
        super.A(list);
        if (fieldsAreAnnotated()) {
            List<oj6> annotatedFieldsByParameter = getAnnotatedFieldsByParameter();
            int size = annotatedFieldsByParameter.size();
            int[] iArr = new int[size];
            Iterator<oj6> it = annotatedFieldsByParameter.iterator();
            while (it.hasNext()) {
                int iValue = ((vyb.a) it.next().getField().getAnnotation(vyb.a.class)).value();
                if (iValue < 0 || iValue > annotatedFieldsByParameter.size() - 1) {
                    list.add(new Exception("Invalid @Parameter value: " + iValue + ". @Parameter fields counted: " + annotatedFieldsByParameter.size() + ". Please use an index between 0 and " + (annotatedFieldsByParameter.size() - 1) + "."));
                } else {
                    iArr[iValue] = iArr[iValue] + 1;
                }
            }
            for (int i = 0; i < size; i++) {
                int i2 = iArr[i];
                if (i2 == 0) {
                    list.add(new Exception("@Parameter(" + i + ") is never used."));
                } else if (i2 > 1) {
                    list.add(new Exception("@Parameter(" + i + ") is used more than once (" + i2 + ")."));
                }
            }
        }
    }

    @Override // defpackage.l0c
    public yff c(rud rudVar) {
        return b(rudVar);
    }

    @Override // defpackage.m41
    public Object createTest() throws Exception {
        return fieldsAreAnnotated() ? createTestUsingFieldInjection() : createTestUsingConstructorInjection();
    }

    @Override // defpackage.l0c
    public String i() {
        return this.h;
    }

    @Override // defpackage.l0c
    public Annotation[] j() {
        return new Annotation[0];
    }

    @Override // defpackage.m41
    public String y(ek6 ek6Var) {
        return ek6Var.getName() + i();
    }

    @Override // defpackage.m41
    public void z(List<Throwable> list) {
        D(list);
        if (fieldsAreAnnotated()) {
            F(list);
        }
    }
}
