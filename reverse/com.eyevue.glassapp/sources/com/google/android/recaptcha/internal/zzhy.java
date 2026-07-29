package com.google.android.recaptcha.internal;

import defpackage.a80;
import defpackage.d92;
import defpackage.dza;
import defpackage.t82;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhy {

    @dza
    private List zza = t82.emptyList();

    public final long zza(@dza long[] jArr) {
        Iterator it = d92.plus((Collection) this.zza, (Iterable) a80.toList(jArr)).iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = Long.valueOf(((Number) next).longValue() ^ ((Number) it.next()).longValue());
        }
        return ((Number) next).longValue();
    }

    public final void zzb(@dza long[] jArr) {
        this.zza = a80.toList(jArr);
    }
}
