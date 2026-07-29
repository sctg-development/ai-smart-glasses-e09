package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class aj6 implements p85 {
    public static final int S = 1;
    public static final int T = 2;
    public static final int U = 4;
    public static final int V = 16;
    public static final int W = 32;
    public static final int X = 64;
    public static final int Y = 128;
    public static final int Z = 256;
    public static final String b0 = "FragmentedMp4Extractor";
    public static final int c0 = 1936025959;
    public static final int f0 = 100;
    public static final int g0 = 0;
    public static final int h0 = 1;
    public static final int i0 = 2;
    public static final int j0 = 3;
    public static final int k0 = 4;

    @l1b
    public o0c A;
    public long B;
    public int C;
    public long D;
    public long E;
    public long F;

    @l1b
    public c G;
    public int H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public r85 M;
    public rgg[] N;
    public rgg[] O;
    public boolean P;
    public boolean Q;
    public long R;
    public final xpf.a d;
    public final int e;

    @l1b
    public final hgg f;
    public final List<androidx.media3.common.a> g;
    public final SparseArray<c> h;
    public final o0c i;
    public final o0c j;
    public final o0c k;
    public final byte[] l;
    public final o0c m;

    @l1b
    public final tcg n;
    public final fy4 o;
    public final o0c p;
    public final ArrayDeque<pka.b> q;
    public final ArrayDeque<b> r;
    public final qjd s;

    @l1b
    public final rgg t;
    public final fx1 u;
    public qk7<y7f> v;
    public int w;
    public int x;
    public long y;
    public int z;

    @Deprecated
    public static final u85 a0 = new u85() { // from class: xi6
        @Override // defpackage.u85
        public final p85[] createExtractors() {
            return aj6.lambda$static$1();
        }
    };
    public static final byte[] d0 = {-94, BuiltinOptions.ArgMinOptions, BuiltinOptions.SplitVOptions, BuiltinOptions.AddNOptions, BuiltinOptions.MatrixSetDiagOptions, -101, BuiltinOptions.SplitVOptions, 20, -94, BuiltinOptions.FillOptions, BuiltinOptions.HashtableFindOptions, BuiltinOptions.SquareOptions, BuiltinOptions.BitcastOptions, 100, -115, -12};
    public static final androidx.media3.common.a e0 = new androidx.media3.common.a.b().setSampleMimeType(hfa.N0).build();

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public static final class b {
        public final long a;
        public final boolean b;
        public final int c;

        public b(long j, boolean z, int i) {
            this.a = j;
            this.b = z;
            this.c = i;
        }
    }

    public static final class c {
        public static final int n = 8;
        public final rgg a;
        public sgg d;
        public ws3 e;
        public int f;
        public int g;
        public int h;
        public int i;
        public final androidx.media3.common.a j;
        public boolean m;
        public final jgg b = new jgg();
        public final o0c c = new o0c();
        public final o0c k = new o0c(1);
        public final o0c l = new o0c();

        public c(rgg rggVar, sgg sggVar, ws3 ws3Var, androidx.media3.common.a aVar) {
            this.a = rggVar;
            this.d = sggVar;
            this.e = ws3Var;
            this.j = aVar;
            reset(sggVar, ws3Var);
        }

        public int getCurrentSampleFlags() {
            int i;
            if (this.m) {
                i = this.b.k[this.f] ? 1 : 0;
            } else {
                i = this.d.g[this.f];
            }
            return getEncryptionBoxIfEncrypted() != null ? i | 1073741824 : i;
        }

        public long getCurrentSampleOffset() {
            return !this.m ? this.d.c[this.f] : this.b.g[this.h];
        }

        public long getCurrentSamplePresentationTimeUs() {
            return !this.m ? this.d.f[this.f] : this.b.getSamplePresentationTimeUs(this.f);
        }

        public int getCurrentSampleSize() {
            return !this.m ? this.d.d[this.f] : this.b.i[this.f];
        }

        @l1b
        public igg getEncryptionBoxIfEncrypted() {
            if (!this.m) {
                return null;
            }
            int i = ((ws3) x8h.castNonNull(this.b.a)).a;
            igg sampleDescriptionEncryptionBox = this.b.n;
            if (sampleDescriptionEncryptionBox == null) {
                sampleDescriptionEncryptionBox = this.d.a.getSampleDescriptionEncryptionBox(i);
            }
            if (sampleDescriptionEncryptionBox == null || !sampleDescriptionEncryptionBox.a) {
                return null;
            }
            return sampleDescriptionEncryptionBox;
        }

        public boolean next() {
            this.f++;
            if (!this.m) {
                return false;
            }
            int i = this.g + 1;
            this.g = i;
            int[] iArr = this.b.h;
            int i2 = this.h;
            if (i != iArr[i2]) {
                return true;
            }
            this.h = i2 + 1;
            this.g = 0;
            return false;
        }

        public int outputSampleEncryptionData(int i, int i2) {
            o0c o0cVar;
            igg encryptionBoxIfEncrypted = getEncryptionBoxIfEncrypted();
            if (encryptionBoxIfEncrypted == null) {
                return 0;
            }
            int length = encryptionBoxIfEncrypted.d;
            if (length != 0) {
                o0cVar = this.b.o;
            } else {
                byte[] bArr = (byte[]) x8h.castNonNull(encryptionBoxIfEncrypted.e);
                this.l.reset(bArr, bArr.length);
                o0c o0cVar2 = this.l;
                length = bArr.length;
                o0cVar = o0cVar2;
            }
            boolean zSampleHasSubsampleEncryptionTable = this.b.sampleHasSubsampleEncryptionTable(this.f);
            boolean z = zSampleHasSubsampleEncryptionTable || i2 != 0;
            this.k.getData()[0] = (byte) ((z ? 128 : 0) | length);
            this.k.setPosition(0);
            this.a.sampleData(this.k, 1, 1);
            this.a.sampleData(o0cVar, length, 1);
            if (!z) {
                return length + 1;
            }
            if (!zSampleHasSubsampleEncryptionTable) {
                this.c.reset(8);
                byte[] data = this.c.getData();
                data[0] = 0;
                data[1] = 1;
                data[2] = (byte) ((i2 >> 8) & 255);
                data[3] = (byte) (i2 & 255);
                data[4] = (byte) ((i >> 24) & 255);
                data[5] = (byte) ((i >> 16) & 255);
                data[6] = (byte) ((i >> 8) & 255);
                data[7] = (byte) (i & 255);
                this.a.sampleData(this.c, 8, 1);
                return length + 9;
            }
            o0c o0cVar3 = this.b.o;
            int unsignedShort = o0cVar3.readUnsignedShort();
            o0cVar3.skipBytes(-2);
            int i3 = (unsignedShort * 6) + 2;
            if (i2 != 0) {
                this.c.reset(i3);
                byte[] data2 = this.c.getData();
                o0cVar3.readBytes(data2, 0, i3);
                int i4 = (((data2[2] & 255) << 8) | (data2[3] & 255)) + i2;
                data2[2] = (byte) ((i4 >> 8) & 255);
                data2[3] = (byte) (i4 & 255);
                o0cVar3 = this.c;
            }
            this.a.sampleData(o0cVar3, i3, 1);
            return length + 1 + i3;
        }

        public void reset(sgg sggVar, ws3 ws3Var) {
            this.d = sggVar;
            this.e = ws3Var;
            this.a.format(this.j);
            resetFragmentInfo();
        }

        public void resetFragmentInfo() {
            this.b.reset();
            this.f = 0;
            this.h = 0;
            this.g = 0;
            this.i = 0;
            this.m = false;
        }

        public void seek(long j) {
            int i = this.f;
            while (true) {
                jgg jggVar = this.b;
                if (i >= jggVar.f || jggVar.getSamplePresentationTimeUs(i) > j) {
                    return;
                }
                if (this.b.k[i]) {
                    this.i = i;
                }
                i++;
            }
        }

        public void skipSampleEncryptionData() {
            igg encryptionBoxIfEncrypted = getEncryptionBoxIfEncrypted();
            if (encryptionBoxIfEncrypted == null) {
                return;
            }
            o0c o0cVar = this.b.o;
            int i = encryptionBoxIfEncrypted.d;
            if (i != 0) {
                o0cVar.skipBytes(i);
            }
            if (this.b.sampleHasSubsampleEncryptionTable(this.f)) {
                o0cVar.skipBytes(o0cVar.readUnsignedShort() * 6);
            }
        }

        public void updateDrmInitData(DrmInitData drmInitData) {
            igg sampleDescriptionEncryptionBox = this.d.a.getSampleDescriptionEncryptionBox(((ws3) x8h.castNonNull(this.b.a)).a);
            this.a.format(this.j.buildUpon().setDrmInitData(drmInitData.copyWithSchemeType(sampleDescriptionEncryptionBox != null ? sampleDescriptionEncryptionBox.b : null)).build());
        }
    }

    @Deprecated
    public aj6() {
        this(xpf.a.a, 32, null, null, qk7.of(), null);
    }

    private boolean canReadWithinGopSampleDependencies(androidx.media3.common.a aVar) {
        if (Objects.equals(aVar.o, hfa.j)) {
            return (this.e & 64) != 0;
        }
        return Objects.equals(aVar.o, hfa.l) && (this.e & 128) != 0;
    }

    private static int checkNonNegative(int i) throws b1c {
        if (i >= 0) {
            return i;
        }
        throw b1c.createForMalformedContainer("Unexpected negative value: " + i, null);
    }

    public static int codecsToParseWithinGopSampleDependenciesAsFlags(int i) {
        int i2 = (i & 1) != 0 ? 64 : 0;
        return (i & 2) != 0 ? i2 | 128 : i2;
    }

    private void enterReadingAtomHeaderState() {
        this.w = 0;
        this.z = 0;
    }

    private ws3 getDefaultSampleValues(SparseArray<ws3> sparseArray, int i) {
        return sparseArray.size() == 1 ? sparseArray.valueAt(0) : (ws3) r80.checkNotNull(sparseArray.get(i));
    }

    @l1b
    private static DrmInitData getDrmInitDataFromAtoms(List<pka.c> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            pka.c cVar = list.get(i);
            if (cVar.a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] data = cVar.W1.getData();
                UUID uuid = v0d.parseUuid(data);
                if (uuid == null) {
                    q49.w(b0, "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuid, hfa.f, data));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    @l1b
    private static c getNextTrackBundle(SparseArray<c> sparseArray) {
        int size = sparseArray.size();
        c cVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            c cVarValueAt = sparseArray.valueAt(i);
            if ((cVarValueAt.m || cVarValueAt.f != cVarValueAt.d.b) && (!cVarValueAt.m || cVarValueAt.h != cVarValueAt.b.e)) {
                long currentSampleOffset = cVarValueAt.getCurrentSampleOffset();
                if (currentSampleOffset < j) {
                    cVar = cVarValueAt;
                    j = currentSampleOffset;
                }
            }
        }
        return cVar;
    }

    private void initExtraTracks() {
        int i;
        rgg[] rggVarArr = new rgg[2];
        this.N = rggVarArr;
        rgg rggVar = this.t;
        int i2 = 0;
        if (rggVar != null) {
            rggVarArr[0] = rggVar;
            i = 1;
        } else {
            i = 0;
        }
        int i3 = 100;
        if ((this.e & 4) != 0) {
            rggVarArr[i] = this.M.track(100, 5);
            i3 = 101;
            i++;
        }
        rgg[] rggVarArr2 = (rgg[]) x8h.nullSafeArrayCopy(this.N, i);
        this.N = rggVarArr2;
        for (rgg rggVar2 : rggVarArr2) {
            rggVar2.format(e0);
        }
        this.O = new rgg[this.g.size()];
        while (i2 < this.O.length) {
            rgg rggVarTrack = this.M.track(i3, 3);
            rggVarTrack.format(this.g.get(i2));
            this.O[i2] = rggVarTrack;
            i2++;
            i3++;
        }
    }

    private static boolean isEdtsListDurationForEntireMediaTimeline(hgg hggVar) {
        long[] jArr = hggVar.i;
        if (jArr == null || jArr.length != 1 || hggVar.j == null) {
            return false;
        }
        long j = jArr[0];
        return j == 0 || x8h.scaleLargeTimestamp(j, 1000000L, hggVar.d) + x8h.scaleLargeTimestamp(hggVar.j[0], 1000000L, hggVar.c) >= hggVar.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(long j, o0c o0cVar) {
        kr1.consume(j, o0cVar, this.O);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$newFactory$0(xpf.a aVar) {
        return new p85[]{new aj6(aVar)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p85[] lambda$static$1() {
        return new p85[]{new aj6(xpf.a.a, 32)};
    }

    private void maybeSkipRemainingMetaAtomHeaderBytes(q85 q85Var) throws IOException {
        this.m.reset(8);
        q85Var.peekFully(this.m.getData(), 0, 8);
        ya1.maybeSkipRemainingMetaBoxHeaderBytes(this.m);
        q85Var.skipFully(this.m.getPosition());
        q85Var.resetPeekPosition();
    }

    public static u85 newFactory(final xpf.a aVar) {
        return new u85() { // from class: yi6
            @Override // defpackage.u85
            public final p85[] createExtractors() {
                return aj6.lambda$newFactory$0(aVar);
            }
        };
    }

    private void onContainerAtomRead(pka.b bVar) throws b1c {
        int i = bVar.a;
        if (i == 1836019574) {
            onMoovContainerAtomRead(bVar);
        } else if (i == 1836019558) {
            onMoofContainerAtomRead(bVar);
        } else {
            if (this.q.isEmpty()) {
                return;
            }
            this.q.peek().add(bVar);
        }
    }

    private void onEmsgLeafAtomRead(o0c o0cVar) {
        long jScaleLargeTimestamp;
        String str;
        long jScaleLargeTimestamp2;
        String str2;
        long unsignedInt;
        long jAdjustSampleTimestamp;
        if (this.N.length == 0) {
            return;
        }
        o0cVar.setPosition(8);
        int fullBoxVersion = ya1.parseFullBoxVersion(o0cVar.readInt());
        if (fullBoxVersion == 0) {
            String str3 = (String) r80.checkNotNull(o0cVar.readNullTerminatedString());
            String str4 = (String) r80.checkNotNull(o0cVar.readNullTerminatedString());
            long unsignedInt2 = o0cVar.readUnsignedInt();
            jScaleLargeTimestamp = x8h.scaleLargeTimestamp(o0cVar.readUnsignedInt(), 1000000L, unsignedInt2);
            long j = this.F;
            long j2 = j != ij1.b ? j + jScaleLargeTimestamp : -9223372036854775807L;
            str = str3;
            jScaleLargeTimestamp2 = x8h.scaleLargeTimestamp(o0cVar.readUnsignedInt(), 1000L, unsignedInt2);
            str2 = str4;
            unsignedInt = o0cVar.readUnsignedInt();
            jAdjustSampleTimestamp = j2;
        } else {
            if (fullBoxVersion != 1) {
                q49.w(b0, "Skipping unsupported emsg version: " + fullBoxVersion);
                return;
            }
            long unsignedInt3 = o0cVar.readUnsignedInt();
            jAdjustSampleTimestamp = x8h.scaleLargeTimestamp(o0cVar.readUnsignedLongToLong(), 1000000L, unsignedInt3);
            long jScaleLargeTimestamp3 = x8h.scaleLargeTimestamp(o0cVar.readUnsignedInt(), 1000L, unsignedInt3);
            long unsignedInt4 = o0cVar.readUnsignedInt();
            str = (String) r80.checkNotNull(o0cVar.readNullTerminatedString());
            jScaleLargeTimestamp2 = jScaleLargeTimestamp3;
            unsignedInt = unsignedInt4;
            str2 = (String) r80.checkNotNull(o0cVar.readNullTerminatedString());
            jScaleLargeTimestamp = -9223372036854775807L;
        }
        byte[] bArr = new byte[o0cVar.bytesLeft()];
        o0cVar.readBytes(bArr, 0, o0cVar.bytesLeft());
        o0c o0cVar2 = new o0c(this.o.encode(new dy4(str, str2, jScaleLargeTimestamp2, unsignedInt, bArr)));
        int iBytesLeft = o0cVar2.bytesLeft();
        for (rgg rggVar : this.N) {
            o0cVar2.setPosition(0);
            rggVar.sampleData(o0cVar2, iBytesLeft);
        }
        if (jAdjustSampleTimestamp == ij1.b) {
            this.r.addLast(new b(jScaleLargeTimestamp, true, iBytesLeft));
            this.C += iBytesLeft;
            return;
        }
        if (!this.r.isEmpty()) {
            this.r.addLast(new b(jAdjustSampleTimestamp, false, iBytesLeft));
            this.C += iBytesLeft;
            return;
        }
        tcg tcgVar = this.n;
        if (tcgVar != null && !tcgVar.isInitialized()) {
            this.r.addLast(new b(jAdjustSampleTimestamp, false, iBytesLeft));
            this.C += iBytesLeft;
            return;
        }
        tcg tcgVar2 = this.n;
        if (tcgVar2 != null) {
            jAdjustSampleTimestamp = tcgVar2.adjustSampleTimestamp(jAdjustSampleTimestamp);
        }
        for (rgg rggVar2 : this.N) {
            rggVar2.sampleMetadata(jAdjustSampleTimestamp, 1, iBytesLeft, 0, null);
        }
    }

    private void onLeafAtomRead(pka.c cVar, q85 q85Var) throws IOException {
        if (!this.q.isEmpty()) {
            this.q.peek().add(cVar);
            return;
        }
        int i = cVar.a;
        if (i != 1936286840) {
            if (i == 1701671783) {
                onEmsgLeafAtomRead(cVar.W1);
                return;
            }
            return;
        }
        Pair<Long, ex1> sidx = parseSidx(cVar.W1, q85Var.getPosition());
        this.u.add((ex1) sidx.second);
        if (!this.P) {
            this.F = ((Long) sidx.first).longValue();
            this.M.seekMap((lbe) sidx.second);
            this.P = true;
        } else {
            if ((this.e & 256) == 0 || this.Q || this.u.size() <= 1) {
                return;
            }
            this.R = q85Var.getPosition();
        }
    }

    private void onMoofContainerAtomRead(pka.b bVar) throws b1c {
        parseMoof(bVar, this.h, this.f != null, this.e, this.l);
        DrmInitData drmInitDataFromAtoms = getDrmInitDataFromAtoms(bVar.X1);
        if (drmInitDataFromAtoms != null) {
            int size = this.h.size();
            for (int i = 0; i < size; i++) {
                this.h.valueAt(i).updateDrmInitData(drmInitDataFromAtoms);
            }
        }
        if (this.D != ij1.b) {
            int size2 = this.h.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.h.valueAt(i2).seek(this.D);
            }
            this.D = ij1.b;
        }
    }

    private void onMoovContainerAtomRead(pka.b bVar) throws b1c {
        int i = 0;
        r80.checkState(this.f == null, "Unexpected moov box.");
        DrmInitData drmInitDataFromAtoms = getDrmInitDataFromAtoms(bVar.X1);
        pka.b bVar2 = (pka.b) r80.checkNotNull(bVar.getContainerBoxOfType(pka.A0));
        SparseArray<ws3> sparseArray = new SparseArray<>();
        int size = bVar2.X1.size();
        long mehd = ij1.b;
        for (int i2 = 0; i2 < size; i2++) {
            pka.c cVar = bVar2.X1.get(i2);
            int i3 = cVar.a;
            if (i3 == 1953654136) {
                Pair<Integer, ws3> trex = parseTrex(cVar.W1);
                sparseArray.put(((Integer) trex.first).intValue(), (ws3) trex.second);
            } else if (i3 == 1835362404) {
                mehd = parseMehd(cVar.W1);
            }
        }
        pka.b containerBoxOfType = bVar.getContainerBoxOfType(1835365473);
        ada udta = null;
        ada mdtaFromMeta = containerBoxOfType != null ? ya1.parseMdtaFromMeta(containerBoxOfType) : null;
        eq6 eq6Var = new eq6();
        pka.c leafBoxOfType = bVar.getLeafBoxOfType(pka.p1);
        if (leafBoxOfType != null) {
            udta = ya1.parseUdta(leafBoxOfType);
            eq6Var.setFromMetadata(udta);
        }
        ada adaVar = udta;
        ada adaVar2 = new ada(ya1.parseMvhd(((pka.c) r80.checkNotNull(bVar.getLeafBoxOfType(pka.r0))).W1));
        List<sgg> traks = ya1.parseTraks(bVar, eq6Var, mehd, drmInitDataFromAtoms, (this.e & 16) != 0, false, new bn6() { // from class: wi6
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return this.a.d((hgg) obj);
            }
        });
        int size2 = traks.size();
        if (this.h.size() != 0) {
            r80.checkState(this.h.size() == size2);
            while (i < size2) {
                sgg sggVar = traks.get(i);
                hgg hggVar = sggVar.a;
                this.h.get(hggVar.a).reset(sggVar, getDefaultSampleValues(sparseArray, hggVar.a));
                i++;
            }
            return;
        }
        String containerMimeType = gfa.getContainerMimeType(traks);
        while (i < size2) {
            sgg sggVar2 = traks.get(i);
            hgg hggVar2 = sggVar2.a;
            rgg rggVarTrack = this.M.track(i, hggVar2.b);
            rggVarTrack.durationUs(hggVar2.e);
            androidx.media3.common.a.b bVarBuildUpon = hggVar2.g.buildUpon();
            bVarBuildUpon.setContainerMimeType(containerMimeType);
            cea.setFormatGaplessInfo(hggVar2.b, eq6Var, bVarBuildUpon);
            cea.setFormatMetadata(hggVar2.b, mdtaFromMeta, bVarBuildUpon, hggVar2.g.l, adaVar, adaVar2);
            this.h.put(hggVar2.a, new c(rggVarTrack, sggVar2, getDefaultSampleValues(sparseArray, hggVar2.a), bVarBuildUpon.build()));
            this.E = Math.max(this.E, hggVar2.e);
            i++;
            containerMimeType = containerMimeType;
        }
        this.M.endTracks();
    }

    private void outputPendingMetadataSamples(long j) {
        while (!this.r.isEmpty()) {
            b bVarRemoveFirst = this.r.removeFirst();
            this.C -= bVarRemoveFirst.c;
            long jAdjustSampleTimestamp = bVarRemoveFirst.a;
            if (bVarRemoveFirst.b) {
                jAdjustSampleTimestamp += j;
            }
            tcg tcgVar = this.n;
            if (tcgVar != null) {
                jAdjustSampleTimestamp = tcgVar.adjustSampleTimestamp(jAdjustSampleTimestamp);
            }
            for (rgg rggVar : this.N) {
                rggVar.sampleMetadata(jAdjustSampleTimestamp, 1, bVarRemoveFirst.c, this.C, null);
            }
        }
    }

    private static long parseMehd(o0c o0cVar) {
        o0cVar.setPosition(8);
        return ya1.parseFullBoxVersion(o0cVar.readInt()) == 0 ? o0cVar.readUnsignedInt() : o0cVar.readUnsignedLongToLong();
    }

    private static void parseMoof(pka.b bVar, SparseArray<c> sparseArray, boolean z, int i, byte[] bArr) throws b1c {
        int size = bVar.Y1.size();
        for (int i2 = 0; i2 < size; i2++) {
            pka.b bVar2 = bVar.Y1.get(i2);
            if (bVar2.a == 1953653094) {
                parseTraf(bVar2, sparseArray, z, i, bArr);
            }
        }
    }

    private static void parseSaio(o0c o0cVar, jgg jggVar) throws b1c {
        o0cVar.setPosition(8);
        int i = o0cVar.readInt();
        if ((ya1.parseFullBoxFlags(i) & 1) == 1) {
            o0cVar.skipBytes(8);
        }
        int unsignedIntToInt = o0cVar.readUnsignedIntToInt();
        if (unsignedIntToInt == 1) {
            jggVar.d += ya1.parseFullBoxVersion(i) == 0 ? o0cVar.readUnsignedInt() : o0cVar.readUnsignedLongToLong();
        } else {
            throw b1c.createForMalformedContainer("Unexpected saio entry count: " + unsignedIntToInt, null);
        }
    }

    private static void parseSaiz(igg iggVar, o0c o0cVar, jgg jggVar) throws b1c {
        int i;
        int i2 = iggVar.d;
        o0cVar.setPosition(8);
        if ((ya1.parseFullBoxFlags(o0cVar.readInt()) & 1) == 1) {
            o0cVar.skipBytes(8);
        }
        int unsignedByte = o0cVar.readUnsignedByte();
        int unsignedIntToInt = o0cVar.readUnsignedIntToInt();
        if (unsignedIntToInt > jggVar.f) {
            throw b1c.createForMalformedContainer("Saiz sample count " + unsignedIntToInt + " is greater than fragment sample count" + jggVar.f, null);
        }
        if (unsignedByte == 0) {
            boolean[] zArr = jggVar.m;
            i = 0;
            for (int i3 = 0; i3 < unsignedIntToInt; i3++) {
                int unsignedByte2 = o0cVar.readUnsignedByte();
                i += unsignedByte2;
                zArr[i3] = unsignedByte2 > i2;
            }
        } else {
            i = unsignedByte * unsignedIntToInt;
            Arrays.fill(jggVar.m, 0, unsignedIntToInt, unsignedByte > i2);
        }
        Arrays.fill(jggVar.m, unsignedIntToInt, jggVar.f, false);
        if (i > 0) {
            jggVar.initEncryptionData(i);
        }
    }

    private static void parseSampleGroups(pka.b bVar, @l1b String str, jgg jggVar) throws b1c {
        byte[] bArr = null;
        o0c o0cVar = null;
        o0c o0cVar2 = null;
        for (int i = 0; i < bVar.X1.size(); i++) {
            pka.c cVar = bVar.X1.get(i);
            o0c o0cVar3 = cVar.W1;
            int i2 = cVar.a;
            if (i2 == 1935828848) {
                o0cVar3.setPosition(12);
                if (o0cVar3.readInt() == 1936025959) {
                    o0cVar = o0cVar3;
                }
            } else if (i2 == 1936158820) {
                o0cVar3.setPosition(12);
                if (o0cVar3.readInt() == 1936025959) {
                    o0cVar2 = o0cVar3;
                }
            }
        }
        if (o0cVar == null || o0cVar2 == null) {
            return;
        }
        o0cVar.setPosition(8);
        int fullBoxVersion = ya1.parseFullBoxVersion(o0cVar.readInt());
        o0cVar.skipBytes(4);
        if (fullBoxVersion == 1) {
            o0cVar.skipBytes(4);
        }
        if (o0cVar.readInt() != 1) {
            throw b1c.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
        }
        o0cVar2.setPosition(8);
        int fullBoxVersion2 = ya1.parseFullBoxVersion(o0cVar2.readInt());
        o0cVar2.skipBytes(4);
        if (fullBoxVersion2 == 1) {
            if (o0cVar2.readUnsignedInt() == 0) {
                throw b1c.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
            }
        } else if (fullBoxVersion2 >= 2) {
            o0cVar2.skipBytes(4);
        }
        if (o0cVar2.readUnsignedInt() != 1) {
            throw b1c.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
        }
        o0cVar2.skipBytes(1);
        int unsignedByte = o0cVar2.readUnsignedByte();
        int i3 = (unsignedByte & 240) >> 4;
        int i4 = unsignedByte & 15;
        boolean z = o0cVar2.readUnsignedByte() == 1;
        if (z) {
            int unsignedByte2 = o0cVar2.readUnsignedByte();
            byte[] bArr2 = new byte[16];
            o0cVar2.readBytes(bArr2, 0, 16);
            if (unsignedByte2 == 0) {
                int unsignedByte3 = o0cVar2.readUnsignedByte();
                bArr = new byte[unsignedByte3];
                o0cVar2.readBytes(bArr, 0, unsignedByte3);
            }
            jggVar.l = true;
            jggVar.n = new igg(z, str, unsignedByte2, bArr2, i3, i4, bArr);
        }
    }

    private static void parseSenc(o0c o0cVar, jgg jggVar) throws b1c {
        parseSenc(o0cVar, 0, jggVar);
    }

    private static Pair<Long, ex1> parseSidx(o0c o0cVar, long j) throws b1c {
        long unsignedLongToLong;
        long unsignedLongToLong2;
        o0cVar.setPosition(8);
        int fullBoxVersion = ya1.parseFullBoxVersion(o0cVar.readInt());
        o0cVar.skipBytes(4);
        long unsignedInt = o0cVar.readUnsignedInt();
        if (fullBoxVersion == 0) {
            unsignedLongToLong = o0cVar.readUnsignedInt();
            unsignedLongToLong2 = o0cVar.readUnsignedInt();
        } else {
            unsignedLongToLong = o0cVar.readUnsignedLongToLong();
            unsignedLongToLong2 = o0cVar.readUnsignedLongToLong();
        }
        long j2 = unsignedLongToLong;
        long j3 = j + unsignedLongToLong2;
        long jScaleLargeTimestamp = x8h.scaleLargeTimestamp(j2, 1000000L, unsignedInt);
        o0cVar.skipBytes(2);
        int unsignedShort = o0cVar.readUnsignedShort();
        int[] iArr = new int[unsignedShort];
        long[] jArr = new long[unsignedShort];
        long[] jArr2 = new long[unsignedShort];
        long[] jArr3 = new long[unsignedShort];
        long j4 = jScaleLargeTimestamp;
        int i = 0;
        long j5 = j2;
        while (i < unsignedShort) {
            int i2 = o0cVar.readInt();
            if ((i2 & Integer.MIN_VALUE) != 0) {
                throw b1c.createForMalformedContainer("Unhandled indirect reference", null);
            }
            long unsignedInt2 = o0cVar.readUnsignedInt();
            iArr[i] = i2 & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = j4;
            long j6 = j5 + unsignedInt2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            int i3 = unsignedShort;
            int[] iArr2 = iArr;
            long jScaleLargeTimestamp2 = x8h.scaleLargeTimestamp(j6, 1000000L, unsignedInt);
            jArr4[i] = jScaleLargeTimestamp2 - jArr5[i];
            o0cVar.skipBytes(4);
            j3 += (long) iArr2[i];
            i++;
            iArr = iArr2;
            jArr3 = jArr5;
            jArr2 = jArr4;
            jArr = jArr;
            unsignedShort = i3;
            j5 = j6;
            j4 = jScaleLargeTimestamp2;
        }
        return Pair.create(Long.valueOf(jScaleLargeTimestamp), new ex1(iArr, jArr, jArr2, jArr3));
    }

    private static long parseTfdt(o0c o0cVar) {
        o0cVar.setPosition(8);
        return ya1.parseFullBoxVersion(o0cVar.readInt()) == 1 ? o0cVar.readUnsignedLongToLong() : o0cVar.readUnsignedInt();
    }

    @l1b
    private static c parseTfhd(o0c o0cVar, SparseArray<c> sparseArray, boolean z) {
        o0cVar.setPosition(8);
        int fullBoxFlags = ya1.parseFullBoxFlags(o0cVar.readInt());
        c cVarValueAt = z ? sparseArray.valueAt(0) : sparseArray.get(o0cVar.readInt());
        if (cVarValueAt == null) {
            return null;
        }
        if ((fullBoxFlags & 1) != 0) {
            long unsignedLongToLong = o0cVar.readUnsignedLongToLong();
            jgg jggVar = cVarValueAt.b;
            jggVar.c = unsignedLongToLong;
            jggVar.d = unsignedLongToLong;
        }
        ws3 ws3Var = cVarValueAt.e;
        cVarValueAt.b.a = new ws3((fullBoxFlags & 2) != 0 ? o0cVar.readInt() - 1 : ws3Var.a, (fullBoxFlags & 8) != 0 ? o0cVar.readInt() : ws3Var.b, (fullBoxFlags & 16) != 0 ? o0cVar.readInt() : ws3Var.c, (fullBoxFlags & 32) != 0 ? o0cVar.readInt() : ws3Var.d);
        return cVarValueAt;
    }

    private static void parseTraf(pka.b bVar, SparseArray<c> sparseArray, boolean z, int i, byte[] bArr) throws b1c {
        c tfhd = parseTfhd(((pka.c) r80.checkNotNull(bVar.getLeafBoxOfType(pka.l0))).W1, sparseArray, z);
        if (tfhd == null) {
            return;
        }
        jgg jggVar = tfhd.b;
        long j = jggVar.q;
        boolean z2 = jggVar.r;
        tfhd.resetFragmentInfo();
        tfhd.m = true;
        pka.c leafBoxOfType = bVar.getLeafBoxOfType(pka.k0);
        if (leafBoxOfType == null || (i & 2) != 0) {
            jggVar.q = j;
            jggVar.r = z2;
        } else {
            jggVar.q = parseTfdt(leafBoxOfType.W1);
            jggVar.r = true;
        }
        parseTruns(bVar, tfhd, i);
        igg sampleDescriptionEncryptionBox = tfhd.d.a.getSampleDescriptionEncryptionBox(((ws3) r80.checkNotNull(jggVar.a)).a);
        pka.c leafBoxOfType2 = bVar.getLeafBoxOfType(pka.Q0);
        if (leafBoxOfType2 != null) {
            parseSaiz((igg) r80.checkNotNull(sampleDescriptionEncryptionBox), leafBoxOfType2.W1, jggVar);
        }
        pka.c leafBoxOfType3 = bVar.getLeafBoxOfType(pka.R0);
        if (leafBoxOfType3 != null) {
            parseSaio(leafBoxOfType3.W1, jggVar);
        }
        pka.c leafBoxOfType4 = bVar.getLeafBoxOfType(pka.V0);
        if (leafBoxOfType4 != null) {
            parseSenc(leafBoxOfType4.W1, jggVar);
        }
        parseSampleGroups(bVar, sampleDescriptionEncryptionBox != null ? sampleDescriptionEncryptionBox.b : null, jggVar);
        int size = bVar.X1.size();
        for (int i2 = 0; i2 < size; i2++) {
            pka.c cVar = bVar.X1.get(i2);
            if (cVar.a == 1970628964) {
                parseUuid(cVar.W1, jggVar, bArr);
            }
        }
    }

    private static Pair<Integer, ws3> parseTrex(o0c o0cVar) {
        o0cVar.setPosition(12);
        return Pair.create(Integer.valueOf(o0cVar.readInt()), new ws3(o0cVar.readInt() - 1, o0cVar.readInt(), o0cVar.readInt(), o0cVar.readInt()));
    }

    private static int parseTrun(c cVar, int i, int i2, o0c o0cVar, int i3) throws b1c {
        int i4;
        c cVar2 = cVar;
        o0cVar.setPosition(8);
        int fullBoxFlags = ya1.parseFullBoxFlags(o0cVar.readInt());
        hgg hggVar = cVar2.d.a;
        jgg jggVar = cVar2.b;
        ws3 ws3Var = (ws3) x8h.castNonNull(jggVar.a);
        jggVar.h[i] = o0cVar.readUnsignedIntToInt();
        long[] jArr = jggVar.g;
        long j = jggVar.c;
        jArr[i] = j;
        if ((fullBoxFlags & 1) != 0) {
            jArr[i] = j + ((long) o0cVar.readInt());
        }
        boolean z = (fullBoxFlags & 4) != 0;
        int i5 = ws3Var.d;
        if (z) {
            i5 = o0cVar.readInt();
        }
        boolean z2 = (fullBoxFlags & 256) != 0;
        boolean z3 = (fullBoxFlags & 512) != 0;
        boolean z4 = (fullBoxFlags & 1024) != 0;
        boolean z5 = (fullBoxFlags & 2048) != 0;
        long j2 = isEdtsListDurationForEntireMediaTimeline(hggVar) ? ((long[]) x8h.castNonNull(hggVar.j))[0] : 0L;
        int[] iArr = jggVar.i;
        long[] jArr2 = jggVar.j;
        boolean[] zArr = jggVar.k;
        int i6 = i5;
        boolean z6 = hggVar.b == 2 && (i2 & 1) != 0;
        int i7 = i3 + jggVar.h[i];
        boolean z7 = z6;
        long j3 = hggVar.c;
        long j4 = jggVar.q;
        int i8 = i3;
        while (i8 < i7) {
            int iCheckNonNegative = checkNonNegative(z2 ? o0cVar.readInt() : ws3Var.b);
            int iCheckNonNegative2 = checkNonNegative(z3 ? o0cVar.readInt() : ws3Var.c);
            if (z4) {
                i4 = o0cVar.readInt();
            } else {
                i4 = (i8 == 0 && z) ? i6 : ws3Var.d;
            }
            long jScaleLargeTimestamp = x8h.scaleLargeTimestamp((((long) (z5 ? o0cVar.readInt() : 0)) + j4) - j2, 1000000L, j3);
            jArr2[i8] = jScaleLargeTimestamp;
            if (!jggVar.r) {
                jArr2[i8] = jScaleLargeTimestamp + cVar2.d.h;
            }
            iArr[i8] = iCheckNonNegative2;
            zArr[i8] = ((i4 >> 16) & 1) == 0 && (!z7 || i8 == 0);
            j4 += (long) iCheckNonNegative;
            i8++;
            cVar2 = cVar;
            z2 = z2;
            z = z;
            z5 = z5;
            z3 = z3;
            z4 = z4;
        }
        jggVar.q = j4;
        return i7;
    }

    private static void parseTruns(pka.b bVar, c cVar, int i) throws b1c {
        List<pka.c> list = bVar.X1;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            pka.c cVar2 = list.get(i4);
            if (cVar2.a == 1953658222) {
                o0c o0cVar = cVar2.W1;
                o0cVar.setPosition(12);
                int unsignedIntToInt = o0cVar.readUnsignedIntToInt();
                if (unsignedIntToInt > 0) {
                    i3 += unsignedIntToInt;
                    i2++;
                }
            }
        }
        cVar.h = 0;
        cVar.g = 0;
        cVar.f = 0;
        cVar.b.initTables(i2, i3);
        int i5 = 0;
        int trun = 0;
        for (int i6 = 0; i6 < size; i6++) {
            pka.c cVar3 = list.get(i6);
            if (cVar3.a == 1953658222) {
                trun = parseTrun(cVar, i5, i, cVar3.W1, trun);
                i5++;
            }
        }
    }

    private static void parseUuid(o0c o0cVar, jgg jggVar, byte[] bArr) throws b1c {
        o0cVar.setPosition(8);
        o0cVar.readBytes(bArr, 0, 16);
        if (Arrays.equals(bArr, d0)) {
            parseSenc(o0cVar, 16, jggVar);
        }
    }

    private void processAtomEnded(long j) throws b1c {
        while (!this.q.isEmpty() && this.q.peek().W1 == j) {
            onContainerAtomRead(this.q.pop());
        }
        enterReadingAtomHeaderState();
    }

    private boolean readAtomHeader(q85 q85Var) throws IOException {
        if (this.z == 0) {
            if (!q85Var.readFully(this.p.getData(), 0, 8, true)) {
                return false;
            }
            this.z = 8;
            this.p.setPosition(0);
            this.y = this.p.readUnsignedInt();
            this.x = this.p.readInt();
        }
        long j = this.y;
        if (j == 1) {
            q85Var.readFully(this.p.getData(), 8, 8);
            this.z += 8;
            this.y = this.p.readUnsignedLongToLong();
        } else if (j == 0) {
            long length = q85Var.getLength();
            if (length == -1 && !this.q.isEmpty()) {
                length = this.q.peek().W1;
            }
            if (length != -1) {
                this.y = (length - q85Var.getPosition()) + ((long) this.z);
            }
        }
        long j2 = this.y;
        int i = this.z;
        if (j2 < i) {
            throw b1c.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
        }
        if (this.R != -1) {
            if (this.x == 1936286840) {
                this.m.reset((int) j2);
                System.arraycopy(this.p.getData(), 0, this.m.getData(), 0, 8);
                q85Var.readFully(this.m.getData(), 8, (int) (this.y - ((long) this.z)));
                this.u.add((ex1) parseSidx(new pka.c(pka.o0, this.m).W1, q85Var.getPeekPosition()).second);
            } else {
                q85Var.skipFully((int) (j2 - ((long) i)), true);
            }
            enterReadingAtomHeaderState();
            return true;
        }
        long position = q85Var.getPosition() - ((long) this.z);
        int i2 = this.x;
        if ((i2 == 1836019558 || i2 == 1835295092) && !this.P) {
            this.M.seekMap(new lbe.b(this.E, position));
            this.P = true;
        }
        if (this.x == 1836019558) {
            int size = this.h.size();
            for (int i3 = 0; i3 < size; i3++) {
                jgg jggVar = this.h.valueAt(i3).b;
                jggVar.b = position;
                jggVar.d = position;
                jggVar.c = position;
            }
        }
        int i4 = this.x;
        if (i4 == 1835295092) {
            this.G = null;
            this.B = position + this.y;
            this.w = 2;
            return true;
        }
        if (shouldParseContainerAtom(i4)) {
            long position2 = q85Var.getPosition();
            long j3 = this.y;
            long j4 = (position2 + j3) - 8;
            if (j3 != this.z && this.x == 1835365473) {
                maybeSkipRemainingMetaAtomHeaderBytes(q85Var);
            }
            this.q.push(new pka.b(this.x, j4));
            if (this.y == this.z) {
                processAtomEnded(j4);
            } else {
                enterReadingAtomHeaderState();
            }
        } else if (shouldParseLeafAtom(this.x)) {
            if (this.z != 8) {
                throw b1c.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.y > 2147483647L) {
                throw b1c.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
            }
            o0c o0cVar = new o0c((int) this.y);
            System.arraycopy(this.p.getData(), 0, o0cVar.getData(), 0, 8);
            this.A = o0cVar;
            this.w = 1;
        } else {
            if (this.y > 2147483647L) {
                throw b1c.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.A = null;
            this.w = 1;
        }
        return true;
    }

    private void readAtomPayload(q85 q85Var) throws IOException {
        int i = (int) (this.y - ((long) this.z));
        o0c o0cVar = this.A;
        if (o0cVar != null) {
            q85Var.readFully(o0cVar.getData(), 8, i);
            onLeafAtomRead(new pka.c(this.x, o0cVar), q85Var);
        } else {
            q85Var.skipFully(i);
        }
        processAtomEnded(q85Var.getPosition());
    }

    private void readEncryptionData(q85 q85Var) throws IOException {
        int size = this.h.size();
        long j = Long.MAX_VALUE;
        c cVarValueAt = null;
        for (int i = 0; i < size; i++) {
            jgg jggVar = this.h.valueAt(i).b;
            if (jggVar.p) {
                long j2 = jggVar.d;
                if (j2 < j) {
                    cVarValueAt = this.h.valueAt(i);
                    j = j2;
                }
            }
        }
        if (cVarValueAt == null) {
            this.w = 3;
            return;
        }
        int position = (int) (j - q85Var.getPosition());
        if (position < 0) {
            throw b1c.createForMalformedContainer("Offset to encryption data was negative.", null);
        }
        q85Var.skipFully(position);
        cVarValueAt.b.fillEncryptionData(q85Var);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0114  */
    private boolean readSample(q85 q85Var) throws IOException {
        int iSampleData;
        int iNumberOfBytesInNalUnitHeader;
        c nextTrackBundle = this.G;
        if (nextTrackBundle == null) {
            nextTrackBundle = getNextTrackBundle(this.h);
            if (nextTrackBundle == null) {
                int position = (int) (this.B - q85Var.getPosition());
                if (position < 0) {
                    throw b1c.createForMalformedContainer("Offset to end of mdat was negative.", null);
                }
                q85Var.skipFully(position);
                enterReadingAtomHeaderState();
                return false;
            }
            int currentSampleOffset = (int) (nextTrackBundle.getCurrentSampleOffset() - q85Var.getPosition());
            if (currentSampleOffset < 0) {
                q49.w(b0, "Ignoring negative offset to sample data.");
                currentSampleOffset = 0;
            }
            q85Var.skipFully(currentSampleOffset);
            this.G = nextTrackBundle;
        }
        if (this.w == 3) {
            this.H = nextTrackBundle.getCurrentSampleSize();
            this.K = !canReadWithinGopSampleDependencies(nextTrackBundle.d.a.g);
            if (nextTrackBundle.f < nextTrackBundle.i) {
                q85Var.skipFully(this.H);
                nextTrackBundle.skipSampleEncryptionData();
                if (!nextTrackBundle.next()) {
                    this.G = null;
                }
                this.w = 3;
                return true;
            }
            if (nextTrackBundle.d.a.h == 1) {
                this.H -= 8;
                q85Var.skipFully(8);
            }
            if (hfa.V.equals(nextTrackBundle.d.a.g.o)) {
                this.I = nextTrackBundle.outputSampleEncryptionData(this.H, 7);
                b6.getAc4SampleHeader(this.H, this.m);
                nextTrackBundle.a.sampleData(this.m, 7);
                this.I += 7;
            } else {
                this.I = nextTrackBundle.outputSampleEncryptionData(this.H, 0);
            }
            this.H += this.I;
            this.w = 4;
            this.J = 0;
        }
        hgg hggVar = nextTrackBundle.d.a;
        rgg rggVar = nextTrackBundle.a;
        long currentSamplePresentationTimeUs = nextTrackBundle.getCurrentSamplePresentationTimeUs();
        tcg tcgVar = this.n;
        if (tcgVar != null) {
            currentSamplePresentationTimeUs = tcgVar.adjustSampleTimestamp(currentSamplePresentationTimeUs);
        }
        long j = currentSamplePresentationTimeUs;
        if (hggVar.k == 0) {
            while (true) {
                int i = this.I;
                int i2 = this.H;
                if (i >= i2) {
                    break;
                }
                this.I += rggVar.sampleData((eg3) q85Var, i2 - i, false);
            }
        } else {
            byte[] data = this.j.getData();
            data[0] = 0;
            data[1] = 0;
            data[2] = 0;
            int i3 = 4 - hggVar.k;
            while (this.I < this.H) {
                int i4 = this.J;
                if (i4 == 0) {
                    if (this.O.length > 0 || !this.K) {
                        iNumberOfBytesInNalUnitHeader = wra.numberOfBytesInNalUnitHeader(hggVar.g);
                        if (hggVar.k + iNumberOfBytesInNalUnitHeader > this.H - this.I) {
                            iNumberOfBytesInNalUnitHeader = 0;
                        }
                    } else {
                        iNumberOfBytesInNalUnitHeader = 0;
                    }
                    q85Var.readFully(data, i3, hggVar.k + iNumberOfBytesInNalUnitHeader);
                    this.j.setPosition(0);
                    int i5 = this.j.readInt();
                    if (i5 < 0) {
                        throw b1c.createForMalformedContainer("Invalid NAL length", null);
                    }
                    this.J = i5 - iNumberOfBytesInNalUnitHeader;
                    this.i.setPosition(0);
                    rggVar.sampleData(this.i, 4);
                    this.I += 4;
                    this.H += i3;
                    this.L = this.O.length > 0 && iNumberOfBytesInNalUnitHeader > 0 && wra.isNalUnitSei(hggVar.g, data[4]);
                    rggVar.sampleData(this.j, iNumberOfBytesInNalUnitHeader);
                    this.I += iNumberOfBytesInNalUnitHeader;
                    if (iNumberOfBytesInNalUnitHeader > 0 && !this.K && wra.isDependedOn(data, 4, iNumberOfBytesInNalUnitHeader, hggVar.g)) {
                        this.K = true;
                    }
                } else {
                    if (this.L) {
                        this.k.reset(i4);
                        q85Var.readFully(this.k.getData(), 0, this.J);
                        rggVar.sampleData(this.k, this.J);
                        iSampleData = this.J;
                        int iUnescapeStream = wra.unescapeStream(this.k.getData(), this.k.limit());
                        this.k.setPosition(0);
                        this.k.setLimit(iUnescapeStream);
                        if (hggVar.g.q != -1) {
                            int maxSize = this.s.getMaxSize();
                            int i6 = hggVar.g.q;
                            if (maxSize != i6) {
                                this.s.setMaxSize(i6);
                            }
                        } else if (this.s.getMaxSize() != 0) {
                            this.s.setMaxSize(0);
                        }
                        this.s.add(j, this.k);
                        if ((nextTrackBundle.getCurrentSampleFlags() & 4) != 0) {
                            this.s.flush();
                        }
                    } else {
                        iSampleData = rggVar.sampleData((eg3) q85Var, i4, false);
                    }
                    this.I += iSampleData;
                    this.J -= iSampleData;
                }
            }
        }
        int currentSampleFlags = nextTrackBundle.getCurrentSampleFlags();
        if (!this.K) {
            currentSampleFlags |= 67108864;
        }
        int i7 = currentSampleFlags;
        igg encryptionBoxIfEncrypted = nextTrackBundle.getEncryptionBoxIfEncrypted();
        rggVar.sampleMetadata(j, i7, this.H, 0, encryptionBoxIfEncrypted != null ? encryptionBoxIfEncrypted.c : null);
        outputPendingMetadataSamples(j);
        if (!nextTrackBundle.next()) {
            this.G = null;
        }
        this.w = 3;
        return true;
    }

    private static boolean shouldParseContainerAtom(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1836019558 || i == 1953653094 || i == 1836475768 || i == 1701082227 || i == 1835365473;
    }

    private static boolean shouldParseLeafAtom(int i) {
        return i == 1751411826 || i == 1835296868 || i == 1836476516 || i == 1936286840 || i == 1937011556 || i == 1937011827 || i == 1668576371 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1937011571 || i == 1952867444 || i == 1952868452 || i == 1953196132 || i == 1953654136 || i == 1953658222 || i == 1886614376 || i == 1935763834 || i == 1935763823 || i == 1936027235 || i == 1970628964 || i == 1935828848 || i == 1936158820 || i == 1701606260 || i == 1835362404 || i == 1701671783 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    @l1b
    public hgg d(@l1b hgg hggVar) {
        return hggVar;
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        if ((this.e & 32) == 0) {
            r85Var = new zpf(r85Var, this.d);
        }
        this.M = r85Var;
        enterReadingAtomHeaderState();
        initExtraTracks();
        hgg hggVar = this.f;
        if (hggVar != null) {
            androidx.media3.common.a.b bVarBuildUpon = hggVar.g.buildUpon();
            bVarBuildUpon.setContainerMimeType(gfa.getContainerMimeType(this.f.g));
            this.h.put(0, new c(this.M.track(0, this.f.b), new sgg(this.f, new long[0], new int[0], 0, new long[0], new int[0], 0L), new ws3(0, 0, 0, 0), bVarBuildUpon.build()));
            this.M.endTracks();
        }
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        while (true) {
            int i = this.w;
            if (i != 0) {
                if (i == 1) {
                    readAtomPayload(q85Var);
                } else if (i == 2) {
                    readEncryptionData(q85Var);
                } else if (readSample(q85Var)) {
                    return 0;
                }
            } else if (!readAtomHeader(q85Var)) {
                long j = this.R;
                if (j == -1) {
                    this.s.flush();
                    return -1;
                }
                jncVar.a = j;
                this.R = -1L;
                this.M.seekMap(this.u.merge());
                this.Q = true;
                return 1;
            }
        }
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            this.h.valueAt(i).resetFragmentInfo();
        }
        this.r.clear();
        this.C = 0;
        this.s.clear();
        this.D = j2;
        this.q.clear();
        enterReadingAtomHeaderState();
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        y7f y7fVarSniffFragmented = z7f.sniffFragmented(q85Var);
        this.v = y7fVarSniffFragmented != null ? qk7.of(y7fVarSniffFragmented) : qk7.of();
        return y7fVarSniffFragmented == null;
    }

    private static void parseSenc(o0c o0cVar, int i, jgg jggVar) throws b1c {
        o0cVar.setPosition(i + 8);
        int fullBoxFlags = ya1.parseFullBoxFlags(o0cVar.readInt());
        if ((fullBoxFlags & 1) != 0) {
            throw b1c.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (fullBoxFlags & 2) != 0;
        int unsignedIntToInt = o0cVar.readUnsignedIntToInt();
        if (unsignedIntToInt == 0) {
            Arrays.fill(jggVar.m, 0, jggVar.f, false);
            return;
        }
        if (unsignedIntToInt == jggVar.f) {
            Arrays.fill(jggVar.m, 0, unsignedIntToInt, z);
            jggVar.initEncryptionData(o0cVar.bytesLeft());
            jggVar.fillEncryptionData(o0cVar);
        } else {
            throw b1c.createForMalformedContainer("Senc sample count " + unsignedIntToInt + " is different from fragment sample count" + jggVar.f, null);
        }
    }

    @Override // defpackage.p85
    public qk7<y7f> getSniffFailureDetails() {
        return this.v;
    }

    public aj6(xpf.a aVar) {
        this(aVar, 0, null, null, qk7.of(), null);
    }

    @Deprecated
    public aj6(int i) {
        this(xpf.a.a, i | 32, null, null, qk7.of(), null);
    }

    public aj6(xpf.a aVar, int i) {
        this(aVar, i, null, null, qk7.of(), null);
    }

    @Deprecated
    public aj6(int i, @l1b tcg tcgVar) {
        this(xpf.a.a, i | 32, tcgVar, null, qk7.of(), null);
    }

    @Deprecated
    public aj6(int i, @l1b tcg tcgVar, @l1b hgg hggVar) {
        this(xpf.a.a, i | 32, tcgVar, hggVar, qk7.of(), null);
    }

    @Deprecated
    public aj6(int i, @l1b tcg tcgVar, @l1b hgg hggVar, List<androidx.media3.common.a> list) {
        this(xpf.a.a, i | 32, tcgVar, hggVar, list, null);
    }

    @Deprecated
    public aj6(int i, @l1b tcg tcgVar, @l1b hgg hggVar, List<androidx.media3.common.a> list, @l1b rgg rggVar) {
        this(xpf.a.a, i | 32, tcgVar, hggVar, list, rggVar);
    }

    public aj6(xpf.a aVar, int i, @l1b tcg tcgVar, @l1b hgg hggVar, List<androidx.media3.common.a> list, @l1b rgg rggVar) {
        this.d = aVar;
        this.e = i;
        this.n = tcgVar;
        this.f = hggVar;
        this.g = Collections.unmodifiableList(list);
        this.t = rggVar;
        this.o = new fy4();
        this.p = new o0c(16);
        this.i = new o0c(wra.C);
        this.j = new o0c(6);
        this.k = new o0c();
        byte[] bArr = new byte[16];
        this.l = bArr;
        this.m = new o0c(bArr);
        this.q = new ArrayDeque<>();
        this.r = new ArrayDeque<>();
        this.h = new SparseArray<>();
        this.v = qk7.of();
        this.E = ij1.b;
        this.D = ij1.b;
        this.F = ij1.b;
        this.M = r85.w;
        this.N = new rgg[0];
        this.O = new rgg[0];
        this.s = new qjd(new qjd.b() { // from class: zi6
            @Override // qjd.b
            public final void consume(long j, o0c o0cVar) {
                this.a.lambda$new$2(j, o0cVar);
            }
        });
        this.u = new fx1();
        this.R = -1L;
    }
}
