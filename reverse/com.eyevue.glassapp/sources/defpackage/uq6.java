package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class uq6<TranscodeType> extends tog<uq6<TranscodeType>, TranscodeType> {
    @kya
    public static <TranscodeType> uq6<TranscodeType> with(int i) {
        return new uq6().transition(i);
    }

    @kya
    public static <TranscodeType> uq6<TranscodeType> withNoTransition() {
        return new uq6().dontTransition();
    }

    @kya
    public static <TranscodeType> uq6<TranscodeType> with(@kya qih.a aVar) {
        return new uq6().transition(aVar);
    }

    @kya
    public static <TranscodeType> uq6<TranscodeType> with(@kya nog<? super TranscodeType> nogVar) {
        return new uq6().transition(nogVar);
    }
}
