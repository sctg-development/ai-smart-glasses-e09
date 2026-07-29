package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class sh3 implements r3b, y2b {
    public static final sh3 a = new sh3();

    private sh3() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, java.util.Calendar] */
    public <T> T a(rq3 rq3Var, Type type, Object obj, Object obj2, String str) {
        if (obj2 == 0) {
            return null;
        }
        if (obj2 instanceof Date) {
            return obj2;
        }
        if (obj2 instanceof Number) {
            return (T) new Date(((Number) obj2).longValue());
        }
        if (!(obj2 instanceof String)) {
            throw new t48("parse error");
        }
        String str2 = (String) obj2;
        if (str2.length() == 0) {
            return null;
        }
        v48 v48Var = new v48(str2);
        try {
            if (!v48Var.scanISO8601DateIfMatch(false)) {
                v48Var.close();
                try {
                    return (T) (str != null ? new SimpleDateFormat(str) : rq3Var.getDateFormat()).parse(str2);
                } catch (ParseException unused) {
                    return (T) new Date(Long.parseLong(str2));
                }
            }
            ?? r2 = (T) v48Var.getCalendar();
            if (type == Calendar.class) {
                v48Var.close();
                return r2;
            }
            T t = (T) r2.getTime();
            v48Var.close();
            return t;
        } catch (Throwable th) {
            v48Var.close();
            throw th;
        }
    }

    @Override // defpackage.y2b
    public <T> T deserialze(rq3 rq3Var, Type type, Object obj) {
        return (T) deserialze(rq3Var, type, obj, null);
    }

    @Override // defpackage.r3b
    public void write(z48 z48Var, Object obj, Object obj2, Type type) throws IOException {
        char[] charArray;
        kie kieVar = z48Var.b;
        if (obj == null) {
            kieVar.writeNull();
            return;
        }
        if ((kieVar.c & cje.WriteClassName.a) != 0 && obj.getClass() != type) {
            if (obj.getClass() == Date.class) {
                kieVar.write("new Date(");
                kieVar.writeLong(((Date) obj).getTime());
                kieVar.write(41);
                return;
            }
            kieVar.write(123);
            kieVar.writeFieldName(p48.c, false);
            z48Var.write(obj.getClass().getName());
            kieVar.write(44);
            kieVar.writeFieldName("val", false);
            kieVar.writeLong(((Date) obj).getTime());
            kieVar.write(125);
            return;
        }
        Date time = obj instanceof Calendar ? ((Calendar) obj).getTime() : (Date) obj;
        if ((kieVar.c & cje.WriteDateUseDateFormat.a) != 0) {
            DateFormat dateFormat = z48Var.getDateFormat();
            if (dateFormat == null) {
                dateFormat = new SimpleDateFormat(p48.e, z48Var.o);
                dateFormat.setTimeZone(z48Var.n);
            }
            kieVar.writeString(dateFormat.format(time));
            return;
        }
        long time2 = time.getTime();
        int i = kieVar.c;
        if ((cje.UseISO8601DateFormat.a & i) == 0) {
            kieVar.writeLong(time2);
            return;
        }
        cje cjeVar = cje.UseSingleQuotes;
        if ((i & cjeVar.a) != 0) {
            kieVar.write(39);
        } else {
            kieVar.write(34);
        }
        Calendar calendar = Calendar.getInstance(z48Var.n, z48Var.o);
        calendar.setTimeInMillis(time2);
        int i2 = calendar.get(1);
        int i3 = calendar.get(2) + 1;
        int i4 = calendar.get(5);
        int i5 = calendar.get(11);
        int i6 = calendar.get(12);
        int i7 = calendar.get(13);
        int i8 = calendar.get(14);
        if (i8 != 0) {
            charArray = "0000-00-00T00:00:00.000".toCharArray();
            kie.b(i8, 23, charArray);
            kie.b(i7, 19, charArray);
            kie.b(i6, 16, charArray);
            kie.b(i5, 13, charArray);
            kie.b(i4, 10, charArray);
            kie.b(i3, 7, charArray);
            kie.b(i2, 4, charArray);
        } else if (i7 == 0 && i6 == 0 && i5 == 0) {
            charArray = "0000-00-00".toCharArray();
            kie.b(i4, 10, charArray);
            kie.b(i3, 7, charArray);
            kie.b(i2, 4, charArray);
        } else {
            charArray = "0000-00-00T00:00:00".toCharArray();
            kie.b(i7, 19, charArray);
            kie.b(i6, 16, charArray);
            kie.b(i5, 13, charArray);
            kie.b(i4, 10, charArray);
            kie.b(i3, 7, charArray);
            kie.b(i2, 4, charArray);
        }
        kieVar.write(charArray);
        if ((kieVar.c & cjeVar.a) != 0) {
            kieVar.write(39);
        } else {
            kieVar.write(34);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v9, types: [T, java.util.Calendar] */
    /* JADX WARN: Type inference failed for: r1v18, types: [T, java.util.Calendar] */
    public <T> T deserialze(rq3 rq3Var, Type type, Object obj, String str) {
        Object obj2;
        String strStringVal;
        Object time;
        T t;
        Object obj3;
        v48 v48Var = rq3Var.e;
        int i = v48Var.token();
        if (i == 2) {
            Object objValueOf = Long.valueOf(v48Var.longValue());
            v48Var.nextToken(16);
            obj3 = objValueOf;
        } else {
            if (i != 4) {
                if (i == 8) {
                    v48Var.nextToken();
                    obj2 = null;
                } else if (i == 12) {
                    v48Var.nextToken();
                    if (v48Var.token() != 4) {
                        throw new t48("syntax error");
                    }
                    if (p48.c.equals(v48Var.stringVal())) {
                        v48Var.nextToken();
                        rq3Var.accept(17);
                        Type typeLoadClass = kvg.loadClass(v48Var.stringVal(), rq3Var.b.c);
                        if (typeLoadClass != null) {
                            type = typeLoadClass;
                        }
                        rq3Var.accept(4);
                        rq3Var.accept(16);
                    }
                    v48Var.nextTokenWithChar(':');
                    if (v48Var.token() != 2) {
                        throw new t48("syntax error : " + v48Var.tokenName());
                    }
                    long jLongValue = v48Var.longValue();
                    v48Var.nextToken();
                    Object objValueOf2 = Long.valueOf(jLongValue);
                    rq3Var.accept(13);
                    obj3 = objValueOf2;
                } else if (rq3Var.H == 2) {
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
                    Object obj4 = rq3Var.parse();
                    rq3Var.accept(13);
                    obj3 = obj4;
                } else {
                    obj3 = rq3Var.parse();
                }
                t = (T) a(rq3Var, type, obj, obj2, str);
                if (type != Calendar.class && !(t instanceof Calendar)) {
                    Date date = (Date) t;
                    if (date == null) {
                        return null;
                    }
                    ?? r13 = (T) Calendar.getInstance(v48Var.k, v48Var.l);
                    r13.setTime(date);
                    return r13;
                }
            }
            strStringVal = v48Var.stringVal();
            v48Var.nextToken(16);
            if ((v48Var.c & te5.AllowISO8601DateFormat.a) != 0) {
                v48 v48Var2 = new v48(strStringVal);
                if (v48Var2.scanISO8601DateIfMatch(true)) {
                    ?? r1 = (T) v48Var2.getCalendar();
                    if (type == Calendar.class) {
                        obj3 = strStringVal;
                        time = strStringVal;
                        v48Var2.close();
                        return r1;
                    }
                    obj3 = strStringVal;
                    time = strStringVal;
                    time = r1.getTime();
                }
                obj3 = strStringVal;
                time = strStringVal;
                v48Var2.close();
                obj3 = time;
            }
        }
        obj3 = strStringVal;
        obj2 = obj3;
        t = (T) a(rq3Var, type, obj, obj2, str);
        return type != Calendar.class ? t : t;
    }
}
