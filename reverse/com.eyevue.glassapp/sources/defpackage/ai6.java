package defpackage;

import androidx.media3.common.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class ai6 implements rgg {
    public final rgg d;

    public ai6(rgg rggVar) {
        this.d = rggVar;
    }

    @Override // defpackage.rgg
    public void durationUs(long j) {
        this.d.durationUs(j);
    }

    @Override // defpackage.rgg
    public void format(a aVar) {
        this.d.format(aVar);
    }

    @Override // defpackage.rgg
    public int sampleData(eg3 eg3Var, int i, boolean z) throws IOException {
        return this.d.sampleData(eg3Var, i, z);
    }

    @Override // defpackage.rgg
    public void sampleMetadata(long j, int i, int i2, int i3, @l1b rgg.a aVar) {
        this.d.sampleMetadata(j, i, i2, i3, aVar);
    }

    @Override // defpackage.rgg
    public void sampleData(o0c o0cVar, int i) {
        this.d.sampleData(o0cVar, i);
    }

    @Override // defpackage.rgg
    public int sampleData(eg3 eg3Var, int i, boolean z, int i2) throws IOException {
        return this.d.sampleData(eg3Var, i, z, i2);
    }

    @Override // defpackage.rgg
    public void sampleData(o0c o0cVar, int i, int i2) {
        this.d.sampleData(o0cVar, i, i2);
    }
}
