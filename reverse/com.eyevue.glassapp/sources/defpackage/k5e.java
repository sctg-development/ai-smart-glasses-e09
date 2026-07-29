package defpackage;

import com.polidea.rxandroidble3.scan.ScanFilter;
import com.polidea.rxandroidble3.scan.ScanSettings;

/* JADX INFO: loaded from: classes5.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class k5e implements f5e {
    public final wvd a;
    public final sy7 b;
    public final c5e c;
    public final vu d;

    @jp7
    public k5e(wvd wvdVar, sy7 sy7Var, c5e c5eVar, vu vuVar) {
        this.a = wvdVar;
        this.b = sy7Var;
        this.c = c5eVar;
        this.d = vuVar;
    }

    private static boolean areFiltersSpecified(ScanFilter[] scanFilterArr) {
        boolean zIsAllFieldsEmpty = true;
        for (ScanFilter scanFilter : scanFilterArr) {
            zIsAllFieldsEmpty &= scanFilter.isAllFieldsEmpty();
        }
        return !zIsAllFieldsEmpty;
    }

    @Override // defpackage.f5e
    @smd(21)
    public e5e build(ScanSettings scanSettings, ScanFilter... scanFilterArr) {
        boolean zAreFiltersSpecified = areFiltersSpecified(scanFilterArr);
        boolean z = scanSettings.getCallbackType() != 1;
        wfb<xwd, xwd> wfbVarIdentityTransformer = cgb.identityTransformer();
        if (z && !zAreFiltersSpecified) {
            zwd.d("ScanSettings.callbackType != CALLBACK_TYPE_ALL_MATCHES but no (or only empty) filters are specified. Falling back to callbackType emulation.", new Object[0]);
            wfbVarIdentityTransformer = this.c.a(scanSettings.getCallbackType());
            scanSettings = scanSettings.copyWithCallbackType(1);
        }
        return new e5e(new o4e(this.a, this.b, this.d, scanSettings, new rs4(new l4e[0]), scanFilterArr), wfbVarIdentityTransformer);
    }
}
