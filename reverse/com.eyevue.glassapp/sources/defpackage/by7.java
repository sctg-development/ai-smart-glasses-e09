package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public final class by7 {
    private by7() {
    }

    public static List<s12> getClientInterceptors() {
        return zu6.a();
    }

    public static List<lke> getServerInterceptors() {
        return zu6.b();
    }

    public static List<xke.a> getServerStreamTracerFactories() {
        return zu6.c();
    }

    public static void setInterceptorsTracers(List<s12> list, List<lke> list2, List<xke.a> list3) {
        zu6.d(list, list2, list3);
    }
}
