package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextUndoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextUndoManager.kt\nandroidx/compose/foundation/text/input/TextUndoManager\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,266:1\n81#2:267\n107#2,2:268\n602#3,8:270\n602#3,8:278\n1#4:286\n*S KotlinDebug\n*F\n+ 1 TextUndoManager.kt\nandroidx/compose/foundation/text/input/TextUndoManager\n*L\n46#1:267\n46#1:268,2\n72#1:270,8\n97#1:278,8\n*E\n"})
public final class z6g {

    @dza
    public static final a c = new a(null);
    public static final int d = 8;

    @dza
    public final a1h<b7g> a;

    @dza
    public final jqa b;

    public static final class a {

        /* JADX INFO: renamed from: z6g$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nTextUndoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextUndoManager.kt\nandroidx/compose/foundation/text/input/TextUndoManager$Companion$Saver\n+ 2 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion\n*L\n1#1,266:1\n125#2:267\n171#2:268\n*S KotlinDebug\n*F\n+ 1 TextUndoManager.kt\nandroidx/compose/foundation/text/input/TextUndoManager$Companion$Saver\n*L\n104#1:267\n104#1:268\n*E\n"})
        @ddf(parameters = 0)
        public static final class C0811a implements o3e<z6g, Object> {

            @dza
            public static final C0811a a = new C0811a();

            @dza
            public static final o3e<a1h<b7g>, Object> b;
            public static final int c;

            /* JADX INFO: renamed from: z6g$a$a$a, reason: collision with other inner class name */
            @p9f({"SMAP\nUndoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion$createSaver$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,174:1\n33#2,6:175\n33#2,6:181\n*S KotlinDebug\n*F\n+ 1 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion$createSaver$1\n*L\n140#1:175,6\n145#1:181,6\n*E\n"})
            public static final class C0812a implements o3e<a1h<b7g>, Object> {
                public final /* synthetic */ o3e a;

                public C0812a(o3e o3eVar) {
                    this.a = o3eVar;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // defpackage.o3e
                @dza
                public a1h<b7g> restore(@dza Object obj) {
                    t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                    List list = (List) obj;
                    int iIntValue = ((Number) list.get(0)).intValue();
                    int iIntValue2 = ((Number) list.get(1)).intValue();
                    int iIntValue3 = ((Number) list.get(2)).intValue();
                    o3e o3eVar = this.a;
                    List listCreateListBuilder = s82.createListBuilder();
                    int i = 3;
                    while (i < iIntValue2 + 3) {
                        Object objRestore = o3eVar.restore(list.get(i));
                        t08.checkNotNull(objRestore);
                        listCreateListBuilder.add(objRestore);
                        i++;
                    }
                    List listBuild = s82.build(listCreateListBuilder);
                    o3e o3eVar2 = this.a;
                    List listCreateListBuilder2 = s82.createListBuilder();
                    while (i < iIntValue2 + iIntValue3 + 3) {
                        Object objRestore2 = o3eVar2.restore(list.get(i));
                        t08.checkNotNull(objRestore2);
                        listCreateListBuilder2.add(objRestore2);
                        i++;
                    }
                    return new a1h<>(listBuild, s82.build(listCreateListBuilder2), iIntValue);
                }

                @Override // defpackage.o3e
                @dza
                public Object save(@dza q3e q3eVar, @dza a1h<b7g> a1hVar) {
                    o3e o3eVar = this.a;
                    List listCreateListBuilder = s82.createListBuilder();
                    listCreateListBuilder.add(Integer.valueOf(a1hVar.a));
                    listCreateListBuilder.add(Integer.valueOf(a1hVar.b.size()));
                    listCreateListBuilder.add(Integer.valueOf(a1hVar.c.size()));
                    p7f p7fVar = a1hVar.b;
                    int size = p7fVar.size();
                    for (int i = 0; i < size; i++) {
                        listCreateListBuilder.add(o3eVar.save(q3eVar, p7fVar.get(i)));
                    }
                    p7f p7fVar2 = a1hVar.c;
                    int size2 = p7fVar2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        listCreateListBuilder.add(o3eVar.save(q3eVar, p7fVar2.get(i2)));
                    }
                    return s82.build(listCreateListBuilder);
                }
            }

            static {
                a1h.a aVar = a1h.d;
                b = new C0812a(b7g.i.getSaver());
                c = 8;
            }

            private C0811a() {
            }

            @Override // defpackage.o3e
            @k1b
            public z6g restore(@dza Object obj) {
                t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Object obj3 = list.get(1);
                b7g b7gVarRestore = obj2 != null ? b7g.i.getSaver().restore(obj2) : null;
                o3e<a1h<b7g>, Object> o3eVar = b;
                t08.checkNotNull(obj3);
                a1h<b7g> a1hVarRestore = o3eVar.restore(obj3);
                t08.checkNotNull(a1hVarRestore);
                return new z6g(b7gVarRestore, a1hVarRestore);
            }

            @Override // defpackage.o3e
            @dza
            public Object save(@dza q3e q3eVar, @dza z6g z6gVar) {
                b7g stagingUndo = z6gVar.getStagingUndo();
                return t82.listOf(stagingUndo != null ? b7g.i.getSaver().save(q3eVar, stagingUndo) : null, b.save(q3eVar, z6gVar.a));
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z6g() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    private final void flush() {
        j6f.a aVar = j6f.e;
        j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
        gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            b7g stagingUndo = getStagingUndo();
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            if (stagingUndo != null) {
                this.a.record(stagingUndo);
            }
            setStagingUndo(null);
        } catch (Throwable th) {
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final b7g getStagingUndo() {
        return (b7g) this.b.getValue();
    }

    private final void setStagingUndo(b7g b7gVar) {
        this.b.setValue(b7gVar);
    }

    public final void clearHistory() {
        setStagingUndo(null);
        this.a.clearHistory();
    }

    public final boolean getCanRedo() {
        return this.a.getCanRedo$foundation_release() && getStagingUndo() == null;
    }

    public final boolean getCanUndo() {
        return this.a.getCanUndo$foundation_release() || getStagingUndo() != null;
    }

    public final void record(@dza b7g b7gVar) {
        j6f.a aVar = j6f.e;
        j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
        gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            b7g stagingUndo = getStagingUndo();
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            if (stagingUndo == null) {
                setStagingUndo(b7gVar);
                return;
            }
            b7g b7gVarMerge = a7g.merge(stagingUndo, b7gVar);
            if (b7gVarMerge != null) {
                setStagingUndo(b7gVarMerge);
            } else {
                flush();
                setStagingUndo(b7gVar);
            }
        } catch (Throwable th) {
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }

    public final void redo(@dza s3g s3gVar) {
        if (getCanRedo()) {
            c7g.redo(s3gVar, this.a.redo());
        }
    }

    public final void undo(@dza s3g s3gVar) {
        if (getCanUndo()) {
            flush();
            c7g.undo(s3gVar, this.a.undo());
        }
    }

    public z6g(@k1b b7g b7gVar, @dza a1h<b7g> a1hVar) {
        this.a = a1hVar;
        this.b = o7f.mutableStateOf$default(b7gVar, null, 2, null);
    }

    public /* synthetic */ z6g(b7g b7gVar, a1h a1hVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : b7gVar, (i & 2) != 0 ? new a1h(null, null, 100, 3, null) : a1hVar);
    }
}
