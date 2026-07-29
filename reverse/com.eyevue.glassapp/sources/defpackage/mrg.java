package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class mrg {

    @dza
    public static final String a = "primitive";

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ <T extends a88> T cast(a88 a88Var, String str, dm6<String> dm6Var) {
        t08.checkNotNullParameter(a88Var, "value");
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(dm6Var, "path");
        t08.reifiedOperationMarker(3, "T");
        if (a88Var != 0) {
            return a88Var;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Expected ");
        t08.reifiedOperationMarker(4, "T");
        sb.append(sdd.getOrCreateKotlinClass(a88.class).getSimpleName());
        sb.append(", but had ");
        sb.append(sdd.getOrCreateKotlinClass(a88Var.getClass()).getSimpleName());
        sb.append(" as the serialized body of ");
        sb.append(str);
        sb.append(" at element: ");
        sb.append(dm6Var.invoke());
        throw q88.JsonDecodingException(-1, sb.toString(), a88Var.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getRequiresTopLevelTag(hhe hheVar) {
        return (hheVar.getKind() instanceof ptc) || hheVar.getKind() == whe.b.a;
    }

    @dza
    @r88
    public static final <T> a88 writeJson(@dza j78 j78Var, T t, @dza gie<? super T> gieVar) {
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(gieVar, "serializer");
        final gdd.h hVar = new gdd.h();
        new z98(j78Var, new gm6() { // from class: lrg
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return mrg.writeJson$lambda$0(hVar, (a88) obj);
            }
        }).encodeSerializableValue(gieVar, t);
        T t2 = hVar.a;
        if (t2 != null) {
            return (a88) t2;
        }
        t08.throwUninitializedPropertyAccessException("result");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final u1h writeJson$lambda$0(gdd.h hVar, a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "it");
        hVar.a = a88Var;
        return u1h.a;
    }
}
