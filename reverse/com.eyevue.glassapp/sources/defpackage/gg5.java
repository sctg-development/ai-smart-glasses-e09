package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class gg5 {
    public final mg5 a;
    public final Class<?> b;

    public gg5(Class<?> cls, mg5 mg5Var, int i) {
        this.b = cls;
        this.a = mg5Var;
    }

    public abstract void parseField(rq3 rq3Var, Object obj, Type type, Map<String, Object> map);

    public void setValue(Object obj, int i) throws IllegalAccessException {
        this.a.c.setInt(obj, i);
    }

    public void setValue(Object obj, long j) throws IllegalAccessException {
        this.a.c.setLong(obj, j);
    }

    public void setValue(Object obj, float f) throws IllegalAccessException {
        this.a.c.setFloat(obj, f);
    }

    public void setValue(Object obj, double d) throws IllegalAccessException {
        this.a.c.setDouble(obj, d);
    }

    public void setValue(Object obj, Object obj2) {
        if (obj2 == null && this.a.m.isPrimitive()) {
            return;
        }
        mg5 mg5Var = this.a;
        Field field = mg5Var.c;
        Method method = mg5Var.b;
        try {
            if (mg5Var.d) {
                if (mg5Var.H) {
                    if (Map.class.isAssignableFrom(mg5Var.m)) {
                        Map map = (Map) field.get(obj);
                        if (map != null) {
                            map.putAll((Map) obj2);
                            return;
                        }
                        return;
                    }
                    Collection collection = (Collection) field.get(obj);
                    if (collection != null) {
                        collection.addAll((Collection) obj2);
                        return;
                    }
                    return;
                }
                field.set(obj, obj2);
                return;
            }
            if (mg5Var.H) {
                if (Map.class.isAssignableFrom(mg5Var.m)) {
                    Map map2 = (Map) method.invoke(obj, null);
                    if (map2 != null) {
                        map2.putAll((Map) obj2);
                        return;
                    }
                    return;
                }
                Collection collection2 = (Collection) method.invoke(obj, null);
                if (collection2 != null) {
                    collection2.addAll((Collection) obj2);
                    return;
                }
                return;
            }
            method.invoke(obj, obj2);
        } catch (Exception e) {
            throw new t48("set property error, " + this.a.a, e);
        }
    }
}
