package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes3.dex */
public class b2b implements r3b, y2b {
    public static final b2b b = new b2b();
    public DecimalFormat a;

    private b2b() {
        this.a = null;
    }

    /* JADX WARN: Type inference failed for: r8v16, types: [T, java.lang.Number, java.math.BigDecimal] */
    @Override // defpackage.y2b
    public <T> T deserialze(rq3 rq3Var, Type type, Object obj) {
        v48 v48Var = rq3Var.e;
        int i = v48Var.token();
        if (i == 2) {
            if (type == Double.TYPE || type == Double.class) {
                String strNumberString = v48Var.numberString();
                v48Var.nextToken(16);
                return (T) Double.valueOf(Double.parseDouble(strNumberString));
            }
            if (type == Float.TYPE || type == Float.class) {
                String strNumberString2 = v48Var.numberString();
                v48Var.nextToken(16);
                return (T) Float.valueOf(Float.parseFloat(strNumberString2));
            }
            long jLongValue = v48Var.longValue();
            v48Var.nextToken(16);
            if (type == Short.TYPE || type == Short.class) {
                return (T) Short.valueOf((short) jLongValue);
            }
            if (type == Byte.TYPE || type == Byte.class) {
                return (T) Byte.valueOf((byte) jLongValue);
            }
            return (jLongValue < -2147483648L || jLongValue > 2147483647L) ? (T) Long.valueOf(jLongValue) : (T) Integer.valueOf((int) jLongValue);
        }
        if (i != 3) {
            Object obj2 = rq3Var.parse();
            if (obj2 == null) {
                return null;
            }
            if (type == Double.TYPE || type == Double.class) {
                return (T) kvg.castToDouble(obj2);
            }
            if (type == Float.TYPE || type == Float.class) {
                return (T) kvg.castToFloat(obj2);
            }
            if (type == Short.TYPE || type == Short.class) {
                return (T) kvg.castToShort(obj2);
            }
            return (type == Byte.TYPE || type == Byte.class) ? (T) kvg.castToByte(obj2) : (T) kvg.castToBigDecimal(obj2);
        }
        if (type == Double.TYPE || type == Double.class) {
            String strNumberString3 = v48Var.numberString();
            v48Var.nextToken(16);
            return (T) Double.valueOf(Double.parseDouble(strNumberString3));
        }
        if (type == Float.TYPE || type == Float.class) {
            String strNumberString4 = v48Var.numberString();
            v48Var.nextToken(16);
            return (T) Float.valueOf(Float.parseFloat(strNumberString4));
        }
        ?? r8 = (T) v48Var.decimalValue();
        v48Var.nextToken(16);
        if (type == Short.TYPE || type == Short.class) {
            return (T) Short.valueOf(r8.shortValue());
        }
        return (type == Byte.TYPE || type == Byte.class) ? (T) Byte.valueOf(r8.byteValue()) : r8;
    }

    @Override // defpackage.r3b
    public void write(z48 z48Var, Object obj, Object obj2, Type type) throws IOException {
        String string;
        kie kieVar = z48Var.b;
        if (obj == null) {
            if ((kieVar.c & cje.WriteNullNumberAsZero.a) != 0) {
                kieVar.write(48);
                return;
            } else {
                kieVar.writeNull();
                return;
            }
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (Float.isNaN(fFloatValue)) {
                kieVar.writeNull();
                return;
            }
            if (Float.isInfinite(fFloatValue)) {
                kieVar.writeNull();
                return;
            }
            String string2 = Float.toString(fFloatValue);
            if (string2.endsWith(".0")) {
                string2 = string2.substring(0, string2.length() - 2);
            }
            kieVar.write(string2);
            if ((kieVar.c & cje.WriteClassName.a) != 0) {
                kieVar.write(70);
                return;
            }
            return;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        if (Double.isNaN(dDoubleValue)) {
            kieVar.writeNull();
            return;
        }
        if (Double.isInfinite(dDoubleValue)) {
            kieVar.writeNull();
            return;
        }
        DecimalFormat decimalFormat = this.a;
        if (decimalFormat == null) {
            string = Double.toString(dDoubleValue);
            if (string.endsWith(".0")) {
                string = string.substring(0, string.length() - 2);
            }
        } else {
            string = decimalFormat.format(dDoubleValue);
        }
        kieVar.append((CharSequence) string);
        if ((kieVar.c & cje.WriteClassName.a) != 0) {
            kieVar.write(68);
        }
    }

    public b2b(DecimalFormat decimalFormat) {
        this.a = decimalFormat;
    }

    public b2b(String str) {
        this(new DecimalFormat(str));
    }
}
