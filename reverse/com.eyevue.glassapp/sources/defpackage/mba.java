package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
@pxf(19)
public class mba implements z1c, sy6 {
    public final String d;
    public final lba f;
    public final Path a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final List<z1c> e = new ArrayList();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[lba.a.values().length];
            a = iArr;
            try {
                iArr[lba.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[lba.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[lba.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[lba.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[lba.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public mba(lba lbaVar) {
        this.d = lbaVar.getName();
        this.f = lbaVar;
    }

    private void addPaths() {
        for (int i = 0; i < this.e.size(); i++) {
            this.c.addPath(this.e.get(i).getPath());
        }
    }

    @pxf(19)
    private void opFirstPathWithRest(Path.Op op) {
        this.b.reset();
        this.a.reset();
        for (int size = this.e.size() - 1; size >= 1; size--) {
            z1c z1cVar = this.e.get(size);
            if (z1cVar instanceof mv2) {
                mv2 mv2Var = (mv2) z1cVar;
                List<z1c> listB = mv2Var.b();
                for (int size2 = listB.size() - 1; size2 >= 0; size2--) {
                    Path path = listB.get(size2).getPath();
                    path.transform(mv2Var.c());
                    this.b.addPath(path);
                }
            } else {
                this.b.addPath(z1cVar.getPath());
            }
        }
        z1c z1cVar2 = this.e.get(0);
        if (z1cVar2 instanceof mv2) {
            mv2 mv2Var2 = (mv2) z1cVar2;
            List<z1c> listB2 = mv2Var2.b();
            for (int i = 0; i < listB2.size(); i++) {
                Path path2 = listB2.get(i).getPath();
                path2.transform(mv2Var2.c());
                this.a.addPath(path2);
            }
        } else {
            this.a.set(z1cVar2.getPath());
        }
        this.c.op(this.a, this.b, op);
    }

    @Override // defpackage.sy6
    public void absorbContent(ListIterator<ev2> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            ev2 ev2VarPrevious = listIterator.previous();
            if (ev2VarPrevious instanceof z1c) {
                this.e.add((z1c) ev2VarPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // defpackage.ev2
    public String getName() {
        return this.d;
    }

    @Override // defpackage.z1c
    public Path getPath() {
        this.c.reset();
        if (this.f.isHidden()) {
            return this.c;
        }
        int i = a.a[this.f.getMode().ordinal()];
        if (i == 1) {
            addPaths();
        } else if (i == 2) {
            opFirstPathWithRest(Path.Op.UNION);
        } else if (i == 3) {
            opFirstPathWithRest(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            opFirstPathWithRest(Path.Op.INTERSECT);
        } else if (i == 5) {
            opFirstPathWithRest(Path.Op.XOR);
        }
        return this.c;
    }

    @Override // defpackage.ev2
    public void setContents(List<ev2> list, List<ev2> list2) {
        for (int i = 0; i < this.e.size(); i++) {
            this.e.get(i).setContents(list, list2);
        }
    }
}
