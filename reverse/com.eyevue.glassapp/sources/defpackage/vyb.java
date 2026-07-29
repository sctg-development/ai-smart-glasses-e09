package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class vyb extends iqf {
    public static final czb h = new o41();
    public static final List<ivd> i = Collections.emptyList();
    public final List<ivd> g;

    @Target({ElementType.FIELD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
        int value() default 0;
    }

    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface b {
        String name() default "{index}";
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface c {
        Class<? extends czb> value() default o41.class;
    }

    public vyb(Class<?> cls) throws Throwable {
        super(cls, i);
        this.g = Collections.unmodifiableList(createRunnersForParameters(allParameters(), ((b) getParametersMethod().getAnnotation(b.class)).name(), getParametersRunnerFactory(cls)));
    }

    private Iterable<Object> allParameters() throws Exception {
        Object objInvokeExplosively = getParametersMethod().invokeExplosively(null, new Object[0]);
        if (objInvokeExplosively instanceof Iterable) {
            return (Iterable) objInvokeExplosively;
        }
        if (objInvokeExplosively instanceof Object[]) {
            return Arrays.asList((Object[]) objInvokeExplosively);
        }
        throw parametersMethodReturnedWrongType();
    }

    private List<ivd> createRunnersForParameters(Iterable<Object> iterable, String str, czb czbVar) throws Exception {
        try {
            List<s0g> listCreateTestsForParameters = createTestsForParameters(iterable, str);
            ArrayList arrayList = new ArrayList();
            Iterator<s0g> it = listCreateTestsForParameters.iterator();
            while (it.hasNext()) {
                arrayList.add(czbVar.createRunnerForTestWithParameters(it.next()));
            }
            return arrayList;
        } catch (ClassCastException unused) {
            throw parametersMethodReturnedWrongType();
        }
    }

    private s0g createTestWithNotNormalizedParameters(String str, int i2, Object obj) {
        return createTestWithParameters(getTestClass(), str, i2, obj instanceof Object[] ? (Object[]) obj : new Object[]{obj});
    }

    private static s0g createTestWithParameters(qzf qzfVar, String str, int i2, Object[] objArr) {
        return new s0g("[" + MessageFormat.format(str.replaceAll("\\{index\\}", Integer.toString(i2)), objArr) + "]", qzfVar, Arrays.asList(objArr));
    }

    private List<s0g> createTestsForParameters(Iterable<Object> iterable, String str) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator<Object> it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(createTestWithNotNormalizedParameters(str, i2, it.next()));
            i2++;
        }
        return arrayList;
    }

    private ek6 getParametersMethod() throws Exception {
        for (ek6 ek6Var : getTestClass().getAnnotatedMethods(b.class)) {
            if (ek6Var.isStatic() && ek6Var.isPublic()) {
                return ek6Var;
            }
        }
        throw new Exception("No public static parameters method on class " + getTestClass().getName());
    }

    private czb getParametersRunnerFactory(Class<?> cls) throws IllegalAccessException, InstantiationException {
        c cVar = (c) cls.getAnnotation(c.class);
        return cVar == null ? h : cVar.value().newInstance();
    }

    private Exception parametersMethodReturnedWrongType() throws Exception {
        return new Exception(MessageFormat.format("{0}.{1}() must return an Iterable of arrays.", getTestClass().getName(), getParametersMethod().getName()));
    }

    @Override // defpackage.iqf, defpackage.l0c
    public List<ivd> h() {
        return this.g;
    }
}
