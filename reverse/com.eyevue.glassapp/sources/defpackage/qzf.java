package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class qzf implements fz {
    public static final b d;
    public static final c e;
    public final Class<?> a;
    public final Map<Class<? extends Annotation>, List<ek6>> b;
    public final Map<Class<? extends Annotation>, List<oj6>> c;

    public static class b implements Comparator<Field> {
        private b() {
        }

        @Override // java.util.Comparator
        public int compare(Field field, Field field2) {
            return field.getName().compareTo(field2.getName());
        }
    }

    public static class c implements Comparator<ek6> {
        private c() {
        }

        @Override // java.util.Comparator
        public int compare(ek6 ek6Var, ek6 ek6Var2) {
            return nea.b.compare(ek6Var.getMethod(), ek6Var2.getMethod());
        }
    }

    static {
        d = new b();
        e = new c();
    }

    public qzf(Class<?> cls) {
        this.a = cls;
        if (cls != null && cls.getConstructors().length > 1) {
            throw new IllegalArgumentException("Test class can only have one constructor");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        b(linkedHashMap, linkedHashMap2);
        this.b = makeDeeplyUnmodifiable(linkedHashMap);
        this.c = makeDeeplyUnmodifiable(linkedHashMap2);
    }

    public static <T extends dk6<T>> void a(T t, Map<Class<? extends Annotation>, List<T>> map) {
        for (Annotation annotation : t.getAnnotations()) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            List<T> annotatedMembers = getAnnotatedMembers(map, clsAnnotationType, true);
            if (t.b(annotatedMembers)) {
                return;
            }
            if (runsTopToBottom(clsAnnotationType)) {
                annotatedMembers.add(0, t);
            } else {
                annotatedMembers.add(t);
            }
        }
    }

    private <T> List<T> collectValues(Map<?, List<T>> map) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<List<T>> it = map.values().iterator();
        while (it.hasNext()) {
            linkedHashSet.addAll(it.next());
        }
        return new ArrayList(linkedHashSet);
    }

    private static <T> List<T> getAnnotatedMembers(Map<Class<? extends Annotation>, List<T>> map, Class<? extends Annotation> cls, boolean z) {
        if (!map.containsKey(cls) && z) {
            map.put(cls, new ArrayList());
        }
        List<T> list = map.get(cls);
        return list == null ? Collections.emptyList() : list;
    }

    private static Field[] getSortedDeclaredFields(Class<?> cls) {
        Field[] declaredFields = cls.getDeclaredFields();
        Arrays.sort(declaredFields, d);
        return declaredFields;
    }

    private static List<Class<?>> getSuperClasses(Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        while (cls != null) {
            arrayList.add(cls);
            cls = cls.getSuperclass();
        }
        return arrayList;
    }

    private static <T extends dk6<T>> Map<Class<? extends Annotation>, List<T>> makeDeeplyUnmodifiable(Map<Class<? extends Annotation>, List<T>> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Class<? extends Annotation>, List<T>> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), Collections.unmodifiableList(entry.getValue()));
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }

    private static boolean runsTopToBottom(Class<? extends Annotation> cls) {
        return cls.equals(hv0.class) || cls.equals(iv0.class);
    }

    public void b(Map<Class<? extends Annotation>, List<ek6>> map, Map<Class<? extends Annotation>, List<oj6>> map2) {
        for (Class<?> cls : getSuperClasses(this.a)) {
            for (Method method : nea.getDeclaredMethods(cls)) {
                a(new ek6(method), map);
            }
            for (Field field : getSortedDeclaredFields(cls)) {
                a(new oj6(field), map2);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.a == ((qzf) obj).a;
    }

    public <T> List<T> getAnnotatedFieldValues(Object obj, Class<? extends Annotation> cls, Class<T> cls2) {
        ArrayList arrayList = new ArrayList();
        Iterator<oj6> it = getAnnotatedFields(cls).iterator();
        while (it.hasNext()) {
            try {
                Object obj2 = it.next().get(obj);
                if (cls2.isInstance(obj2)) {
                    arrayList.add(cls2.cast(obj2));
                }
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("How did getFields return a field we couldn't access?", e2);
            }
        }
        return arrayList;
    }

    public List<oj6> getAnnotatedFields() {
        return collectValues(this.c);
    }

    public <T> List<T> getAnnotatedMethodValues(Object obj, Class<? extends Annotation> cls, Class<T> cls2) {
        ArrayList arrayList = new ArrayList();
        for (ek6 ek6Var : getAnnotatedMethods(cls)) {
            try {
                if (cls2.isAssignableFrom(ek6Var.getReturnType())) {
                    arrayList.add(cls2.cast(ek6Var.invokeExplosively(obj, new Object[0])));
                }
            } catch (Throwable th) {
                throw new RuntimeException("Exception in " + ek6Var.getName(), th);
            }
        }
        return arrayList;
    }

    public List<ek6> getAnnotatedMethods() {
        List<ek6> listCollectValues = collectValues(this.b);
        Collections.sort(listCollectValues, e);
        return listCollectValues;
    }

    @Override // defpackage.fz
    public <T extends Annotation> T getAnnotation(Class<T> cls) {
        Class<?> cls2 = this.a;
        if (cls2 == null) {
            return null;
        }
        return (T) cls2.getAnnotation(cls);
    }

    @Override // defpackage.fz
    public Annotation[] getAnnotations() {
        Class<?> cls = this.a;
        return cls == null ? new Annotation[0] : cls.getAnnotations();
    }

    public Class<?> getJavaClass() {
        return this.a;
    }

    public String getName() {
        Class<?> cls = this.a;
        return cls == null ? "null" : cls.getName();
    }

    public Constructor<?> getOnlyConstructor() {
        Constructor<?>[] constructors = this.a.getConstructors();
        m80.assertEquals(1L, constructors.length);
        return constructors[0];
    }

    public int hashCode() {
        Class<?> cls = this.a;
        if (cls == null) {
            return 0;
        }
        return cls.hashCode();
    }

    public boolean isANonStaticInnerClass() {
        return this.a.isMemberClass() && !Modifier.isStatic(this.a.getModifiers());
    }

    public boolean isPublic() {
        return Modifier.isPublic(this.a.getModifiers());
    }

    public List<oj6> getAnnotatedFields(Class<? extends Annotation> cls) {
        return Collections.unmodifiableList(getAnnotatedMembers(this.c, cls, false));
    }

    public List<ek6> getAnnotatedMethods(Class<? extends Annotation> cls) {
        return Collections.unmodifiableList(getAnnotatedMembers(this.b, cls, false));
    }
}
