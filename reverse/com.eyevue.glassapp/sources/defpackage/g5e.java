package defpackage;

import com.polidea.rxandroidble3.scan.ScanFilter;
import com.polidea.rxandroidble3.scan.ScanSettings;

/* JADX INFO: loaded from: classes5.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class g5e implements f5e {
    public final wvd a;
    public final sy7 b;
    public final c5e c;

    public class a implements wfb<xwd, xwd> {
        public final /* synthetic */ wfb a;
        public final /* synthetic */ wfb b;

        public a(wfb wfbVar, wfb wfbVar2) {
            this.a = wfbVar;
            this.b = wfbVar2;
        }

        @Override // defpackage.wfb
        /* JADX INFO: renamed from: apply */
        public deb<xwd> apply2(c4b<xwd> c4bVar) {
            return c4bVar.compose(this.a).compose(this.b);
        }
    }

    @jp7
    public g5e(wvd wvdVar, sy7 sy7Var, c5e c5eVar) {
        this.a = wvdVar;
        this.b = sy7Var;
        this.c = c5eVar;
    }

    @Override // defpackage.f5e
    public e5e build(ScanSettings scanSettings, ScanFilter... scanFilterArr) {
        return new e5e(new n4e(this.a, this.b, new rs4(scanFilterArr)), new a(this.c.b(scanSettings.getScanMode()), this.c.a(scanSettings.getCallbackType())));
    }
}
