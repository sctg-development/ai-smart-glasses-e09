package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes3.dex */
public final class hv7 implements r3b, y2b {
    public static hv7 a = new hv7();

    private hv7() {
    }

    @Override // defpackage.y2b
    public <T> T deserialze(rq3 rq3Var, Type type, Object obj) {
        T t;
        v48 v48Var = rq3Var.e;
        int i = v48Var.token();
        if (i == 8) {
            v48Var.nextToken(16);
            return null;
        }
        if (i == 2) {
            if (type == Long.TYPE || type == Long.class) {
                t = (T) Long.valueOf(v48Var.longValue());
            } else {
                try {
                    t = (T) Integer.valueOf(v48Var.intValue());
                } catch (NumberFormatException e) {
                    throw new t48("int value overflow, field : " + obj, e);
                }
            }
            v48Var.nextToken(16);
            return t;
        }
        if (i == 3) {
            BigDecimal bigDecimalDecimalValue = v48Var.decimalValue();
            v48Var.nextToken(16);
            return (type == Long.TYPE || type == Long.class) ? (T) Long.valueOf(bigDecimalDecimalValue.longValue()) : (T) Integer.valueOf(bigDecimalDecimalValue.intValue());
        }
        T t2 = (T) rq3Var.parse();
        try {
            t2 = (type == Long.TYPE || type == Long.class) ? (T) kvg.castToLong(t2) : (T) kvg.castToInt(t2);
            return t2;
        } catch (Exception e2) {
            throw new t48("cast error, field : " + obj + ", value " + t2, e2);
        }
    }

    @Override // defpackage.r3b
    public void write(z48 z48Var, Object obj, Object obj2, Type type) throws IOException {
        kie kieVar = z48Var.b;
        Number number = (Number) obj;
        if (number == null) {
            if ((kieVar.c & cje.WriteNullNumberAsZero.a) != 0) {
                kieVar.write(48);
                return;
            } else {
                kieVar.writeNull();
                return;
            }
        }
        if (obj instanceof Long) {
            kieVar.writeLong(number.longValue());
        } else {
            kieVar.writeInt(number.intValue());
        }
        if ((kieVar.c & cje.WriteClassName.a) != 0) {
            Class<?> cls = number.getClass();
            if (cls == Byte.class) {
                kieVar.write(66);
                return;
            }
            if (cls == Short.class) {
                kieVar.write(83);
                return;
            }
            if (cls == Long.class) {
                long jLongValue = number.longValue();
                if (jLongValue > 2147483647L || jLongValue < -2147483648L || type == Long.class) {
                    return;
                }
                kieVar.write(76);
            }
        }
    }
}
