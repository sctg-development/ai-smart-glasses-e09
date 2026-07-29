package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
@iha
public abstract class my4 {
    @i0d
    @dsa("SQLITE_DB_NAME")
    public static String b() {
        return n7e.c;
    }

    @i0d
    @p3f
    @dsa("PACKAGE_NAME")
    public static String d(Context context) {
        return context.getPackageName();
    }

    @i0d
    @dsa("SCHEMA_VERSION")
    public static int e() {
        return n7e.h1;
    }

    @i0d
    public static ly4 f() {
        return ly4.f;
    }

    @t01
    public abstract q12 a(dzd dzdVar);

    @t01
    public abstract ky4 c(dzd dzdVar);

    @t01
    public abstract zsf g(dzd dzdVar);
}
