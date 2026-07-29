package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@m2d
@ee3
@h8e
public final class as2 implements ld5<ku1> {

    public static final class a {
        public static final as2 a = new as2();

        private a() {
        }
    }

    public static as2 create() {
        return a.a;
    }

    public static ku1 provideCharacteristicPropertiesParser() {
        return (ku1) ypc.checkNotNullFromProvides(wr2.n());
    }

    @Override // defpackage.c0d
    public ku1 get() {
        return provideCharacteristicPropertiesParser();
    }
}
