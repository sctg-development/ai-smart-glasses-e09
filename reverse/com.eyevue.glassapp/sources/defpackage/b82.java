package defpackage;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public class b82 implements r3b, y2b {
    public static final b82 a = new b82();

    private b82() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10, types: [T, java.util.Collection, q48] */
    @Override // defpackage.y2b
    public <T> T deserialze(rq3 rq3Var, Type type, Object obj) {
        Collection collection;
        Type type2 = null;
        if (rq3Var.e.token() == 8) {
            rq3Var.e.nextToken(16);
            return null;
        }
        if (type == q48.class) {
            ?? r8 = (T) new q48();
            rq3Var.parseArray((Collection) r8);
            return r8;
        }
        Type rawType = type;
        while (!(rawType instanceof Class)) {
            if (!(rawType instanceof ParameterizedType)) {
                throw new t48("TODO");
            }
            rawType = ((ParameterizedType) rawType).getRawType();
        }
        Class cls = (Class) rawType;
        Type type3 = Object.class;
        if (cls == AbstractCollection.class || cls == Collection.class) {
            collection = (T) new ArrayList();
        } else if (cls.isAssignableFrom(HashSet.class)) {
            collection = (T) new HashSet();
        } else if (cls.isAssignableFrom(LinkedHashSet.class)) {
            collection = (T) new LinkedHashSet();
        } else if (cls.isAssignableFrom(TreeSet.class)) {
            collection = (T) new TreeSet();
        } else if (cls.isAssignableFrom(ArrayList.class)) {
            collection = (T) new ArrayList();
        } else if (cls.isAssignableFrom(EnumSet.class)) {
            collection = (T) EnumSet.noneOf((Class) (type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : type3));
        } else {
            try {
                collection = (T) ((Collection) cls.newInstance());
            } catch (Exception unused) {
                throw new t48("create instane error, class " + cls.getName());
            }
        }
        if (type instanceof ParameterizedType) {
            type3 = ((ParameterizedType) type).getActualTypeArguments()[0];
        } else {
            if (type instanceof Class) {
                Class cls2 = (Class) type;
                if (!cls2.getName().startsWith("java.")) {
                    Type genericSuperclass = cls2.getGenericSuperclass();
                    if (genericSuperclass instanceof ParameterizedType) {
                        type2 = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
                    }
                }
            }
            if (type2 != null) {
                type3 = type2;
            }
        }
        rq3Var.parseArray(type3, collection, obj);
        return (T) collection;
    }

    @Override // defpackage.r3b
    public void write(z48 z48Var, Object obj, Object obj2, Type type) throws IOException {
        kie kieVar = z48Var.b;
        if (obj == null) {
            if ((kieVar.c & cje.WriteNullListAsEmpty.a) != 0) {
                kieVar.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                return;
            } else {
                kieVar.writeNull();
                return;
            }
        }
        int i = kieVar.c;
        cje cjeVar = cje.WriteClassName;
        int i2 = 0;
        Type type2 = ((i & cjeVar.a) == 0 || !(type instanceof ParameterizedType)) ? null : ((ParameterizedType) type).getActualTypeArguments()[0];
        Collection collection = (Collection) obj;
        ghe gheVar = z48Var.m;
        z48Var.setContext(gheVar, obj, obj2, 0);
        if ((kieVar.c & cjeVar.a) != 0) {
            if (HashSet.class == collection.getClass()) {
                kieVar.append((CharSequence) "Set");
            } else if (TreeSet.class == collection.getClass()) {
                kieVar.append((CharSequence) "TreeSet");
            }
        }
        try {
            kieVar.write(91);
            for (Object obj3 : collection) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    kieVar.write(44);
                }
                if (obj3 == null) {
                    kieVar.writeNull();
                } else {
                    Class<?> cls = obj3.getClass();
                    if (cls == Integer.class) {
                        kieVar.writeInt(((Integer) obj3).intValue());
                    } else if (cls == Long.class) {
                        kieVar.writeLong(((Long) obj3).longValue());
                        if ((kieVar.c & cje.WriteClassName.a) != 0) {
                            kieVar.write(76);
                        }
                    } else {
                        z48Var.a.get(cls).write(z48Var, obj3, Integer.valueOf(i2), type2);
                    }
                }
                i2 = i3;
            }
            kieVar.write(93);
        } finally {
            z48Var.m = gheVar;
        }
    }
}
