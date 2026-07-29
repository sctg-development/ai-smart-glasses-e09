package defpackage;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.IdentityHashMap;
import java.util.List;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public final class tw8 implements r3b {
    @Override // defpackage.r3b
    public final void write(z48 z48Var, Object obj, Object obj2, Type type) throws IOException {
        kie kieVar = z48Var.b;
        int i = 1;
        boolean z = (kieVar.c & cje.WriteClassName.a) != 0;
        Type type2 = (z && (type instanceof ParameterizedType)) ? ((ParameterizedType) type).getActualTypeArguments()[0] : null;
        if (obj == null) {
            if ((kieVar.c & cje.WriteNullListAsEmpty.a) != 0) {
                kieVar.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                return;
            } else {
                kieVar.writeNull();
                return;
            }
        }
        List list = (List) obj;
        int size = list.size();
        if (size == 0) {
            kieVar.append((CharSequence) HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        ghe gheVar = z48Var.m;
        if ((kieVar.c & cje.DisableCircularReferenceDetect.a) == 0) {
            z48Var.m = new ghe(gheVar, obj, obj2, 0);
            if (z48Var.l == null) {
                z48Var.l = new IdentityHashMap<>();
            }
            z48Var.l.put(obj, gheVar);
        }
        try {
            if ((kieVar.c & cje.PrettyFormat.a) != 0) {
                kieVar.write(91);
                z48Var.incrementIndent();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj3 = list.get(i2);
                    if (i2 != 0) {
                        kieVar.write(44);
                    }
                    z48Var.println();
                    if (obj3 != null) {
                        IdentityHashMap<Object, ghe> identityHashMap = z48Var.l;
                        if (identityHashMap == null || !identityHashMap.containsKey(obj3)) {
                            r3b r3bVar = z48Var.a.get(obj3.getClass());
                            z48Var.m = new ghe(gheVar, obj, obj2, 0);
                            r3bVar.write(z48Var, obj3, Integer.valueOf(i2), type2);
                        } else {
                            z48Var.writeReference(obj3);
                        }
                    } else {
                        z48Var.b.writeNull();
                    }
                }
                z48Var.decrementIdent();
                z48Var.println();
                kieVar.write(93);
                return;
            }
            int i3 = kieVar.b + 1;
            if (i3 > kieVar.a.length) {
                if (kieVar.d == null) {
                    kieVar.a(i3);
                } else {
                    kieVar.flush();
                    i3 = 1;
                }
            }
            kieVar.a[kieVar.b] = g2.k;
            kieVar.b = i3;
            for (int i4 = 0; i4 < list.size(); i4++) {
                Object obj4 = list.get(i4);
                if (i4 != 0) {
                    int i5 = kieVar.b + 1;
                    if (i5 > kieVar.a.length) {
                        if (kieVar.d == null) {
                            kieVar.a(i5);
                        } else {
                            kieVar.flush();
                            i5 = 1;
                        }
                    }
                    kieVar.a[kieVar.b] = g2.g;
                    kieVar.b = i5;
                }
                if (obj4 == null) {
                    kieVar.append((CharSequence) "null");
                } else {
                    Class<?> cls = obj4.getClass();
                    if (cls == Integer.class) {
                        kieVar.writeInt(((Integer) obj4).intValue());
                    } else if (cls == Long.class) {
                        long jLongValue = ((Long) obj4).longValue();
                        if (z) {
                            kieVar.writeLong(jLongValue);
                            kieVar.write(76);
                        } else {
                            kieVar.writeLong(jLongValue);
                        }
                    } else if (cls == String.class) {
                        String str = (String) obj4;
                        if ((kieVar.c & cje.UseSingleQuotes.a) != 0) {
                            kieVar.d(str);
                        } else {
                            kieVar.c(str, (char) 0, true);
                        }
                    } else {
                        if ((kieVar.c & cje.DisableCircularReferenceDetect.a) == 0) {
                            z48Var.m = new ghe(gheVar, obj, obj2, 0);
                        }
                        IdentityHashMap<Object, ghe> identityHashMap2 = z48Var.l;
                        if (identityHashMap2 == null || !identityHashMap2.containsKey(obj4)) {
                            z48Var.a.get(obj4.getClass()).write(z48Var, obj4, Integer.valueOf(i4), type2);
                        } else {
                            z48Var.writeReference(obj4);
                        }
                    }
                }
            }
            int i6 = kieVar.b + 1;
            if (i6 <= kieVar.a.length) {
                i = i6;
            } else if (kieVar.d == null) {
                kieVar.a(i6);
                i = i6;
            } else {
                kieVar.flush();
            }
            kieVar.a[kieVar.b] = g2.l;
            kieVar.b = i;
        } finally {
            z48Var.m = gheVar;
        }
    }
}
