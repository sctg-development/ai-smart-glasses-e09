package defpackage;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Currency;
import java.util.Enumeration;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public final class ofa implements r3b, y2b {
    public static final ofa a = new ofa();

    private ofa() {
    }

    public <T> T a(rq3 rq3Var) {
        v48 v48Var = rq3Var.e;
        if (v48Var.token() == 8) {
            v48Var.nextToken();
            return null;
        }
        if (v48Var.token() != 12 && v48Var.token() != 16) {
            throw new t48("syntax error: " + c58.name(v48Var.token()));
        }
        int iIntValue = 0;
        String strStringVal = null;
        String strStringVal2 = null;
        String strStringVal3 = null;
        while (true) {
            String strScanSymbol = v48Var.scanSymbol(rq3Var.a);
            if (strScanSymbol == null) {
                if (v48Var.token() == 13) {
                    v48Var.nextToken(16);
                    break;
                }
                if (v48Var.token() != 16 || (v48Var.c & te5.AllowArbitraryCommas.a) == 0) {
                }
            }
            v48Var.nextTokenWithChar(':');
            if ("className".equals(strScanSymbol)) {
                if (v48Var.token() == 8) {
                    strStringVal = null;
                } else {
                    if (v48Var.token() != 4) {
                        throw new t48("syntax error");
                    }
                    strStringVal = v48Var.stringVal();
                }
            } else if ("methodName".equals(strScanSymbol)) {
                if (v48Var.token() == 8) {
                    strStringVal2 = null;
                } else {
                    if (v48Var.token() != 4) {
                        throw new t48("syntax error");
                    }
                    strStringVal2 = v48Var.stringVal();
                }
            } else if ("fileName".equals(strScanSymbol)) {
                if (v48Var.token() == 8) {
                    strStringVal3 = null;
                } else {
                    if (v48Var.token() != 4) {
                        throw new t48("syntax error");
                    }
                    strStringVal3 = v48Var.stringVal();
                }
            } else if ("lineNumber".equals(strScanSymbol)) {
                if (v48Var.token() == 8) {
                    iIntValue = 0;
                } else {
                    if (v48Var.token() != 2) {
                        throw new t48("syntax error");
                    }
                    iIntValue = v48Var.intValue();
                }
            } else if ("nativeMethod".equals(strScanSymbol)) {
                if (v48Var.token() != 8 && v48Var.token() != 6 && v48Var.token() != 7) {
                    throw new t48("syntax error");
                }
                v48Var.nextToken(16);
            } else {
                if (strScanSymbol != p48.c) {
                    throw new t48("syntax error : " + strScanSymbol);
                }
                if (v48Var.token() == 4) {
                    String strStringVal4 = v48Var.stringVal();
                    if (!strStringVal4.equals("java.lang.StackTraceElement")) {
                        throw new t48("syntax error : " + strStringVal4);
                    }
                } else if (v48Var.token() != 8) {
                    throw new t48("syntax error");
                }
            }
            if (v48Var.token() == 13) {
                v48Var.nextToken(16);
                break;
            }
        }
        return (T) new StackTraceElement(strStringVal, strStringVal2, strStringVal3, iIntValue);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [T, java.text.DateFormat, java.text.SimpleDateFormat] */
    @Override // defpackage.y2b
    public <T> T deserialze(rq3 rq3Var, Type type, Object obj) {
        Object obj2;
        if (type == StackTraceElement.class) {
            return (T) a(rq3Var);
        }
        v48 v48Var = rq3Var.e;
        if (rq3Var.H == 2) {
            rq3Var.H = 0;
            rq3Var.accept(16);
            if (v48Var.token() != 4) {
                throw new t48("syntax error");
            }
            if (!"val".equals(v48Var.stringVal())) {
                throw new t48("syntax error");
            }
            v48Var.nextToken();
            rq3Var.accept(17);
            obj2 = rq3Var.parse();
            rq3Var.accept(13);
        } else {
            obj2 = rq3Var.parse();
        }
        if (obj2 == null) {
            return null;
        }
        if (!(obj2 instanceof String)) {
            throw new t48("except string value");
        }
        String str = (String) obj2;
        if (str.length() == 0) {
            return null;
        }
        if (type == UUID.class) {
            return (T) UUID.fromString(str);
        }
        if (type == Class.class) {
            return (T) kvg.loadClass(str, rq3Var.b.c);
        }
        if (type == Locale.class) {
            String[] strArrSplit = str.split(j43.m);
            if (strArrSplit.length == 1) {
                return (T) new Locale(strArrSplit[0]);
            }
            return strArrSplit.length == 2 ? (T) new Locale(strArrSplit[0], strArrSplit[1]) : (T) new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
        }
        if (type == URI.class) {
            return (T) URI.create(str);
        }
        if (type == URL.class) {
            try {
                return (T) new URL(str);
            } catch (MalformedURLException e) {
                throw new t48("create url error", e);
            }
        }
        if (type == Pattern.class) {
            return (T) Pattern.compile(str);
        }
        if (type == Charset.class) {
            return (T) Charset.forName(str);
        }
        if (type == Currency.class) {
            return (T) Currency.getInstance(str);
        }
        if (type != SimpleDateFormat.class) {
            return (type == Character.TYPE || type == Character.class) ? (T) kvg.castToChar(str) : (T) TimeZone.getTimeZone(str);
        }
        ?? r7 = (T) new SimpleDateFormat(str, rq3Var.e.l);
        r7.setTimeZone(rq3Var.e.k);
        return r7;
    }

    @Override // defpackage.r3b
    public void write(z48 z48Var, Object obj, Object obj2, Type type) throws IOException {
        kie kieVar = z48Var.b;
        if (obj == null) {
            if (type == Character.TYPE || type == Character.class) {
                z48Var.write("");
                return;
            } else if ((kieVar.c & cje.WriteNullListAsEmpty.a) == 0 || !Enumeration.class.isAssignableFrom(kvg.getClass(type))) {
                kieVar.writeNull();
                return;
            } else {
                kieVar.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                return;
            }
        }
        if (obj instanceof Pattern) {
            z48Var.write(((Pattern) obj).pattern());
            return;
        }
        if (obj instanceof TimeZone) {
            z48Var.write(((TimeZone) obj).getID());
            return;
        }
        if (obj instanceof Currency) {
            z48Var.write(((Currency) obj).getCurrencyCode());
            return;
        }
        if (obj instanceof Class) {
            z48Var.write(((Class) obj).getName());
            return;
        }
        if (obj instanceof Character) {
            Character ch = (Character) obj;
            if (ch.charValue() == 0) {
                z48Var.write("\u0000");
                return;
            } else {
                z48Var.write(ch.toString());
                return;
            }
        }
        int i = 0;
        if (obj instanceof SimpleDateFormat) {
            String pattern = ((SimpleDateFormat) obj).toPattern();
            if ((kieVar.c & cje.WriteClassName.a) == 0 || obj.getClass() == type) {
                kieVar.writeString(pattern);
                return;
            }
            kieVar.write(123);
            kieVar.writeFieldName(p48.c, false);
            z48Var.write(obj.getClass().getName());
            kieVar.write(44);
            kieVar.writeFieldName("val", false);
            kieVar.writeString(pattern);
            kieVar.write(125);
            return;
        }
        if (obj instanceof a58) {
            ((a58) obj).writeJSONString(kieVar);
            return;
        }
        if (obj instanceof r48) {
            kieVar.write(((r48) obj).toJSONString());
            return;
        }
        if (obj instanceof y48) {
            ((y48) obj).write(z48Var, obj2, type);
            return;
        }
        if (!(obj instanceof Enumeration)) {
            z48Var.write(obj.toString());
            return;
        }
        Type type2 = ((kieVar.c & cje.WriteClassName.a) == 0 || !(type instanceof ParameterizedType)) ? null : ((ParameterizedType) type).getActualTypeArguments()[0];
        Enumeration enumeration = (Enumeration) obj;
        ghe gheVar = z48Var.m;
        z48Var.setContext(gheVar, obj, obj2, 0);
        try {
            kieVar.write(91);
            while (enumeration.hasMoreElements()) {
                Object objNextElement = enumeration.nextElement();
                int i2 = i + 1;
                if (i != 0) {
                    kieVar.write(44);
                }
                if (objNextElement == null) {
                    kieVar.writeNull();
                } else {
                    z48Var.a.get(objNextElement.getClass()).write(z48Var, objNextElement, Integer.valueOf(i), type2);
                }
                i = i2;
            }
            kieVar.write(93);
        } finally {
            z48Var.m = gheVar;
        }
    }
}
