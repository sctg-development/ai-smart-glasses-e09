package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class a23 implements Serializable {
    public int a;

    public a23(int value) {
        this.a = value;
    }

    public void add(int delta) {
        this.a += delta;
    }

    public int addAndGet(int delta) {
        int i = this.a + delta;
        this.a = i;
        return i;
    }

    public boolean equals(@tv1 Object obj) {
        return (obj instanceof a23) && ((a23) obj).a == this.a;
    }

    public int get() {
        return this.a;
    }

    public int getAndSet(int newValue) {
        int i = this.a;
        this.a = newValue;
        return i;
    }

    public int hashCode() {
        return this.a;
    }

    public void set(int newValue) {
        this.a = newValue;
    }

    public String toString() {
        return Integer.toString(this.a);
    }
}
