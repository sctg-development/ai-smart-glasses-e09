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
public @interface o6e {
    public static final String Z = "none";
    public static final String a0 = "custom";
    public static final String b0 = "io.reactivex:computation";
    public static final String c0 = "io.reactivex:io";
    public static final String d0 = "io.reactivex:new-thread";
    public static final String e0 = "io.reactivex:trampoline";
    public static final String f0 = "io.reactivex:single";

    String value();
}
