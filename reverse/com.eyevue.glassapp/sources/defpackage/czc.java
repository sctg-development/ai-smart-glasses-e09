package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@n85
public @interface czc {

    public enum a {
        DEFAULT,
        SIGNED,
        FIXED
    }

    a intEncoding() default a.DEFAULT;

    int tag();
}
