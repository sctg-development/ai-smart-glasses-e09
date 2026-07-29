package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class sl0 {

    @dza
    public static final sl0 a = new sl0();

    private sl0() {
    }

    @k1b
    public final <T> T getManager(@dza Context context, @dza String str, @dza gm6<? super Context, ? extends T> gm6Var) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(str, "tag");
        t08.checkNotNullParameter(gm6Var, "manager");
        try {
            return gm6Var.invoke(context);
        } catch (NoClassDefFoundError unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("Unable to find adservices code, check manifest for uses-library tag, versionS=");
            sb.append(ah.a.extServicesVersionS());
            return null;
        }
    }
}
