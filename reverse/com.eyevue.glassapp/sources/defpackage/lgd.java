package defpackage;

import com.google.firebase.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class lgd {
    public final hh3 a;
    public final String b;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;
        public static final /* synthetic */ int[] e;
        public static final /* synthetic */ int[] f;
        public static final /* synthetic */ int[] g;
        public static final /* synthetic */ int[] h;
        public static final /* synthetic */ int[] i;
        public static final /* synthetic */ int[] j;
        public static final /* synthetic */ int[] k;
        public static final /* synthetic */ int[] l;
        public static final /* synthetic */ int[] m;

        static {
            int[] iArr = new int[hx8.c.values().length];
            m = iArr;
            try {
                iArr[hx8.c.TARGET_CHANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                m[hx8.c.DOCUMENT_CHANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                m[hx8.c.DOCUMENT_DELETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                m[hx8.c.DOCUMENT_REMOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                m[hx8.c.FILTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                m[hx8.c.RESPONSETYPE_NOT_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[txf.c.values().length];
            l = iArr2;
            try {
                iArr2[txf.c.NO_CHANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                l[txf.c.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                l[txf.c.REMOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                l[txf.c.CURRENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                l[txf.c.RESET.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                l[txf.c.UNRECOGNIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr3 = new int[nnf.g.values().length];
            k = iArr3;
            try {
                iArr3[nnf.g.ASCENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                k[nnf.g.DESCENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            int[] iArr4 = new int[nnf.h.b.values().length];
            j = iArr4;
            try {
                iArr4[nnf.h.b.LESS_THAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                j[nnf.h.b.LESS_THAN_OR_EQUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                j[nnf.h.b.EQUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                j[nnf.h.b.NOT_EQUAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                j[nnf.h.b.GREATER_THAN_OR_EQUAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                j[nnf.h.b.GREATER_THAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                j[nnf.h.b.ARRAY_CONTAINS.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                j[nnf.h.b.IN.ordinal()] = 8;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                j[nnf.h.b.ARRAY_CONTAINS_ANY.ordinal()] = 9;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                j[nnf.h.b.NOT_IN.ordinal()] = 10;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr5 = new int[hg5.b.values().length];
            i = iArr5;
            try {
                iArr5[hg5.b.LESS_THAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                i[hg5.b.LESS_THAN_OR_EQUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                i[hg5.b.EQUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                i[hg5.b.NOT_EQUAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                i[hg5.b.GREATER_THAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                i[hg5.b.GREATER_THAN_OR_EQUAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                i[hg5.b.ARRAY_CONTAINS.ordinal()] = 7;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                i[hg5.b.IN.ordinal()] = 8;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                i[hg5.b.ARRAY_CONTAINS_ANY.ordinal()] = 9;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                i[hg5.b.NOT_IN.ordinal()] = 10;
            } catch (NoSuchFieldError unused34) {
            }
            int[] iArr6 = new int[nnf.r.c.values().length];
            h = iArr6;
            try {
                iArr6[nnf.r.c.IS_NAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                h[nnf.r.c.IS_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                h[nnf.r.c.IS_NOT_NAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                h[nnf.r.c.IS_NOT_NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused38) {
            }
            int[] iArr7 = new int[nnf.l.b.values().length];
            g = iArr7;
            try {
                iArr7[nnf.l.b.COMPOSITE_FILTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                g[nnf.l.b.FIELD_FILTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                g[nnf.l.b.UNARY_FILTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused41) {
            }
            int[] iArr8 = new int[nnf.e.b.values().length];
            f = iArr8;
            try {
                iArr8[nnf.e.b.AND.ordinal()] = 1;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f[nnf.e.b.OR.ordinal()] = 2;
            } catch (NoSuchFieldError unused43) {
            }
            int[] iArr9 = new int[bn2.a.values().length];
            e = iArr9;
            try {
                iArr9[bn2.a.AND.ordinal()] = 1;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                e[bn2.a.OR.ordinal()] = 2;
            } catch (NoSuchFieldError unused45) {
            }
            int[] iArr10 = new int[f4d.values().length];
            d = iArr10;
            try {
                iArr10[f4d.LISTEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                d[f4d.EXISTENCE_FILTER_MISMATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                d[f4d.EXISTENCE_FILTER_MISMATCH_BLOOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                d[f4d.LIMBO_RESOLUTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused49) {
            }
            int[] iArr11 = new int[cc4.c.EnumC0220c.values().length];
            c = iArr11;
            try {
                iArr11[cc4.c.EnumC0220c.SET_TO_SERVER_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                c[cc4.c.EnumC0220c.APPEND_MISSING_ELEMENTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                c[cc4.c.EnumC0220c.REMOVE_ALL_FROM_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                c[cc4.c.EnumC0220c.INCREMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused53) {
            }
            int[] iArr12 = new int[spc.c.values().length];
            b = iArr12;
            try {
                iArr12[spc.c.UPDATE_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                b[spc.c.EXISTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                b[spc.c.CONDITIONTYPE_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused56) {
            }
            int[] iArr13 = new int[zyh.c.values().length];
            a = iArr13;
            try {
                iArr13[zyh.c.UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                a[zyh.c.DELETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                a[zyh.c.VERIFY.ordinal()] = 3;
            } catch (NoSuchFieldError unused59) {
            }
        }
    }

    public lgd(hh3 hh3Var) {
        this.a = hh3Var;
        this.b = encodedDatabaseId(hh3Var).canonicalString();
    }

    private qg5 decodeDocumentMask(gb4 gb4Var) {
        int fieldPathsCount = gb4Var.getFieldPathsCount();
        HashSet hashSet = new HashSet(fieldPathsCount);
        for (int i = 0; i < fieldPathsCount; i++) {
            hashSet.add(yg5.fromServerFormat(gb4Var.getFieldPaths(i)));
        }
        return qg5.fromSet(hashSet);
    }

    private hg5.b decodeFieldFilterOperator(nnf.h.b bVar) {
        switch (a.j[bVar.ordinal()]) {
            case 1:
                return hg5.b.LESS_THAN;
            case 2:
                return hg5.b.LESS_THAN_OR_EQUAL;
            case 3:
                return hg5.b.EQUAL;
            case 4:
                return hg5.b.NOT_EQUAL;
            case 5:
                return hg5.b.GREATER_THAN_OR_EQUAL;
            case 6:
                return hg5.b.GREATER_THAN;
            case 7:
                return hg5.b.ARRAY_CONTAINS;
            case 8:
                return hg5.b.IN;
            case 9:
                return hg5.b.ARRAY_CONTAINS_ANY;
            case 10:
                return hg5.b.NOT_IN;
            default:
                throw n80.fail("Unhandled FieldFilter.operator %d", bVar);
        }
    }

    private dh5 decodeFieldTransform(cc4.c cVar) {
        int i = a.c[cVar.getTransformTypeCase().ordinal()];
        if (i == 1) {
            n80.hardAssert(cVar.getSetToServerValue() == cc4.c.b.REQUEST_TIME, "Unknown transform setToServerValue: %s", cVar.getSetToServerValue());
            return new dh5(yg5.fromServerFormat(cVar.getFieldPath()), zke.getInstance());
        }
        if (i == 2) {
            return new dh5(yg5.fromServerFormat(cVar.getFieldPath()), new i70.b(cVar.getAppendMissingElements().getValuesList()));
        }
        if (i == 3) {
            return new dh5(yg5.fromServerFormat(cVar.getFieldPath()), new i70.a(cVar.getRemoveAllFromArray().getValuesList()));
        }
        if (i == 4) {
            return new dh5(yg5.fromServerFormat(cVar.getFieldPath()), new n2b(cVar.getIncrement()));
        }
        throw n80.fail("Unknown FieldTransform proto: %s", cVar);
    }

    private List<tj5> decodeFilters(nnf.l lVar) {
        tj5 tj5VarD = d(lVar);
        if (tj5VarD instanceof bn2) {
            bn2 bn2Var = (bn2) tj5VarD;
            if (bn2Var.isFlatConjunction()) {
                return bn2Var.getFilters();
            }
        }
        return Collections.singletonList(tj5VarD);
    }

    private doa decodeFoundDocument(nu0 nu0Var) {
        n80.hardAssert(nu0Var.getResultCase().equals(nu0.c.FOUND), "Tried to deserialize a found document from a missing document.", new Object[0]);
        fb4 fb4VarDecodeKey = decodeKey(nu0Var.getFound().getName());
        t3b t3bVarFromMap = t3b.fromMap(nu0Var.getFound().getFieldsMap());
        v7f v7fVarDecodeVersion = decodeVersion(nu0Var.getFound().getUpdateTime());
        n80.hardAssert(!v7fVarDecodeVersion.equals(v7f.b), "Got a document response with no snapshot version", new Object[0]);
        return doa.newFoundDocument(fb4VarDecodeKey, v7fVarDecodeVersion, t3bVarFromMap);
    }

    private doa decodeMissingDocument(nu0 nu0Var) {
        n80.hardAssert(nu0Var.getResultCase().equals(nu0.c.MISSING), "Tried to deserialize a missing document from a found document.", new Object[0]);
        fb4 fb4VarDecodeKey = decodeKey(nu0Var.getMissing());
        v7f v7fVarDecodeVersion = decodeVersion(nu0Var.getReadTime());
        n80.hardAssert(!v7fVarDecodeVersion.equals(v7f.b), "Got a no document response with no snapshot version", new Object[0]);
        return doa.newNoDocument(fb4VarDecodeKey, v7fVarDecodeVersion);
    }

    private rqb decodeOrderBy(nnf.n nVar) {
        rqb.a aVar;
        yg5 yg5VarFromServerFormat = yg5.fromServerFormat(nVar.getField().getFieldPath());
        int i = a.k[nVar.getDirection().ordinal()];
        if (i == 1) {
            aVar = rqb.a.ASCENDING;
        } else {
            if (i != 2) {
                throw n80.fail("Unrecognized direction %d", nVar.getDirection());
            }
            aVar = rqb.a.DESCENDING;
        }
        return rqb.getInstance(aVar, yg5VarFromServerFormat);
    }

    private tpc decodePrecondition(spc spcVar) {
        int i = a.b[spcVar.getConditionTypeCase().ordinal()];
        if (i == 1) {
            return tpc.updateTime(decodeVersion(spcVar.getUpdateTime()));
        }
        if (i == 2) {
            return tpc.exists(spcVar.getExists());
        }
        if (i == 3) {
            return tpc.c;
        }
        throw n80.fail("Unknown precondition", new Object[0]);
    }

    private iod decodeQueryPath(String str) {
        iod iodVarDecodeResourceName = decodeResourceName(str);
        return iodVarDecodeResourceName.length() == 4 ? iod.b : extractLocalPathFromResourceName(iodVarDecodeResourceName);
    }

    private iod decodeResourceName(String str) {
        iod iodVarFromString = iod.fromString(str);
        n80.hardAssert(isValidResourceName(iodVarFromString), "Tried to deserialize invalid key %s", iodVarFromString);
        return iodVarFromString;
    }

    private tj5 decodeUnaryFilter(nnf.r rVar) {
        yg5 yg5VarFromServerFormat = yg5.fromServerFormat(rVar.getField().getFieldPath());
        int i = a.h[rVar.getOp().ordinal()];
        if (i == 1) {
            return hg5.create(yg5VarFromServerFormat, hg5.b.EQUAL, wah.b);
        }
        if (i == 2) {
            return hg5.create(yg5VarFromServerFormat, hg5.b.EQUAL, wah.c);
        }
        if (i == 3) {
            return hg5.create(yg5VarFromServerFormat, hg5.b.NOT_EQUAL, wah.b);
        }
        if (i == 4) {
            return hg5.create(yg5VarFromServerFormat, hg5.b.NOT_EQUAL, wah.c);
        }
        throw n80.fail("Unrecognized UnaryFilter.operator %d", rVar.getOp());
    }

    private gb4 encodeDocumentMask(qg5 qg5Var) {
        gb4.b bVarNewBuilder = gb4.newBuilder();
        Iterator<yg5> it = qg5Var.getMask().iterator();
        while (it.hasNext()) {
            bVarNewBuilder.addFieldPaths(it.next().canonicalString());
        }
        return bVarNewBuilder.build();
    }

    private nnf.h.b encodeFieldFilterOperator(hg5.b bVar) {
        switch (a.i[bVar.ordinal()]) {
            case 1:
                return nnf.h.b.LESS_THAN;
            case 2:
                return nnf.h.b.LESS_THAN_OR_EQUAL;
            case 3:
                return nnf.h.b.EQUAL;
            case 4:
                return nnf.h.b.NOT_EQUAL;
            case 5:
                return nnf.h.b.GREATER_THAN;
            case 6:
                return nnf.h.b.GREATER_THAN_OR_EQUAL;
            case 7:
                return nnf.h.b.ARRAY_CONTAINS;
            case 8:
                return nnf.h.b.IN;
            case 9:
                return nnf.h.b.ARRAY_CONTAINS_ANY;
            case 10:
                return nnf.h.b.NOT_IN;
            default:
                throw n80.fail("Unknown operator %d", bVar);
        }
    }

    private nnf.j encodeFieldPath(yg5 yg5Var) {
        return nnf.j.newBuilder().setFieldPath(yg5Var.canonicalString()).build();
    }

    private cc4.c encodeFieldTransform(dh5 dh5Var) {
        gng operation = dh5Var.getOperation();
        if (operation instanceof zke) {
            return cc4.c.newBuilder().setFieldPath(dh5Var.getFieldPath().canonicalString()).setSetToServerValue(cc4.c.b.REQUEST_TIME).build();
        }
        if (operation instanceof i70.b) {
            return cc4.c.newBuilder().setFieldPath(dh5Var.getFieldPath().canonicalString()).setAppendMissingElements(k70.newBuilder().addAllValues(((i70.b) operation).getElements())).build();
        }
        if (operation instanceof i70.a) {
            return cc4.c.newBuilder().setFieldPath(dh5Var.getFieldPath().canonicalString()).setRemoveAllFromArray(k70.newBuilder().addAllValues(((i70.a) operation).getElements())).build();
        }
        if (operation instanceof n2b) {
            return cc4.c.newBuilder().setFieldPath(dh5Var.getFieldPath().canonicalString()).setIncrement(((n2b) operation).getOperand()).build();
        }
        throw n80.fail("Unknown transform: %s", operation);
    }

    private nnf.l encodeFilters(List<tj5> list) {
        return g(new bn2(list, bn2.a.AND));
    }

    @l1b
    private String encodeLabel(f4d f4dVar) {
        int i = a.d[f4dVar.ordinal()];
        if (i == 1) {
            return null;
        }
        if (i == 2) {
            return "existence-filter-mismatch";
        }
        if (i == 3) {
            return "existence-filter-mismatch-bloom";
        }
        if (i == 4) {
            return "limbo-document";
        }
        throw n80.fail("Unrecognized query purpose: %s", f4dVar);
    }

    private nnf.n encodeOrderBy(rqb rqbVar) {
        nnf.n.a aVarNewBuilder = nnf.n.newBuilder();
        if (rqbVar.getDirection().equals(rqb.a.ASCENDING)) {
            aVarNewBuilder.setDirection(nnf.g.ASCENDING);
        } else {
            aVarNewBuilder.setDirection(nnf.g.DESCENDING);
        }
        aVarNewBuilder.setField(encodeFieldPath(rqbVar.getField()));
        return aVarNewBuilder.build();
    }

    private spc encodePrecondition(tpc tpcVar) {
        n80.hardAssert(!tpcVar.isNone(), "Can't serialize an empty precondition", new Object[0]);
        spc.b bVarNewBuilder = spc.newBuilder();
        if (tpcVar.getUpdateTime() != null) {
            return bVarNewBuilder.setUpdateTime(encodeVersion(tpcVar.getUpdateTime())).build();
        }
        if (tpcVar.getExists() != null) {
            return bVarNewBuilder.setExists(tpcVar.getExists().booleanValue()).build();
        }
        throw n80.fail("Unknown Precondition", new Object[0]);
    }

    private String encodeQueryPath(iod iodVar) {
        return encodeResourceName(this.a, iodVar);
    }

    private String encodeResourceName(hh3 hh3Var, iod iodVar) {
        return encodedDatabaseId(hh3Var).append("documents").append(iodVar).canonicalString();
    }

    private static iod encodedDatabaseId(hh3 hh3Var) {
        return iod.fromSegments(Arrays.asList("projects", hh3Var.getProjectId(), "databases", hh3Var.getDatabaseId()));
    }

    private static iod extractLocalPathFromResourceName(iod iodVar) {
        n80.hardAssert(iodVar.length() > 4 && iodVar.getSegment(4).equals("documents"), "Tried to deserialize invalid key %s", iodVar);
        return iodVar.popFirst(5);
    }

    private fhf fromStatus(ehf ehfVar) {
        return fhf.fromCodeValue(ehfVar.getCode()).withDescription(ehfVar.getMessage());
    }

    private static boolean isValidResourceName(iod iodVar) {
        return iodVar.length() >= 4 && iodVar.getSegment(0).equals("projects") && iodVar.getSegment(2).equals("databases");
    }

    @mkh
    public bn2 a(nnf.e eVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<nnf.l> it = eVar.getFiltersList().iterator();
        while (it.hasNext()) {
            arrayList.add(d(it.next()));
        }
        return new bn2(arrayList, b(eVar.getOp()));
    }

    public bn2.a b(nnf.e.b bVar) {
        int i = a.f[bVar.ordinal()];
        if (i == 1) {
            return bn2.a.AND;
        }
        if (i == 2) {
            return bn2.a.OR;
        }
        throw n80.fail("Only AND and OR composite filter types are supported.", new Object[0]);
    }

    @mkh
    public hg5 c(nnf.h hVar) {
        return hg5.create(yg5.fromServerFormat(hVar.getField().getFieldPath()), decodeFieldFilterOperator(hVar.getOp()), hVar.getValue());
    }

    @mkh
    public tj5 d(nnf.l lVar) {
        int i = a.g[lVar.getFilterTypeCase().ordinal()];
        if (i == 1) {
            return a(lVar.getCompositeFilter());
        }
        if (i == 2) {
            return c(lVar.getFieldFilter());
        }
        if (i == 3) {
            return decodeUnaryFilter(lVar.getUnaryFilter());
        }
        throw n80.fail("Unrecognized Filter.filterType %d", lVar.getFilterTypeCase());
    }

    public String databaseName() {
        return this.b;
    }

    public lxf decodeDocumentsTarget(nxf.c cVar) {
        int documentsCount = cVar.getDocumentsCount();
        n80.hardAssert(documentsCount == 1, "DocumentsTarget contained other than 1 document %d", Integer.valueOf(documentsCount));
        return d3d.atPath(decodeQueryPath(cVar.getDocuments(0))).toTarget();
    }

    public fb4 decodeKey(String str) {
        iod iodVarDecodeResourceName = decodeResourceName(str);
        n80.hardAssert(iodVarDecodeResourceName.getSegment(1).equals(this.a.getProjectId()), "Tried to deserialize key from different project.", new Object[0]);
        n80.hardAssert(iodVarDecodeResourceName.getSegment(3).equals(this.a.getDatabaseId()), "Tried to deserialize key from different database.", new Object[0]);
        return fb4.fromPath(extractLocalPathFromResourceName(iodVarDecodeResourceName));
    }

    public doa decodeMaybeDocument(nu0 nu0Var) {
        if (nu0Var.getResultCase().equals(nu0.c.FOUND)) {
            return decodeFoundDocument(nu0Var);
        }
        if (nu0Var.getResultCase().equals(nu0.c.MISSING)) {
            return decodeMissingDocument(nu0Var);
        }
        throw new IllegalArgumentException("Unknown result case: " + nu0Var.getResultCase());
    }

    public wqa decodeMutation(zyh zyhVar) {
        tpc tpcVarDecodePrecondition = zyhVar.hasCurrentDocument() ? decodePrecondition(zyhVar.getCurrentDocument()) : tpc.c;
        ArrayList arrayList = new ArrayList();
        Iterator<cc4.c> it = zyhVar.getUpdateTransformsList().iterator();
        while (it.hasNext()) {
            arrayList.add(decodeFieldTransform(it.next()));
        }
        int i = a.a[zyhVar.getOperationCase().ordinal()];
        if (i == 1) {
            return zyhVar.hasUpdateMask() ? new v1c(decodeKey(zyhVar.getUpdate().getName()), t3b.fromMap(zyhVar.getUpdate().getFieldsMap()), decodeDocumentMask(zyhVar.getUpdateMask()), tpcVarDecodePrecondition, arrayList) : new pne(decodeKey(zyhVar.getUpdate().getName()), t3b.fromMap(zyhVar.getUpdate().getFieldsMap()), tpcVarDecodePrecondition, arrayList);
        }
        if (i == 2) {
            return new dy3(decodeKey(zyhVar.getDelete()), tpcVarDecodePrecondition);
        }
        if (i == 3) {
            return new wch(decodeKey(zyhVar.getVerify()), tpcVarDecodePrecondition);
        }
        throw n80.fail("Unknown mutation operation: %d", zyhVar.getOperationCase());
    }

    public era decodeMutationResult(lzh lzhVar, v7f v7fVar) {
        v7f v7fVarDecodeVersion = decodeVersion(lzhVar.getUpdateTime());
        if (!v7f.b.equals(v7fVarDecodeVersion)) {
            v7fVar = v7fVarDecodeVersion;
        }
        int transformResultsCount = lzhVar.getTransformResultsCount();
        ArrayList arrayList = new ArrayList(transformResultsCount);
        for (int i = 0; i < transformResultsCount; i++) {
            arrayList.add(lzhVar.getTransformResults(i));
        }
        return new era(v7fVar, arrayList);
    }

    public lxf decodeQueryTarget(String str, nnf nnfVar) {
        iod iodVar;
        String collectionId;
        List listEmptyList;
        iod iodVarDecodeQueryPath = decodeQueryPath(str);
        int fromCount = nnfVar.getFromCount();
        if (fromCount <= 0) {
            iodVar = iodVarDecodeQueryPath;
            collectionId = null;
        } else {
            n80.hardAssert(fromCount == 1, "StructuredQuery.from with more than one collection is not supported.", new Object[0]);
            nnf.c from = nnfVar.getFrom(0);
            if (from.getAllDescendants()) {
                iodVar = iodVarDecodeQueryPath;
                collectionId = from.getCollectionId();
            } else {
                iodVarDecodeQueryPath = iodVarDecodeQueryPath.append(from.getCollectionId());
                iodVar = iodVarDecodeQueryPath;
                collectionId = null;
            }
        }
        List<tj5> listDecodeFilters = nnfVar.hasWhere() ? decodeFilters(nnfVar.getWhere()) : Collections.emptyList();
        int orderByCount = nnfVar.getOrderByCount();
        if (orderByCount > 0) {
            ArrayList arrayList = new ArrayList(orderByCount);
            for (int i = 0; i < orderByCount; i++) {
                arrayList.add(decodeOrderBy(nnfVar.getOrderBy(i)));
            }
            listEmptyList = arrayList;
        } else {
            listEmptyList = Collections.emptyList();
        }
        return new lxf(iodVar, collectionId, listDecodeFilters, listEmptyList, nnfVar.hasLimit() ? nnfVar.getLimit().getValue() : -1L, nnfVar.hasStartAt() ? new na1(nnfVar.getStartAt().getValuesList(), nnfVar.getStartAt().getBefore()) : null, nnfVar.hasEndAt() ? new na1(nnfVar.getEndAt().getValuesList(), !nnfVar.getEndAt().getBefore()) : null);
    }

    public Timestamp decodeTimestamp(scg scgVar) {
        return new Timestamp(scgVar.getSeconds(), scgVar.getNanos());
    }

    public v7f decodeVersion(scg scgVar) {
        return (scgVar.getSeconds() == 0 && scgVar.getNanos() == 0) ? v7f.b : new v7f(decodeTimestamp(scgVar));
    }

    public v7f decodeVersionFromListenResponse(hx8 hx8Var) {
        if (hx8Var.getResponseTypeCase() == hx8.c.TARGET_CHANGE && hx8Var.getTargetChange().getTargetIdsCount() == 0) {
            return decodeVersion(hx8Var.getTargetChange().getReadTime());
        }
        return v7f.b;
    }

    public ooh decodeWatchChange(hx8 hx8Var) {
        ooh.e eVar;
        ooh dVar;
        int i = a.m[hx8Var.getResponseTypeCase().ordinal()];
        fhf fhfVarFromStatus = null;
        if (i == 1) {
            txf targetChange = hx8Var.getTargetChange();
            int i2 = a.l[targetChange.getTargetChangeType().ordinal()];
            if (i2 == 1) {
                eVar = ooh.e.NoChange;
            } else if (i2 == 2) {
                eVar = ooh.e.Added;
            } else if (i2 == 3) {
                eVar = ooh.e.Removed;
                fhfVarFromStatus = fromStatus(targetChange.getCause());
            } else if (i2 == 4) {
                eVar = ooh.e.Current;
            } else {
                if (i2 != 5) {
                    throw new IllegalArgumentException("Unknown target change type");
                }
                eVar = ooh.e.Reset;
            }
            dVar = new ooh.d(eVar, targetChange.getTargetIdsList(), targetChange.getResumeToken(), fhfVarFromStatus);
        } else if (i == 2) {
            va4 documentChange = hx8Var.getDocumentChange();
            List<Integer> targetIdsList = documentChange.getTargetIdsList();
            List<Integer> removedTargetIdsList = documentChange.getRemovedTargetIdsList();
            fb4 fb4VarDecodeKey = decodeKey(documentChange.getDocument().getName());
            v7f v7fVarDecodeVersion = decodeVersion(documentChange.getDocument().getUpdateTime());
            n80.hardAssert(!v7fVarDecodeVersion.equals(v7f.b), "Got a document change without an update time", new Object[0]);
            doa doaVarNewFoundDocument = doa.newFoundDocument(fb4VarDecodeKey, v7fVarDecodeVersion, t3b.fromMap(documentChange.getDocument().getFieldsMap()));
            dVar = new ooh.b(targetIdsList, removedTargetIdsList, doaVarNewFoundDocument.getKey(), doaVarNewFoundDocument);
        } else {
            if (i == 3) {
                ab4 documentDelete = hx8Var.getDocumentDelete();
                List<Integer> removedTargetIdsList2 = documentDelete.getRemovedTargetIdsList();
                doa doaVarNewNoDocument = doa.newNoDocument(decodeKey(documentDelete.getDocument()), decodeVersion(documentDelete.getReadTime()));
                return new ooh.b(Collections.emptyList(), removedTargetIdsList2, doaVarNewNoDocument.getKey(), doaVarNewNoDocument);
            }
            if (i != 4) {
                if (i != 5) {
                    throw new IllegalArgumentException("Unknown change type set");
                }
                f15 filter = hx8Var.getFilter();
                return new ooh.c(filter.getTargetId(), new g15(filter.getCount(), filter.getUnchangedNames()));
            }
            yb4 documentRemove = hx8Var.getDocumentRemove();
            dVar = new ooh.b(Collections.emptyList(), documentRemove.getRemovedTargetIdsList(), decodeKey(documentRemove.getDocument()), null);
        }
        return dVar;
    }

    @mkh
    public nnf.l e(bn2 bn2Var) {
        ArrayList arrayList = new ArrayList(bn2Var.getFilters().size());
        Iterator<tj5> it = bn2Var.getFilters().iterator();
        while (it.hasNext()) {
            arrayList.add(g(it.next()));
        }
        if (arrayList.size() == 1) {
            return (nnf.l) arrayList.get(0);
        }
        nnf.e.a aVarNewBuilder = nnf.e.newBuilder();
        aVarNewBuilder.setOp(f(bn2Var.getOperator()));
        aVarNewBuilder.addAllFilters(arrayList);
        return nnf.l.newBuilder().setCompositeFilter(aVarNewBuilder).build();
    }

    public qa4 encodeDocument(fb4 fb4Var, t3b t3bVar) {
        qa4.b bVarNewBuilder = qa4.newBuilder();
        bVarNewBuilder.setName(encodeKey(fb4Var));
        bVarNewBuilder.putAllFields(t3bVar.getFieldsMap());
        return bVarNewBuilder.build();
    }

    public nxf.c encodeDocumentsTarget(lxf lxfVar) {
        nxf.c.a aVarNewBuilder = nxf.c.newBuilder();
        aVarNewBuilder.addDocuments(encodeQueryPath(lxfVar.getPath()));
        return aVarNewBuilder.build();
    }

    public String encodeKey(fb4 fb4Var) {
        return encodeResourceName(this.a, fb4Var.getPath());
    }

    @l1b
    public Map<String, String> encodeListenRequestLabels(wxf wxfVar) {
        String strEncodeLabel = encodeLabel(wxfVar.getPurpose());
        if (strEncodeLabel == null) {
            return null;
        }
        HashMap map = new HashMap(1);
        map.put("goog-listen-tags", strEncodeLabel);
        return map;
    }

    public zyh encodeMutation(wqa wqaVar) {
        zyh.b bVarNewBuilder = zyh.newBuilder();
        if (wqaVar instanceof pne) {
            bVarNewBuilder.setUpdate(encodeDocument(wqaVar.getKey(), ((pne) wqaVar).getValue()));
        } else if (wqaVar instanceof v1c) {
            bVarNewBuilder.setUpdate(encodeDocument(wqaVar.getKey(), ((v1c) wqaVar).getValue()));
            bVarNewBuilder.setUpdateMask(encodeDocumentMask(wqaVar.getFieldMask()));
        } else if (wqaVar instanceof dy3) {
            bVarNewBuilder.setDelete(encodeKey(wqaVar.getKey()));
        } else {
            if (!(wqaVar instanceof wch)) {
                throw n80.fail("unknown mutation type %s", wqaVar.getClass());
            }
            bVarNewBuilder.setVerify(encodeKey(wqaVar.getKey()));
        }
        Iterator<dh5> it = wqaVar.getFieldTransforms().iterator();
        while (it.hasNext()) {
            bVarNewBuilder.addUpdateTransforms(encodeFieldTransform(it.next()));
        }
        if (!wqaVar.getPrecondition().isNone()) {
            bVarNewBuilder.setCurrentDocument(encodePrecondition(wqaVar.getPrecondition()));
        }
        return bVarNewBuilder.build();
    }

    public nxf.e encodeQueryTarget(lxf lxfVar) {
        nxf.e.a aVarNewBuilder = nxf.e.newBuilder();
        nnf.b bVarNewBuilder = nnf.newBuilder();
        iod path = lxfVar.getPath();
        if (lxfVar.getCollectionGroup() != null) {
            n80.hardAssert(path.length() % 2 == 0, "Collection Group queries should be within a document path or root.", new Object[0]);
            aVarNewBuilder.setParent(encodeQueryPath(path));
            nnf.c.a aVarNewBuilder2 = nnf.c.newBuilder();
            aVarNewBuilder2.setCollectionId(lxfVar.getCollectionGroup());
            aVarNewBuilder2.setAllDescendants(true);
            bVarNewBuilder.addFrom(aVarNewBuilder2);
        } else {
            n80.hardAssert(path.length() % 2 != 0, "Document queries with filters are not supported.", new Object[0]);
            aVarNewBuilder.setParent(encodeQueryPath(path.popLast()));
            nnf.c.a aVarNewBuilder3 = nnf.c.newBuilder();
            aVarNewBuilder3.setCollectionId(path.getLastSegment());
            bVarNewBuilder.addFrom(aVarNewBuilder3);
        }
        if (lxfVar.getFilters().size() > 0) {
            bVarNewBuilder.setWhere(encodeFilters(lxfVar.getFilters()));
        }
        Iterator<rqb> it = lxfVar.getOrderBy().iterator();
        while (it.hasNext()) {
            bVarNewBuilder.addOrderBy(encodeOrderBy(it.next()));
        }
        if (lxfVar.hasLimit()) {
            bVarNewBuilder.setLimit(at7.newBuilder().setValue((int) lxfVar.getLimit()));
        }
        if (lxfVar.getStartAt() != null) {
            r93.b bVarNewBuilder2 = r93.newBuilder();
            bVarNewBuilder2.addAllValues(lxfVar.getStartAt().getPosition());
            bVarNewBuilder2.setBefore(lxfVar.getStartAt().isInclusive());
            bVarNewBuilder.setStartAt(bVarNewBuilder2);
        }
        if (lxfVar.getEndAt() != null) {
            r93.b bVarNewBuilder3 = r93.newBuilder();
            bVarNewBuilder3.addAllValues(lxfVar.getEndAt().getPosition());
            bVarNewBuilder3.setBefore(!lxfVar.getEndAt().isInclusive());
            bVarNewBuilder.setEndAt(bVarNewBuilder3);
        }
        aVarNewBuilder.setStructuredQuery(bVarNewBuilder);
        return aVarNewBuilder.build();
    }

    public nxf encodeTarget(wxf wxfVar) {
        nxf.b bVarNewBuilder = nxf.newBuilder();
        lxf target = wxfVar.getTarget();
        if (target.isDocumentQuery()) {
            bVarNewBuilder.setDocuments(encodeDocumentsTarget(target));
        } else {
            bVarNewBuilder.setQuery(encodeQueryTarget(target));
        }
        bVarNewBuilder.setTargetId(wxfVar.getTargetId());
        if (!wxfVar.getResumeToken().isEmpty() || wxfVar.getSnapshotVersion().compareTo(v7f.b) <= 0) {
            bVarNewBuilder.setResumeToken(wxfVar.getResumeToken());
        } else {
            bVarNewBuilder.setReadTime(encodeTimestamp(wxfVar.getSnapshotVersion().getTimestamp()));
        }
        if (wxfVar.getExpectedCount() != null && (!wxfVar.getResumeToken().isEmpty() || wxfVar.getSnapshotVersion().compareTo(v7f.b) > 0)) {
            bVarNewBuilder.setExpectedCount(at7.newBuilder().setValue(wxfVar.getExpectedCount().intValue()));
        }
        return bVarNewBuilder.build();
    }

    public scg encodeTimestamp(Timestamp timestamp) {
        scg.b bVarNewBuilder = scg.newBuilder();
        bVarNewBuilder.setSeconds(timestamp.getSeconds());
        bVarNewBuilder.setNanos(timestamp.getNanoseconds());
        return bVarNewBuilder.build();
    }

    public scg encodeVersion(v7f v7fVar) {
        return encodeTimestamp(v7fVar.getTimestamp());
    }

    public nnf.e.b f(bn2.a aVar) {
        int i = a.e[aVar.ordinal()];
        if (i == 1) {
            return nnf.e.b.AND;
        }
        if (i == 2) {
            return nnf.e.b.OR;
        }
        throw n80.fail("Unrecognized composite filter type.", new Object[0]);
    }

    @mkh
    public nnf.l g(tj5 tj5Var) {
        if (tj5Var instanceof hg5) {
            return i((hg5) tj5Var);
        }
        if (tj5Var instanceof bn2) {
            return e((bn2) tj5Var);
        }
        throw n80.fail("Unrecognized filter type %s", tj5Var.toString());
    }

    public lnf h(nxf.e eVar, List<com.google.firebase.firestore.a> list, HashMap<String, String> map) {
        lnf.d dVarNewBuilder = lnf.newBuilder();
        dVarNewBuilder.setStructuredQuery(eVar.getStructuredQuery());
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 1;
        for (com.google.firebase.firestore.a aVar : list) {
            if (!hashSet.contains(aVar.getAlias())) {
                hashSet.add(aVar.getAlias());
                StringBuilder sb = new StringBuilder();
                sb.append("aggregate_");
                int i2 = i + 1;
                sb.append(i);
                String string = sb.toString();
                map.put(string, aVar.getAlias());
                lnf.b.c cVarNewBuilder = lnf.b.newBuilder();
                nnf.j jVarBuild = nnf.j.newBuilder().setFieldPath(aVar.getFieldPath()).build();
                if (aVar instanceof com.google.firebase.firestore.a.c) {
                    cVarNewBuilder.setCount(lnf.b.d.getDefaultInstance());
                } else if (aVar instanceof com.google.firebase.firestore.a.d) {
                    cVarNewBuilder.setSum(lnf.b.g.newBuilder().setField(jVarBuild).build());
                } else {
                    if (!(aVar instanceof com.google.firebase.firestore.a.b)) {
                        throw new RuntimeException("Unsupported aggregation");
                    }
                    cVarNewBuilder.setAvg(lnf.b.a.newBuilder().setField(jVarBuild).build());
                }
                cVarNewBuilder.setAlias(string);
                arrayList.add(cVarNewBuilder.build());
                i = i2;
            }
        }
        dVarNewBuilder.addAllAggregations(arrayList);
        return (lnf) dVarNewBuilder.build();
    }

    @mkh
    public nnf.l i(hg5 hg5Var) {
        hg5.b operator = hg5Var.getOperator();
        hg5.b bVar = hg5.b.EQUAL;
        if (operator == bVar || hg5Var.getOperator() == hg5.b.NOT_EQUAL) {
            nnf.r.a aVarNewBuilder = nnf.r.newBuilder();
            aVarNewBuilder.setField(encodeFieldPath(hg5Var.getField()));
            if (wah.isNanValue(hg5Var.getValue())) {
                aVarNewBuilder.setOp(hg5Var.getOperator() == bVar ? nnf.r.c.IS_NAN : nnf.r.c.IS_NOT_NAN);
                return nnf.l.newBuilder().setUnaryFilter(aVarNewBuilder).build();
            }
            if (wah.isNullValue(hg5Var.getValue())) {
                aVarNewBuilder.setOp(hg5Var.getOperator() == bVar ? nnf.r.c.IS_NULL : nnf.r.c.IS_NOT_NULL);
                return nnf.l.newBuilder().setUnaryFilter(aVarNewBuilder).build();
            }
        }
        nnf.h.a aVarNewBuilder2 = nnf.h.newBuilder();
        aVarNewBuilder2.setField(encodeFieldPath(hg5Var.getField()));
        aVarNewBuilder2.setOp(encodeFieldFilterOperator(hg5Var.getOperator()));
        aVarNewBuilder2.setValue(hg5Var.getValue());
        return nnf.l.newBuilder().setFieldFilter(aVarNewBuilder2).build();
    }

    public boolean isLocalResourceName(iod iodVar) {
        return isValidResourceName(iodVar) && iodVar.getSegment(1).equals(this.a.getProjectId()) && iodVar.getSegment(3).equals(this.a.getDatabaseId());
    }

    public lxf decodeQueryTarget(nxf.e eVar) {
        return decodeQueryTarget(eVar.getParent(), eVar.getStructuredQuery());
    }
}
