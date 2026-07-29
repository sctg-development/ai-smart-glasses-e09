package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface mu0 extends nca {
    lu0.c getConsistencySelectorCase();

    String getDatabase();

    ui1 getDatabaseBytes();

    String getDocuments(int i);

    ui1 getDocumentsBytes(int i);

    int getDocumentsCount();

    List<String> getDocumentsList();

    gb4 getMask();

    smg getNewTransaction();

    scg getReadTime();

    ui1 getTransaction();

    boolean hasMask();

    boolean hasNewTransaction();

    boolean hasReadTime();

    boolean hasTransaction();
}
