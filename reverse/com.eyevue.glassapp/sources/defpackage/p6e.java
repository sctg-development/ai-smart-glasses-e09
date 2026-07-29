package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.CONSTRUCTOR, ElementType.METHOD, ElementType.TYPE})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface p6e {
    public static final String g0 = "none";
    public static final String h0 = "custom";
    public static final String i0 = "io.reactivex:computation";
    public static final String j0 = "io.reactivex:io";
    public static final String k0 = "io.reactivex:new-thread";
    public static final String l0 = "io.reactivex:trampoline";
    public static final String m0 = "io.reactivex:single";

    String value();
}
