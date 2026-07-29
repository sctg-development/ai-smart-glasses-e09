package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class ixg {
    @fb8(name = "sumOfUByte")
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final int sumOfUByte(@dza Iterable<axg> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<axg> it = iterable.iterator();
        int iM4029constructorimpl = 0;
        while (it.hasNext()) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + qxg.m4029constructorimpl(it.next().m852unboximpl() & 255));
        }
        return iM4029constructorimpl;
    }

    @fb8(name = "sumOfUInt")
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final int sumOfUInt(@dza Iterable<qxg> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<qxg> it = iterable.iterator();
        int iM4029constructorimpl = 0;
        while (it.hasNext()) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + it.next().m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @fb8(name = "sumOfULong")
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final long sumOfULong(@dza Iterable<iyg> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<iyg> it = iterable.iterator();
        long jM2347constructorimpl = 0;
        while (it.hasNext()) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + it.next().m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @fb8(name = "sumOfUShort")
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final int sumOfUShort(@dza Iterable<czg> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<czg> it = iterable.iterator();
        int iM4029constructorimpl = 0;
        while (it.hasNext()) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + qxg.m4029constructorimpl(it.next().m1204unboximpl() & czg.d));
        }
        return iM4029constructorimpl;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    public static final byte[] toUByteArray(@dza Collection<axg> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        byte[] bArrM953constructorimpl = bxg.m953constructorimpl(collection.size());
        Iterator<axg> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            bxg.m964setVurrAj0(bArrM953constructorimpl, i, it.next().m852unboximpl());
            i++;
        }
        return bArrM953constructorimpl;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    public static final int[] toUIntArray(@dza Collection<qxg> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        int[] iArrM6338constructorimpl = zxg.m6338constructorimpl(collection.size());
        Iterator<qxg> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            zxg.m6349setVXSXFK8(iArrM6338constructorimpl, i, it.next().m4081unboximpl());
            i++;
        }
        return iArrM6338constructorimpl;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    public static final long[] toULongArray(@dza Collection<iyg> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        long[] jArrM2509constructorimpl = jyg.m2509constructorimpl(collection.size());
        Iterator<iyg> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            jyg.m2520setk8EXiF4(jArrM2509constructorimpl, i, it.next().m2399unboximpl());
            i++;
        }
        return jArrM2509constructorimpl;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    public static final short[] toUShortArray(@dza Collection<czg> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        short[] sArrM1500constructorimpl = dzg.m1500constructorimpl(collection.size());
        Iterator<czg> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            dzg.m1511set01HTLdE(sArrM1500constructorimpl, i, it.next().m1204unboximpl());
            i++;
        }
        return sArrM1500constructorimpl;
    }
}
