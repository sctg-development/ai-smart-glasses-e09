package androidx.compose.ui.draw;

import androidx.compose.ui.e;
import defpackage.dza;
import defpackage.gm6;
import defpackage.lk1;
import defpackage.lv2;
import defpackage.mk1;
import defpackage.nk1;
import defpackage.u1h;
import defpackage.vh4;
import defpackage.wh4;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    @dza
    public static final lk1 CacheDrawModifierNode(@dza gm6<? super nk1, vh4> gm6Var) {
        return new mk1(new nk1(), gm6Var);
    }

    @dza
    public static final e drawBehind(@dza e eVar, @dza gm6<? super wh4, u1h> gm6Var) {
        return eVar.then(new DrawBehindElement(gm6Var));
    }

    @dza
    public static final e drawWithCache(@dza e eVar, @dza gm6<? super nk1, vh4> gm6Var) {
        return eVar.then(new DrawWithCacheElement(gm6Var));
    }

    @dza
    public static final e drawWithContent(@dza e eVar, @dza gm6<? super lv2, u1h> gm6Var) {
        return eVar.then(new DrawWithContentElement(gm6Var));
    }
}
