package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.RegionIterator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nRegion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Region.kt\nandroidx/core/graphics/RegionKt\n*L\n1#1,158:1\n71#1,3:159\n35#1,3:162\n44#1,3:165\n*S KotlinDebug\n*F\n+ 1 Region.kt\nandroidx/core/graphics/RegionKt\n*L\n79#1:159,3\n84#1:162,3\n89#1:165,3\n*E\n"})
public final class ued {

    public static final class a implements Iterator<Rect>, cc8 {

        @dza
        public final RegionIterator a;

        @dza
        public final Rect b;
        public boolean c;

        public a(Region region) {
            RegionIterator regionIterator = new RegionIterator(region);
            this.a = regionIterator;
            Rect rect = new Rect();
            this.b = rect;
            this.c = regionIterator.next(rect);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.c;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        @dza
        public Rect next() {
            if (!this.c) {
                throw new IndexOutOfBoundsException();
            }
            Rect rect = new Rect(this.b);
            this.c = this.a.next(this.b);
            return rect;
        }
    }

    @dza
    public static final Region and(@dza Region region, @dza Rect rect) {
        Region region2 = new Region(region);
        region2.op(rect, Region.Op.INTERSECT);
        return region2;
    }

    public static final boolean contains(@dza Region region, @dza Point point) {
        return region.contains(point.x, point.y);
    }

    public static final void forEach(@dza Region region, @dza gm6<? super Rect, u1h> gm6Var) {
        RegionIterator regionIterator = new RegionIterator(region);
        while (true) {
            Rect rect = new Rect();
            if (!regionIterator.next(rect)) {
                return;
            } else {
                gm6Var.invoke(rect);
            }
        }
    }

    @dza
    public static final Iterator<Rect> iterator(@dza Region region) {
        return new a(region);
    }

    @dza
    public static final Region minus(@dza Region region, @dza Rect rect) {
        Region region2 = new Region(region);
        region2.op(rect, Region.Op.DIFFERENCE);
        return region2;
    }

    @dza
    public static final Region not(@dza Region region) {
        Region region2 = new Region(region.getBounds());
        region2.op(region, Region.Op.DIFFERENCE);
        return region2;
    }

    @dza
    public static final Region or(@dza Region region, @dza Rect rect) {
        Region region2 = new Region(region);
        region2.union(rect);
        return region2;
    }

    @dza
    public static final Region plus(@dza Region region, @dza Rect rect) {
        Region region2 = new Region(region);
        region2.union(rect);
        return region2;
    }

    @dza
    public static final Region unaryMinus(@dza Region region) {
        Region region2 = new Region(region.getBounds());
        region2.op(region, Region.Op.DIFFERENCE);
        return region2;
    }

    @dza
    public static final Region xor(@dza Region region, @dza Rect rect) {
        Region region2 = new Region(region);
        region2.op(rect, Region.Op.XOR);
        return region2;
    }

    @dza
    public static final Region and(@dza Region region, @dza Region region2) {
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.INTERSECT);
        return region3;
    }

    @dza
    public static final Region minus(@dza Region region, @dza Region region2) {
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.DIFFERENCE);
        return region3;
    }

    @dza
    public static final Region or(@dza Region region, @dza Region region2) {
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.UNION);
        return region3;
    }

    @dza
    public static final Region plus(@dza Region region, @dza Region region2) {
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.UNION);
        return region3;
    }

    @dza
    public static final Region xor(@dza Region region, @dza Region region2) {
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.XOR);
        return region3;
    }
}
