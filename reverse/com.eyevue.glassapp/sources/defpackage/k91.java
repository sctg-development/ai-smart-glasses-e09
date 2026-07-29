package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class k91 extends uyb {
    @Override // defpackage.uyb
    public List<boc> getValueSources(tyb tybVar) {
        return Arrays.asList(boc.forValue("true", Boolean.TRUE), boc.forValue("false", Boolean.FALSE));
    }
}
