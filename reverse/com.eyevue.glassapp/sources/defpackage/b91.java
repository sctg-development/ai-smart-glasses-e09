package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public final class b91 implements r3b, y2b {
    public static final b91 a = new b91();

    private b91() {
    }

    @Override // defpackage.y2b
    public <T> T deserialze(rq3 rq3Var, Type type, Object obj) {
        v48 v48Var = rq3Var.e;
        int i = v48Var.token();
        if (i == 6) {
            v48Var.nextToken(16);
            return (T) Boolean.TRUE;
        }
        if (i == 7) {
            v48Var.nextToken(16);
            return (T) Boolean.FALSE;
        }
        if (i == 2) {
            int iIntValue = v48Var.intValue();
            v48Var.nextToken(16);
            return iIntValue == 1 ? (T) Boolean.TRUE : (T) Boolean.FALSE;
        }
        Object obj2 = rq3Var.parse();
        if (obj2 == null) {
            return null;
        }
        return (T) kvg.castToBoolean(obj2);
    }

    @Override // defpackage.r3b
    public void write(z48 z48Var, Object obj, Object obj2, Type type) throws IOException {
        kie kieVar = z48Var.b;
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            if ((kieVar.c & cje.WriteNullBooleanAsFalse.a) != 0) {
                kieVar.write("false");
                return;
            } else {
                kieVar.writeNull();
                return;
            }
        }
        if (bool.booleanValue()) {
            kieVar.write("true");
        } else {
            kieVar.write("false");
        }
    }
}
