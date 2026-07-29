package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class krg {
    @r88
    public static final <T> T readJson(@dza j78 j78Var, @dza a88 a88Var, @dza t04<? extends T> t04Var) {
        vj3 o98Var;
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(a88Var, "element");
        t08.checkNotNullParameter(t04Var, "deserializer");
        if (a88Var instanceof i98) {
            o98Var = new y98(j78Var, (i98) a88Var, null, null, 12, null);
        } else if (a88Var instanceof k78) {
            o98Var = new aa8(j78Var, (k78) a88Var);
        } else {
            if (!(a88Var instanceof y88) && !t08.areEqual(a88Var, f98.INSTANCE)) {
                throw new ixa();
            }
            o98Var = new o98(j78Var, (n98) a88Var, null, 4, null);
        }
        return (T) o98Var.decodeSerializableValue(t04Var);
    }

    public static final <T> T readPolymorphicJson(@dza j78 j78Var, @dza String str, @dza i98 i98Var, @dza t04<? extends T> t04Var) {
        t08.checkNotNullParameter(j78Var, "<this>");
        t08.checkNotNullParameter(str, "discriminator");
        t08.checkNotNullParameter(i98Var, "element");
        t08.checkNotNullParameter(t04Var, "deserializer");
        return (T) new y98(j78Var, i98Var, str, t04Var.getDescriptor()).decodeSerializableValue(t04Var);
    }
}
