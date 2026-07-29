package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class oj1 extends pj1 {
    public ArrayList<pj1> C;

    public oj1(char[] cArr) {
        super(cArr);
        this.C = new ArrayList<>();
    }

    public static pj1 allocate(char[] cArr) {
        return new oj1(cArr);
    }

    public void add(pj1 pj1Var) {
        this.C.add(pj1Var);
        if (tj1.d) {
            System.out.println("added element " + pj1Var + " to " + this);
        }
    }

    public pj1 get(String str) throws uj1 {
        Iterator<pj1> it = this.C.iterator();
        while (it.hasNext()) {
            qj1 qj1Var = (qj1) it.next();
            if (qj1Var.content().equals(str)) {
                return qj1Var.getValue();
            }
        }
        throw new uj1("no element for key <" + str + ">", this);
    }

    public nj1 getArray(String str) throws uj1 {
        pj1 pj1Var = get(str);
        if (pj1Var instanceof nj1) {
            return (nj1) pj1Var;
        }
        throw new uj1("no array found for key <" + str + ">, found [" + pj1Var.c() + "] : " + pj1Var, this);
    }

    public nj1 getArrayOrNull(String str) {
        pj1 orNull = getOrNull(str);
        if (orNull instanceof nj1) {
            return (nj1) orNull;
        }
        return null;
    }

    public boolean getBoolean(String str) throws uj1 {
        pj1 pj1Var = get(str);
        if (pj1Var instanceof xj1) {
            return ((xj1) pj1Var).getBoolean();
        }
        throw new uj1("no boolean found for key <" + str + ">, found [" + pj1Var.c() + "] : " + pj1Var, this);
    }

    public float getFloat(String str) throws uj1 {
        pj1 pj1Var = get(str);
        if (pj1Var != null) {
            return pj1Var.getFloat();
        }
        throw new uj1("no float found for key <" + str + ">, found [" + pj1Var.c() + "] : " + pj1Var, this);
    }

    public float getFloatOrNaN(String str) {
        pj1 orNull = getOrNull(str);
        if (orNull instanceof rj1) {
            return orNull.getFloat();
        }
        return Float.NaN;
    }

    public int getInt(String str) throws uj1 {
        pj1 pj1Var = get(str);
        if (pj1Var != null) {
            return pj1Var.getInt();
        }
        throw new uj1("no int found for key <" + str + ">, found [" + pj1Var.c() + "] : " + pj1Var, this);
    }

    public sj1 getObject(String str) throws uj1 {
        pj1 pj1Var = get(str);
        if (pj1Var instanceof sj1) {
            return (sj1) pj1Var;
        }
        throw new uj1("no object found for key <" + str + ">, found [" + pj1Var.c() + "] : " + pj1Var, this);
    }

    public sj1 getObjectOrNull(String str) {
        pj1 orNull = getOrNull(str);
        if (orNull instanceof sj1) {
            return (sj1) orNull;
        }
        return null;
    }

    public pj1 getOrNull(String str) {
        Iterator<pj1> it = this.C.iterator();
        while (it.hasNext()) {
            qj1 qj1Var = (qj1) it.next();
            if (qj1Var.content().equals(str)) {
                return qj1Var.getValue();
            }
        }
        return null;
    }

    public String getString(String str) throws uj1 {
        pj1 pj1Var = get(str);
        if (pj1Var instanceof wj1) {
            return pj1Var.content();
        }
        throw new uj1("no string found for key <" + str + ">, found [" + (pj1Var != null ? pj1Var.c() : null) + "] : " + pj1Var, this);
    }

    public String getStringOrNull(String str) {
        pj1 orNull = getOrNull(str);
        if (orNull instanceof wj1) {
            return orNull.content();
        }
        return null;
    }

    public boolean has(String str) {
        for (pj1 pj1Var : this.C) {
            if ((pj1Var instanceof qj1) && ((qj1) pj1Var).content().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<String> names() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (pj1 pj1Var : this.C) {
            if (pj1Var instanceof qj1) {
                arrayList.add(((qj1) pj1Var).content());
            }
        }
        return arrayList;
    }

    public void put(String str, pj1 pj1Var) {
        Iterator<pj1> it = this.C.iterator();
        while (it.hasNext()) {
            qj1 qj1Var = (qj1) it.next();
            if (qj1Var.content().equals(str)) {
                qj1Var.set(pj1Var);
                return;
            }
        }
        this.C.add((qj1) qj1.allocate(str, pj1Var));
    }

    public void putNumber(String str, float f) {
        put(str, new rj1(f));
    }

    public void remove(String str) {
        ArrayList arrayList = new ArrayList();
        for (pj1 pj1Var : this.C) {
            if (((qj1) pj1Var).content().equals(str)) {
                arrayList.add(pj1Var);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.C.remove((pj1) it.next());
        }
    }

    public int size() {
        return this.C.size();
    }

    @Override // defpackage.pj1
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (pj1 pj1Var : this.C) {
            if (sb.length() > 0) {
                sb.append("; ");
            }
            sb.append(pj1Var);
        }
        return super.toString() + " = <" + ((Object) sb) + " >";
    }

    public String getStringOrNull(int i) {
        pj1 orNull = getOrNull(i);
        if (orNull instanceof wj1) {
            return orNull.content();
        }
        return null;
    }

    public float getFloat(int i) throws uj1 {
        pj1 pj1Var = get(i);
        if (pj1Var != null) {
            return pj1Var.getFloat();
        }
        throw new uj1("no float at index " + i, this);
    }

    public int getInt(int i) throws uj1 {
        pj1 pj1Var = get(i);
        if (pj1Var != null) {
            return pj1Var.getInt();
        }
        throw new uj1("no int at index " + i, this);
    }

    public pj1 getOrNull(int i) {
        if (i < 0 || i >= this.C.size()) {
            return null;
        }
        return this.C.get(i);
    }

    public pj1 get(int i) throws uj1 {
        if (i >= 0 && i < this.C.size()) {
            return this.C.get(i);
        }
        throw new uj1("no element at index " + i, this);
    }

    public nj1 getArray(int i) throws uj1 {
        pj1 pj1Var = get(i);
        if (pj1Var instanceof nj1) {
            return (nj1) pj1Var;
        }
        throw new uj1("no array at index " + i, this);
    }

    public boolean getBoolean(int i) throws uj1 {
        pj1 pj1Var = get(i);
        if (pj1Var instanceof xj1) {
            return ((xj1) pj1Var).getBoolean();
        }
        throw new uj1("no boolean at index " + i, this);
    }

    public sj1 getObject(int i) throws uj1 {
        pj1 pj1Var = get(i);
        if (pj1Var instanceof sj1) {
            return (sj1) pj1Var;
        }
        throw new uj1("no object at index " + i, this);
    }

    public String getString(int i) throws uj1 {
        pj1 pj1Var = get(i);
        if (pj1Var instanceof wj1) {
            return pj1Var.content();
        }
        throw new uj1("no string at index " + i, this);
    }
}
