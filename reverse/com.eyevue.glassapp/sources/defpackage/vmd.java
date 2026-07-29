package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.ANNOTATION_TYPE})
@oxf(allowedTargets = {oz.ANNOTATION_CLASS, oz.CLASS, oz.FIELD, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.CONSTRUCTOR})
@Retention(RetentionPolicy.SOURCE)
@aqd(mz.SOURCE)
public @interface vmd {
    String enforcement();

    String name();
}
