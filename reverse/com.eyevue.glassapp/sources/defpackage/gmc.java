package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class gmc {
    public static final /* synthetic */ <Base, T extends Base> void subclass(fmc<? super Base> fmcVar, tc8<T> tc8Var) {
        t08.checkNotNullParameter(fmcVar, "<this>");
        t08.checkNotNullParameter(tc8Var, "serializer");
        t08.reifiedOperationMarker(4, "T");
        fmcVar.subclass(sdd.getOrCreateKotlinClass(Object.class), tc8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ <Base, T extends Base> void subclass(fmc<? super Base> fmcVar, wb8<T> wb8Var) {
        t08.checkNotNullParameter(fmcVar, "<this>");
        t08.checkNotNullParameter(wb8Var, "clazz");
        t08.reifiedOperationMarker(6, "T");
        kd9.voidMagicApiCall("kotlinx.serialization.serializer.simple");
        fmcVar.subclass(wb8Var, kje.serializer((uc8) null));
    }
}
