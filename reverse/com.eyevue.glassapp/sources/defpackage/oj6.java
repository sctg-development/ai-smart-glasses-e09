package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes7.dex */
public class oj6 extends dk6<oj6> {
    public final Field a;

    public oj6(Field field) {
        if (field == null) {
            throw new NullPointerException("FrameworkField cannot be created without an underlying field.");
        }
        this.a = field;
    }

    @Override // defpackage.dk6
    public int a() {
        return this.a.getModifiers();
    }

    public Object get(Object obj) throws IllegalAccessException, IllegalArgumentException {
        return this.a.get(obj);
    }

    @Override // defpackage.fz
    public <T extends Annotation> T getAnnotation(Class<T> cls) {
        return (T) this.a.getAnnotation(cls);
    }

    @Override // defpackage.fz
    public Annotation[] getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.dk6
    public Class<?> getDeclaringClass() {
        return this.a.getDeclaringClass();
    }

    public Field getField() {
        return this.a;
    }

    @Override // defpackage.dk6
    public String getName() {
        return getField().getName();
    }

    @Override // defpackage.dk6
    public Class<?> getType() {
        return this.a.getType();
    }

    public String toString() {
        return this.a.toString();
    }

    @Override // defpackage.dk6
    public boolean isShadowedBy(oj6 oj6Var) {
        return oj6Var.getName().equals(getName());
    }
}
