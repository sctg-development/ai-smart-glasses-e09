package defpackage;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nDeadKeyCombiner.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeadKeyCombiner.android.kt\nandroidx/compose/foundation/text/DeadKeyCombiner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class hi3 {
    public static final int b = 8;

    @k1b
    public Integer a;

    @k1b
    /* JADX INFO: renamed from: consume-ZmokQxo, reason: not valid java name */
    public final Integer m2182consumeZmokQxo(@dza KeyEvent keyEvent) {
        int iM5026getUtf16CodePointZmokQxo = wd8.m5026getUtf16CodePointZmokQxo(keyEvent);
        if ((Integer.MIN_VALUE & iM5026getUtf16CodePointZmokQxo) != 0) {
            this.a = Integer.valueOf(iM5026getUtf16CodePointZmokQxo & Integer.MAX_VALUE);
            return null;
        }
        Integer num = this.a;
        if (num == null) {
            return Integer.valueOf(iM5026getUtf16CodePointZmokQxo);
        }
        this.a = null;
        Integer numValueOf = Integer.valueOf(KeyCharacterMap.getDeadChar(num.intValue(), iM5026getUtf16CodePointZmokQxo));
        Integer num2 = numValueOf.intValue() != 0 ? numValueOf : null;
        return num2 == null ? Integer.valueOf(iM5026getUtf16CodePointZmokQxo) : num2;
    }
}
