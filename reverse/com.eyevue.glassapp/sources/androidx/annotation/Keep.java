package androidx.annotation;

import defpackage.aqd;
import defpackage.mz;
import defpackage.oxf;
import defpackage.oz;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.PACKAGE, ElementType.TYPE, ElementType.ANNOTATION_TYPE, ElementType.CONSTRUCTOR, ElementType.METHOD, ElementType.FIELD})
@oxf(allowedTargets = {oz.FILE, oz.ANNOTATION_CLASS, oz.CLASS, oz.ANNOTATION_CLASS, oz.CONSTRUCTOR, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.FIELD})
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface Keep {
}
