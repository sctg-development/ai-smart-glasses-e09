package defpackage;

import androidx.media3.common.a;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h7h {
    public static final int e = 434;
    public final List<a> a;
    public final String b;
    public final rgg[] c;
    public final qjd d;

    public h7h(List<a> list, String str) {
        this.a = list;
        this.b = str;
        this.c = new rgg[list.size()];
        qjd qjdVar = new qjd(new qjd.b() { // from class: f7h
            @Override // qjd.b
            public final void consume(long j, o0c o0cVar) {
                this.a.lambda$new$0(j, o0cVar);
            }
        });
        this.d = qjdVar;
        qjdVar.setMaxSize(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(long j, o0c o0cVar) {
        kr1.consumeCcData(j, o0cVar, this.c);
    }

    public void consume(long j, o0c o0cVar) {
        if (o0cVar.bytesLeft() < 9) {
            return;
        }
        int i = o0cVar.readInt();
        int i2 = o0cVar.readInt();
        int unsignedByte = o0cVar.readUnsignedByte();
        if (i == 434 && i2 == 1195456820 && unsignedByte == 3) {
            this.d.add(j, o0cVar);
        }
    }

    public void createTracks(r85 r85Var, gtg.e eVar) {
        for (int i = 0; i < this.c.length; i++) {
            eVar.generateNewId();
            rgg rggVarTrack = r85Var.track(eVar.getTrackId(), 3);
            a aVar = this.a.get(i);
            String str = aVar.o;
            r80.checkArgument(hfa.z0.equals(str) || hfa.A0.equals(str), "Invalid closed caption MIME type provided: " + str);
            rggVarTrack.format(new a.b().setId(eVar.getFormatId()).setContainerMimeType(this.b).setSampleMimeType(str).setSelectionFlags(aVar.e).setLanguage(aVar.d).setAccessibilityChannel(aVar.L).setInitializationData(aVar.r).build());
            this.c[i] = rggVarTrack;
        }
    }
}
