package defpackage;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p48 implements a58, r48 {
    public static final String c = "@type";
    public static final String m = "1.1.55";
    public static TimeZone a = TimeZone.getDefault();
    public static Locale b = Locale.getDefault();
    public static int d = ((((((te5.AutoCloseSource.a | te5.InternFieldNames.a) | te5.UseBigDecimal.a) | te5.AllowUnQuotedFieldNames.a) | te5.AllowSingleQuotes.a) | te5.AllowArbitraryCommas.a) | te5.SortFeidFastMatch.a) | te5.IgnoreNotMatch.a;
    public static String e = "yyyy-MM-dd HH:mm:ss";
    public static int f = ((cje.QuoteFieldNames.a | cje.SkipTransientField.a) | cje.WriteEnumUsingToString.a) | cje.SortField.a;

    public static final Object parse(String str) {
        return parse(str, d);
    }

    public static final q48 parseArray(String str) {
        q48 q48Var = null;
        if (str == null) {
            return null;
        }
        rq3 rq3Var = new rq3(str, a1c.e);
        v48 v48Var = rq3Var.e;
        int i = v48Var.token();
        if (i == 8) {
            v48Var.nextToken();
        } else if (i != 20) {
            q48Var = new q48();
            rq3Var.parseArray(q48Var);
            rq3Var.handleResovleTask(q48Var);
        }
        rq3Var.close();
        return q48Var;
    }

    public static final w48 parseObject(String str, te5... te5VarArr) {
        return (w48) parse(str, te5VarArr);
    }

    public static final Object toJSON(Object obj) {
        return toJSON(obj, hie.d);
    }

    public static final byte[] toJSONBytes(Object obj, cje... cjeVarArr) {
        kie kieVar = new kie(null, f, cjeVarArr);
        try {
            new z48(kieVar, hie.d).write(obj);
            return kieVar.toBytes("UTF-8");
        } finally {
            kieVar.close();
        }
    }

    public static final String toJSONString(Object obj) {
        return toJSONString(obj, hie.d, null, null, f, new cje[0]);
    }

    public static final String toJSONStringWithDateFormat(Object obj, String str, cje... cjeVarArr) {
        return toJSONString(obj, hie.d, null, str, f, cjeVarArr);
    }

    public static final String toJSONStringZ(Object obj, hie hieVar, cje... cjeVarArr) {
        return toJSONString(obj, hie.d, null, null, 0, cjeVarArr);
    }

    public static final <T> T toJavaObject(p48 p48Var, Class<T> cls) {
        return (T) kvg.cast((Object) p48Var, (Class) cls, a1c.e);
    }

    public static final void writeJSONStringTo(Object obj, Writer writer, cje... cjeVarArr) {
        kie kieVar = new kie(writer, f, cjeVarArr);
        try {
            new z48(kieVar, hie.d).write(obj);
        } finally {
            kieVar.close();
        }
    }

    public String toString() {
        return toJSONString();
    }

    @Override // defpackage.a58
    public void writeJSONString(Appendable appendable) {
        kie kieVar = new kie(null, f, cje.n1);
        try {
            try {
                new z48(kieVar, hie.d).write(this);
                appendable.append(kieVar.toString());
                kieVar.close();
            } catch (IOException e2) {
                throw new t48(e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            kieVar.close();
            throw th;
        }
    }

    public static final Object parse(String str, int i) {
        if (str == null) {
            return null;
        }
        rq3 rq3Var = new rq3(str, a1c.e, i);
        Object obj = rq3Var.parse(null);
        rq3Var.handleResovleTask(obj);
        rq3Var.close();
        return obj;
    }

    public static final w48 parseObject(String str) {
        Object obj = parse(str);
        return obj instanceof w48 ? (w48) obj : (w48) toJSON(obj);
    }

    @Deprecated
    public static final Object toJSON(Object obj, a1c a1cVar) {
        return toJSON(obj, hie.d);
    }

    public static final String toJSONString(Object obj, cje... cjeVarArr) {
        return toJSONString(obj, f, cjeVarArr);
    }

    public <T> T toJavaObject(Class<T> cls) {
        return (T) kvg.cast((Object) this, (Class) cls, a1c.getGlobalInstance());
    }

    public static Object toJSON(Object obj, hie hieVar) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof p48) {
            return (p48) obj;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            w48 w48Var = new w48(map.size());
            for (Map.Entry entry : map.entrySet()) {
                w48Var.put(kvg.castToString(entry.getKey()), toJSON(entry.getValue()));
            }
            return w48Var;
        }
        if (obj instanceof Collection) {
            Collection collection = (Collection) obj;
            q48 q48Var = new q48(collection.size());
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                q48Var.add(toJSON(it.next()));
            }
            return q48Var;
        }
        Class<?> cls = obj.getClass();
        if (cls.isEnum()) {
            return ((Enum) obj).name();
        }
        if (cls.isArray()) {
            int length = Array.getLength(obj);
            q48 q48Var2 = new q48(length);
            for (int i = 0; i < length; i++) {
                q48Var2.add(toJSON(Array.get(obj, i)));
            }
            return q48Var2;
        }
        if (a1c.isPrimitive(cls)) {
            return obj;
        }
        r3b r3bVar = hieVar.get(cls);
        if (!(r3bVar instanceof z58)) {
            return null;
        }
        z58 z58Var = (z58) r3bVar;
        w48 w48Var2 = new w48();
        try {
            for (Map.Entry<String, Object> entry2 : z58Var.getFieldValuesMap(obj).entrySet()) {
                w48Var2.put(entry2.getKey(), toJSON(entry2.getValue()));
            }
            return w48Var2;
        } catch (Exception e2) {
            throw new t48("toJSON error", e2);
        }
    }

    public static final String toJSONString(Object obj, int i, cje... cjeVarArr) {
        return toJSONString(obj, hie.d, null, null, i, cjeVarArr);
    }

    public static final String toJSONString(Object obj, iie iieVar, cje... cjeVarArr) {
        return toJSONString(obj, hie.d, new iie[]{iieVar}, null, f, cjeVarArr);
    }

    public static final String toJSONString(Object obj, iie[] iieVarArr, cje... cjeVarArr) {
        return toJSONString(obj, hie.d, iieVarArr, null, f, cjeVarArr);
    }

    public static final Object parse(byte[] bArr, te5... te5VarArr) {
        try {
            return parseObject(new String(bArr, "UTF-8"), te5VarArr);
        } catch (UnsupportedEncodingException unused) {
            throw new t48("UTF-8 not support");
        }
    }

    public static final <T> T parseObject(String str, bvg<T> bvgVar, te5... te5VarArr) {
        return (T) parseObject(str, bvgVar.a, a1c.e, d, te5VarArr);
    }

    public static final byte[] toJSONBytes(Object obj, hie hieVar, cje... cjeVarArr) {
        kie kieVar = new kie(null, f, cjeVarArr);
        try {
            new z48(kieVar, hieVar).write(obj);
            return kieVar.toBytes("UTF-8");
        } finally {
            kieVar.close();
        }
    }

    public static final String toJSONString(Object obj, hie hieVar, cje... cjeVarArr) {
        return toJSONString(obj, hieVar, null, null, f, cjeVarArr);
    }

    public static final <T> T parseObject(String str, Class<T> cls, te5... te5VarArr) {
        return (T) parseObject(str, cls, a1c.e, d, te5VarArr);
    }

    public static final String toJSONString(Object obj, hie hieVar, iie iieVar, cje... cjeVarArr) {
        return toJSONString(obj, hieVar, new iie[]{iieVar}, null, f, cjeVarArr);
    }

    public static final Object parse(String str, te5... te5VarArr) {
        int i = d;
        for (te5 te5Var : te5VarArr) {
            i |= te5Var.a;
        }
        return parse(str, i);
    }

    public static final <T> T parseObject(String str, Class<T> cls, v0c v0cVar, te5... te5VarArr) {
        return (T) parseObject(str, cls, a1c.e, v0cVar, d, te5VarArr);
    }

    public static final String toJSONString(Object obj, hie hieVar, iie[] iieVarArr, cje... cjeVarArr) {
        return toJSONString(obj, hieVar, iieVarArr, null, f, cjeVarArr);
    }

    public static final <T> List<T> parseArray(String str, Class<T> cls) {
        ArrayList arrayList = null;
        if (str == null) {
            return null;
        }
        rq3 rq3Var = new rq3(str, a1c.e);
        v48 v48Var = rq3Var.e;
        int i = v48Var.token();
        if (i == 8) {
            v48Var.nextToken();
        } else if (i != 20 || !v48Var.isBlankInput()) {
            arrayList = new ArrayList();
            rq3Var.parseArray((Class<?>) cls, (Collection) arrayList);
            rq3Var.handleResovleTask(arrayList);
        }
        rq3Var.close();
        return arrayList;
    }

    public static final <T> T parseObject(String str, Type type, te5... te5VarArr) {
        return (T) parseObject(str, type, a1c.e, d, te5VarArr);
    }

    public static final String toJSONString(Object obj, boolean z) {
        if (!z) {
            return toJSONString(obj);
        }
        return toJSONString(obj, cje.PrettyFormat);
    }

    public static final <T> T parseObject(String str, Type type, v0c v0cVar, te5... te5VarArr) {
        return (T) parseObject(str, type, a1c.e, v0cVar, d, te5VarArr);
    }

    public static final <T> T parseObject(String str, Type type, int i, te5... te5VarArr) {
        if (str == null) {
            return null;
        }
        for (te5 te5Var : te5VarArr) {
            i |= te5Var.a;
        }
        rq3 rq3Var = new rq3(str, a1c.e, i);
        T t = (T) rq3Var.parseObject(type);
        rq3Var.handleResovleTask(t);
        rq3Var.close();
        return t;
    }

    @Override // defpackage.r48
    public String toJSONString() {
        kie kieVar = new kie(null, f, cje.n1);
        try {
            new z48(kieVar, hie.d).write(this);
            return kieVar.toString();
        } finally {
            kieVar.close();
        }
    }

    public static String toJSONString(Object obj, hie hieVar, iie[] iieVarArr, String str, int i, cje... cjeVarArr) {
        kie kieVar = new kie(null, i, cjeVarArr);
        try {
            z48 z48Var = new z48(kieVar, hieVar);
            for (cje cjeVar : cjeVarArr) {
                z48Var.config(cjeVar, true);
            }
            if (str != null && str.length() != 0) {
                z48Var.setDateFormat(str);
                z48Var.config(cje.WriteDateUseDateFormat, true);
            }
            if (iieVarArr != null) {
                for (iie iieVar : iieVarArr) {
                    if (iieVar != null) {
                        if (iieVar instanceof dyc) {
                            z48Var.getPropertyPreFilters().add((dyc) iieVar);
                        }
                        if (iieVar instanceof xra) {
                            z48Var.getNameFilters().add((xra) iieVar);
                        }
                        if (iieVar instanceof mah) {
                            z48Var.getValueFilters().add((mah) iieVar);
                        }
                        if (iieVar instanceof vxc) {
                            z48Var.getPropertyFilters().add((vxc) iieVar);
                        }
                        if (iieVar instanceof jv0) {
                            z48Var.getBeforeFilters().add((jv0) iieVar);
                        }
                        if (iieVar instanceof oi) {
                            z48Var.getAfterFilters().add((oi) iieVar);
                        }
                    }
                }
            }
            z48Var.write(obj);
            return kieVar.toString();
        } finally {
            kieVar.close();
        }
    }

    public static final <T> T parseObject(String str, Type type, a1c a1cVar, int i, te5... te5VarArr) {
        return (T) parseObject(str, type, a1cVar, null, i, te5VarArr);
    }

    public static final List<Object> parseArray(String str, Type[] typeArr) {
        if (str == null) {
            return null;
        }
        rq3 rq3Var = new rq3(str, a1c.e);
        Object[] array = rq3Var.parseArray(typeArr);
        List<Object> listAsList = array != null ? Arrays.asList(array) : null;
        rq3Var.handleResovleTask(listAsList);
        rq3Var.close();
        return listAsList;
    }

    public static final <T> T parseObject(String str, Type type, a1c a1cVar, v0c v0cVar, int i, te5... te5VarArr) {
        if (str == null) {
            return null;
        }
        for (te5 te5Var : te5VarArr) {
            i |= te5Var.a;
        }
        rq3 rq3Var = new rq3(str, a1cVar, i);
        if (v0cVar instanceof o85) {
            rq3Var.getExtraTypeProviders().add((o85) v0cVar);
        }
        if (v0cVar instanceof m85) {
            rq3Var.getExtraProcessors().add((m85) v0cVar);
        }
        if (v0cVar instanceof gh5) {
            rq3Var.N = (gh5) v0cVar;
        }
        T t = (T) rq3Var.parseObject(type);
        rq3Var.handleResovleTask(t);
        rq3Var.close();
        return t;
    }

    public static final <T> T parseObject(byte[] bArr, Type type, te5... te5VarArr) {
        try {
            return (T) parseObject(new String(bArr, "UTF-8"), type, te5VarArr);
        } catch (UnsupportedEncodingException unused) {
            throw new t48("UTF-8 not support");
        }
    }

    public static final <T> T parseObject(char[] cArr, int i, Type type, te5... te5VarArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        int i2 = d;
        for (te5 te5Var : te5VarArr) {
            i2 |= te5Var.a;
        }
        rq3 rq3Var = new rq3(cArr, i, a1c.e, i2);
        T t = (T) rq3Var.parseObject(type);
        rq3Var.handleResovleTask(t);
        rq3Var.close();
        return t;
    }

    public static final <T> T parseObject(String str, Class<T> cls) {
        return (T) parseObject(str, (Class) cls, new te5[0]);
    }
}
