package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
public class x58 implements y2b {
    public final gg5[] a;
    public final gg5[] b;
    public final Class<?> c;
    public final y58 d;
    public ConcurrentMap<String, Object> e;

    public x58(a1c a1cVar, Class<?> cls, Type type) {
        this(a1cVar, cls, type, y58.build(cls, cls.getModifiers(), type, false, true, true, true, a1cVar.d));
    }

    private <T> T deserialzeArrayMapping(rq3 rq3Var, Type type, Object obj, Object obj2) {
        Enum enumValueOf;
        String strScanStringValue;
        v48 v48Var = rq3Var.e;
        T t = (T) a(rq3Var, type);
        int length = this.b.length;
        int i = 0;
        while (i < length) {
            char c = i == length + (-1) ? ']' : ',';
            gg5 gg5Var = this.b[i];
            mg5 mg5Var = gg5Var.a;
            Class<?> cls = mg5Var.m;
            try {
                if (cls == Integer.TYPE) {
                    int iScanLongValue = (int) v48Var.scanLongValue();
                    if (mg5Var.d) {
                        mg5Var.c.setInt(t, iScanLongValue);
                    } else {
                        gg5Var.setValue(t, new Integer(iScanLongValue));
                    }
                    char c2 = v48Var.d;
                    if (c2 == ',') {
                        int i2 = v48Var.e + 1;
                        v48Var.e = i2;
                        v48Var.d = i2 >= v48Var.p ? v48.s : v48Var.o.charAt(i2);
                        v48Var.a = 16;
                    } else if (c2 == ']') {
                        int i3 = v48Var.e + 1;
                        v48Var.e = i3;
                        v48Var.d = i3 >= v48Var.p ? v48.s : v48Var.o.charAt(i3);
                        v48Var.a = 15;
                    } else {
                        v48Var.nextToken();
                    }
                } else {
                    if (cls == String.class) {
                        char c3 = v48Var.d;
                        if (c3 == '\"') {
                            strScanStringValue = v48Var.scanStringValue('\"');
                        } else {
                            if (c3 != 'n' || !v48Var.o.startsWith("null", v48Var.e)) {
                                throw new t48("not match string. feild : " + obj);
                            }
                            int i4 = v48Var.e + 4;
                            v48Var.e = i4;
                            v48Var.d = i4 >= v48Var.p ? v48.s : v48Var.o.charAt(i4);
                            strScanStringValue = null;
                        }
                        if (mg5Var.d) {
                            mg5Var.c.set(t, strScanStringValue);
                        } else {
                            gg5Var.setValue(t, strScanStringValue);
                        }
                        char c4 = v48Var.d;
                        if (c4 == ',') {
                            int i5 = v48Var.e + 1;
                            v48Var.e = i5;
                            v48Var.d = i5 >= v48Var.p ? v48.s : v48Var.o.charAt(i5);
                            v48Var.a = 16;
                        } else if (c4 == ']') {
                            int i6 = v48Var.e + 1;
                            v48Var.e = i6;
                            v48Var.d = i6 >= v48Var.p ? v48.s : v48Var.o.charAt(i6);
                            v48Var.a = 15;
                        } else {
                            v48Var.nextToken();
                        }
                    } else if (cls == Long.TYPE) {
                        long jScanLongValue = v48Var.scanLongValue();
                        if (mg5Var.d) {
                            mg5Var.c.setLong(t, jScanLongValue);
                        } else {
                            gg5Var.setValue(t, new Long(jScanLongValue));
                        }
                        char c5 = v48Var.d;
                        if (c5 == ',') {
                            int i7 = v48Var.e + 1;
                            v48Var.e = i7;
                            v48Var.d = i7 >= v48Var.p ? v48.s : v48Var.o.charAt(i7);
                            v48Var.a = 16;
                        } else if (c5 == ']') {
                            int i8 = v48Var.e + 1;
                            v48Var.e = i8;
                            v48Var.d = i8 >= v48Var.p ? v48.s : v48Var.o.charAt(i8);
                            v48Var.a = 15;
                        } else {
                            v48Var.nextToken();
                        }
                    } else if (cls == Boolean.TYPE) {
                        boolean zScanBoolean = v48Var.scanBoolean();
                        if (mg5Var.d) {
                            mg5Var.c.setBoolean(t, zScanBoolean);
                        } else {
                            gg5Var.setValue(t, Boolean.valueOf(zScanBoolean));
                        }
                        char c6 = v48Var.d;
                        if (c6 == ',') {
                            int i9 = v48Var.e + 1;
                            v48Var.e = i9;
                            v48Var.d = i9 >= v48Var.p ? v48.s : v48Var.o.charAt(i9);
                            v48Var.a = 16;
                        } else if (c6 == ']') {
                            int i10 = v48Var.e + 1;
                            v48Var.e = i10;
                            v48Var.d = i10 >= v48Var.p ? v48.s : v48Var.o.charAt(i10);
                            v48Var.a = 15;
                        } else {
                            v48Var.nextToken();
                        }
                    } else if (cls.isEnum()) {
                        char c7 = v48Var.d;
                        if (c7 == '\"') {
                            String strScanSymbol = v48Var.scanSymbol(rq3Var.a);
                            enumValueOf = strScanSymbol == null ? null : Enum.valueOf(cls, strScanSymbol);
                        } else {
                            if (c7 < '0' || c7 > '9') {
                                throw new t48("illegal enum." + v48Var.info());
                            }
                            enumValueOf = ((pv4) ((rp3) gg5Var).getFieldValueDeserilizer(rq3Var.b)).b[(int) v48Var.scanLongValue()];
                        }
                        gg5Var.setValue(t, enumValueOf);
                        char c8 = v48Var.d;
                        if (c8 == ',') {
                            int i11 = v48Var.e + 1;
                            v48Var.e = i11;
                            v48Var.d = i11 >= v48Var.p ? v48.s : v48Var.o.charAt(i11);
                            v48Var.a = 16;
                        } else if (c8 == ']') {
                            int i12 = v48Var.e + 1;
                            v48Var.e = i12;
                            v48Var.d = i12 >= v48Var.p ? v48.s : v48Var.o.charAt(i12);
                            v48Var.a = 15;
                        } else {
                            v48Var.nextToken();
                        }
                    } else if (cls == Date.class && v48Var.d == '1') {
                        gg5Var.setValue(t, new Date(v48Var.scanLongValue()));
                        char c9 = v48Var.d;
                        if (c9 == ',') {
                            int i13 = v48Var.e + 1;
                            v48Var.e = i13;
                            v48Var.d = i13 >= v48Var.p ? v48.s : v48Var.o.charAt(i13);
                            v48Var.a = 16;
                        } else if (c9 == ']') {
                            int i14 = v48Var.e + 1;
                            v48Var.e = i14;
                            v48Var.d = i14 >= v48Var.p ? v48.s : v48Var.o.charAt(i14);
                            v48Var.a = 15;
                        } else {
                            v48Var.nextToken();
                        }
                    } else {
                        char c10 = v48Var.d;
                        if (c10 == '[') {
                            int i15 = v48Var.e + 1;
                            v48Var.e = i15;
                            v48Var.d = i15 >= v48Var.p ? v48.s : v48Var.o.charAt(i15);
                            v48Var.a = 14;
                        } else if (c10 == '{') {
                            int i16 = v48Var.e + 1;
                            v48Var.e = i16;
                            v48Var.d = i16 >= v48Var.p ? v48.s : v48Var.o.charAt(i16);
                            v48Var.a = 12;
                        } else {
                            v48Var.nextToken();
                        }
                        gg5Var.parseField(rq3Var, t, mg5Var.C, null);
                        if (c == ']') {
                            if (v48Var.a != 15) {
                                throw new t48("syntax error");
                            }
                        } else if (c == ',' && v48Var.a != 16) {
                            throw new t48("syntax error");
                        }
                    }
                    i++;
                }
                i++;
            } catch (IllegalAccessException e) {
                throw new t48("set " + mg5Var.a + "error", e);
            }
        }
        if (v48Var.d == ',') {
            int i17 = v48Var.e + 1;
            v48Var.e = i17;
            v48Var.d = i17 >= v48Var.p ? v48.s : v48Var.o.charAt(i17);
            v48Var.a = 16;
        } else {
            v48Var.nextToken();
        }
        return t;
    }

    private boolean parseField(rq3 rq3Var, String str, Object obj, Type type, Map<String, Object> map) {
        v48 v48Var = rq3Var.e;
        gg5 gg5VarB = b(str);
        if (gg5VarB == null) {
            boolean zStartsWith = str.startsWith("is");
            for (gg5 gg5Var : this.b) {
                mg5 mg5Var = gg5Var.a;
                Class<?> cls = mg5Var.m;
                String str2 = mg5Var.a;
                if (str2.equalsIgnoreCase(str) || (zStartsWith && ((cls == Boolean.TYPE || cls == Boolean.class) && str2.equalsIgnoreCase(str.substring(2))))) {
                    gg5VarB = gg5Var;
                    break;
                }
            }
        }
        int i = te5.SupportNonPublicField.a;
        if (gg5VarB == null && ((rq3Var.e.c & i) != 0 || (i & this.d.k) != 0)) {
            if (this.e == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(1, 0.75f, 1);
                for (Field field : this.c.getDeclaredFields()) {
                    String name = field.getName();
                    if (b(name) == null) {
                        int modifiers = field.getModifiers();
                        if ((modifiers & 16) == 0 && (modifiers & 8) == 0) {
                            concurrentHashMap.put(name, field);
                        }
                    }
                }
                this.e = concurrentHashMap;
            }
            Object obj2 = this.e.get(str);
            if (obj2 != null) {
                if (obj2 instanceof gg5) {
                    gg5VarB = (gg5) obj2;
                } else {
                    Field field2 = (Field) obj2;
                    field2.setAccessible(true);
                    gg5VarB = new rp3(rq3Var.b, this.c, new mg5(str, field2.getDeclaringClass(), field2.getType(), field2.getGenericType(), field2, 0, 0));
                    this.e.put(str, gg5VarB);
                }
            }
        }
        if (gg5VarB == null) {
            d(rq3Var, obj, str);
            return false;
        }
        v48Var.nextTokenWithChar(':');
        gg5VarB.parseField(rq3Var, obj, type, map);
        return true;
    }

    public Object a(rq3 rq3Var, Type type) {
        if ((type instanceof Class) && this.c.isInterface()) {
            return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) type}, new w48((rq3Var.e.c & te5.OrderedField.a) != 0));
        }
        y58 y58Var = this.d;
        Constructor<?> constructor = y58Var.a;
        if (constructor == null) {
            return null;
        }
        try {
            Object objNewInstance = y58Var.b == 0 ? constructor.newInstance(null) : constructor.newInstance(rq3Var.f.a);
            if (rq3Var != null && (rq3Var.e.c & te5.InitStringFieldAsEmpty.a) != 0) {
                for (mg5 mg5Var : this.d.e) {
                    if (mg5Var.m == String.class) {
                        mg5Var.set(objNewInstance, "");
                    }
                }
            }
            return objNewInstance;
        } catch (Exception e) {
            throw new t48("create instance error, class " + this.c.getName(), e);
        }
    }

    public gg5 b(String str) {
        if (str == null) {
            return null;
        }
        int i = 0;
        if (!this.d.h) {
            int length = this.b.length - 1;
            while (i <= length) {
                int i2 = (i + length) >>> 1;
                int iCompareTo = this.b[i2].a.a.compareTo(str);
                if (iCompareTo < 0) {
                    i = i2 + 1;
                } else {
                    if (iCompareTo <= 0) {
                        return this.b[i2];
                    }
                    length = i2 - 1;
                }
            }
            return null;
        }
        while (true) {
            gg5[] gg5VarArr = this.b;
            if (i >= gg5VarArr.length) {
                return null;
            }
            if (gg5VarArr[i].a.a.equalsIgnoreCase(str)) {
                return this.b[i];
            }
            i++;
        }
    }

    public x58 c(a1c a1cVar, y58 y58Var, String str) {
        d58 d58Var = y58Var.g;
        if (d58Var == null) {
            return null;
        }
        for (Class<?> cls : d58Var.seeAlso()) {
            y2b deserializer = a1cVar.getDeserializer(cls);
            if (deserializer instanceof x58) {
                x58 x58Var = (x58) deserializer;
                y58 y58Var2 = x58Var.d;
                if (y58Var2.j.equals(str)) {
                    return x58Var;
                }
                x58 x58VarC = c(a1cVar, y58Var2, str);
                if (x58VarC != null) {
                    return x58VarC;
                }
            }
        }
        return null;
    }

    public Object createInstance(Map<String, Object> map, a1c a1cVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        y58 y58Var = this.d;
        if (y58Var.c == null) {
            Object objA = a(null, this.c);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                gg5 gg5VarB = b(entry.getKey());
                if (gg5VarB != null) {
                    Object value = entry.getValue();
                    mg5 mg5Var = gg5VarB.a;
                    Method method = mg5Var.b;
                    if (method != null) {
                        method.invoke(objA, kvg.cast(value, method.getGenericParameterTypes()[0], a1cVar));
                    } else {
                        mg5Var.c.set(objA, kvg.cast(value, mg5Var.C, a1cVar));
                    }
                }
            }
            return objA;
        }
        mg5[] mg5VarArr = y58Var.e;
        int length = mg5VarArr.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            objArr[i] = map.get(mg5VarArr[i].a);
        }
        Constructor<?> constructor = this.d.c;
        if (constructor == null) {
            return null;
        }
        try {
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            throw new t48("create instance error, " + this.d.c.toGenericString(), e);
        }
    }

    public void d(rq3 rq3Var, Object obj, String str) {
        v48 v48Var = rq3Var.e;
        if ((v48Var.c & te5.IgnoreNotMatch.a) == 0) {
            throw new t48("setter not found, class " + this.c.getName() + ", property " + str);
        }
        v48Var.nextTokenWithChar(':');
        List<o85> list = rq3Var.L;
        Type extraType = null;
        if (list != null) {
            Iterator<o85> it = list.iterator();
            while (it.hasNext()) {
                extraType = it.next().getExtraType(obj, str);
            }
        }
        Object object = extraType == null ? rq3Var.parse() : rq3Var.parseObject(extraType);
        if (obj instanceof l85) {
            ((l85) obj).processExtra(str, object);
            return;
        }
        List<m85> list2 = rq3Var.M;
        if (list2 != null) {
            Iterator<m85> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().processExtra(obj, str, object);
            }
        }
    }

    @Override // defpackage.y2b
    public <T> T deserialze(rq3 rq3Var, Type type, Object obj) {
        return (T) deserialze(rq3Var, type, obj, null);
    }

    public x58(a1c a1cVar, Class<?> cls, Type type, y58 y58Var) {
        this.c = cls;
        this.d = y58Var;
        mg5[] mg5VarArr = y58Var.f;
        this.b = new gg5[mg5VarArr.length];
        int length = mg5VarArr.length;
        for (int i = 0; i < length; i++) {
            this.b[i] = a1cVar.createFieldDeserializer(a1cVar, cls, y58Var.f[i]);
        }
        mg5[] mg5VarArr2 = y58Var.e;
        this.a = new gg5[mg5VarArr2.length];
        int length2 = mg5VarArr2.length;
        for (int i2 = 0; i2 < length2; i2++) {
            this.a[i2] = b(y58Var.e[i2].a);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 15571. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private <T> T deserialze(defpackage.rq3 r33, java.lang.reflect.Type r34, java.lang.Object r35, java.lang.Object r36) {
        /*
            Method dump skipped, instruction units count: 1557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x58.deserialze(rq3, java.lang.reflect.Type, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
