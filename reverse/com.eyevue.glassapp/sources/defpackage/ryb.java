package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;

/* JADX INFO: loaded from: classes5.dex */
@jp4
public final class ryb implements AnnotatedElement {
    public final c28<?, ?> a;
    public final int b;
    public final hvg<?> c;
    public final qk7<Annotation> d;
    public final Object e;

    public ryb(c28<?, ?> declaration, int position, hvg<?> type, Annotation[] annotations, Object annotatedType) {
        this.a = declaration;
        this.b = position;
        this.c = type;
        this.d = qk7.copyOf(annotations);
        this.e = annotatedType;
    }

    public boolean equals(@tv1 Object obj) {
        if (!(obj instanceof ryb)) {
            return false;
        }
        ryb rybVar = (ryb) obj;
        return this.b == rybVar.b && this.a.equals(rybVar.a);
    }

    @Override // java.lang.reflect.AnnotatedElement
    @tv1
    public <A extends Annotation> A getAnnotation(Class<A> annotationType) {
        bqc.checkNotNull(annotationType);
        i3h<Annotation> it = this.d.iterator();
        while (it.hasNext()) {
            Annotation next = it.next();
            if (annotationType.isInstance(next)) {
                return annotationType.cast(next);
            }
        }
        return null;
    }

    @Override // java.lang.reflect.AnnotatedElement
    public Annotation[] getAnnotations() {
        return getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public <A extends Annotation> A[] getAnnotationsByType(Class<A> cls) {
        return (A[]) getDeclaredAnnotationsByType(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    @tv1
    public <A extends Annotation> A getDeclaredAnnotation(Class<A> annotationType) {
        bqc.checkNotNull(annotationType);
        return (A) oa6.from(this.d).filter(annotationType).first().orNull();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public Annotation[] getDeclaredAnnotations() {
        return (Annotation[]) this.d.toArray(new Annotation[0]);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public <A extends Annotation> A[] getDeclaredAnnotationsByType(Class<A> cls) {
        return (A[]) ((Annotation[]) oa6.from(this.d).filter(cls).toArray(cls));
    }

    public c28<?, ?> getDeclaringInvokable() {
        return this.a;
    }

    public hvg<?> getType() {
        return this.c;
    }

    public int hashCode() {
        return this.b;
    }

    @Override // java.lang.reflect.AnnotatedElement
    public boolean isAnnotationPresent(Class<? extends Annotation> annotationType) {
        return getAnnotation(annotationType) != null;
    }

    public String toString() {
        return this.c + " arg" + this.b;
    }
}
