package defpackage;

import android.view.Menu;
import android.view.MenuItem;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/core/view/MenuKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
public final class gba {

    public static final class a implements yfe<MenuItem> {
        public final /* synthetic */ Menu a;

        public a(Menu menu) {
            this.a = menu;
        }

        @Override // defpackage.yfe
        @dza
        public Iterator<MenuItem> iterator() {
            return gba.iterator(this.a);
        }
    }

    @p9f({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/core/view/MenuKt$iterator$1\n+ 2 Menu.kt\nandroidx/core/view/MenuKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n83#2:91\n1#3:92\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/core/view/MenuKt$iterator$1\n*L\n74#1:91\n74#1:92\n*E\n"})
    public static final class b implements Iterator<MenuItem>, fc8 {
        public int a;
        public final /* synthetic */ Menu b;

        public b(Menu menu) {
            this.b = menu;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b.size();
        }

        @Override // java.util.Iterator
        public void remove() {
            u1h u1hVar;
            Menu menu = this.b;
            int i = this.a - 1;
            this.a = i;
            MenuItem item = menu.getItem(i);
            if (item != null) {
                menu.removeItem(item.getItemId());
                u1hVar = u1h.a;
            } else {
                u1hVar = null;
            }
            if (u1hVar == null) {
                throw new IndexOutOfBoundsException();
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        @dza
        public MenuItem next() {
            Menu menu = this.b;
            int i = this.a;
            this.a = i + 1;
            MenuItem item = menu.getItem(i);
            if (item != null) {
                return item;
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public static final boolean contains(@dza Menu menu, @dza MenuItem menuItem) {
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            if (t08.areEqual(menu.getItem(i), menuItem)) {
                return true;
            }
        }
        return false;
    }

    public static final void forEach(@dza Menu menu, @dza gm6<? super MenuItem, u1h> gm6Var) {
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            gm6Var.invoke(menu.getItem(i));
        }
    }

    public static final void forEachIndexed(@dza Menu menu, @dza wm6<? super Integer, ? super MenuItem, u1h> wm6Var) {
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            wm6Var.invoke(Integer.valueOf(i), menu.getItem(i));
        }
    }

    @dza
    public static final MenuItem get(@dza Menu menu, int i) {
        return menu.getItem(i);
    }

    @dza
    public static final yfe<MenuItem> getChildren(@dza Menu menu) {
        return new a(menu);
    }

    public static final int getSize(@dza Menu menu) {
        return menu.size();
    }

    public static final boolean isEmpty(@dza Menu menu) {
        return menu.size() == 0;
    }

    public static final boolean isNotEmpty(@dza Menu menu) {
        return menu.size() != 0;
    }

    @dza
    public static final Iterator<MenuItem> iterator(@dza Menu menu) {
        return new b(menu);
    }

    public static final void minusAssign(@dza Menu menu, @dza MenuItem menuItem) {
        menu.removeItem(menuItem.getItemId());
    }

    public static final void removeItemAt(@dza Menu menu, int i) {
        u1h u1hVar;
        MenuItem item = menu.getItem(i);
        if (item != null) {
            menu.removeItem(item.getItemId());
            u1hVar = u1h.a;
        } else {
            u1hVar = null;
        }
        if (u1hVar == null) {
            throw new IndexOutOfBoundsException();
        }
    }
}
