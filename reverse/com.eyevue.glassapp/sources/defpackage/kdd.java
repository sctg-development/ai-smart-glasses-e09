package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public interface kdd {
    void addReference(fb4 fb4Var);

    long getCurrentSequenceNumber();

    void onTransactionCommitted();

    void onTransactionStarted();

    void removeMutationReference(fb4 fb4Var);

    void removeReference(fb4 fb4Var);

    void removeTarget(wxf wxfVar);

    void setInMemoryPins(odd oddVar);

    void updateLimboDocument(fb4 fb4Var);
}
