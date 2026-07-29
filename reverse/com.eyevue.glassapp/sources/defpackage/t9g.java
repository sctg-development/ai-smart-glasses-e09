package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class t9g extends x58 {
    public t9g(a1c a1cVar, Class<?> cls) {
        super(a1cVar, cls, cls);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0031  */
    @Override // defpackage.x58, defpackage.y2b
    public <T> T deserialze(rq3 rq3Var, Type type, Object obj) {
        Class<?> clsLoadClass;
        Throwable th;
        Object obj2;
        String strStringVal;
        v48 v48Var = rq3Var.e;
        int i = v48Var.a;
        if (i == 8) {
            v48Var.nextToken();
            return null;
        }
        if (rq3Var.H == 2) {
            rq3Var.H = 0;
        } else if (i != 12) {
            throw new t48("syntax error");
        }
        if (type == null || !(type instanceof Class)) {
            clsLoadClass = null;
        } else {
            clsLoadClass = (Class) type;
            if (!Throwable.class.isAssignableFrom(clsLoadClass)) {
                clsLoadClass = null;
            }
        }
        HashMap map = new HashMap();
        Throwable th2 = null;
        String str = null;
        StackTraceElement[] stackTraceElementArr = null;
        while (true) {
            String strScanSymbol = v48Var.scanSymbol(rq3Var.a);
            if (strScanSymbol == null) {
                int i2 = v48Var.a;
                if (i2 == 13) {
                    v48Var.nextToken(16);
                    break;
                }
                if (i2 != 16 || (v48Var.c & te5.AllowArbitraryCommas.a) == 0) {
                }
            }
            v48Var.nextTokenWithChar(':');
            if (p48.c.equals(strScanSymbol)) {
                if (v48Var.a != 4) {
                    throw new t48("syntax error");
                }
                clsLoadClass = kvg.loadClass(v48Var.stringVal(), rq3Var.b.c);
                v48Var.nextToken(16);
            } else if (ax4.h.equals(strScanSymbol)) {
                int i3 = v48Var.a;
                if (i3 == 8) {
                    strStringVal = null;
                } else {
                    if (i3 != 4) {
                        throw new t48("syntax error");
                    }
                    strStringVal = v48Var.stringVal();
                }
                v48Var.nextToken();
                str = strStringVal;
            } else if ("cause".equals(strScanSymbol)) {
                th2 = (Throwable) deserialze(rq3Var, null, "cause");
            } else if ("stackTrace".equals(strScanSymbol)) {
                stackTraceElementArr = (StackTraceElement[]) rq3Var.parseObject((Class) StackTraceElement[].class);
            } else {
                map.put(strScanSymbol, rq3Var.parse());
            }
            if (v48Var.a == 13) {
                v48Var.nextToken(16);
                break;
            }
        }
        if (clsLoadClass == null) {
            obj2 = (T) new Exception(str, th2);
        } else {
            try {
                Constructor<?> constructor = null;
                Constructor<?> constructor2 = null;
                Constructor<?> constructor3 = null;
                for (Constructor<?> constructor4 : clsLoadClass.getConstructors()) {
                    if (constructor4.getParameterTypes().length == 0) {
                        constructor3 = constructor4;
                    } else {
                        if (constructor4.getParameterTypes().length == 1 && constructor4.getParameterTypes()[0] == String.class) {
                            constructor2 = constructor4;
                        } else if (constructor4.getParameterTypes().length == 2) {
                            if (constructor4.getParameterTypes()[0] == String.class && constructor4.getParameterTypes()[1] == Throwable.class) {
                                constructor = constructor4;
                            }
                        }
                    }
                }
                if (constructor != null) {
                    th = (Throwable) constructor.newInstance(str, th2);
                } else if (constructor2 != null) {
                    th = (Throwable) constructor2.newInstance(str);
                } else {
                    th = constructor3 != null ? (Throwable) constructor3.newInstance(null) : null;
                }
                obj2 = th == null ? (T) new Exception(str, th2) : (T) th;
            } catch (Exception e) {
                throw new t48("create instance error", e);
            }
        }
        if (stackTraceElementArr != null) {
            ((Throwable) obj2).setStackTrace(stackTraceElementArr);
        }
        return (T) obj2;
    }
}
