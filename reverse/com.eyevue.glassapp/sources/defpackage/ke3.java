package defpackage;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class ke3 implements bk5<ke3> {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    @l1b
    public final t7h i;

    @l1b
    public final ile j;

    @l1b
    public final Uri k;

    @l1b
    public final lwc l;
    public final List<w6c> m;

    public ke3(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, @l1b lwc lwcVar, @l1b t7h t7hVar, @l1b ile ileVar, @l1b Uri uri, List<w6c> list) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.l = lwcVar;
        this.i = t7hVar;
        this.k = uri;
        this.j = ileVar;
        this.m = list == null ? Collections.emptyList() : list;
    }

    private static ArrayList<hh> copyAdaptationSets(List<hh> list, LinkedList<StreamKey> linkedList) {
        StreamKey streamKeyPoll = linkedList.poll();
        int i = streamKeyPoll.a;
        ArrayList<hh> arrayList = new ArrayList<>();
        do {
            int i2 = streamKeyPoll.b;
            hh hhVar = list.get(i2);
            List<gld> list2 = hhVar.c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(streamKeyPoll.c));
                streamKeyPoll = linkedList.poll();
                if (streamKeyPoll.a != i) {
                    break;
                }
            } while (streamKeyPoll.b == i2);
            arrayList.add(new hh(hhVar.a, hhVar.b, arrayList2, hhVar.d, hhVar.e, hhVar.f));
        } while (streamKeyPoll.a == i);
        linkedList.addFirst(streamKeyPoll);
        return arrayList;
    }

    @Override // defpackage.bk5
    public /* bridge */ /* synthetic */ ke3 copy(List list) {
        return copy2((List<StreamKey>) list);
    }

    public final w6c getPeriod(int i) {
        return this.m.get(i);
    }

    public final int getPeriodCount() {
        return this.m.size();
    }

    public final long getPeriodDurationMs(int i) {
        long j;
        long j2;
        if (i == this.m.size() - 1) {
            j = this.b;
            if (j == ij1.b) {
                return ij1.b;
            }
            j2 = this.m.get(i).b;
        } else {
            j = this.m.get(i + 1).b;
            j2 = this.m.get(i).b;
        }
        return j - j2;
    }

    public final long getPeriodDurationUs(int i) {
        return x8h.msToUs(getPeriodDurationMs(i));
    }

    @Override // defpackage.bk5
    /* JADX INFO: renamed from: copy, reason: avoid collision after fix types in other method */
    public final ke3 copy2(List<StreamKey> list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            int periodCount = getPeriodCount();
            j = ij1.b;
            if (i >= periodCount) {
                break;
            }
            if (((StreamKey) linkedList.peek()).a != i) {
                long periodDurationMs = getPeriodDurationMs(i);
                if (periodDurationMs != ij1.b) {
                    j2 += periodDurationMs;
                }
            } else {
                w6c period = getPeriod(i);
                arrayList.add(new w6c(period.a, period.b - j2, copyAdaptationSets(period.c, linkedList), period.d));
            }
            i++;
        }
        long j3 = this.b;
        if (j3 != ij1.b) {
            j = j3 - j2;
        }
        return new ke3(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.l, this.i, this.j, this.k, arrayList);
    }
}
