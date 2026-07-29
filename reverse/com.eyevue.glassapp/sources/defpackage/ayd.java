package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
public class ayd implements jb4 {
    public final n0e a;
    public final n09 b;
    public final String c;

    public ayd(n0e n0eVar, n09 n09Var, c7h c7hVar) {
        this.a = n0eVar;
        this.b = n09Var;
        this.c = c7hVar.isAuthenticated() ? c7hVar.getUid() : "";
    }

    private usb decodeOverlay(byte[] bArr, int i) {
        try {
            return usb.create(i, this.b.decodeMutation(zyh.parseFrom(bArr)));
        } catch (j18 e) {
            throw n80.fail("Overlay failed to parse: %s", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ usb lambda$getOverlay$0(Cursor cursor) {
        return decodeOverlay(cursor.getBlob(0), cursor.getInt(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getOverlays$3(int[] iArr, String[] strArr, String[] strArr2, km0 km0Var, Map map, Cursor cursor) {
        iArr[0] = cursor.getInt(1);
        strArr[0] = cursor.getString(2);
        strArr2[0] = cursor.getString(3);
        lambda$processSingleCollection$1(km0Var, map, cursor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processOverlaysInBackground$5(byte[] bArr, int i, Map map) {
        usb usbVarDecodeOverlay = decodeOverlay(bArr, i);
        synchronized (map) {
            map.put(usbVarDecodeOverlay.getKey(), usbVarDecodeOverlay);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: processOverlaysInBackground, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$processSingleCollection$1(km0 km0Var, final Map<fb4, usb> map, Cursor cursor) {
        final byte[] blob = cursor.getBlob(0);
        final int i = cursor.getInt(1);
        Runnable runnable = new Runnable() { // from class: vxd
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$processOverlaysInBackground$5(blob, i, map);
            }
        };
        if (cursor.isFirst() && cursor.isLast()) {
            runnable.run();
        } else {
            km0Var.submit(runnable);
        }
    }

    private void processSingleCollection(final Map<fb4, usb> map, final km0 km0Var, iod iodVar, List<Object> list) {
        if (list.isEmpty()) {
            return;
        }
        n0e.b bVar = new n0e.b(this.a, "SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND document_id IN (", Arrays.asList(this.c, bt4.c(iodVar)), list, wja.d);
        while (bVar.c()) {
            bVar.d().e(new ru2() { // from class: zxd
                @Override // defpackage.ru2
                public final void accept(Object obj) {
                    this.a.lambda$processSingleCollection$1(km0Var, map, (Cursor) obj);
                }
            });
        }
    }

    private void saveOverlay(int i, fb4 fb4Var, wqa wqaVar) {
        this.a.p("INSERT OR REPLACE INTO document_overlays (uid, collection_group, collection_path, document_id, largest_batch_id, overlay_mutation) VALUES (?, ?, ?, ?, ?, ?)", this.c, fb4Var.getCollectionGroup(), bt4.c(fb4Var.getPath().popLast()), fb4Var.getPath().getLastSegment(), Integer.valueOf(i), this.b.encodeMutation(wqaVar).toByteArray());
    }

    @Override // defpackage.jb4
    @l1b
    public usb getOverlay(fb4 fb4Var) {
        return (usb) this.a.t("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND document_id = ?").b(this.c, bt4.c(fb4Var.getPath().popLast()), fb4Var.getPath().getLastSegment()).d(new fn6() { // from class: yxd
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return this.a.lambda$getOverlay$0((Cursor) obj);
            }
        });
    }

    @Override // defpackage.jb4
    public Map<fb4, usb> getOverlays(SortedSet<fb4> sortedSet) {
        n80.hardAssert(sortedSet.comparator() == null, "getOverlays() requires natural order", new Object[0]);
        HashMap map = new HashMap();
        km0 km0Var = new km0();
        iod collectionPath = iod.b;
        ArrayList arrayList = new ArrayList();
        for (fb4 fb4Var : sortedSet) {
            if (!collectionPath.equals(fb4Var.getCollectionPath())) {
                processSingleCollection(map, km0Var, collectionPath, arrayList);
                collectionPath = fb4Var.getCollectionPath();
                arrayList.clear();
            }
            arrayList.add(fb4Var.getDocumentId());
        }
        processSingleCollection(map, km0Var, collectionPath, arrayList);
        km0Var.drain();
        return map;
    }

    @Override // defpackage.jb4
    public void removeOverlaysForBatchId(int i) {
        this.a.p("DELETE FROM document_overlays WHERE uid = ? AND largest_batch_id = ?", this.c, Integer.valueOf(i));
    }

    @Override // defpackage.jb4
    public void saveOverlays(int i, Map<fb4, wqa> map) {
        for (Map.Entry<fb4, wqa> entry : map.entrySet()) {
            fb4 key = entry.getKey();
            saveOverlay(i, key, (wqa) dqc.checkNotNull(entry.getValue(), "null value for key: %s", key));
        }
    }

    @Override // defpackage.jb4
    public Map<fb4, usb> getOverlays(iod iodVar, int i) {
        final HashMap map = new HashMap();
        final km0 km0Var = new km0();
        this.a.t("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND largest_batch_id > ?").b(this.c, bt4.c(iodVar), Integer.valueOf(i)).e(new ru2() { // from class: uxd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$getOverlays$2(km0Var, map, (Cursor) obj);
            }
        });
        km0Var.drain();
        return map;
    }

    @Override // defpackage.jb4
    public Map<fb4, usb> getOverlays(String str, int i, int i2) {
        final HashMap map = new HashMap();
        final String[] strArr = new String[1];
        final String[] strArr2 = new String[1];
        final int[] iArr = new int[1];
        final km0 km0Var = new km0();
        this.a.t("SELECT overlay_mutation, largest_batch_id, collection_path, document_id  FROM document_overlays WHERE uid = ? AND collection_group = ? AND largest_batch_id > ? ORDER BY largest_batch_id, collection_path, document_id LIMIT ?").b(this.c, str, Integer.valueOf(i), Integer.valueOf(i2)).e(new ru2() { // from class: wxd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$getOverlays$3(iArr, strArr, strArr2, km0Var, map, (Cursor) obj);
            }
        });
        if (strArr[0] == null) {
            return map;
        }
        n0e.d dVarT = this.a.t("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_group = ? AND (collection_path > ? OR (collection_path = ? AND document_id > ?)) AND largest_batch_id = ?");
        String str2 = this.c;
        String str3 = strArr[0];
        dVarT.b(str2, str, str3, str3, strArr2[0], Integer.valueOf(iArr[0])).e(new ru2() { // from class: xxd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$getOverlays$4(km0Var, map, (Cursor) obj);
            }
        });
        km0Var.drain();
        return map;
    }
}
