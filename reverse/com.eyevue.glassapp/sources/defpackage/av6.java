package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class av6 {
    public static volatile av6 b;
    public final Set<tr8> a = new HashSet();

    public static av6 getInstance() {
        av6 av6Var = b;
        if (av6Var == null) {
            synchronized (av6.class) {
                try {
                    av6Var = b;
                    if (av6Var == null) {
                        av6Var = new av6();
                        b = av6Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return av6Var;
    }

    public Set<tr8> a() {
        Set<tr8> setUnmodifiableSet;
        synchronized (this.a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.a);
        }
        return setUnmodifiableSet;
    }

    public void registerVersion(String str, String str2) {
        synchronized (this.a) {
            this.a.add(tr8.a(str, str2));
        }
    }
}
