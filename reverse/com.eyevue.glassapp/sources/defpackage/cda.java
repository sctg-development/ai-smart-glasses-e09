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
@aqd(mz.RUNTIME)
public @interface cda {

    public static final class a {
        @qz3(level = uz3.WARNING, message = "Bytecode version had no significant use in Kotlin metadata and it will be removed in a future version.")
        public static /* synthetic */ void bv$annotations() {
        }

        @nxe(version = "1.2")
        public static /* synthetic */ void pn$annotations() {
        }

        @nxe(version = "1.1")
        public static /* synthetic */ void xi$annotations() {
        }
    }

    @fb8(name = "bv")
    int[] bv() default {1, 0, 3};

    @fb8(name = "d1")
    String[] d1() default {};

    @fb8(name = "d2")
    String[] d2() default {};

    @fb8(name = "k")
    int k() default 1;

    @fb8(name = "mv")
    int[] mv() default {};

    @fb8(name = "pn")
    String pn() default "";

    @fb8(name = "xi")
    int xi() default 0;

    @fb8(name = "xs")
    String xs() default "";
}
