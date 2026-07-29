package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public class bw4 implements r3b {
    @Override // defpackage.r3b
    public void write(z48 z48Var, Object obj, Object obj2, Type type) throws IOException {
        kie kieVar = z48Var.b;
        if ((kieVar.c & cje.WriteEnumUsingToString.a) == 0) {
            kieVar.writeInt(((Enum) obj).ordinal());
            return;
        }
        String string = ((Enum) obj).toString();
        if ((kieVar.c & cje.UseSingleQuotes.a) != 0) {
            kieVar.d(string);
        } else {
            kieVar.c(string, (char) 0, false);
        }
    }
}
