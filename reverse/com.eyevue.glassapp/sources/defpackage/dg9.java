package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public final class dg9 implements r3b {
    @Override // defpackage.r3b
    public void write(z48 z48Var, Object obj, Object obj2, Type type) throws IOException {
        boolean z;
        Object objProcessKey;
        Object objProcessValue;
        kie kieVar = z48Var.b;
        if (obj == null) {
            kieVar.writeNull();
            return;
        }
        Map treeMap = (Map) obj;
        Class<?> cls = treeMap.getClass();
        boolean z2 = (cls == w48.class || cls == HashMap.class || cls == LinkedHashMap.class) && treeMap.containsKey(p48.c);
        if ((kieVar.c & cje.SortField.a) != 0 && !(treeMap instanceof SortedMap) && !(treeMap instanceof LinkedHashMap)) {
            try {
                treeMap = new TreeMap(treeMap);
            } catch (Exception unused) {
            }
        }
        IdentityHashMap<Object, ghe> identityHashMap = z48Var.l;
        if (identityHashMap != null && identityHashMap.containsKey(obj)) {
            z48Var.writeReference(obj);
            return;
        }
        ghe gheVar = z48Var.m;
        z48Var.setContext(gheVar, obj, obj2, 0);
        try {
            kieVar.write(123);
            z48Var.incrementIndent();
            if ((kieVar.c & cje.WriteClassName.a) == 0 || z2) {
                z = true;
            } else {
                kieVar.writeFieldName(z48Var.a.b, false);
                kieVar.writeString(obj.getClass().getName());
                z = false;
            }
            Class<?> cls2 = null;
            r3b r3bVar = null;
            for (Map.Entry entry : treeMap.entrySet()) {
                Object value = entry.getValue();
                Object key = entry.getKey();
                if (z48Var.applyName(obj, key) && z48Var.apply(obj, key, value) && ((objProcessValue = z48.processValue(z48Var, obj, (objProcessKey = z48Var.processKey(obj, key, value)), value)) != null || (kieVar.c & cje.WriteMapNullValue.a) != 0)) {
                    if (objProcessKey instanceof String) {
                        String str = (String) objProcessKey;
                        if (!z) {
                            kieVar.write(44);
                        }
                        if ((kieVar.c & cje.PrettyFormat.a) != 0) {
                            z48Var.println();
                        }
                        kieVar.writeFieldName(str, true);
                    } else {
                        if (!z) {
                            kieVar.write(44);
                        }
                        int i = kieVar.c;
                        if ((cje.BrowserCompatible.a & i) == 0 && (i & cje.WriteNonStringKeyAsString.a) == 0) {
                            z48Var.write(objProcessKey);
                        } else {
                            z48Var.write(p48.toJSONString(objProcessKey));
                        }
                        kieVar.write(58);
                    }
                    if (objProcessValue == null) {
                        kieVar.writeNull();
                    } else {
                        Class<?> cls3 = objProcessValue.getClass();
                        if (cls3 == cls2) {
                            r3bVar.write(z48Var, objProcessValue, objProcessKey, null);
                        } else {
                            r3b r3bVar2 = z48Var.a.get(cls3);
                            r3bVar2.write(z48Var, objProcessValue, objProcessKey, null);
                            r3bVar = r3bVar2;
                            cls2 = cls3;
                        }
                    }
                    z = false;
                }
            }
            z48Var.m = gheVar;
            z48Var.decrementIdent();
            if ((kieVar.c & cje.PrettyFormat.a) != 0 && treeMap.size() > 0) {
                z48Var.println();
            }
            kieVar.write(125);
        } catch (Throwable th) {
            z48Var.m = gheVar;
            throw th;
        }
    }
}
