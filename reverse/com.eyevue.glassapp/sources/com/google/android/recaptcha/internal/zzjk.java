package com.google.android.recaptcha.internal;

import defpackage.g2;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzjk implements Iterable {
    public final String toString() {
        Iterator it = iterator();
        StringBuilder sb = new StringBuilder();
        sb.append(g2.k);
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(it.next());
            z = false;
        }
        sb.append(g2.l);
        return sb.toString();
    }
}
