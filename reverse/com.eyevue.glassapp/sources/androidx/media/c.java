package androidx.media;

import android.content.Context;
import defpackage.kya;
import defpackage.smd;

/* JADX INFO: loaded from: classes3.dex */
@smd(21)
public class c extends e {
    public c(Context context) {
        super(context);
        this.a = context;
    }

    private boolean hasMediaControlPermission(@kya b.c cVar) {
        return getContext().checkPermission(e.f, cVar.getPid(), cVar.getUid()) == 0;
    }

    @Override // androidx.media.e, androidx.media.b.a
    public boolean isTrustedForMediaControl(@kya b.c cVar) {
        return hasMediaControlPermission(cVar) || super.isTrustedForMediaControl(cVar);
    }
}
