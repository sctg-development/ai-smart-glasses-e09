package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class yq1 extends qz {
    public static final Set<Class<? extends Annotation>> b = Collections.unmodifiableSet(new HashSet(Arrays.asList(iv0.class, ni.class, hv0.class, mi.class)));

    private void addErrorMessage(List<Exception> list, Class<?> cls) {
        list.add(new Exception(String.format("@%s can not be combined with @Category", cls.getSimpleName())));
    }

    @Override // defpackage.qz
    public List<Exception> validateAnnotatedMethod(ek6 ek6Var) {
        ArrayList arrayList = new ArrayList();
        for (Annotation annotation : ek6Var.getAnnotations()) {
            for (Class<? extends Annotation> cls : b) {
                if (annotation.annotationType().isAssignableFrom(cls)) {
                    addErrorMessage(arrayList, cls);
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
