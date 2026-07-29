package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
public class bf9 implements y2b {
    public static bf9 a = new bf9();

    public static Map parseMap(rq3 rq3Var, Map<String, Object> map, Type type, Object obj) {
        String strScanSymbolUnQuoted;
        Object object;
        v48 v48Var = rq3Var.e;
        if (v48Var.a != 12) {
            throw new t48("syntax error, expect {, actual " + v48Var.a);
        }
        q0c q0cVar = rq3Var.f;
        while (true) {
            try {
                v48Var.e();
                char c = v48Var.d;
                if ((v48Var.c & te5.AllowArbitraryCommas.a) != 0) {
                    while (c == ',') {
                        v48Var.next();
                        v48Var.e();
                        c = v48Var.d;
                    }
                }
                if (c == '\"') {
                    strScanSymbolUnQuoted = v48Var.scanSymbol(rq3Var.a, '\"');
                    v48Var.e();
                    if (v48Var.d != ':') {
                        throw new t48("syntax error, " + v48Var.info());
                    }
                } else {
                    if (c == '}') {
                        v48Var.next();
                        v48Var.h = 0;
                        v48Var.nextToken(16);
                        rq3Var.setContext(q0cVar);
                        return map;
                    }
                    if (c == '\'') {
                        if ((v48Var.c & te5.AllowSingleQuotes.a) == 0) {
                            throw new t48("syntax error, " + v48Var.info());
                        }
                        strScanSymbolUnQuoted = v48Var.scanSymbol(rq3Var.a, '\'');
                        v48Var.e();
                        if (v48Var.d != ':') {
                            throw new t48("syntax error, " + v48Var.info());
                        }
                    } else {
                        if ((v48Var.c & te5.AllowUnQuotedFieldNames.a) == 0) {
                            throw new t48("syntax error");
                        }
                        strScanSymbolUnQuoted = v48Var.scanSymbolUnQuoted(rq3Var.a);
                        v48Var.e();
                        char c2 = v48Var.d;
                        if (c2 != ':') {
                            throw new t48("expect ':' at " + v48Var.b + ", actual " + c2);
                        }
                    }
                }
                v48Var.next();
                v48Var.e();
                v48Var.h = 0;
                if (strScanSymbolUnQuoted != p48.c || v48Var.isEnabled(te5.DisableSpecialKeyDetect)) {
                    v48Var.nextToken();
                    rq3Var.setContext(q0cVar);
                    if (v48Var.a == 8) {
                        v48Var.nextToken();
                        object = null;
                    } else {
                        object = rq3Var.parseObject(type, strScanSymbolUnQuoted);
                    }
                    map.put(strScanSymbolUnQuoted, object);
                    if (rq3Var.H == 1) {
                        rq3Var.c(map, strScanSymbolUnQuoted);
                    }
                    rq3Var.f(q0cVar, object, strScanSymbolUnQuoted);
                    int i = v48Var.a;
                    if (i != 20 && i != 15) {
                        if (i == 13) {
                            v48Var.nextToken();
                            rq3Var.setContext(q0cVar);
                            return map;
                        }
                    }
                    rq3Var.setContext(q0cVar);
                    return map;
                }
                Class<?> clsLoadClass = kvg.loadClass(v48Var.scanSymbol(rq3Var.a, '\"'), rq3Var.b.c);
                if (clsLoadClass != map.getClass()) {
                    y2b deserializer = rq3Var.b.getDeserializer(clsLoadClass);
                    v48Var.nextToken(16);
                    rq3Var.H = 2;
                    if (q0cVar != null && !(obj instanceof Integer)) {
                        rq3Var.e();
                    }
                    Map map2 = (Map) deserializer.deserialze(rq3Var, clsLoadClass, obj);
                    rq3Var.setContext(q0cVar);
                    return map2;
                }
                v48Var.nextToken(16);
                if (v48Var.a == 13) {
                    v48Var.nextToken(16);
                    rq3Var.setContext(q0cVar);
                    return map;
                }
            } catch (Throwable th) {
                rq3Var.setContext(q0cVar);
                throw th;
            }
        }
    }

    public Map<?, ?> a(Type type) {
        if (type == Properties.class) {
            return new Properties();
        }
        if (type == Hashtable.class) {
            return new Hashtable();
        }
        if (type == IdentityHashMap.class) {
            return new IdentityHashMap();
        }
        if (type == SortedMap.class || type == TreeMap.class) {
            return new TreeMap();
        }
        if (type == ConcurrentMap.class || type == ConcurrentHashMap.class) {
            return new ConcurrentHashMap();
        }
        if (type == Map.class || type == HashMap.class) {
            return new HashMap();
        }
        if (type == LinkedHashMap.class) {
            return new LinkedHashMap();
        }
        if (type == w48.class) {
            return new w48();
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            return EnumMap.class.equals(rawType) ? new EnumMap((Class) parameterizedType.getActualTypeArguments()[0]) : a(rawType);
        }
        Class cls = (Class) type;
        if (cls.isInterface()) {
            throw new t48("unsupport type " + type);
        }
        try {
            return (Map) cls.newInstance();
        } catch (Exception e) {
            throw new t48("unsupport type " + type, e);
        }
    }

    @Override // defpackage.y2b
    public <T> T deserialze(rq3 rq3Var, Type type, Object obj) {
        if (type == w48.class && rq3Var.N == null) {
            return (T) rq3Var.parseObject();
        }
        v48 v48Var = rq3Var.e;
        if (v48Var.a == 8) {
            v48Var.nextToken(16);
            return null;
        }
        Map<?, ?> mapA = a(type);
        q0c q0cVar = rq3Var.f;
        try {
            rq3Var.f(q0cVar, mapA, obj);
            if (!(type instanceof ParameterizedType)) {
                return (T) rq3Var.parseObject(mapA, obj);
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            Type type3 = parameterizedType.getActualTypeArguments()[1];
            return String.class == type2 ? (T) parseMap(rq3Var, mapA, type3, obj) : (T) parseMap(rq3Var, mapA, type2, type3, obj);
        } finally {
            rq3Var.setContext(q0cVar);
        }
    }

    public static Object parseMap(rq3 rq3Var, Map<Object, Object> map, Type type, Type type2, Object obj) {
        v48 v48Var = rq3Var.e;
        int i = v48Var.a;
        if (i != 12 && i != 16) {
            throw new t48("syntax error, expect {, actual " + c58.name(i));
        }
        y2b deserializer = rq3Var.b.getDeserializer(type);
        y2b deserializer2 = rq3Var.b.getDeserializer(type2);
        v48Var.nextToken();
        q0c q0cVar = rq3Var.f;
        while (true) {
            try {
                int i2 = v48Var.a;
                if (i2 == 13) {
                    v48Var.nextToken(16);
                    rq3Var.setContext(q0cVar);
                    return map;
                }
                Object obj2 = null;
                if (i2 == 4 && v48Var.isRef() && !v48Var.isEnabled(te5.DisableSpecialKeyDetect)) {
                    v48Var.nextTokenWithChar(':');
                    if (v48Var.a == 4) {
                        String strStringVal = v48Var.stringVal();
                        if ("..".equals(strStringVal)) {
                            obj2 = q0cVar.b.a;
                        } else if ("$".equals(strStringVal)) {
                            q0c q0cVar2 = q0cVar;
                            while (true) {
                                q0c q0cVar3 = q0cVar2.b;
                                if (q0cVar3 == null) {
                                    break;
                                }
                                q0cVar2 = q0cVar3;
                            }
                            obj2 = q0cVar2.a;
                        } else {
                            rq3Var.a(new rq3.a(q0cVar, strStringVal));
                            rq3Var.H = 1;
                        }
                        v48Var.nextToken(13);
                        if (v48Var.a == 13) {
                            v48Var.nextToken(16);
                            rq3Var.setContext(q0cVar);
                            return obj2;
                        }
                        throw new t48("illegal ref");
                    }
                    throw new t48("illegal ref, " + c58.name(i2));
                }
                if (map.size() == 0 && i2 == 4 && p48.c.equals(v48Var.stringVal()) && !v48Var.isEnabled(te5.DisableSpecialKeyDetect)) {
                    v48Var.nextTokenWithChar(':');
                    v48Var.nextToken(16);
                    if (v48Var.a == 13) {
                        v48Var.nextToken();
                        rq3Var.setContext(q0cVar);
                        return map;
                    }
                    v48Var.nextToken();
                }
                Object objDeserialze = deserializer.deserialze(rq3Var, type, null);
                if (v48Var.a == 17) {
                    v48Var.nextToken();
                    Object objDeserialze2 = deserializer2.deserialze(rq3Var, type2, objDeserialze);
                    if (rq3Var.H == 1) {
                        rq3Var.c(map, objDeserialze);
                    }
                    map.put(objDeserialze, objDeserialze2);
                    if (v48Var.a == 16) {
                        v48Var.nextToken();
                    }
                } else {
                    throw new t48("syntax error, expect :, actual " + v48Var.a);
                }
            } catch (Throwable th) {
                rq3Var.setContext(q0cVar);
                throw th;
            }
        }
    }
}
