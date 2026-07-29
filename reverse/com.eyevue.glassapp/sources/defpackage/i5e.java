package defpackage;

import com.polidea.rxandroidble3.scan.ScanFilter;
import com.polidea.rxandroidble3.scan.ScanSettings;

/* JADX INFO: loaded from: classes5.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class i5e implements f5e {
    public final wvd a;
    public final sy7 b;
    public final c5e c;
    public final vu d;

    @jp7
    public i5e(wvd wvdVar, sy7 sy7Var, c5e c5eVar, vu vuVar) {
        this.a = wvdVar;
        this.b = sy7Var;
        this.c = c5eVar;
        this.d = vuVar;
    }

    @Override // defpackage.f5e
    @smd(21)
    public e5e build(ScanSettings scanSettings, ScanFilter... scanFilterArr) {
        return new e5e(new o4e(this.a, this.b, this.d, scanSettings, new rs4(scanFilterArr), null), this.c.a(scanSettings.getCallbackType()));
    }
}
