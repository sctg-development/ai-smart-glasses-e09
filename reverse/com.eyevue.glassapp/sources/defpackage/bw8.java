package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public interface bw8 {
    void makeImmutableListAt(Object msg, long offset);

    <L> void mergeListsAt(Object msg, Object otherMsg, long offset);

    <L> List<L> mutableListAt(Object msg, long offset);
}
