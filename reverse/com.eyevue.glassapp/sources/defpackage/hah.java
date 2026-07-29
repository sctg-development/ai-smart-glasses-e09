package defpackage;

import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class hah<K, A> extends pp0<K, A> {
    public final A i;

    public hah(sb9<A> sb9Var) {
        this(sb9Var, null);
    }

    @Override // defpackage.pp0
    public float b() {
        return 1.0f;
    }

    @Override // defpackage.pp0
    public A getValue() {
        sb9<A> sb9Var = this.e;
        A a = this.i;
        return sb9Var.getValueInternal(0.0f, 0.0f, a, a, getProgress(), getProgress(), getProgress());
    }

    @Override // defpackage.pp0
    public void notifyListeners() {
        if (this.e != null) {
            super.notifyListeners();
        }
    }

    @Override // defpackage.pp0
    public void setProgress(float f) {
        this.d = f;
    }

    public hah(sb9<A> sb9Var, @l1b A a) {
        super(Collections.emptyList());
        setValueCallback(sb9Var);
        this.i = a;
    }

    @Override // defpackage.pp0
    public A getValue(pf8<K> pf8Var, float f) {
        return getValue();
    }
}
