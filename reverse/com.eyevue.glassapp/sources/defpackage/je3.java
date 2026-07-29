package defpackage;

import androidx.media3.exoplayer.offline.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class je3 extends g<ke3> {
    public final rs0 p;

    public class a extends dvd<ex1, IOException> {
        public final /* synthetic */ hg3 C;
        public final /* synthetic */ int F;
        public final /* synthetic */ gld H;

        public a(hg3 hg3Var, int i, gld gldVar) {
            this.C = hg3Var;
            this.F = i;
            this.H = gldVar;
        }

        @Override // defpackage.dvd
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ex1 b() throws IOException {
            return re3.loadChunkIndex(this.C, this.F, this.H);
        }
    }

    public static final class b extends g.b<ke3> {
        public b(gk1.d dVar) {
            super(dVar, new le3());
        }

        @vn1
        public b setManifestParser(le3 le3Var) {
            this.b = le3Var;
            return this;
        }

        @Override // defpackage.xbe
        public je3 create(h1a h1aVar) {
            return new je3(h1aVar, this.b, this.a, this.c, this.d, this.e, this.f, null);
        }

        @Override // androidx.media3.exoplayer.offline.g.b, defpackage.xbe
        @vn1
        public b setDurationUs(long j) {
            super.setDurationUs(j);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.g.b, defpackage.xbe
        @vn1
        public b setExecutor(Executor executor) {
            super.setExecutor(executor);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.g.b, defpackage.xbe
        @vn1
        public b setMaxMergedSegmentStartTimeDiffMs(long j) {
            super.setMaxMergedSegmentStartTimeDiffMs(j);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.g.b, defpackage.xbe
        @vn1
        public b setStartPositionUs(long j) {
            super.setStartPositionUs(j);
            return this;
        }
    }

    public /* synthetic */ je3(h1a h1aVar, f1c.a aVar, gk1.d dVar, Executor executor, long j, long j2, long j3, a aVar2) {
        this(h1aVar, aVar, dVar, executor, j, j2, j3);
    }

    private void addSegmentsForAdaptationSet(hg3 hg3Var, hh hhVar, long j, long j2, boolean z, ArrayList<g.d> arrayList) throws InterruptedException, IOException {
        for (int i = 0; i < hhVar.c.size(); i++) {
            gld gldVar = hhVar.c.get(i);
            try {
                try {
                    qe3 segmentIndex = getSegmentIndex(hg3Var, hhVar.b, gldVar, z);
                    if (segmentIndex == null) {
                        throw new le4("Missing segment index");
                    }
                    long segmentCount = segmentIndex.getSegmentCount(j2);
                    if (segmentCount == -1) {
                        throw new le4("Unbounded segment index");
                    }
                    String str = ((ps0) x8h.castNonNull(this.p.selectBaseUrl(gldVar.d))).a;
                    v6d initializationUri = gldVar.getInitializationUri();
                    if (initializationUri != null) {
                        arrayList.add(createSegment(gldVar, str, j, initializationUri));
                    }
                    v6d indexUri = gldVar.getIndexUri();
                    if (indexUri != null) {
                        arrayList.add(createSegment(gldVar, str, j, indexUri));
                    }
                    long j3 = this.a - j;
                    long j4 = this.b;
                    long j5 = j4 != ij1.b ? j4 + j3 : -9223372036854775807L;
                    long firstSegmentNum = (z || j3 <= 0) ? segmentIndex.getFirstSegmentNum() : segmentIndex.getSegmentNum(j3, j2);
                    long firstSegmentNum2 = (j5 == ij1.b || z || j5 >= j + j2) ? (segmentIndex.getFirstSegmentNum() + segmentCount) - 1 : segmentIndex.getSegmentNum(j5, j2);
                    for (long j6 = firstSegmentNum; j6 <= firstSegmentNum2; j6++) {
                        arrayList.add(createSegment(gldVar, str, j + segmentIndex.getTimeUs(j6), segmentIndex.getSegmentUrl(j6)));
                    }
                } catch (IOException e) {
                    e = e;
                    if (!z) {
                        throw e;
                    }
                }
            } catch (IOException e2) {
                e = e2;
            }
        }
    }

    private g.d createSegment(gld gldVar, String str, long j, v6d v6dVar) {
        return new g.d(j, re3.buildDataSpec(gldVar, str, v6dVar, 0, uk7.of()));
    }

    @l1b
    private qe3 getSegmentIndex(hg3 hg3Var, int i, gld gldVar, boolean z) throws InterruptedException, IOException {
        qe3 index = gldVar.getIndex();
        if (index != null) {
            return index;
        }
        ex1 ex1Var = (ex1) b(new a(hg3Var, i, gldVar), z);
        if (ex1Var == null) {
            return null;
        }
        return new se3(ex1Var, gldVar.e);
    }

    @Override // androidx.media3.exoplayer.offline.g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public List<g.d> e(hg3 hg3Var, ke3 ke3Var, boolean z) throws InterruptedException, IOException {
        ArrayList<g.d> arrayList = new ArrayList<>();
        for (int i = 0; i < ke3Var.getPeriodCount(); i++) {
            w6c period = ke3Var.getPeriod(i);
            long jMsToUs = x8h.msToUs(period.b);
            long periodDurationUs = ke3Var.getPeriodDurationUs(i);
            if (periodDurationUs == ij1.b || jMsToUs + periodDurationUs > this.a) {
                long j = this.b;
                if (j != ij1.b && jMsToUs >= this.a + j) {
                    break;
                }
                int i2 = 0;
                for (List<hh> list = period.c; i2 < list.size(); list = list) {
                    addSegmentsForAdaptationSet(hg3Var, list.get(i2), jMsToUs, periodDurationUs, z, arrayList);
                    i2++;
                }
            }
        }
        return arrayList;
    }

    @Deprecated
    public je3(h1a h1aVar, gk1.d dVar) {
        this(h1aVar, dVar, new j63());
    }

    @Deprecated
    public je3(h1a h1aVar, gk1.d dVar, Executor executor) {
        this(h1aVar, new le3(), dVar, executor, 20000L, 0L, ij1.b);
    }

    private je3(h1a h1aVar, f1c.a<ke3> aVar, gk1.d dVar, Executor executor, long j, long j2, long j3) {
        super(h1aVar, aVar, dVar, executor, j, j2, j3);
        this.p = new rs0();
    }
}
