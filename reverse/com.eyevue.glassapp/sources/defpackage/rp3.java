package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class rp3 extends gg5 {
    public y2b c;

    public rp3(a1c a1cVar, Class<?> cls, mg5 mg5Var) {
        super(cls, mg5Var, 2);
    }

    public y2b getFieldValueDeserilizer(a1c a1cVar) {
        if (this.c == null) {
            mg5 mg5Var = this.a;
            this.c = a1cVar.getDeserializer(mg5Var.m, mg5Var.C);
        }
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    @Override // defpackage.gg5
    public void parseField(rq3 rq3Var, Object obj, Type type, Map<String, Object> map) {
        Object objDeserialze;
        Class<?> cls;
        if (this.c == null) {
            a1c a1cVar = rq3Var.b;
            mg5 mg5Var = this.a;
            this.c = a1cVar.getDeserializer(mg5Var.m, mg5Var.C);
        }
        if (type instanceof ParameterizedType) {
            rq3Var.f.d = type;
        }
        mg5 mg5Var2 = this.a;
        String str = mg5Var2.X;
        if (str != null) {
            y2b y2bVar = this.c;
            if (y2bVar instanceof sh3) {
                objDeserialze = ((sh3) y2bVar).deserialze(rq3Var, mg5Var2.C, mg5Var2.a, str);
            } else {
                objDeserialze = this.c.deserialze(rq3Var, mg5Var2.C, mg5Var2.a);
            }
        } else {
            objDeserialze = this.c.deserialze(rq3Var, mg5Var2.C, mg5Var2.a);
        }
        if (rq3Var.H == 1) {
            rq3.a aVarD = rq3Var.d();
            aVarD.c = this;
            aVarD.d = rq3Var.f;
            rq3Var.H = 0;
            return;
        }
        if (obj == null) {
            map.put(this.a.a, objDeserialze);
            return;
        }
        if (objDeserialze == null && ((cls = this.a.m) == Byte.TYPE || cls == Short.TYPE || cls == Float.TYPE || cls == Double.TYPE)) {
            return;
        }
        setValue(obj, objDeserialze);
    }
}
