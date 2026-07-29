package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class du2<T> implements fu2<T> {
    public final List<String> a = new ArrayList();
    public T b;
    public hu2<T> c;
    public a d;

    public interface a {
        void onConstraintMet(@kya List<String> workSpecIds);

        void onConstraintNotMet(@kya List<String> workSpecIds);
    }

    public du2(hu2<T> tracker) {
        this.c = tracker;
    }

    private void updateCallback(@l1b a callback, @l1b T currentValue) {
        if (this.a.isEmpty() || callback == null) {
            return;
        }
        if (currentValue == null || b(currentValue)) {
            callback.onConstraintNotMet(this.a);
        } else {
            callback.onConstraintMet(this.a);
        }
    }

    public abstract boolean a(@kya rxh workSpec);

    public abstract boolean b(@kya T currentValue);

    public boolean isWorkSpecConstrained(@kya String workSpecId) {
        T t = this.b;
        return t != null && b(t) && this.a.contains(workSpecId);
    }

    @Override // defpackage.fu2
    public void onConstraintChanged(@l1b T newValue) {
        this.b = newValue;
        updateCallback(this.d, newValue);
    }

    public void replace(@kya Iterable<rxh> workSpecs) {
        this.a.clear();
        for (rxh rxhVar : workSpecs) {
            if (a(rxhVar)) {
                this.a.add(rxhVar.a);
            }
        }
        if (this.a.isEmpty()) {
            this.c.removeListener(this);
        } else {
            this.c.addListener(this);
        }
        updateCallback(this.d, this.b);
    }

    public void reset() {
        if (this.a.isEmpty()) {
            return;
        }
        this.a.clear();
        this.c.removeListener(this);
    }

    public void setCallback(@l1b a callback) {
        if (this.d != callback) {
            this.d = callback;
            updateCallback(callback, this.b);
        }
    }
}
