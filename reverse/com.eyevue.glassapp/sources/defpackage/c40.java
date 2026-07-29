package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class c40<T> {
    public final int a;
    public final Object[] b;
    public Object[] c;
    public int d;

    public interface a<T> extends sqc<T> {
        @Override // defpackage.sqc
        boolean test(T t);
    }

    public c40(int i) {
        this.a = i;
        Object[] objArr = new Object[i + 1];
        this.b = objArr;
        this.c = objArr;
    }

    public <U> boolean accept(oof<? super U> oofVar) {
        Object[] objArr = this.b;
        int i = this.a;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i2 = 0; i2 < i; i2++) {
                Object[] objArr2 = objArr[i2];
                if (objArr2 == null) {
                    break;
                }
                if (j0b.acceptFull(objArr2, oofVar)) {
                    return true;
                }
            }
            objArr = objArr[i];
        }
    }

    public void add(T t) {
        int i = this.a;
        int i2 = this.d;
        if (i2 == i) {
            Object[] objArr = new Object[i + 1];
            this.c[i] = objArr;
            this.c = objArr;
            i2 = 0;
        }
        this.c[i2] = t;
        this.d = i2 + 1;
    }

    public void forEachWhile(a<? super T> aVar) {
        int i = this.a;
        for (Object[] objArr = this.b; objArr != null; objArr = (Object[]) objArr[i]) {
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                if (obj == null) {
                    break;
                } else {
                    if (aVar.test(obj)) {
                        return;
                    }
                }
            }
        }
    }

    public void setFirst(T t) {
        this.b[0] = t;
    }

    public <U> boolean accept(vgb<? super U> vgbVar) {
        Object[] objArr = this.b;
        int i = this.a;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i2 = 0; i2 < i; i2++) {
                Object[] objArr2 = objArr[i2];
                if (objArr2 == null) {
                    break;
                }
                if (j0b.acceptFull(objArr2, vgbVar)) {
                    return true;
                }
            }
            objArr = objArr[i];
        }
    }

    public <S> void forEachWhile(S s, iz0<? super S, ? super T> iz0Var) throws Exception {
        Object[] objArr = this.b;
        int i = this.a;
        while (true) {
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                if (obj == null || iz0Var.test(s, obj)) {
                    return;
                }
            }
            objArr = (Object[]) objArr[i];
        }
    }
}
