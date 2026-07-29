package defpackage;

import androidx.media3.common.a;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class dce {
    public final List<a> a;
    public final String b;
    public final rgg[] c;
    public final qjd d = new qjd(new qjd.b() { // from class: cce
        @Override // qjd.b
        public final void consume(long j, o0c o0cVar) {
            this.a.lambda$new$0(j, o0cVar);
        }
    });

    public dce(List<a> list, String str) {
        this.a = list;
        this.b = str;
        this.c = new rgg[list.size()];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(long j, o0c o0cVar) {
        kr1.consume(j, o0cVar, this.c);
    }

    public void clear() {
        this.d.flush();
    }

    public void consume(long j, o0c o0cVar) {
        this.d.add(j, o0cVar);
    }

    public void createTracks(r85 r85Var, gtg.e eVar) {
        for (int i = 0; i < this.c.length; i++) {
            eVar.generateNewId();
            rgg rggVarTrack = r85Var.track(eVar.getTrackId(), 3);
            a aVar = this.a.get(i);
            String str = aVar.o;
            r80.checkArgument(hfa.z0.equals(str) || hfa.A0.equals(str), "Invalid closed caption MIME type provided: " + str);
            String formatId = aVar.a;
            if (formatId == null) {
                formatId = eVar.getFormatId();
            }
            rggVarTrack.format(new a.b().setId(formatId).setContainerMimeType(this.b).setSampleMimeType(str).setSelectionFlags(aVar.e).setLanguage(aVar.d).setAccessibilityChannel(aVar.L).setInitializationData(aVar.r).build());
            this.c[i] = rggVarTrack;
        }
    }

    public void flush() {
        this.d.flush();
    }

    public void setReorderingQueueSize(int i) {
        this.d.setMaxSize(i);
    }
}
