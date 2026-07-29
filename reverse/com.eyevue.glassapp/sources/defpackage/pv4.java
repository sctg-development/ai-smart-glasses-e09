package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public class pv4 implements y2b {
    public final Class<?> a;
    public final Enum[] b;

    public pv4(Class<?> cls) {
        this.a = cls;
        this.b = (Enum[]) cls.getEnumConstants();
    }

    @Override // defpackage.y2b
    public <T> T deserialze(rq3 rq3Var, Type type, Object obj) {
        try {
            v48 v48Var = rq3Var.e;
            int i = v48Var.a;
            if (i == 2) {
                int iIntValue = v48Var.intValue();
                v48Var.nextToken(16);
                if (iIntValue >= 0) {
                    Object[] objArr = this.b;
                    if (iIntValue <= objArr.length) {
                        return (T) objArr[iIntValue];
                    }
                }
                throw new t48("parse enum " + this.a.getName() + " error, value : " + iIntValue);
            }
            if (i == 4) {
                String strStringVal = v48Var.stringVal();
                v48Var.nextToken(16);
                if (strStringVal.length() == 0) {
                    return null;
                }
                return (T) Enum.valueOf(this.a, strStringVal);
            }
            if (i == 8) {
                v48Var.nextToken(16);
                return null;
            }
            throw new t48("parse enum " + this.a.getName() + " error, value : " + rq3Var.parse());
        } catch (t48 e) {
            throw e;
        } catch (Exception e2) {
            throw new t48(e2.getMessage(), e2);
        }
    }
}
