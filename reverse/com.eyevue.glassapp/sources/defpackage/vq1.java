package defpackage;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class vq1 extends iqf {

    @Retention(RetentionPolicy.RUNTIME)
    public @interface b {
        boolean matchAny() default true;

        Class<?>[] value() default {};
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface c {
        boolean matchAny() default true;

        Class<?>[] value() default {};
    }

    public vq1(Class<?> cls, jvd jvdVar) throws wo7 {
        super(cls, jvdVar);
        try {
            filter(a.categoryFilter(isAnyIncluded(cls), getIncludedCategory(cls), isAnyExcluded(cls), getExcludedCategory(cls)));
            assertNoCategorizedDescendentsOfUncategorizeableParents(getDescription());
        } catch (gxa e) {
            throw new wo7(e);
        }
    }

    private static void assertNoCategorizedDescendentsOfUncategorizeableParents(j04 j04Var) throws wo7 {
        if (!canHaveCategorizedChildren(j04Var)) {
            assertNoDescendantsHaveCategoryAnnotations(j04Var);
        }
        Iterator<j04> it = j04Var.getChildren().iterator();
        while (it.hasNext()) {
            assertNoCategorizedDescendentsOfUncategorizeableParents(it.next());
        }
    }

    private static void assertNoDescendantsHaveCategoryAnnotations(j04 j04Var) throws wo7 {
        for (j04 j04Var2 : j04Var.getChildren()) {
            if (j04Var2.getAnnotation(wq1.class) != null) {
                throw new wo7("Category annotations on Parameterized classes are not supported on individual methods.");
            }
            assertNoDescendantsHaveCategoryAnnotations(j04Var2);
        }
    }

    private static boolean canHaveCategorizedChildren(j04 j04Var) {
        Iterator<j04> it = j04Var.getChildren().iterator();
        while (it.hasNext()) {
            if (it.next().getTestClass() == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Set<Class<?>> createSet(Class<?>... clsArr) {
        HashSet hashSet = new HashSet();
        if (clsArr != null) {
            Collections.addAll(hashSet, clsArr);
        }
        return hashSet;
    }

    private static Set<Class<?>> getExcludedCategory(Class<?> cls) {
        b bVar = (b) cls.getAnnotation(b.class);
        return createSet(bVar == null ? null : bVar.value());
    }

    private static Set<Class<?>> getIncludedCategory(Class<?> cls) {
        c cVar = (c) cls.getAnnotation(c.class);
        return createSet(cVar == null ? null : cVar.value());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean hasAssignableTo(Set<Class<?>> set, Class<?> cls) {
        Iterator<Class<?>> it = set.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean isAnyExcluded(Class<?> cls) {
        b bVar = (b) cls.getAnnotation(b.class);
        return bVar == null || bVar.matchAny();
    }

    private static boolean isAnyIncluded(Class<?> cls) {
        c cVar = (c) cls.getAnnotation(c.class);
        return cVar == null || cVar.matchAny();
    }

    public static class a extends sj5 {
        public final Set<Class<?>> b;
        public final Set<Class<?>> c;
        public final boolean d;
        public final boolean e;

        public a(boolean z, Set<Class<?>> set, boolean z2, Set<Class<?>> set2) {
            this.d = z;
            this.e = z2;
            this.b = copyAndRefine(set);
            this.c = copyAndRefine(set2);
        }

        private static Set<Class<?>> categories(j04 j04Var) {
            HashSet hashSet = new HashSet();
            Collections.addAll(hashSet, directCategories(j04Var));
            Collections.addAll(hashSet, directCategories(parentDescription(j04Var)));
            return hashSet;
        }

        public static a categoryFilter(boolean z, Set<Class<?>> set, boolean z2, Set<Class<?>> set2) {
            return new a(z, set, z2, set2);
        }

        private static Set<Class<?>> copyAndRefine(Set<Class<?>> set) {
            HashSet hashSet = new HashSet();
            if (set != null) {
                hashSet.addAll(set);
            }
            hashSet.remove(null);
            return hashSet;
        }

        private static Class<?>[] directCategories(j04 j04Var) {
            if (j04Var == null) {
                return new Class[0];
            }
            wq1 wq1Var = (wq1) j04Var.getAnnotation(wq1.class);
            return wq1Var == null ? new Class[0] : wq1Var.value();
        }

        public static a exclude(boolean z, Class<?>... clsArr) {
            if (hasNull(clsArr)) {
                throw new NullPointerException("has null category");
            }
            return categoryFilter(true, null, z, vq1.createSet(clsArr));
        }

        private boolean hasCorrectCategoryAnnotation(j04 j04Var) {
            Set<Class<?>> setCategories = categories(j04Var);
            if (setCategories.isEmpty()) {
                return this.b.isEmpty();
            }
            if (!this.c.isEmpty()) {
                if (this.e) {
                    if (matchesAnyParentCategories(setCategories, this.c)) {
                        return false;
                    }
                } else if (matchesAllParentCategories(setCategories, this.c)) {
                    return false;
                }
            }
            if (this.b.isEmpty()) {
                return true;
            }
            return this.d ? matchesAnyParentCategories(setCategories, this.b) : matchesAllParentCategories(setCategories, this.b);
        }

        private static boolean hasNull(Class<?>... clsArr) {
            if (clsArr == null) {
                return false;
            }
            for (Class<?> cls : clsArr) {
                if (cls == null) {
                    return true;
                }
            }
            return false;
        }

        public static a include(boolean z, Class<?>... clsArr) {
            if (hasNull(clsArr)) {
                throw new NullPointerException("has null category");
            }
            return categoryFilter(z, vq1.createSet(clsArr), true, null);
        }

        private boolean matchesAllParentCategories(Set<Class<?>> set, Set<Class<?>> set2) {
            Iterator<Class<?>> it = set2.iterator();
            while (it.hasNext()) {
                if (!vq1.hasAssignableTo(set, it.next())) {
                    return false;
                }
            }
            return true;
        }

        private boolean matchesAnyParentCategories(Set<Class<?>> set, Set<Class<?>> set2) {
            Iterator<Class<?>> it = set2.iterator();
            while (it.hasNext()) {
                if (vq1.hasAssignableTo(set, it.next())) {
                    return true;
                }
            }
            return false;
        }

        private static j04 parentDescription(j04 j04Var) {
            Class<?> testClass = j04Var.getTestClass();
            if (testClass == null) {
                return null;
            }
            return j04.createSuiteDescription(testClass);
        }

        @Override // defpackage.sj5
        public String describe() {
            return toString();
        }

        @Override // defpackage.sj5
        public boolean shouldRun(j04 j04Var) {
            if (hasCorrectCategoryAnnotation(j04Var)) {
                return true;
            }
            Iterator<j04> it = j04Var.getChildren().iterator();
            while (it.hasNext()) {
                if (shouldRun(it.next())) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("categories ");
            sb.append(this.b.isEmpty() ? "[all]" : this.b);
            if (!this.c.isEmpty()) {
                sb.append(" - ");
                sb.append(this.c);
            }
            return sb.toString();
        }

        public static a exclude(Class<?> cls) {
            return exclude(true, cls);
        }

        public static a include(Class<?> cls) {
            return include(true, cls);
        }

        public static a exclude(Class<?>... clsArr) {
            return exclude(true, clsArr);
        }

        public static a include(Class<?>... clsArr) {
            return include(true, clsArr);
        }
    }
}
