package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class bzg {
    @fb8(name = "sumOfUByte")
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final int sumOfUByte(@dza yfe<axg> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<axg> it = yfeVar.iterator();
        int iM4029constructorimpl = 0;
        while (it.hasNext()) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + qxg.m4029constructorimpl(it.next().m852unboximpl() & 255));
        }
        return iM4029constructorimpl;
    }

    @fb8(name = "sumOfUInt")
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final int sumOfUInt(@dza yfe<qxg> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<qxg> it = yfeVar.iterator();
        int iM4029constructorimpl = 0;
        while (it.hasNext()) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + it.next().m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @fb8(name = "sumOfULong")
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final long sumOfULong(@dza yfe<iyg> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<iyg> it = yfeVar.iterator();
        long jM2347constructorimpl = 0;
        while (it.hasNext()) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + it.next().m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @fb8(name = "sumOfUShort")
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final int sumOfUShort(@dza yfe<czg> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<czg> it = yfeVar.iterator();
        int iM4029constructorimpl = 0;
        while (it.hasNext()) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + qxg.m4029constructorimpl(it.next().m1204unboximpl() & czg.d));
        }
        return iM4029constructorimpl;
    }
}
