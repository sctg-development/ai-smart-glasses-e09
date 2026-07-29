package defpackage;

import okio.Buffer;

/* JADX INFO: loaded from: classes6.dex */
public class ekb implements wyh {
    public static final int a = 4096;
    public static final int b = 1048576;

    @Override // defpackage.wyh
    public vyh allocate(int i) {
        return new dkb(new Buffer(), Math.min(1048576, Math.max(4096, i)));
    }
}
