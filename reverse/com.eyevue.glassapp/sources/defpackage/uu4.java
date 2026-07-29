package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@aoc(qualifier = ssc.class)
@Documented
@Retention(RetentionPolicy.RUNTIME)
@to7
public @interface uu4 {
    String[] value();
}
