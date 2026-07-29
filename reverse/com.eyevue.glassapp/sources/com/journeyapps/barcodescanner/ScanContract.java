package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.Intent;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mc;

/* JADX INFO: loaded from: classes5.dex */
public class ScanContract extends mc<ScanOptions, ScanIntentResult> {
    @Override // defpackage.mc
    @kya
    public Intent createIntent(@kya Context context, ScanOptions scanOptions) {
        return scanOptions.createScanIntent(context);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.mc
    public ScanIntentResult parseResult(int i, @l1b Intent intent) {
        return ScanIntentResult.parseActivityResult(i, intent);
    }
}
