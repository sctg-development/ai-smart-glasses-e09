package defpackage;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
public class bbf extends an {
    public bbf(qzf qzfVar) {
        super(qzfVar);
    }

    @Override // defpackage.an
    public Collection<Field> b(tyb tybVar) {
        Collection<Field> collectionB = super.b(tybVar);
        String strValue = ((jl6) tybVar.getAnnotation(jl6.class)).value();
        ArrayList arrayList = new ArrayList();
        for (Field field : collectionB) {
            if (Arrays.asList(((dg3) field.getAnnotation(dg3.class)).value()).contains(strValue)) {
                arrayList.add(field);
            }
        }
        return arrayList;
    }

    @Override // defpackage.an
    public Collection<ek6> c(tyb tybVar) {
        Collection<ek6> collectionC = super.c(tybVar);
        String strValue = ((jl6) tybVar.getAnnotation(jl6.class)).value();
        ArrayList arrayList = new ArrayList();
        for (ek6 ek6Var : collectionC) {
            if (Arrays.asList(((dg3) ek6Var.getAnnotation(dg3.class)).value()).contains(strValue)) {
                arrayList.add(ek6Var);
            }
        }
        return arrayList;
    }

    @Override // defpackage.an
    public Collection<Field> d(tyb tybVar) {
        Collection<Field> collectionD = super.d(tybVar);
        String strValue = ((jl6) tybVar.getAnnotation(jl6.class)).value();
        ArrayList arrayList = new ArrayList();
        for (Field field : collectionD) {
            if (Arrays.asList(((bg3) field.getAnnotation(bg3.class)).value()).contains(strValue)) {
                arrayList.add(field);
            }
        }
        return arrayList;
    }

    @Override // defpackage.an
    public Collection<ek6> e(tyb tybVar) {
        Collection<ek6> collectionE = super.e(tybVar);
        String strValue = ((jl6) tybVar.getAnnotation(jl6.class)).value();
        ArrayList arrayList = new ArrayList();
        for (ek6 ek6Var : collectionE) {
            if (Arrays.asList(((bg3) ek6Var.getAnnotation(bg3.class)).value()).contains(strValue)) {
                arrayList.add(ek6Var);
            }
        }
        return arrayList;
    }
}
