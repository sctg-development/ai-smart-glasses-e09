package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class jud extends yff {
    public final yff a;
    public final Object b;
    public final List<ek6> c;

    public jud(yff yffVar, List<ek6> list, Object obj) {
        this.a = yffVar;
        this.c = list;
        this.b = obj;
    }

    @Override // defpackage.yff
    public void evaluate() throws Exception {
        ArrayList arrayList = new ArrayList();
        try {
            this.a.evaluate();
            Iterator<ek6> it = this.c.iterator();
            while (it.hasNext()) {
                try {
                    it.next().invokeExplosively(this.b, new Object[0]);
                } catch (Throwable th) {
                    arrayList.add(th);
                }
            }
        } catch (Throwable th2) {
            try {
                arrayList.add(th2);
                Iterator<ek6> it2 = this.c.iterator();
                while (it2.hasNext()) {
                    try {
                        it2.next().invokeExplosively(this.b, new Object[0]);
                    } catch (Throwable th3) {
                        arrayList.add(th3);
                    }
                }
            } catch (Throwable th4) {
                Iterator<ek6> it3 = this.c.iterator();
                while (it3.hasNext()) {
                    try {
                        it3.next().invokeExplosively(this.b, new Object[0]);
                    } catch (Throwable th5) {
                        arrayList.add(th5);
                    }
                }
                throw th4;
            }
        }
        lna.assertEmpty(arrayList);
    }
}
