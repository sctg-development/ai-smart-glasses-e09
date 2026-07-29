package defpackage;

import com.google.firebase.Timestamp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class n09 {
    public final lgd a;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[mxf.c.values().length];
            b = iArr;
            try {
                iArr[mxf.c.DOCUMENTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[mxf.c.QUERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[ys9.c.values().length];
            a = iArr2;
            try {
                iArr2[ys9.c.DOCUMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ys9.c.NO_DOCUMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ys9.c.UNKNOWN_DOCUMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public n09(lgd lgdVar) {
        this.a = lgdVar;
    }

    private doa decodeDocument(qa4 qa4Var, boolean z) {
        doa doaVarNewFoundDocument = doa.newFoundDocument(this.a.decodeKey(qa4Var.getName()), this.a.decodeVersion(qa4Var.getUpdateTime()), t3b.fromMap(qa4Var.getFieldsMap()));
        return z ? doaVarNewFoundDocument.setHasCommittedMutations() : doaVarNewFoundDocument;
    }

    private doa decodeNoDocument(nwa nwaVar, boolean z) {
        doa doaVarNewNoDocument = doa.newNoDocument(this.a.decodeKey(nwaVar.getName()), this.a.decodeVersion(nwaVar.getReadTime()));
        return z ? doaVarNewNoDocument.setHasCommittedMutations() : doaVarNewNoDocument;
    }

    private doa decodeUnknownDocument(g2h g2hVar) {
        return doa.newUnknownDocument(this.a.decodeKey(g2hVar.getName()), this.a.decodeVersion(g2hVar.getVersion()));
    }

    private qa4 encodeDocument(sa4 sa4Var) {
        qa4.b bVarNewBuilder = qa4.newBuilder();
        bVarNewBuilder.setName(this.a.encodeKey(sa4Var.getKey()));
        bVarNewBuilder.putAllFields(sa4Var.getData().getFieldsMap());
        bVarNewBuilder.setUpdateTime(this.a.encodeTimestamp(sa4Var.getVersion().getTimestamp()));
        return bVarNewBuilder.build();
    }

    private nwa encodeNoDocument(sa4 sa4Var) {
        nwa.b bVarNewBuilder = nwa.newBuilder();
        bVarNewBuilder.setName(this.a.encodeKey(sa4Var.getKey()));
        bVarNewBuilder.setReadTime(this.a.encodeTimestamp(sa4Var.getVersion().getTimestamp()));
        return bVarNewBuilder.build();
    }

    private g2h encodeUnknownDocument(sa4 sa4Var) {
        g2h.b bVarNewBuilder = g2h.newBuilder();
        bVarNewBuilder.setName(this.a.encodeKey(sa4Var.getKey()));
        bVarNewBuilder.setVersion(this.a.encodeTimestamp(sa4Var.getVersion().getTimestamp()));
        return bVarNewBuilder.build();
    }

    public doa a(ys9 ys9Var) {
        int i = a.a[ys9Var.getDocumentTypeCase().ordinal()];
        if (i == 1) {
            return decodeDocument(ys9Var.getDocument(), ys9Var.getHasCommittedMutations());
        }
        if (i == 2) {
            return decodeNoDocument(ys9Var.getNoDocument(), ys9Var.getHasCommittedMutations());
        }
        if (i == 3) {
            return decodeUnknownDocument(ys9Var.getUnknownDocument());
        }
        throw n80.fail("Unknown MaybeDocument %s", ys9Var);
    }

    public xqa b(bzh bzhVar) {
        int batchId = bzhVar.getBatchId();
        Timestamp timestampDecodeTimestamp = this.a.decodeTimestamp(bzhVar.getLocalWriteTime());
        int baseWritesCount = bzhVar.getBaseWritesCount();
        ArrayList arrayList = new ArrayList(baseWritesCount);
        for (int i = 0; i < baseWritesCount; i++) {
            arrayList.add(this.a.decodeMutation(bzhVar.getBaseWrites(i)));
        }
        ArrayList arrayList2 = new ArrayList(bzhVar.getWritesCount());
        int i2 = 0;
        while (i2 < bzhVar.getWritesCount()) {
            zyh writes = bzhVar.getWrites(i2);
            int i3 = i2 + 1;
            if (i3 >= bzhVar.getWritesCount() || !bzhVar.getWrites(i3).hasTransform()) {
                arrayList2.add(this.a.decodeMutation(writes));
            } else {
                n80.hardAssert(bzhVar.getWrites(i2).hasUpdate(), "TransformMutation should be preceded by a patch or set mutation", new Object[0]);
                zyh.b bVarNewBuilder = zyh.newBuilder(writes);
                Iterator<cc4.c> it = bzhVar.getWrites(i3).getTransform().getFieldTransformsList().iterator();
                while (it.hasNext()) {
                    bVarNewBuilder.addUpdateTransforms(it.next());
                }
                arrayList2.add(this.a.decodeMutation(bVarNewBuilder.build()));
                i2 = i3;
            }
            i2++;
        }
        return new xqa(batchId, timestampDecodeTimestamp, arrayList, arrayList2);
    }

    public wxf c(mxf mxfVar) {
        lxf lxfVarDecodeDocumentsTarget;
        int targetId = mxfVar.getTargetId();
        v7f v7fVarDecodeVersion = this.a.decodeVersion(mxfVar.getSnapshotVersion());
        v7f v7fVarDecodeVersion2 = this.a.decodeVersion(mxfVar.getLastLimboFreeSnapshotVersion());
        ui1 resumeToken = mxfVar.getResumeToken();
        long lastListenSequenceNumber = mxfVar.getLastListenSequenceNumber();
        int i = a.b[mxfVar.getTargetTypeCase().ordinal()];
        if (i == 1) {
            lxfVarDecodeDocumentsTarget = this.a.decodeDocumentsTarget(mxfVar.getDocuments());
        } else {
            if (i != 2) {
                throw n80.fail("Unknown targetType %d", mxfVar.getTargetTypeCase());
            }
            lxfVarDecodeDocumentsTarget = this.a.decodeQueryTarget(mxfVar.getQuery());
        }
        return new wxf(lxfVarDecodeDocumentsTarget, targetId, lastListenSequenceNumber, f4d.LISTEN, v7fVarDecodeVersion, v7fVarDecodeVersion2, resumeToken, null);
    }

    public ys9 d(sa4 sa4Var) {
        ys9.b bVarNewBuilder = ys9.newBuilder();
        if (sa4Var.isNoDocument()) {
            bVarNewBuilder.setNoDocument(encodeNoDocument(sa4Var));
        } else if (sa4Var.isFoundDocument()) {
            bVarNewBuilder.setDocument(encodeDocument(sa4Var));
        } else {
            if (!sa4Var.isUnknownDocument()) {
                throw n80.fail("Cannot encode invalid document %s", sa4Var);
            }
            bVarNewBuilder.setUnknownDocument(encodeUnknownDocument(sa4Var));
        }
        bVarNewBuilder.setHasCommittedMutations(sa4Var.hasCommittedMutations());
        return bVarNewBuilder.build();
    }

    public ug1 decodeBundledQuery(tg1 tg1Var) {
        return new ug1(this.a.decodeQueryTarget(tg1Var.getParent(), tg1Var.getStructuredQuery()), tg1Var.getLimitType().equals(tg1.c.FIRST) ? d3d.a.LIMIT_TO_FIRST : d3d.a.LIMIT_TO_LAST);
    }

    public List<kg5.c> decodeFieldIndexSegments(gn7 gn7Var) {
        ArrayList arrayList = new ArrayList();
        for (gn7.c cVar : gn7Var.getFieldsList()) {
            arrayList.add(kg5.c.create(yg5.fromServerFormat(cVar.getFieldPath()), cVar.getValueModeCase().equals(gn7.c.d.ARRAY_CONFIG) ? kg5.c.a.CONTAINS : cVar.getOrder().equals(gn7.c.EnumC0377c.ASCENDING) ? kg5.c.a.ASCENDING : kg5.c.a.DESCENDING));
        }
        return arrayList;
    }

    public wqa decodeMutation(zyh zyhVar) {
        return this.a.decodeMutation(zyhVar);
    }

    public bzh e(xqa xqaVar) {
        bzh.b bVarNewBuilder = bzh.newBuilder();
        bVarNewBuilder.setBatchId(xqaVar.getBatchId());
        bVarNewBuilder.setLocalWriteTime(this.a.encodeTimestamp(xqaVar.getLocalWriteTime()));
        Iterator<wqa> it = xqaVar.getBaseMutations().iterator();
        while (it.hasNext()) {
            bVarNewBuilder.addBaseWrites(this.a.encodeMutation(it.next()));
        }
        Iterator<wqa> it2 = xqaVar.getMutations().iterator();
        while (it2.hasNext()) {
            bVarNewBuilder.addWrites(this.a.encodeMutation(it2.next()));
        }
        return bVarNewBuilder.build();
    }

    public tg1 encodeBundledQuery(ug1 ug1Var) {
        nxf.e eVarEncodeQueryTarget = this.a.encodeQueryTarget(ug1Var.getTarget());
        tg1.b bVarNewBuilder = tg1.newBuilder();
        bVarNewBuilder.setLimitType(ug1Var.getLimitType().equals(d3d.a.LIMIT_TO_FIRST) ? tg1.c.FIRST : tg1.c.LAST);
        bVarNewBuilder.setParent(eVarEncodeQueryTarget.getParent());
        bVarNewBuilder.setStructuredQuery(eVarEncodeQueryTarget.getStructuredQuery());
        return bVarNewBuilder.build();
    }

    public gn7 encodeFieldIndexSegments(List<kg5.c> list) {
        gn7.b bVarNewBuilder = gn7.newBuilder();
        bVarNewBuilder.setQueryScope(gn7.e.COLLECTION_GROUP);
        for (kg5.c cVar : list) {
            gn7.c.b bVarNewBuilder2 = gn7.c.newBuilder();
            bVarNewBuilder2.setFieldPath(cVar.getFieldPath().canonicalString());
            if (cVar.getKind() == kg5.c.a.CONTAINS) {
                bVarNewBuilder2.setArrayConfig(gn7.c.a.CONTAINS);
            } else if (cVar.getKind() == kg5.c.a.ASCENDING) {
                bVarNewBuilder2.setOrder(gn7.c.EnumC0377c.ASCENDING);
            } else {
                bVarNewBuilder2.setOrder(gn7.c.EnumC0377c.DESCENDING);
            }
            bVarNewBuilder.addFields(bVarNewBuilder2);
        }
        return bVarNewBuilder.build();
    }

    public zyh encodeMutation(wqa wqaVar) {
        return this.a.encodeMutation(wqaVar);
    }

    public mxf f(wxf wxfVar) {
        f4d f4dVar = f4d.LISTEN;
        n80.hardAssert(f4dVar.equals(wxfVar.getPurpose()), "Only queries with purpose %s may be stored, got %s", f4dVar, wxfVar.getPurpose());
        mxf.b bVarNewBuilder = mxf.newBuilder();
        bVarNewBuilder.setTargetId(wxfVar.getTargetId()).setLastListenSequenceNumber(wxfVar.getSequenceNumber()).setLastLimboFreeSnapshotVersion(this.a.encodeVersion(wxfVar.getLastLimboFreeSnapshotVersion())).setSnapshotVersion(this.a.encodeVersion(wxfVar.getSnapshotVersion())).setResumeToken(wxfVar.getResumeToken());
        lxf target = wxfVar.getTarget();
        if (target.isDocumentQuery()) {
            bVarNewBuilder.setDocuments(this.a.encodeDocumentsTarget(target));
        } else {
            bVarNewBuilder.setQuery(this.a.encodeQueryTarget(target));
        }
        return bVarNewBuilder.build();
    }
}
