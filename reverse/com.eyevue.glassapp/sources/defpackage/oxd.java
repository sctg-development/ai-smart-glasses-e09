package defpackage;

import android.database.Cursor;
import com.google.firebase.Timestamp;

/* JADX INFO: loaded from: classes5.dex */
public class oxd implements vf1 {
    public final n0e a;
    public final n09 b;

    public oxd(n0e n0eVar, n09 n09Var) {
        this.a = n0eVar;
        this.b = n09Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ig1 lambda$getBundleMetadata$0(String str, Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        return new ig1(str, cursor.getInt(0), new v7f(new Timestamp(cursor.getLong(1), cursor.getInt(2))), cursor.getInt(3), cursor.getLong(4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ksa lambda$getNamedQuery$1(String str, Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            return new ksa(str, this.b.decodeBundledQuery(tg1.parseFrom(cursor.getBlob(2))), new v7f(new Timestamp(cursor.getLong(0), cursor.getInt(1))));
        } catch (j18 e) {
            throw n80.fail("NamedQuery failed to parse: %s", e);
        }
    }

    @Override // defpackage.vf1
    @l1b
    public ig1 getBundleMetadata(final String str) {
        return (ig1) this.a.t("SELECT schema_version, create_time_seconds, create_time_nanos, total_documents,  total_bytes FROM bundles WHERE bundle_id = ?").b(str).d(new fn6() { // from class: mxd
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return oxd.lambda$getBundleMetadata$0(str, (Cursor) obj);
            }
        });
    }

    @Override // defpackage.vf1
    @l1b
    public ksa getNamedQuery(final String str) {
        return (ksa) this.a.t("SELECT read_time_seconds, read_time_nanos, bundled_query_proto FROM named_queries WHERE name = ?").b(str).d(new fn6() { // from class: nxd
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return this.a.lambda$getNamedQuery$1(str, (Cursor) obj);
            }
        });
    }

    @Override // defpackage.vf1
    public void saveBundleMetadata(ig1 ig1Var) {
        this.a.p("INSERT OR REPLACE INTO bundles (bundle_id, schema_version, create_time_seconds, create_time_nanos, total_documents, total_bytes) VALUES (?, ?, ?, ?, ?, ?)", ig1Var.getBundleId(), Integer.valueOf(ig1Var.getSchemaVersion()), Long.valueOf(ig1Var.getCreateTime().getTimestamp().getSeconds()), Integer.valueOf(ig1Var.getCreateTime().getTimestamp().getNanoseconds()), Integer.valueOf(ig1Var.getTotalDocuments()), Long.valueOf(ig1Var.getTotalBytes()));
    }

    @Override // defpackage.vf1
    public void saveNamedQuery(ksa ksaVar) {
        this.a.p("INSERT OR REPLACE INTO named_queries (name, read_time_seconds, read_time_nanos, bundled_query_proto) VALUES (?, ?, ?, ?)", ksaVar.getName(), Long.valueOf(ksaVar.getReadTime().getTimestamp().getSeconds()), Integer.valueOf(ksaVar.getReadTime().getTimestamp().getNanoseconds()), this.b.encodeBundledQuery(ksaVar.getBundledQuery()).toByteArray());
    }
}
