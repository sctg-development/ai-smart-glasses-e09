package okhttp3.internal.cache;

import defpackage.ah8;
import defpackage.dza;
import defpackage.gm6;
import defpackage.t08;
import defpackage.u1h;
import java.io.IOException;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes7.dex */
public final class DiskLruCache$newJournalWriter$faultHidingSink$1 extends ah8 implements gm6<IOException, u1h> {
    final /* synthetic */ DiskLruCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskLruCache$newJournalWriter$faultHidingSink$1(DiskLruCache diskLruCache) {
        super(1);
        this.this$0 = diskLruCache;
    }

    @Override // defpackage.gm6
    public /* bridge */ /* synthetic */ u1h invoke(IOException iOException) {
        invoke2(iOException);
        return u1h.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@dza IOException iOException) {
        t08.checkNotNullParameter(iOException, "it");
        DiskLruCache diskLruCache = this.this$0;
        if (!Util.assertionsEnabled || Thread.holdsLock(diskLruCache)) {
            this.this$0.hasJournalErrors = true;
            return;
        }
        throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + diskLruCache);
    }
}
