package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class vr8 {

    public interface a<T> {
        String extract(T t);
    }

    private vr8() {
    }

    public static oj2<?> create(String str, String str2) {
        return oj2.intoSet(tr8.a(str, str2), (Class<tr8>) tr8.class);
    }

    public static oj2<?> fromContext(final String str, final a<Context> aVar) {
        return oj2.intoSetBuilder(tr8.class).add(iz3.required((Class<?>) Context.class)).factory(new dk2() { // from class: ur8
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return vr8.lambda$fromContext$0(str, aVar, wj2Var);
            }
        }).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ tr8 lambda$fromContext$0(String str, a aVar, wj2 wj2Var) {
        return tr8.a(str, aVar.extract((Context) wj2Var.get(Context.class)));
    }
}
