package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public class mz0 implements r3b, y2b {
    public static final mz0 a = new mz0();

    private mz0() {
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [T, java.math.BigDecimal] */
    @Override // defpackage.y2b
    public <T> T deserialze(rq3 rq3Var, Type type, Object obj) {
        v48 v48Var = rq3Var.e;
        int i = v48Var.token();
        if (i == 2) {
            String strNumberString = v48Var.numberString();
            v48Var.nextToken(16);
            return type == BigInteger.class ? (T) new BigInteger(strNumberString) : (T) new BigDecimal(strNumberString);
        }
        if (i == 3) {
            ?? r5 = (T) v48Var.decimalValue();
            v48Var.nextToken(16);
            return type == BigInteger.class ? (T) r5.toBigInteger() : r5;
        }
        Object obj2 = rq3Var.parse();
        if (obj2 == null) {
            return null;
        }
        return type == BigInteger.class ? (T) kvg.castToBigInteger(obj2) : (T) kvg.castToBigDecimal(obj2);
    }

    @Override // defpackage.r3b
    public void write(z48 z48Var, Object obj, Object obj2, Type type) throws IOException {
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
        if (obj instanceof BigInteger) {
            kieVar.write(((BigInteger) obj).toString());
            return;
        }
        BigDecimal bigDecimal = (BigDecimal) obj;
        kieVar.write(bigDecimal.toString());
        if ((kieVar.c & cje.WriteClassName.a) == 0 || type == BigDecimal.class || bigDecimal.scale() != 0) {
            return;
        }
        kieVar.write(46);
    }
}
