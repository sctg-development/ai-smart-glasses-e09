package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE})
@oxf(allowedTargets = {oz.CLASS})
@Retention(RetentionPolicy.RUNTIME)
@nxe(version = "1.3")
public @interface si3 {
    @fb8(name = "c")
    String c() default "";

    @fb8(name = "f")
    String f() default "";

    @fb8(name = "i")
    int[] i() default {};

    @fb8(name = w32.j)
    int[] l() default {};

    @fb8(name = "m")
    String m() default "";

    @fb8(name = "n")
    String[] n() default {};

    @fb8(name = w32.h)
    String[] s() default {};

    @fb8(name = "v")
    int v() default 1;
}
