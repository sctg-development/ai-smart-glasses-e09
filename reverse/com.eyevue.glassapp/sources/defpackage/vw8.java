package defpackage;

import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class vw8 extends gg5 {
    public final Type c;
    public y2b d;
    public final boolean e;

    public vw8(a1c a1cVar, Class<?> cls, mg5 mg5Var) {
        super(cls, mg5Var, 14);
        Type type = mg5Var.C;
        Class<?> cls2 = mg5Var.m;
        if (type instanceof ParameterizedType) {
            this.c = ((ParameterizedType) type).getActualTypeArguments()[0];
            this.e = false;
        } else if (cls2.isArray()) {
            this.c = cls2.getComponentType();
            this.e = true;
        } else {
            this.c = Object.class;
            this.e = false;
        }
    }

    public final void a(rq3 rq3Var, Type type, Collection collection) {
        char c;
        Class cls;
        int i;
        int i2;
        Type yybVar = this.c;
        y2b deserializer = this.d;
        if (type instanceof ParameterizedType) {
            if (yybVar instanceof TypeVariable) {
                TypeVariable typeVariable = (TypeVariable) yybVar;
                ParameterizedType parameterizedType = (ParameterizedType) type;
                cls = parameterizedType.getRawType() instanceof Class ? (Class) parameterizedType.getRawType() : null;
                if (cls == null) {
                    i2 = -1;
                    break;
                }
                int length = cls.getTypeParameters().length;
                i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        i2 = -1;
                        break;
                    } else if (cls.getTypeParameters()[i2].getName().equals(typeVariable.getName())) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    yybVar = parameterizedType.getActualTypeArguments()[i2];
                    if (!yybVar.equals(this.c)) {
                        deserializer = rq3Var.b.getDeserializer(yybVar);
                    }
                }
            } else if (yybVar instanceof ParameterizedType) {
                ParameterizedType parameterizedType2 = (ParameterizedType) yybVar;
                Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
                if (actualTypeArguments.length == 1) {
                    Type type2 = actualTypeArguments[0];
                    if (type2 instanceof TypeVariable) {
                        TypeVariable typeVariable2 = (TypeVariable) type2;
                        ParameterizedType parameterizedType3 = (ParameterizedType) type;
                        cls = parameterizedType3.getRawType() instanceof Class ? (Class) parameterizedType3.getRawType() : null;
                        if (cls == null) {
                            i = -1;
                            break;
                        }
                        int length2 = cls.getTypeParameters().length;
                        i = 0;
                        while (true) {
                            if (i >= length2) {
                                i = -1;
                                break;
                            } else if (cls.getTypeParameters()[i].getName().equals(typeVariable2.getName())) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        if (i != -1) {
                            actualTypeArguments[0] = parameterizedType3.getActualTypeArguments()[i];
                            yybVar = new yyb(actualTypeArguments, parameterizedType2.getOwnerType(), parameterizedType2.getRawType());
                        }
                    }
                }
            }
        }
        v48 v48Var = rq3Var.e;
        if (deserializer == null) {
            deserializer = rq3Var.b.getDeserializer(yybVar);
            this.d = deserializer;
        }
        int i3 = v48Var.a;
        if (i3 != 14) {
            if (i3 == 12) {
                collection.add(deserializer.deserialze(rq3Var, yybVar, 0));
                return;
            }
            String str = "exepct '[', but " + c58.name(v48Var.a);
            if (type != null) {
                str = str + ", type : " + type;
            }
            throw new t48(str);
        }
        int i4 = 0;
        char c2 = v48Var.d;
        if (c2 == '[') {
            int i5 = v48Var.e + 1;
            v48Var.e = i5;
            v48Var.d = i5 >= v48Var.p ? v48.s : v48Var.o.charAt(i5);
            v48Var.a = 14;
        } else if (c2 == '{') {
            int i6 = v48Var.e + 1;
            v48Var.e = i6;
            v48Var.d = i6 >= v48Var.p ? v48.s : v48Var.o.charAt(i6);
            v48Var.a = 12;
        } else if (c2 == '\"') {
            v48Var.scanString();
        } else if (c2 == ']') {
            int i7 = v48Var.e + 1;
            v48Var.e = i7;
            v48Var.d = i7 >= v48Var.p ? v48.s : v48Var.o.charAt(i7);
            v48Var.a = 15;
        } else {
            v48Var.nextToken();
        }
        while (true) {
            int i8 = v48Var.a;
            if (i8 == 16) {
                if ((te5.AllowArbitraryCommas.a & v48Var.c) != 0) {
                    v48Var.nextToken();
                }
            }
            if (i8 == 15) {
                break;
            }
            collection.add(deserializer.deserialze(rq3Var, yybVar, Integer.valueOf(i4)));
            if (rq3Var.H == 1) {
                rq3Var.b(collection);
            }
            if (v48Var.a != 16) {
                c = '\"';
            } else {
                char c3 = v48Var.d;
                if (c3 == '[') {
                    int i9 = v48Var.e + 1;
                    v48Var.e = i9;
                    v48Var.d = i9 >= v48Var.p ? v48.s : v48Var.o.charAt(i9);
                    v48Var.a = 14;
                } else if (c3 == '{') {
                    int i10 = v48Var.e + 1;
                    v48Var.e = i10;
                    v48Var.d = i10 >= v48Var.p ? v48.s : v48Var.o.charAt(i10);
                    v48Var.a = 12;
                } else {
                    c = '\"';
                    if (c3 == '\"') {
                        v48Var.scanString();
                    } else {
                        v48Var.nextToken();
                    }
                }
                c = '\"';
            }
            i4++;
        }
        if (v48Var.d != ',') {
            v48Var.nextToken();
            return;
        }
        int i11 = v48Var.e + 1;
        v48Var.e = i11;
        v48Var.d = i11 >= v48Var.p ? v48.s : v48Var.o.charAt(i11);
        v48Var.a = 16;
    }

    @Override // defpackage.gg5
    public void parseField(rq3 rq3Var, Object obj, Type type, Map<String, Object> map) {
        List arrayList;
        q48 q48Var;
        Object array;
        if (rq3Var.e.a == 8) {
            setValue(obj, (Object) null);
            rq3Var.e.nextToken();
            return;
        }
        if (this.e) {
            q48 q48Var2 = new q48();
            q48Var2.setComponentType(this.c);
            q48Var = q48Var2;
            arrayList = q48Var2;
        } else {
            arrayList = new ArrayList();
            q48Var = null;
        }
        q0c q0cVar = rq3Var.f;
        rq3Var.f(q0cVar, obj, this.a.a);
        a(rq3Var, type, arrayList);
        rq3Var.setContext(q0cVar);
        Object obj2 = arrayList;
        if (this.e) {
            array = arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.c, arrayList.size()));
            q48Var.setRelatedArray(array);
        }
        if (obj == null) {
            obj2 = array;
            map.put(this.a.a, obj2);
        } else {
            obj2 = array;
            setValue(obj, obj2);
        }
    }
}
