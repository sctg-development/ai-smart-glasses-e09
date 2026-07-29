package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class bc0 implements Iterable<sb0>, Cloneable {
    public static final String C = "";
    public static final int d = 4;
    public static final int e = 2;
    public static final String[] f = new String[0];
    public static final int m = -1;
    public int a = 0;
    public String[] b;
    public String[] c;

    public class a implements Iterator<sb0> {
        public int a = 0;

        public a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < bc0.this.a;
        }

        @Override // java.util.Iterator
        public void remove() {
            bc0 bc0Var = bc0.this;
            int i = this.a - 1;
            this.a = i;
            bc0Var.remove(i);
        }

        @Override // java.util.Iterator
        public sb0 next() {
            bc0 bc0Var = bc0.this;
            String[] strArr = bc0Var.c;
            int i = this.a;
            String str = strArr[i];
            String str2 = bc0Var.b[i];
            if (str == null) {
                str = "";
            }
            sb0 sb0Var = new sb0(str2, str, bc0Var);
            this.a++;
            return sb0Var;
        }
    }

    public bc0() {
        String[] strArr = f;
        this.b = strArr;
        this.c = strArr;
    }

    private void add(String str, String str2) {
        checkCapacity(this.a + 1);
        String[] strArr = this.b;
        int i = this.a;
        strArr[i] = str;
        this.c[i] = str2;
        this.a = i + 1;
    }

    public static String c(String str) {
        return str == null ? "" : str;
    }

    private void checkCapacity(int i) {
        z9h.isTrue(i >= this.a);
        String[] strArr = this.b;
        int length = strArr.length;
        if (length >= i) {
            return;
        }
        int i2 = length >= 4 ? this.a * 2 : 4;
        if (i <= i2) {
            i = i2;
        }
        this.b = copyOf(strArr, i);
        this.c = copyOf(this.c, i);
    }

    private static String[] copyOf(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i));
        return strArr2;
    }

    private int indexOfKeyIgnoreCase(String str) {
        z9h.notNull(str);
        for (int i = 0; i < this.a; i++) {
            if (str.equalsIgnoreCase(this.b[i])) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void remove(int i) {
        z9h.isFalse(i >= this.a);
        int i2 = (this.a - i) - 1;
        if (i2 > 0) {
            String[] strArr = this.b;
            int i3 = i + 1;
            System.arraycopy(strArr, i3, strArr, i, i2);
            String[] strArr2 = this.c;
            System.arraycopy(strArr2, i3, strArr2, i, i2);
        }
        int i4 = this.a - 1;
        this.a = i4;
        this.b[i4] = null;
        this.c[i4] = null;
    }

    public void addAll(bc0 bc0Var) {
        if (bc0Var.size() == 0) {
            return;
        }
        checkCapacity(this.a + bc0Var.a);
        Iterator<sb0> it = bc0Var.iterator();
        while (it.hasNext()) {
            put(it.next());
        }
    }

    public int d(String str) {
        z9h.notNull(str);
        for (int i = 0; i < this.a; i++) {
            if (str.equals(this.b[i])) {
                return i;
            }
        }
        return -1;
    }

    public void e(String str, String str2) {
        int iIndexOfKeyIgnoreCase = indexOfKeyIgnoreCase(str);
        if (iIndexOfKeyIgnoreCase == -1) {
            add(str, str2);
            return;
        }
        this.c[iIndexOfKeyIgnoreCase] = str2;
        if (this.b[iIndexOfKeyIgnoreCase].equals(str)) {
            return;
        }
        this.b[iIndexOfKeyIgnoreCase] = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        bc0 bc0Var = (bc0) obj;
        if (this.a == bc0Var.a && Arrays.equals(this.b, bc0Var.b)) {
            return Arrays.equals(this.c, bc0Var.c);
        }
        return false;
    }

    public String get(String str) {
        int iD = d(str);
        return iD == -1 ? "" : c(this.c[iD]);
    }

    public String getIgnoreCase(String str) {
        int iIndexOfKeyIgnoreCase = indexOfKeyIgnoreCase(str);
        return iIndexOfKeyIgnoreCase == -1 ? "" : c(this.c[iIndexOfKeyIgnoreCase]);
    }

    public boolean hasKey(String str) {
        return d(str) != -1;
    }

    public boolean hasKeyIgnoreCase(String str) {
        return indexOfKeyIgnoreCase(str) != -1;
    }

    public int hashCode() {
        return (((this.a * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c);
    }

    @Override // java.lang.Iterable
    public Iterator<sb0> iterator() {
        return new a();
    }

    public void normalize() {
        for (int i = 0; i < this.a; i++) {
            String[] strArr = this.b;
            strArr[i] = wya.lowerCase(strArr[i]);
        }
    }

    public bc0 put(String str, String str2) {
        int iD = d(str);
        if (iD != -1) {
            this.c[iD] = str2;
        } else {
            add(str, str2);
        }
        return this;
    }

    public void removeIgnoreCase(String str) {
        int iIndexOfKeyIgnoreCase = indexOfKeyIgnoreCase(str);
        if (iIndexOfKeyIgnoreCase != -1) {
            remove(iIndexOfKeyIgnoreCase);
        }
    }

    public int size() {
        return this.a;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public bc0 m879clone() {
        try {
            bc0 bc0Var = (bc0) super.clone();
            bc0Var.a = this.a;
            this.b = copyOf(this.b, this.a);
            this.c = copyOf(this.c, this.a);
            return bc0Var;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    public bc0 put(String str, boolean z) {
        if (z) {
            e(str, null);
        } else {
            remove(str);
        }
        return this;
    }

    public bc0 put(sb0 sb0Var) {
        z9h.notNull(sb0Var);
        put(sb0Var.getKey(), sb0Var.getValue());
        sb0Var.c = this;
        return this;
    }

    public void remove(String str) {
        int iD = d(str);
        if (iD != -1) {
            remove(iD);
        }
    }
}
