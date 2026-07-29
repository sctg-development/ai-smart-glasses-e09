package defpackage;

import android.util.SparseArray;
import ux8.a;

/* JADX INFO: loaded from: classes5.dex */
public class ux8<T extends a> implements sx8 {
    public volatile T a;
    public final SparseArray<T> b = new SparseArray<>();
    public Boolean c;
    public final b<T> d;

    public interface a {
        int getId();

        void onInfoValid(@kya kb1 kb1Var);
    }

    public interface b<T extends a> {
        T create(int i);
    }

    public ux8(b<T> bVar) {
        this.d = bVar;
    }

    @kya
    public T a(@kya rf4 rf4Var, @l1b kb1 kb1Var) {
        T t = (T) this.d.create(rf4Var.getId());
        synchronized (this) {
            try {
                if (this.a == null) {
                    this.a = t;
                } else {
                    this.b.put(rf4Var.getId(), t);
                }
                if (kb1Var != null) {
                    t.onInfoValid(kb1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }

    @l1b
    public T b(@kya rf4 rf4Var, @l1b kb1 kb1Var) {
        T t;
        int id = rf4Var.getId();
        synchronized (this) {
            try {
                t = (this.a == null || this.a.getId() != id) ? null : this.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (t == null) {
            t = this.b.get(id);
        }
        return (t == null && isAlwaysRecoverAssistModel()) ? (T) a(rf4Var, kb1Var) : t;
    }

    @kya
    public T c(@kya rf4 rf4Var, @l1b kb1 kb1Var) {
        T t;
        int id = rf4Var.getId();
        synchronized (this) {
            try {
                if (this.a == null || this.a.getId() != id) {
                    t = this.b.get(id);
                    this.b.remove(id);
                } else {
                    t = this.a;
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (t == null) {
            t = (T) this.d.create(id);
            if (kb1Var != null) {
                t.onInfoValid(kb1Var);
            }
        }
        return t;
    }

    @Override // defpackage.sx8
    public boolean isAlwaysRecoverAssistModel() {
        Boolean bool = this.c;
        return bool != null && bool.booleanValue();
    }

    @Override // defpackage.sx8
    public void setAlwaysRecoverAssistModel(boolean z) {
        this.c = Boolean.valueOf(z);
    }

    @Override // defpackage.sx8
    public void setAlwaysRecoverAssistModelIfNotSet(boolean z) {
        if (this.c == null) {
            this.c = Boolean.valueOf(z);
        }
    }
}
