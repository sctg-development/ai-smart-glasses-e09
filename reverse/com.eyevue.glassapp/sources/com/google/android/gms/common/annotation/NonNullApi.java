package com.google.android.gms.common.annotation;

import defpackage.wug;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes4.dex */
@Target({ElementType.TYPE, ElementType.PACKAGE})
@wug({ElementType.METHOD, ElementType.PARAMETER})
@KeepForSdk
@Documented
@Retention(RetentionPolicy.CLASS)
public @interface NonNullApi {
}
