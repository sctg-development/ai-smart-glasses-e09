package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class xka implements xpf {
    public static final int b = 2;
    public static final int c = 8;
    public static final int d = 1885436268;
    public static final int e = 1937011815;
    public static final int f = 1987343459;
    public final o0c a = new o0c();

    private static d93 parseVttCueBox(o0c o0cVar, int i) {
        CharSequence charSequenceB = null;
        d93.c cVarA = null;
        while (i > 0) {
            r80.checkArgument(i >= 8, "Incomplete vtt cue box header found.");
            int i2 = o0cVar.readInt();
            int i3 = o0cVar.readInt();
            int i4 = i2 - 8;
            String strFromUtf8Bytes = x8h.fromUtf8Bytes(o0cVar.getData(), o0cVar.getPosition(), i4);
            o0cVar.skipBytes(i4);
            i = (i - 8) - i4;
            if (i3 == 1937011815) {
                cVarA = tqh.a(strFromUtf8Bytes);
            } else if (i3 == 1885436268) {
                charSequenceB = tqh.b(null, strFromUtf8Bytes.trim(), Collections.emptyList());
            }
        }
        if (charSequenceB == null) {
            charSequenceB = "";
        }
        return cVarA != null ? cVarA.setText(charSequenceB).build() : tqh.newCueForText(charSequenceB);
    }

    @Override // defpackage.xpf
    public int getCueReplacementBehavior() {
        return 2;
    }

    @Override // defpackage.xpf
    public void parse(byte[] bArr, int i, int i2, xpf.b bVar, qu2<m93> qu2Var) {
        this.a.reset(bArr, i2 + i);
        this.a.setPosition(i);
        ArrayList arrayList = new ArrayList();
        while (this.a.bytesLeft() > 0) {
            r80.checkArgument(this.a.bytesLeft() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int i3 = this.a.readInt();
            if (this.a.readInt() == 1987343459) {
                arrayList.add(parseVttCueBox(this.a, i3 - 8));
            } else {
                this.a.skipBytes(i3 - 8);
            }
        }
        qu2Var.accept(new m93(arrayList, ij1.b, ij1.b));
    }
}
