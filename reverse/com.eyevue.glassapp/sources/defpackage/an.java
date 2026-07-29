package defpackage;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class an extends uyb {
    public final qzf a;

    public static class b extends boc {
        public final ek6 a;

        @Override // defpackage.boc
        public String getDescription() throws boc.b {
            return this.a.getName();
        }

        @Override // defpackage.boc
        public Object getValue() throws boc.b {
            try {
                return this.a.invokeExplosively(null, new Object[0]);
            } catch (IllegalAccessException unused) {
                throw new RuntimeException("unexpected: getMethods returned an inaccessible method");
            } catch (IllegalArgumentException unused2) {
                throw new RuntimeException("unexpected: argument length is checked");
            } catch (Throwable th) {
                bg3 bg3Var = (bg3) this.a.getAnnotation(bg3.class);
                a90.assumeTrue(bg3Var == null || !an.isAssignableToAnyOf(bg3Var.ignoredExceptions(), th));
                throw new boc.b(th);
            }
        }

        private b(ek6 ek6Var) {
            this.a = ek6Var;
        }
    }

    public an(qzf qzfVar) {
        this.a = qzfVar;
    }

    private void addArrayValues(tyb tybVar, String str, List<boc> list, Object obj) {
        for (int i = 0; i < Array.getLength(obj); i++) {
            Object obj2 = Array.get(obj, i);
            if (tybVar.canAcceptValue(obj2)) {
                list.add(boc.forValue(str + "[" + i + "]", obj2));
            }
        }
    }

    private void addDataPointsValues(Class<?> cls, tyb tybVar, String str, List<boc> list, Object obj) {
        if (cls.isArray()) {
            addArrayValues(tybVar, str, list, obj);
        } else if (Iterable.class.isAssignableFrom(cls)) {
            addIterableValues(tybVar, str, list, (Iterable) obj);
        }
    }

    private void addIterableValues(tyb tybVar, String str, List<boc> list, Iterable<?> iterable) {
        int i = 0;
        for (Object obj : iterable) {
            if (tybVar.canAcceptValue(obj)) {
                list.add(boc.forValue(str + "[" + i + "]", obj));
            }
            i++;
        }
    }

    private void addMultiPointFields(tyb tybVar, List<boc> list) {
        for (Field field : b(tybVar)) {
            addDataPointsValues(field.getType(), tybVar, field.getName(), list, getStaticFieldValue(field));
        }
    }

    private void addMultiPointMethods(tyb tybVar, List<boc> list) throws Throwable {
        for (ek6 ek6Var : c(tybVar)) {
            Class<?> returnType = ek6Var.getReturnType();
            if ((returnType.isArray() && tybVar.canPotentiallyAcceptType(returnType.getComponentType())) || Iterable.class.isAssignableFrom(returnType)) {
                try {
                    addDataPointsValues(returnType, tybVar, ek6Var.getName(), list, ek6Var.invokeExplosively(null, new Object[0]));
                } catch (Throwable th) {
                    dg3 dg3Var = (dg3) ek6Var.getAnnotation(dg3.class);
                    if (dg3Var == null || !isAssignableToAnyOf(dg3Var.ignoredExceptions(), th)) {
                        throw th;
                    }
                    return;
                }
            }
        }
    }

    private void addSinglePointFields(tyb tybVar, List<boc> list) {
        for (Field field : d(tybVar)) {
            Object staticFieldValue = getStaticFieldValue(field);
            if (tybVar.canAcceptValue(staticFieldValue)) {
                list.add(boc.forValue(field.getName(), staticFieldValue));
            }
        }
    }

    private void addSinglePointMethods(tyb tybVar, List<boc> list) {
        for (ek6 ek6Var : e(tybVar)) {
            if (tybVar.canAcceptType(ek6Var.getType())) {
                list.add(new b(ek6Var));
            }
        }
    }

    private Object getStaticFieldValue(Field field) {
        try {
            return field.get(null);
        } catch (IllegalAccessException unused) {
            throw new RuntimeException("unexpected: getFields returned an inaccessible field");
        } catch (IllegalArgumentException unused2) {
            throw new RuntimeException("unexpected: field from getClass doesn't exist on object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isAssignableToAnyOf(Class<?>[] clsArr, Object obj) {
        for (Class<?> cls : clsArr) {
            if (cls.isAssignableFrom(obj.getClass())) {
                return true;
            }
        }
        return false;
    }

    public Collection<Field> b(tyb tybVar) {
        List<oj6> annotatedFields = this.a.getAnnotatedFields(dg3.class);
        ArrayList arrayList = new ArrayList();
        Iterator<oj6> it = annotatedFields.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getField());
        }
        return arrayList;
    }

    public Collection<ek6> c(tyb tybVar) {
        return this.a.getAnnotatedMethods(dg3.class);
    }

    public Collection<Field> d(tyb tybVar) {
        List<oj6> annotatedFields = this.a.getAnnotatedFields(bg3.class);
        ArrayList arrayList = new ArrayList();
        Iterator<oj6> it = annotatedFields.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getField());
        }
        return arrayList;
    }

    public Collection<ek6> e(tyb tybVar) {
        return this.a.getAnnotatedMethods(bg3.class);
    }

    @Override // defpackage.uyb
    public List<boc> getValueSources(tyb tybVar) throws Throwable {
        ArrayList arrayList = new ArrayList();
        addSinglePointFields(tybVar, arrayList);
        addMultiPointFields(tybVar, arrayList);
        addSinglePointMethods(tybVar, arrayList);
        addMultiPointMethods(tybVar, arrayList);
        return arrayList;
    }
}
