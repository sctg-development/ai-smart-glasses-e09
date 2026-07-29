package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class d40<T> {
    public final int a;
    public final Object[] b;
    public Object[] c;
    public int d;

    public interface a<T> extends tqc<T> {
        @Override // defpackage.tqc
        boolean test(T t);
    }

    public d40(int capacity) {
        this.a = capacity;
        Object[] objArr = new Object[capacity + 1];
        this.b = objArr;
        this.c = objArr;
    }

    public <U> boolean accept(oof<? super U> subscriber) {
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
                if (k0b.acceptFull(objArr2, subscriber)) {
                    return true;
                }
            }
            objArr = objArr[i];
        }
    }

    public void add(T value) {
        int i = this.a;
        int i2 = this.d;
        if (i2 == i) {
            Object[] objArr = new Object[i + 1];
            this.c[i] = objArr;
            this.c = objArr;
            i2 = 0;
        }
        this.c[i2] = value;
        this.d = i2 + 1;
    }

    public void forEachWhile(a<? super T> consumer) {
        int i = this.a;
        for (Object[] objArr = this.b; objArr != null; objArr = (Object[]) objArr[i]) {
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                if (obj == null) {
                    break;
                } else {
                    if (consumer.test(obj)) {
                        return;
                    }
                }
            }
        }
    }

    public void setFirst(T value) {
        this.b[0] = value;
    }

    public <U> boolean accept(wgb<? super U> observer) {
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
                if (k0b.acceptFull(objArr2, observer)) {
                    return true;
                }
            }
            objArr = objArr[i];
        }
    }

    public <S> void forEachWhile(S state, hz0<? super S, ? super T> consumer) throws Throwable {
        Object[] objArr = this.b;
        int i = this.a;
        while (true) {
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                if (obj == null || consumer.test(state, obj)) {
                    return;
                }
            }
            objArr = (Object[]) objArr[i];
        }
    }
}
