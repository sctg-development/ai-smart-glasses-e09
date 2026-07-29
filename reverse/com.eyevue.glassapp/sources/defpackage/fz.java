package defpackage;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes7.dex */
public interface fz {
    <T extends Annotation> T getAnnotation(Class<T> cls);

    Annotation[] getAnnotations();
}
