package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public class xjf implements r3b, y2b {
    public static xjf a = new xjf();

    private xjf() {
    }

    @Override // defpackage.y2b
    public <T> T deserialze(rq3 rq3Var, Type type, Object obj) {
        return (T) rq3Var.parseString();
    }

    @Override // defpackage.r3b
    public void write(z48 z48Var, Object obj, Object obj2, Type type) throws IOException {
        String str = (String) obj;
        kie kieVar = z48Var.b;
        if (str == null) {
            kieVar.writeNull();
        } else {
            kieVar.writeString(str);
        }
    }
}
