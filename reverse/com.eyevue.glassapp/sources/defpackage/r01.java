package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@Target({ElementType.ANNOTATION_TYPE})
public @interface r01 {
    String attribute();

    String method();

    Class type();
}
