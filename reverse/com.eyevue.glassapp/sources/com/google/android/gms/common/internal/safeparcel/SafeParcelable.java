package com.google.android.gms.common.internal.safeparcel;

import android.os.Parcelable;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public interface SafeParcelable extends Parcelable {

    @kya
    public static final String NULL = "SAFE_PARCELABLE_NULL_STRING";

    public @interface Class {
        @kya
        String creator();

        boolean creatorIsFinal() default true;

        boolean doNotParcelTypeDefaultValues() default false;

        boolean validate() default false;
    }

    public @interface Constructor {
    }

    public @interface Field {
        @kya
        String defaultValue() default "SAFE_PARCELABLE_NULL_STRING";

        @kya
        String defaultValueUnchecked() default "SAFE_PARCELABLE_NULL_STRING";

        @kya
        String getter() default "SAFE_PARCELABLE_NULL_STRING";

        int id();

        @kya
        String type() default "SAFE_PARCELABLE_NULL_STRING";
    }

    public @interface Indicator {
        @kya
        String getter() default "SAFE_PARCELABLE_NULL_STRING";
    }

    public @interface Param {
        int id();
    }

    public @interface RemovedParam {
        @kya
        String defaultValue() default "SAFE_PARCELABLE_NULL_STRING";

        @kya
        String defaultValueUnchecked() default "SAFE_PARCELABLE_NULL_STRING";

        int id();
    }

    public @interface Reserved {
        @kya
        int[] value();
    }

    public @interface VersionField {
        @kya
        String getter() default "SAFE_PARCELABLE_NULL_STRING";

        int id();

        @kya
        String type() default "SAFE_PARCELABLE_NULL_STRING";
    }
}
