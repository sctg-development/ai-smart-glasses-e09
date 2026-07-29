package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class tz implements szf {
    public static final List<b<?>> a;

    public static abstract class b<T extends fz> {
        public static final rz a = new rz();

        private b() {
        }

        private List<Exception> validateAnnotatable(T t) {
            ArrayList arrayList = new ArrayList();
            for (Annotation annotation : t.getAnnotations()) {
                aah aahVar = (aah) annotation.annotationType().getAnnotation(aah.class);
                if (aahVar != null) {
                    arrayList.addAll(b(a.createAnnotationValidator(aahVar), t));
                }
            }
            return arrayList;
        }

        public abstract Iterable<T> a(qzf qzfVar);

        public abstract List<Exception> b(qz qzVar, T t);

        public List<Exception> validateTestClass(qzf qzfVar) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = a(qzfVar).iterator();
            while (it.hasNext()) {
                arrayList.addAll(validateAnnotatable(it.next()));
            }
            return arrayList;
        }
    }

    public static class c extends b<qzf> {
        private c() {
            super();
        }

        @Override // tz.b
        public Iterable<qzf> a(qzf qzfVar) {
            return Collections.singletonList(qzfVar);
        }

        @Override // tz.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Exception> b(qz qzVar, qzf qzfVar) {
            return qzVar.validateAnnotatedClass(qzfVar);
        }
    }

    public static class d extends b<oj6> {
        private d() {
            super();
        }

        @Override // tz.b
        public Iterable<oj6> a(qzf qzfVar) {
            return qzfVar.getAnnotatedFields();
        }

        @Override // tz.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Exception> b(qz qzVar, oj6 oj6Var) {
            return qzVar.validateAnnotatedField(oj6Var);
        }
    }

    public static class e extends b<ek6> {
        private e() {
            super();
        }

        @Override // tz.b
        public Iterable<ek6> a(qzf qzfVar) {
            return qzfVar.getAnnotatedMethods();
        }

        @Override // tz.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Exception> b(qz qzVar, ek6 ek6Var) {
            return qzVar.validateAnnotatedMethod(ek6Var);
        }
    }

    static {
        a = Arrays.asList(new c(), new e(), new d());
    }

    @Override // defpackage.szf
    public List<Exception> validateTestClass(qzf qzfVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<b<?>> it = a.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().validateTestClass(qzfVar));
        }
        return arrayList;
    }
}
