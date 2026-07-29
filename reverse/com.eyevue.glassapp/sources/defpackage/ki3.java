package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
public final class ki3 {

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.CLASS)
    public @interface a {
        @hh8(prefix = "class Renderer{Object[] $childrenArray(){return ", suffix = ";}}", value = "JAVA")
        @gya
        String childrenArray() default "";

        @hh8(prefix = "class Renderer{boolean $hasChildren(){return ", suffix = ";}}", value = "JAVA")
        @gya
        String hasChildren() default "";

        @hh8(prefix = "class Renderer{String $text(){return ", suffix = ";}}", value = "JAVA")
        @gya
        String text() default "";
    }

    private ki3() {
        throw new AssertionError("Debug should not be instantiated");
    }
}
