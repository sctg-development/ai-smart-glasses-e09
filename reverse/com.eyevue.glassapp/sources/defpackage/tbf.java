package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class tbf extends rbf {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final long g;
    public final List<b> h;
    public final boolean i;
    public final long j;
    public final int k;
    public final int l;
    public final int m;

    public static final class b {
        public final int a;
        public final long b;
        public final long c;

        private b(int i, long j, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }
    }

    private tbf(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<b> list, boolean z5, long j4, int i, int i2, int i3) {
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = j2;
        this.g = j3;
        this.h = Collections.unmodifiableList(list);
        this.i = z5;
        this.j = j4;
        this.k = i;
        this.l = i2;
        this.m = i3;
    }

    public static tbf a(o0c o0cVar, long j, tcg tcgVar) {
        List list;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        long j3;
        int unsignedShort;
        int unsignedByte;
        int unsignedByte2;
        boolean z4;
        boolean z5;
        long unsignedInt;
        long unsignedInt2 = o0cVar.readUnsignedInt();
        boolean z6 = (o0cVar.readUnsignedByte() & 128) != 0;
        List listEmptyList = Collections.emptyList();
        if (z6) {
            list = listEmptyList;
            z = false;
            z2 = false;
            j2 = ij1.b;
            z3 = false;
            j3 = ij1.b;
            unsignedShort = 0;
            unsignedByte = 0;
            unsignedByte2 = 0;
            z4 = false;
        } else {
            int unsignedByte3 = o0cVar.readUnsignedByte();
            boolean z7 = (unsignedByte3 & 128) != 0;
            boolean z8 = (unsignedByte3 & 64) != 0;
            boolean z9 = (unsignedByte3 & 32) != 0;
            boolean z10 = (unsignedByte3 & 16) != 0;
            long jB = (!z8 || z10) ? ij1.b : mbg.b(o0cVar, j);
            if (!z8) {
                int unsignedByte4 = o0cVar.readUnsignedByte();
                ArrayList arrayList = new ArrayList(unsignedByte4);
                for (int i = 0; i < unsignedByte4; i++) {
                    int unsignedByte5 = o0cVar.readUnsignedByte();
                    long jB2 = !z10 ? mbg.b(o0cVar, j) : ij1.b;
                    arrayList.add(new b(unsignedByte5, jB2, tcgVar.adjustTsTimestamp(jB2)));
                }
                listEmptyList = arrayList;
            }
            if (z9) {
                long unsignedByte6 = o0cVar.readUnsignedByte();
                boolean z11 = (128 & unsignedByte6) != 0;
                unsignedInt = ((((unsignedByte6 & 1) << 32) | o0cVar.readUnsignedInt()) * 1000) / 90;
                z5 = z11;
            } else {
                z5 = false;
                unsignedInt = ij1.b;
            }
            unsignedShort = o0cVar.readUnsignedShort();
            z4 = z8;
            unsignedByte = o0cVar.readUnsignedByte();
            unsignedByte2 = o0cVar.readUnsignedByte();
            list = listEmptyList;
            long j4 = jB;
            z3 = z5;
            j3 = unsignedInt;
            z2 = z10;
            z = z7;
            j2 = j4;
        }
        return new tbf(unsignedInt2, z6, z, z4, z2, j2, tcgVar.adjustTsTimestamp(j2), list, z3, j3, unsignedShort, unsignedByte, unsignedByte2);
    }

    @Override // defpackage.rbf
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f + ", programSplicePlaybackPositionUs= " + this.g + " }";
    }
}
