package defpackage;

import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class tka implements p85, lbe {
    public static final int J = 1;
    public static final int K = 2;
    public static final int L = 4;
    public static final int M = 8;
    public static final int N = 16;
    public static final int O = 32;
    public static final int P = 64;
    public static final int Q = 128;

    @Deprecated
    public static final u85 R = new u85() { // from class: ska
        @Override // defpackage.u85
        public final p85[] createExtractors() {
            return tka.lambda$static$1();
        }
    };
    public static final int S = 0;
    public static final int T = 1;
    public static final int U = 2;
    public static final int V = 3;
    public static final int W = 0;
    public static final int X = 1;
    public static final int Y = 2;
    public static final long Z = 262144;
    public static final long a0 = 10485760;
    public boolean A;
    public long B;
    public r85 C;
    public b[] D;
    public long[][] E;
    public int F;
    public long G;
    public int H;

    @l1b
    public sja I;
    public final xpf.a d;
    public final int e;
    public final o0c f;
    public final o0c g;
    public final o0c h;
    public final o0c i;
    public final ArrayDeque<pka.b> j;
    public final qbe k;
    public final List<ada.a> l;
    public qk7<y7f> m;
    public int n;
    public int o;
    public long p;
    public int q;

    @l1b
    public o0c r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public static final class b {
        public final hgg a;
        public final sgg b;
        public final rgg c;

        @l1b
        public final psg d;
        public int e;

        public b(hgg hggVar, sgg sggVar, rgg rggVar) {
            this.a = hggVar;
            this.b = sggVar;
            this.c = rggVar;
            this.d = hfa.W.equals(hggVar.g.o) ? new psg() : null;
        }
    }

    @Deprecated
    public tka() {
        this(xpf.a.a, 16);
    }

    private static int brandToFileType(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] calculateAccumulatedSampleSizes(b[] bVarArr) {
        long[][] jArr = new long[bVarArr.length][];
        int[] iArr = new int[bVarArr.length];
        long[] jArr2 = new long[bVarArr.length];
        boolean[] zArr = new boolean[bVarArr.length];
        for (int i = 0; i < bVarArr.length; i++) {
            jArr[i] = new long[bVarArr[i].b.b];
            jArr2[i] = bVarArr[i].b.f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < bVarArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < bVarArr.length; i4++) {
                if (!zArr[i4]) {
                    long j3 = jArr2[i4];
                    if (j3 <= j2) {
                        i3 = i4;
                        j2 = j3;
                    }
                }
            }
            int i5 = iArr[i3];
            long[] jArr3 = jArr[i3];
            jArr3[i5] = j;
            sgg sggVar = bVarArr[i3].b;
            j += (long) sggVar.d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr3.length) {
                jArr2[i3] = sggVar.f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    private boolean canReadWithinGopSampleDependencies(androidx.media3.common.a aVar) {
        if (Objects.equals(aVar.o, hfa.j)) {
            return (this.e & 32) != 0;
        }
        return Objects.equals(aVar.o, hfa.l) && (this.e & 128) != 0;
    }

    public static int codecsToParseWithinGopSampleDependenciesAsFlags(int i) {
        int i2 = (i & 1) != 0 ? 32 : 0;
        return (i & 2) != 0 ? i2 | 128 : i2;
    }

    private void enterReadingAtomHeaderState() {
        this.n = 0;
        this.q = 0;
    }

    private List<Integer> getAuxiliaryTrackTypesForAuxiliaryTracks(ada adaVar) {
        List<Integer> auxiliaryTrackTypesFromMap = ((dy9) r80.checkStateNotNull(cea.findMdtaMetadataEntryWithKey(adaVar, dy9.h))).getAuxiliaryTrackTypesFromMap();
        ArrayList arrayList = new ArrayList(auxiliaryTrackTypesFromMap.size());
        for (int i = 0; i < auxiliaryTrackTypesFromMap.size(); i++) {
            int iIntValue = auxiliaryTrackTypesFromMap.get(i).intValue();
            int i2 = 1;
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    i2 = 3;
                    if (iIntValue != 2) {
                        i2 = iIntValue != 3 ? 0 : 4;
                    }
                } else {
                    i2 = 2;
                }
            }
            arrayList.add(Integer.valueOf(i2));
        }
        return arrayList;
    }

    private static int getSynchronizationSampleIndex(sgg sggVar, long j) {
        int indexOfEarlierOrEqualSynchronizationSample = sggVar.getIndexOfEarlierOrEqualSynchronizationSample(j);
        return indexOfEarlierOrEqualSynchronizationSample == -1 ? sggVar.getIndexOfLaterOrEqualSynchronizationSample(j) : indexOfEarlierOrEqualSynchronizationSample;
    }

    private int getTrackIndexOfNextReadSample(long j) {
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        boolean z2 = true;
        long j4 = Long.MAX_VALUE;
        while (true) {
            b[] bVarArr = this.D;
            if (i3 >= bVarArr.length) {
                break;
            }
            b bVar = bVarArr[i3];
            int i4 = bVar.e;
            sgg sggVar = bVar.b;
            if (i4 != sggVar.b) {
                long j5 = sggVar.c[i4];
                long j6 = ((long[][]) x8h.castNonNull(this.E))[i3][i4];
                long j7 = j5 - j;
                boolean z3 = j7 < 0 || j7 >= 262144;
                if ((!z3 && z2) || (z3 == z2 && j7 < j4)) {
                    z2 = z3;
                    j4 = j7;
                    i2 = i3;
                    j3 = j6;
                }
                if (j6 < j2) {
                    z = z3;
                    i = i3;
                    j2 = j6;
                }
            }
            i3++;
        }
        return (j2 == Long.MAX_VALUE || !z || j3 < j2 + 10485760) ? i2 : i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$newFactory$0(xpf.a aVar) {
        return new p85[]{new tka(aVar)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ hgg lambda$processMoovAtom$2(hgg hggVar) {
        return hggVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$static$1() {
        return new p85[]{new tka(xpf.a.a, 16)};
    }

    private static long maybeAdjustSeekOffset(sgg sggVar, long j, long j2) {
        int synchronizationSampleIndex = getSynchronizationSampleIndex(sggVar, j);
        return synchronizationSampleIndex == -1 ? j2 : Math.min(sggVar.c[synchronizationSampleIndex], j2);
    }

    private void maybeSetDefaultSampleOffsetForAuxiliaryTracks(ada adaVar) {
        dy9 dy9VarFindMdtaMetadataEntryWithKey = cea.findMdtaMetadataEntryWithKey(adaVar, dy9.i);
        if (dy9VarFindMdtaMetadataEntryWithKey == null || dy9VarFindMdtaMetadataEntryWithKey.b[0] != 0) {
            return;
        }
        this.B = this.z + 16;
    }

    private void maybeSkipRemainingMetaAtomHeaderBytes(q85 q85Var) throws IOException {
        this.h.reset(8);
        q85Var.peekFully(this.h.getData(), 0, 8);
        ya1.maybeSkipRemainingMetaBoxHeaderBytes(this.h);
        q85Var.skipFully(this.h.getPosition());
        q85Var.resetPeekPosition();
    }

    public static u85 newFactory(final xpf.a aVar) {
        return new u85() { // from class: qka
            @Override // defpackage.u85
            public final p85[] createExtractors() {
                return tka.lambda$newFactory$0(aVar);
            }
        };
    }

    private void processAtomEnded(long j) throws b1c {
        while (!this.j.isEmpty() && this.j.peek().W1 == j) {
            pka.b bVarPop = this.j.pop();
            if (bVarPop.a == 1836019574) {
                processMoovAtom(bVarPop);
                this.j.clear();
                if (!this.y) {
                    this.n = 2;
                }
            } else if (!this.j.isEmpty()) {
                this.j.peek().add(bVarPop);
            }
        }
        if (this.n != 2) {
            enterReadingAtomHeaderState();
        }
    }

    private void processEndOfStreamReadingAtomHeader() {
        if (this.H != 2 || (this.e & 2) == 0) {
            return;
        }
        rgg rggVarTrack = this.C.track(0, 4);
        sja sjaVar = this.I;
        rggVarTrack.format(new androidx.media3.common.a.b().setMetadata(sjaVar == null ? null : new ada(sjaVar)).build());
        this.C.endTracks();
        this.C.seekMap(new lbe.b(ij1.b));
    }

    private static int processFtypAtom(o0c o0cVar) {
        o0cVar.setPosition(8);
        int iBrandToFileType = brandToFileType(o0cVar.readInt());
        if (iBrandToFileType != 0) {
            return iBrandToFileType;
        }
        o0cVar.skipBytes(4);
        while (o0cVar.bytesLeft() > 0) {
            int iBrandToFileType2 = brandToFileType(o0cVar.readInt());
            if (iBrandToFileType2 != 0) {
                return iBrandToFileType2;
            }
        }
        return 0;
    }

    private void processMoovAtom(pka.b bVar) throws b1c {
        List<Integer> list;
        ada adaVar;
        ada adaVar2;
        ada adaVar3;
        String str;
        int i;
        pka.b containerBoxOfType = bVar.getContainerBoxOfType(1835365473);
        List<Integer> arrayList = new ArrayList<>();
        int i2 = 1;
        if (containerBoxOfType != null) {
            ada mdtaFromMeta = ya1.parseMdtaFromMeta(containerBoxOfType);
            if (this.A) {
                r80.checkStateNotNull(mdtaFromMeta);
                maybeSetDefaultSampleOffsetForAuxiliaryTracks(mdtaFromMeta);
                arrayList = getAuxiliaryTrackTypesForAuxiliaryTracks(mdtaFromMeta);
            } else if (shouldSeekToAxteAtom(mdtaFromMeta)) {
                this.y = true;
                return;
            }
            adaVar = mdtaFromMeta;
            list = arrayList;
        } else {
            list = arrayList;
            adaVar = null;
        }
        ArrayList arrayList2 = new ArrayList();
        boolean z = this.H == 1;
        eq6 eq6Var = new eq6();
        pka.c leafBoxOfType = bVar.getLeafBoxOfType(pka.p1);
        if (leafBoxOfType != null) {
            ada udta = ya1.parseUdta(leafBoxOfType);
            eq6Var.setFromMetadata(udta);
            adaVar2 = udta;
        } else {
            adaVar2 = null;
        }
        ada adaVar4 = new ada(ya1.parseMvhd(((pka.c) r80.checkNotNull(bVar.getLeafBoxOfType(pka.r0))).W1));
        ada adaVar5 = adaVar2;
        List<sgg> traks = ya1.parseTraks(bVar, eq6Var, ij1.b, null, (this.e & 1) != 0, z, new bn6() { // from class: rka
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return tka.lambda$processMoovAtom$2((hgg) obj);
            }
        });
        if (this.A) {
            r80.checkState(list.size() == traks.size(), String.format(Locale.US, "The number of auxiliary track types from metadata (%d) is not same as the number of auxiliary tracks (%d)", Integer.valueOf(list.size()), Integer.valueOf(traks.size())));
        }
        String containerMimeType = gfa.getContainerMimeType(traks);
        int i3 = 0;
        int size = -1;
        int i4 = 0;
        long jMax = ij1.b;
        while (i3 < traks.size()) {
            sgg sggVar = traks.get(i3);
            if (sggVar.b == 0) {
                str = containerMimeType;
                i = i2;
                adaVar3 = adaVar5;
            } else {
                hgg hggVar = sggVar.a;
                int i5 = i4 + 1;
                b bVar2 = new b(hggVar, sggVar, this.C.track(i4, hggVar.b));
                String str2 = containerMimeType;
                long j = hggVar.e;
                if (j == ij1.b) {
                    j = sggVar.h;
                }
                bVar2.c.durationUs(j);
                adaVar3 = adaVar5;
                jMax = Math.max(jMax, j);
                int i6 = hfa.W.equals(hggVar.g.o) ? sggVar.e * 16 : sggVar.e + 30;
                androidx.media3.common.a.b bVarBuildUpon = hggVar.g.buildUpon();
                bVarBuildUpon.setMaxInputSize(i6);
                if (hggVar.b == 2) {
                    int i7 = hggVar.g.f;
                    if ((this.e & 8) != 0) {
                        i7 |= size == -1 ? 1 : 2;
                    }
                    if (this.A) {
                        i7 |= 32768;
                        bVarBuildUpon.setAuxiliaryTrackType(list.get(i3).intValue());
                    }
                    bVarBuildUpon.setRoleFlags(i7);
                }
                cea.setFormatGaplessInfo(hggVar.b, eq6Var, bVarBuildUpon);
                cea.setFormatMetadata(hggVar.b, adaVar, bVarBuildUpon, hggVar.g.l, this.l.isEmpty() ? null : new ada(this.l), adaVar3, adaVar4);
                str = str2;
                bVarBuildUpon.setContainerMimeType(str);
                bVar2.c.format(bVarBuildUpon.build());
                if (hggVar.b == 2 && size == -1) {
                    size = arrayList2.size();
                }
                arrayList2.add(bVar2);
                i4 = i5;
                i = 1;
            }
            i3 += i;
            containerMimeType = str;
            adaVar5 = adaVar3;
            traks = traks;
            i2 = i;
        }
        this.F = size;
        this.G = jMax;
        b[] bVarArr = (b[]) arrayList2.toArray(new b[0]);
        this.D = bVarArr;
        this.E = calculateAccumulatedSampleSizes(bVarArr);
        this.C.endTracks();
        this.C.seekMap(this);
    }

    private void processUnparsedAtom(long j) {
        if (this.o == 1836086884) {
            int i = this.q;
            this.I = new sja(0L, j, ij1.b, j + ((long) i), this.p - ((long) i));
        }
    }

    private boolean readAtomHeader(q85 q85Var) throws IOException {
        pka.b bVarPeek;
        if (this.q == 0) {
            if (!q85Var.readFully(this.i.getData(), 0, 8, true)) {
                processEndOfStreamReadingAtomHeader();
                return false;
            }
            this.q = 8;
            this.i.setPosition(0);
            this.p = this.i.readUnsignedInt();
            this.o = this.i.readInt();
        }
        long j = this.p;
        if (j == 1) {
            q85Var.readFully(this.i.getData(), 8, 8);
            this.q += 8;
            this.p = this.i.readUnsignedLongToLong();
        } else if (j == 0) {
            long length = q85Var.getLength();
            if (length == -1 && (bVarPeek = this.j.peek()) != null) {
                length = bVarPeek.W1;
            }
            if (length != -1) {
                this.p = (length - q85Var.getPosition()) + ((long) this.q);
            }
        }
        if (this.p < this.q) {
            throw b1c.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
        }
        if (shouldParseContainerAtom(this.o)) {
            long position = q85Var.getPosition();
            long j2 = this.p;
            int i = this.q;
            long j3 = (position + j2) - ((long) i);
            if (j2 != i && this.o == 1835365473) {
                maybeSkipRemainingMetaAtomHeaderBytes(q85Var);
            }
            this.j.push(new pka.b(this.o, j3));
            if (this.p == this.q) {
                processAtomEnded(j3);
            } else {
                enterReadingAtomHeaderState();
            }
        } else if (shouldParseLeafAtom(this.o)) {
            r80.checkState(this.q == 8);
            r80.checkState(this.p <= 2147483647L);
            o0c o0cVar = new o0c((int) this.p);
            System.arraycopy(this.i.getData(), 0, o0cVar.getData(), 0, 8);
            this.r = o0cVar;
            this.n = 1;
        } else {
            processUnparsedAtom(q85Var.getPosition() - ((long) this.q));
            this.r = null;
            this.n = 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    private boolean readAtomPayload(q85 q85Var, jnc jncVar) throws IOException {
        boolean z;
        long j = this.p - ((long) this.q);
        long position = q85Var.getPosition() + j;
        o0c o0cVar = this.r;
        if (o0cVar == null) {
            if (!this.x && this.o == 1835295092) {
                this.H = 1;
            }
            if (j < 262144) {
                q85Var.skipFully((int) j);
            } else {
                jncVar.a = q85Var.getPosition() + j;
                z = true;
            }
            processAtomEnded(position);
            if (this.y) {
                this.A = true;
                jncVar.a = this.z;
                this.y = false;
                z = true;
            }
            return (z || this.n == 2) ? false : true;
        }
        q85Var.readFully(o0cVar.getData(), this.q, (int) j);
        if (this.o == 1718909296) {
            this.x = true;
            this.H = processFtypAtom(o0cVar);
        } else if (!this.j.isEmpty()) {
            this.j.peek().add(new pka.c(this.o, o0cVar));
        }
        z = false;
        processAtomEnded(position);
        if (this.y) {
            this.A = true;
            jncVar.a = this.z;
            this.y = false;
            z = true;
        }
        if (z) {
        }
    }

    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    private int readSample(q85 q85Var, jnc jncVar) throws IOException {
        rgg.a aVar;
        ?? r5;
        boolean z;
        int iNumberOfBytesInNalUnitHeader;
        long position = q85Var.getPosition();
        if (this.s == -1) {
            int trackIndexOfNextReadSample = getTrackIndexOfNextReadSample(position);
            this.s = trackIndexOfNextReadSample;
            if (trackIndexOfNextReadSample == -1) {
                return -1;
            }
        }
        b bVar = this.D[this.s];
        rgg rggVar = bVar.c;
        int i = bVar.e;
        sgg sggVar = bVar.b;
        long j = sggVar.c[i] + this.B;
        int i2 = sggVar.d[i];
        psg psgVar = bVar.d;
        long j2 = (j - position) + ((long) this.t);
        if (j2 < 0 || j2 >= 262144) {
            jncVar.a = j;
            return 1;
        }
        if (bVar.a.h == 1) {
            j2 += 8;
            i2 -= 8;
        }
        q85Var.skipFully((int) j2);
        if (!canReadWithinGopSampleDependencies(bVar.a.g)) {
            this.w = true;
        }
        hgg hggVar = bVar.a;
        if (hggVar.k == 0) {
            aVar = null;
            if (hfa.V.equals(hggVar.g.o)) {
                if (this.u == 0) {
                    b6.getAc4SampleHeader(i2, this.h);
                    rggVar.sampleData(this.h, 7);
                    this.u += 7;
                }
                i2 += 7;
            } else if (psgVar != null) {
                psgVar.startSample(q85Var);
            }
            while (true) {
                int i3 = this.u;
                if (i3 >= i2) {
                    break;
                }
                int iSampleData = rggVar.sampleData((eg3) q85Var, i2 - i3, false);
                this.t += iSampleData;
                this.u += iSampleData;
                this.v -= iSampleData;
            }
        } else {
            byte[] data = this.g.getData();
            data[0] = 0;
            data[1] = 0;
            data[2] = 0;
            int i4 = 4 - bVar.a.k;
            i2 += i4;
            while (this.u < i2) {
                int i5 = this.v;
                if (i5 == 0) {
                    hgg hggVar2 = bVar.a;
                    int i6 = hggVar2.k;
                    if (this.w || wra.numberOfBytesInNalUnitHeader(hggVar2.g) + i6 > bVar.b.d[i] - this.t) {
                        iNumberOfBytesInNalUnitHeader = 0;
                    } else {
                        iNumberOfBytesInNalUnitHeader = wra.numberOfBytesInNalUnitHeader(bVar.a.g);
                        i6 = bVar.a.k + iNumberOfBytesInNalUnitHeader;
                    }
                    q85Var.readFully(data, i4, i6);
                    this.t += i6;
                    this.g.setPosition(0);
                    int i7 = this.g.readInt();
                    if (i7 < 0) {
                        throw b1c.createForMalformedContainer("Invalid NAL length", null);
                    }
                    this.v = i7 - iNumberOfBytesInNalUnitHeader;
                    this.f.setPosition(0);
                    rggVar.sampleData(this.f, 4);
                    this.u += 4;
                    if (iNumberOfBytesInNalUnitHeader > 0) {
                        rggVar.sampleData(this.g, iNumberOfBytesInNalUnitHeader);
                        this.u += iNumberOfBytesInNalUnitHeader;
                        if (wra.isDependedOn(data, 4, iNumberOfBytesInNalUnitHeader, bVar.a.g)) {
                            this.w = true;
                        }
                    }
                } else {
                    int iSampleData2 = rggVar.sampleData((eg3) q85Var, i5, false);
                    this.t += iSampleData2;
                    this.u += iSampleData2;
                    this.v -= iSampleData2;
                }
            }
            aVar = null;
        }
        int i8 = i2;
        sgg sggVar2 = bVar.b;
        long j3 = sggVar2.f[i];
        int i9 = sggVar2.g[i];
        if (!this.w) {
            i9 |= 67108864;
        }
        if (psgVar != null) {
            int i10 = i9;
            rgg.a aVar2 = aVar;
            z = false;
            psgVar.sampleMetadata(rggVar, j3, i10, i8, 0, null);
            if (i + 1 == bVar.b.b) {
                r5 = z;
                psgVar.outputPendingSampleMetadata(rggVar, aVar2);
                r5 = z;
            }
        } else {
            r5 = 0;
            rggVar.sampleMetadata(j3, i9, i8, 0, null);
        }
        r5 = z;
        bVar.e++;
        this.s = -1;
        this.t = r5;
        this.u = r5;
        this.v = r5;
        this.w = r5;
        return r5;
    }

    private int readSefData(q85 q85Var, jnc jncVar) throws IOException {
        int i = this.k.read(q85Var, jncVar, this.l);
        if (i == 1 && jncVar.a == 0) {
            enterReadingAtomHeaderState();
        }
        return i;
    }

    private static boolean shouldParseContainerAtom(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1701082227 || i == 1835365473 || i == 1635284069;
    }

    private static boolean shouldParseLeafAtom(int i) {
        return i == 1835296868 || i == 1836476516 || i == 1751411826 || i == 1937011556 || i == 1937011827 || i == 1937011571 || i == 1668576371 || i == 1701606260 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1953196132 || i == 1718909296 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    private boolean shouldSeekToAxteAtom(@l1b ada adaVar) {
        dy9 dy9VarFindMdtaMetadataEntryWithKey;
        if (adaVar != null && (this.e & 64) != 0 && (dy9VarFindMdtaMetadataEntryWithKey = cea.findMdtaMetadataEntryWithKey(adaVar, dy9.f)) != null) {
            long unsignedLongToLong = new o0c(dy9VarFindMdtaMetadataEntryWithKey.b).readUnsignedLongToLong();
            if (unsignedLongToLong > 0) {
                this.z = unsignedLongToLong;
                return true;
            }
        }
        return false;
    }

    private void updateSampleIndex(b bVar, long j) {
        sgg sggVar = bVar.b;
        int indexOfEarlierOrEqualSynchronizationSample = sggVar.getIndexOfEarlierOrEqualSynchronizationSample(j);
        if (indexOfEarlierOrEqualSynchronizationSample == -1) {
            indexOfEarlierOrEqualSynchronizationSample = sggVar.getIndexOfLaterOrEqualSynchronizationSample(j);
        }
        bVar.e = indexOfEarlierOrEqualSynchronizationSample;
    }

    @Override // defpackage.lbe
    public long getDurationUs() {
        return this.G;
    }

    public long[] getSampleTimestampsUs(int i) {
        b[] bVarArr = this.D;
        return bVarArr.length <= i ? new long[0] : bVarArr[i].b.f;
    }

    @Override // defpackage.lbe
    public lbe.a getSeekPoints(long j) {
        return getSeekPoints(j, -1);
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        if ((this.e & 16) == 0) {
            r85Var = new zpf(r85Var, this.d);
        }
        this.C = r85Var;
    }

    @Override // defpackage.lbe
    public boolean isSeekable() {
        return true;
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        while (true) {
            int i = this.n;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return readSample(q85Var, jncVar);
                    }
                    if (i == 3) {
                        return readSefData(q85Var, jncVar);
                    }
                    throw new IllegalStateException();
                }
                if (readAtomPayload(q85Var, jncVar)) {
                    return 1;
                }
            } else if (!readAtomHeader(q85Var)) {
                return -1;
            }
        }
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        this.j.clear();
        this.q = 0;
        this.s = -1;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = false;
        if (j == 0) {
            if (this.n != 3) {
                enterReadingAtomHeaderState();
                return;
            } else {
                this.k.reset();
                this.l.clear();
                return;
            }
        }
        for (b bVar : this.D) {
            updateSampleIndex(bVar, j2);
            psg psgVar = bVar.d;
            if (psgVar != null) {
                psgVar.reset();
            }
        }
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        y7f y7fVarSniffUnfragmented = z7f.sniffUnfragmented(q85Var, (this.e & 2) != 0);
        this.m = y7fVarSniffUnfragmented != null ? qk7.of(y7fVarSniffUnfragmented) : qk7.of();
        return y7fVarSniffUnfragmented == null;
    }

    public tka(xpf.a aVar) {
        this(aVar, 0);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080 A[EDGE_INSN: B:43:0x0080->B:37:0x0080 BREAK  A[LOOP:0: B:28:0x0063->B:36:0x007d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x007d A[SYNTHETIC] */
    public lbe.a getSeekPoints(long j, int i) {
        long j2;
        long j3;
        long jMaybeAdjustSeekOffset;
        long j4;
        int i2;
        b[] bVarArr;
        sgg sggVar;
        int indexOfLaterOrEqualSynchronizationSample;
        b[] bVarArr2 = this.D;
        if (bVarArr2.length == 0) {
            return new lbe.a(nbe.c);
        }
        int i3 = i != -1 ? i : this.F;
        if (i3 != -1) {
            sgg sggVar2 = bVarArr2[i3].b;
            int synchronizationSampleIndex = getSynchronizationSampleIndex(sggVar2, j);
            if (synchronizationSampleIndex == -1) {
                return new lbe.a(nbe.c);
            }
            j3 = sggVar2.f[synchronizationSampleIndex];
            j2 = sggVar2.c[synchronizationSampleIndex];
            if (j3 < j && synchronizationSampleIndex < sggVar2.b - 1 && (indexOfLaterOrEqualSynchronizationSample = sggVar2.getIndexOfLaterOrEqualSynchronizationSample(j)) != -1 && indexOfLaterOrEqualSynchronizationSample != synchronizationSampleIndex) {
                j4 = sggVar2.f[indexOfLaterOrEqualSynchronizationSample];
                jMaybeAdjustSeekOffset = sggVar2.c[indexOfLaterOrEqualSynchronizationSample];
            }
            if (i == -1) {
                i2 = 0;
                while (true) {
                    bVarArr = this.D;
                    if (i2 < bVarArr.length) {
                        break;
                    }
                    if (i2 != this.F) {
                        sggVar = bVarArr[i2].b;
                        long jMaybeAdjustSeekOffset2 = maybeAdjustSeekOffset(sggVar, j3, j2);
                        if (j4 != ij1.b) {
                            jMaybeAdjustSeekOffset = maybeAdjustSeekOffset(sggVar, j4, jMaybeAdjustSeekOffset);
                        }
                        j2 = jMaybeAdjustSeekOffset2;
                    }
                    i2++;
                }
            }
            nbe nbeVar = new nbe(j3, j2);
            return j4 == ij1.b ? new lbe.a(nbeVar) : new lbe.a(nbeVar, new nbe(j4, jMaybeAdjustSeekOffset));
        }
        j2 = Long.MAX_VALUE;
        j3 = j;
        jMaybeAdjustSeekOffset = -1;
        j4 = -9223372036854775807L;
        if (i == -1) {
            i2 = 0;
            while (true) {
                bVarArr = this.D;
                if (i2 < bVarArr.length) {
                    break;
                    break;
                }
                if (i2 != this.F) {
                    sggVar = bVarArr[i2].b;
                    long jMaybeAdjustSeekOffset3 = maybeAdjustSeekOffset(sggVar, j3, j2);
                    if (j4 != ij1.b) {
                        jMaybeAdjustSeekOffset = maybeAdjustSeekOffset(sggVar, j4, jMaybeAdjustSeekOffset);
                    }
                    j2 = jMaybeAdjustSeekOffset3;
                }
                i2++;
            }
        }
        nbe nbeVar2 = new nbe(j3, j2);
        if (j4 == ij1.b) {
        }
    }

    @Override // defpackage.p85
    public qk7<y7f> getSniffFailureDetails() {
        return this.m;
    }

    @Deprecated
    public tka(int i) {
        this(xpf.a.a, i);
    }

    public tka(xpf.a aVar, int i) {
        this.d = aVar;
        this.e = i;
        this.m = qk7.of();
        this.n = (i & 4) != 0 ? 3 : 0;
        this.k = new qbe();
        this.l = new ArrayList();
        this.i = new o0c(16);
        this.j = new ArrayDeque<>();
        this.f = new o0c(wra.C);
        this.g = new o0c(6);
        this.h = new o0c();
        this.s = -1;
        this.C = r85.w;
        this.D = new b[0];
    }
}
