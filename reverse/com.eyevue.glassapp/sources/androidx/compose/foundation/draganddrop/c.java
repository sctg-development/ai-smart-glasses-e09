package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.e;
import defpackage.dza;
import defpackage.gm6;
import defpackage.hg4;
import defpackage.qg4;
import defpackage.u55;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    @dza
    @u55
    public static final e dragAndDropTarget(@dza e eVar, @dza gm6<? super hg4, Boolean> gm6Var, @dza qg4 qg4Var) {
        return eVar.then(new DropTargetElement(gm6Var, qg4Var));
    }
}
