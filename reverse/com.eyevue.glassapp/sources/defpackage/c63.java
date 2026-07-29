package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class c63 {
    public final Context a;
    public final t22 b;
    public final t22 c;

    @ip7
    public c63(Context context, @joh t22 t22Var, @dia t22 t22Var2) {
        this.a = context;
        this.b = t22Var;
        this.c = t22Var2;
    }

    public b63 a(String str) {
        return b63.create(this.a, this.b, this.c, str);
    }
}
