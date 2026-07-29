package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class rua {
    public static kd7 a;

    public static kd7 get() {
        kd7 kd7Var = a;
        if (kd7Var != null) {
            return kd7Var;
        }
        throw new IllegalStateException("INetworkKit not initialized");
    }

    public static void init(kd7 kd7Var) {
        a = kd7Var;
    }
}
