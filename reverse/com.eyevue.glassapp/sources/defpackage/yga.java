package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nModifierLocalManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierLocalManager.kt\nandroidx/compose/ui/modifier/ModifierLocalManager\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,122:1\n1208#2:123\n1187#2,2:124\n1208#2:126\n1187#2,2:127\n1208#2:129\n1187#2,2:130\n1208#2:132\n1187#2,2:133\n1208#2:172\n1187#2,2:173\n476#3,7:135\n523#3:142\n483#3,4:143\n476#3,7:147\n523#3:154\n483#3,4:155\n728#3,2:240\n728#3,2:242\n728#3,2:244\n728#3,2:246\n728#3,2:248\n728#3,2:250\n1855#4,2:159\n84#5:161\n310#6:162\n167#6:163\n168#6:171\n169#6,12:175\n311#6:187\n432#6,5:188\n312#6,2:193\n437#6:195\n442#6,2:197\n444#6,17:202\n461#6,8:222\n314#6:230\n181#6,8:231\n315#6:239\n42#7,7:164\n264#8:196\n245#9,3:199\n248#9,3:219\n*S KotlinDebug\n*F\n+ 1 ModifierLocalManager.kt\nandroidx/compose/ui/modifier/ModifierLocalManager\n*L\n44#1:123\n44#1:124,2\n45#1:126\n45#1:127,2\n46#1:129\n46#1:130,2\n47#1:132\n47#1:133,2\n93#1:172\n93#1:173,2\n64#1:135,7\n65#1:142\n64#1:143,4\n77#1:147,7\n78#1:154\n77#1:155,4\n105#1:240,2\n106#1:242,2\n111#1:244,2\n112#1:246,2\n117#1:248,2\n118#1:250,2\n85#1:159,2\n93#1:161\n93#1:162\n93#1:163\n93#1:171\n93#1:175,12\n93#1:187\n93#1:188,5\n93#1:193,2\n93#1:195\n93#1:197,2\n93#1:202,17\n93#1:222,8\n93#1:230\n93#1:231,8\n93#1:239\n93#1:164,7\n93#1:196\n93#1:199,3\n93#1:219,3\n*E\n"})
public final class yga {
    public static final int g = 8;

    @dza
    public final gtb a;

    @dza
    public final pqa<in0> b = new pqa<>(new in0[16], 0);

    @dza
    public final pqa<tga<?>> c = new pqa<>(new tga[16], 0);

    @dza
    public final pqa<qj8> d = new pqa<>(new qj8[16], 0);

    @dza
    public final pqa<tga<?>> e = new pqa<>(new tga[16], 0);
    public boolean f;

    public static final class a extends ah8 implements dm6<u1h> {
        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            yga.this.triggerUpdates();
        }
    }

    public yga(@dza gtb gtbVar) {
        this.a = gtbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    private final void invalidateConsumersOfNodeForKey(androidx.compose.ui.e.d r13, defpackage.tga<?> r14, java.util.Set<defpackage.in0> r15) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yga.invalidateConsumersOfNodeForKey(androidx.compose.ui.e$d, tga, java.util.Set):void");
    }

    @dza
    public final gtb getOwner() {
        return this.a;
    }

    public final void insertedProvider(@dza in0 in0Var, @dza tga<?> tgaVar) {
        this.b.add(in0Var);
        this.c.add(tgaVar);
        invalidate();
    }

    public final void invalidate() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.a.registerOnEndApplyChangesListener(new a());
    }

    public final void removedProvider(@dza in0 in0Var, @dza tga<?> tgaVar) {
        this.d.add(xw3.requireLayoutNode(in0Var));
        this.e.add(tgaVar);
        invalidate();
    }

    public final void triggerUpdates() {
        int i = 0;
        this.f = false;
        HashSet hashSet = new HashSet();
        pqa<qj8> pqaVar = this.d;
        int size = pqaVar.getSize();
        if (size > 0) {
            qj8[] content = pqaVar.getContent();
            int i2 = 0;
            do {
                qj8 qj8Var = content[i2];
                tga<?> tgaVar = this.e.getContent()[i2];
                if (qj8Var.getNodes$ui_release().getHead$ui_release().isAttached()) {
                    invalidateConsumersOfNodeForKey(qj8Var.getNodes$ui_release().getHead$ui_release(), tgaVar, hashSet);
                }
                i2++;
            } while (i2 < size);
        }
        this.d.clear();
        this.e.clear();
        pqa<in0> pqaVar2 = this.b;
        int size2 = pqaVar2.getSize();
        if (size2 > 0) {
            in0[] content2 = pqaVar2.getContent();
            do {
                in0 in0Var = content2[i];
                tga<?> tgaVar2 = this.c.getContent()[i];
                if (in0Var.isAttached()) {
                    invalidateConsumersOfNodeForKey(in0Var, tgaVar2, hashSet);
                }
                i++;
            } while (i < size2);
        }
        this.b.clear();
        this.c.clear();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((in0) it.next()).updateModifierLocalConsumer();
        }
    }

    public final void updatedProvider(@dza in0 in0Var, @dza tga<?> tgaVar) {
        this.b.add(in0Var);
        this.c.add(tgaVar);
        invalidate();
    }
}
