package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class x45 {
    public final List<oi9<?>> a = new ArrayList();

    private oi9<Throwable> allOfTheMatchers() {
        return this.a.size() == 1 ? cast(this.a.get(0)) : f03.allOf(castedMatchers());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private oi9<Throwable> cast(oi9<?> oi9Var) {
        return oi9Var;
    }

    private List<oi9<? super Throwable>> castedMatchers() {
        return new ArrayList(this.a);
    }

    public void a(oi9<?> oi9Var) {
        this.a.add(oi9Var);
    }

    public oi9<Throwable> b() {
        return q58.isThrowable(allOfTheMatchers());
    }

    public boolean c() {
        return !this.a.isEmpty();
    }
}
