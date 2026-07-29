package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nmeasureTime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n1#1,139:1\n63#1,3:140\n135#1,3:143\n*S KotlinDebug\n*F\n+ 1 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n24#1:140,3\n95#1:143,3\n*E\n"})
public final class ny9 {
    @noh(markerClass = {o65.class})
    @nxe(version = "1.9")
    public static final long measureTime(@dza dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "block");
        long jM3366markNowz9LOYto = nbg.b.b.m3366markNowz9LOYto();
        dm6Var.invoke();
        return nbg.b.a.m3371elapsedNowUwyO8pc(jM3366markNowz9LOYto);
    }

    @dza
    @noh(markerClass = {o65.class})
    @nxe(version = "1.9")
    public static final <T> ccg<T> measureTimedValue(@dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "block");
        return new ccg<>(dm6Var.invoke(), nbg.b.a.m3371elapsedNowUwyO8pc(nbg.b.b.m3366markNowz9LOYto()), null);
    }

    @noh(markerClass = {o65.class})
    @nxe(version = "1.9")
    public static final long measureTime(@dza nbg nbgVar, @dza dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(nbgVar, "<this>");
        t08.checkNotNullParameter(dm6Var, "block");
        xag xagVarMarkNow = nbgVar.markNow();
        dm6Var.invoke();
        return xagVarMarkNow.mo1517elapsedNowUwyO8pc();
    }

    @dza
    @noh(markerClass = {o65.class})
    @nxe(version = "1.9")
    public static final <T> ccg<T> measureTimedValue(@dza nbg nbgVar, @dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(nbgVar, "<this>");
        t08.checkNotNullParameter(dm6Var, "block");
        return new ccg<>(dm6Var.invoke(), nbgVar.markNow().mo1517elapsedNowUwyO8pc(), null);
    }

    @noh(markerClass = {o65.class})
    @nxe(version = "1.9")
    public static final long measureTime(@dza nbg.b bVar, @dza dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(bVar, "<this>");
        t08.checkNotNullParameter(dm6Var, "block");
        long jM3366markNowz9LOYto = bVar.m3366markNowz9LOYto();
        dm6Var.invoke();
        return nbg.b.a.m3371elapsedNowUwyO8pc(jM3366markNowz9LOYto);
    }

    @dza
    @noh(markerClass = {o65.class})
    @nxe(version = "1.9")
    public static final <T> ccg<T> measureTimedValue(@dza nbg.b bVar, @dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(bVar, "<this>");
        t08.checkNotNullParameter(dm6Var, "block");
        return new ccg<>(dm6Var.invoke(), nbg.b.a.m3371elapsedNowUwyO8pc(bVar.m3366markNowz9LOYto()), null);
    }
}
