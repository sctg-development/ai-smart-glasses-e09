package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nNodeChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChainKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,843:1\n1188#2:844\n1#3:845\n*S KotlinDebug\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChainKt\n*L\n824#1:844\n*E\n"})
public final class mxa {

    @dza
    public static final a a;
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;

    public static final class a extends e.d {
        @dza
        public String toString() {
            return "<Head>";
        }
    }

    public static final class b extends ah8 implements gm6<e.c, Boolean> {
        public final /* synthetic */ pqa<e.c> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(pqa<e.c> pqaVar) {
            super(1);
            this.a = pqaVar;
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza e.c cVar) {
            this.a.add(cVar);
            return Boolean.TRUE;
        }
    }

    static {
        a aVar = new a();
        aVar.setAggregateChildKindSet$ui_release(-1);
        a = aVar;
    }

    public static final int actionForModifiers(@dza e.c cVar, @dza e.c cVar2) {
        if (t08.areEqual(cVar, cVar2)) {
            return 2;
        }
        return ke.areObjectsOfSameType(cVar, cVar2) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final pqa<e.c> fillVector(e eVar, pqa<e.c> pqaVar) {
        pqa pqaVar2 = new pqa(new e[y6d.coerceAtLeast(pqaVar.getSize(), 16)], 0);
        pqaVar2.add(eVar);
        b bVar = null;
        while (pqaVar2.isNotEmpty()) {
            e eVar2 = (e) pqaVar2.removeAt(pqaVar2.getSize() - 1);
            if (eVar2 instanceof androidx.compose.ui.a) {
                androidx.compose.ui.a aVar = (androidx.compose.ui.a) eVar2;
                pqaVar2.add(aVar.getInner$ui_release());
                pqaVar2.add(aVar.getOuter$ui_release());
            } else if (eVar2 instanceof e.c) {
                pqaVar.add(eVar2);
            } else {
                if (bVar == null) {
                    bVar = new b(pqaVar);
                }
                eVar2.all(bVar);
                bVar = bVar;
            }
        }
        return pqaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends e.d> void updateUnsafe(gha<T> ghaVar, e.d dVar) {
        t08.checkNotNull(dVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
        ghaVar.update(dVar);
    }
}
