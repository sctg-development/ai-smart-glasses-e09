package defpackage;

import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class al0 {
    public static final int b = 8;

    @l1b
    public fhb.e a;

    private boolean canSkipObu(fhb.d dVar, boolean z) {
        fhb.e eVar;
        int i = dVar.a;
        if (i == 2 || i == 15) {
            return true;
        }
        if (i == 3 && !z) {
            return false;
        }
        if ((i != 6 && i != 3) || (eVar = this.a) == null) {
            return false;
        }
        fhb.b bVar = fhb.b.parse(eVar, dVar);
        return (bVar == null || bVar.isDependedOn()) ? false : true;
    }

    private void updateSequenceHeaders(List<fhb.d> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).a == 1) {
                this.a = fhb.e.parse(list.get(i));
            }
        }
    }

    public void queueInputBuffer(ByteBuffer byteBuffer) {
        updateSequenceHeaders(fhb.split(byteBuffer));
    }

    public void reset() {
        this.a = null;
    }

    public int sampleLimitAfterSkippingNonReferenceFrame(ByteBuffer byteBuffer, boolean z) {
        List<fhb.d> listSplit = fhb.split(byteBuffer);
        updateSequenceHeaders(listSplit);
        int size = listSplit.size() - 1;
        int i = 0;
        while (size >= 0 && canSkipObu(listSplit.get(size), z)) {
            if (listSplit.get(size).a == 6 || listSplit.get(size).a == 3) {
                i++;
            }
            size--;
        }
        if (i > 1 || size + 1 >= 8) {
            return byteBuffer.limit();
        }
        return size >= 0 ? listSplit.get(size).b.limit() : byteBuffer.position();
    }
}
