package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface fzh extends nca {
    spc getCurrentDocument();

    String getDelete();

    ui1 getDeleteBytes();

    zyh.c getOperationCase();

    cc4 getTransform();

    qa4 getUpdate();

    gb4 getUpdateMask();

    cc4.c getUpdateTransforms(int i);

    int getUpdateTransformsCount();

    List<cc4.c> getUpdateTransformsList();

    String getVerify();

    ui1 getVerifyBytes();

    boolean hasCurrentDocument();

    boolean hasDelete();

    boolean hasTransform();

    boolean hasUpdate();

    boolean hasUpdateMask();

    boolean hasVerify();
}
