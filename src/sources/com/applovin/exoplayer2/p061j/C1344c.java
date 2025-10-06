package com.applovin.exoplayer2.p061j;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.core.view.PointerIconCompat;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C0902at;
import com.applovin.exoplayer2.C1446p;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.InterfaceC0901as;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.common.p025a.AbstractC0958ai;
import com.applovin.exoplayer2.common.p025a.AbstractC0987n;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.common.p026b.C1002c;
import com.applovin.exoplayer2.p048h.C1258ac;
import com.applovin.exoplayer2.p048h.C1259ad;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p061j.AbstractC1347f;
import com.applovin.exoplayer2.p061j.C1342a;
import com.applovin.exoplayer2.p061j.C1344c;
import com.applovin.exoplayer2.p061j.C1350i;
import com.applovin.exoplayer2.p061j.InterfaceC1345d;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1395c;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.applovin.exoplayer2.j.c */
/* loaded from: classes.dex */
public class C1344c extends AbstractC1347f {

    /* renamed from: Ug */
    private static final int[] f4789Ug = new int[0];

    /* renamed from: Uh */
    private static final AbstractC0958ai<Integer> f4790Uh = AbstractC0958ai.m3353b(new Comparator() { // from class: com.applovin.exoplayer2.j.c$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int m5555b;
            m5555b = C1344c.m5555b((Integer) obj, (Integer) obj2);
            return m5555b;
        }
    });

    /* renamed from: Ui */
    private static final AbstractC0958ai<Integer> f4791Ui = AbstractC0958ai.m3353b(new Comparator() { // from class: com.applovin.exoplayer2.j.c$$ExternalSyntheticLambda1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int m5543a;
            m5543a = C1344c.m5543a((Integer) obj, (Integer) obj2);
            return m5543a;
        }
    });

    /* renamed from: Uj */
    private final InterfaceC1345d.b f4792Uj;

    /* renamed from: Uk */
    private final AtomicReference<c> f4793Uk;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ int m5543a(Integer num, Integer num2) {
        return 0;
    }

    @Override // com.applovin.exoplayer2.p061j.AbstractC1351j
    /* renamed from: nh */
    public boolean mo5566nh() {
        return true;
    }

    /* renamed from: com.applovin.exoplayer2.j.c$d */
    public static final class d extends C1350i.a {

        /* renamed from: UA */
        private boolean f4826UA;

        /* renamed from: UB */
        private boolean f4827UB;

        /* renamed from: UC */
        private boolean f4828UC;

        /* renamed from: UD */
        private boolean f4829UD;

        /* renamed from: UE */
        private boolean f4830UE;

        /* renamed from: UF */
        private boolean f4831UF;

        /* renamed from: UG */
        private boolean f4832UG;

        /* renamed from: UH */
        private boolean f4833UH;

        /* renamed from: UI */
        private boolean f4834UI;

        /* renamed from: UJ */
        private final SparseArray<Map<C1259ad, e>> f4835UJ;

        /* renamed from: UK */
        private final SparseBooleanArray f4836UK;

        /* renamed from: Uy */
        private int f4837Uy;

        /* renamed from: Uz */
        private boolean f4838Uz;

        @Deprecated
        public d() {
            this.f4835UJ = new SparseArray<>();
            this.f4836UK = new SparseBooleanArray();
            m5594nl();
        }

        public d(Context context) {
            super(context);
            this.f4835UJ = new SparseArray<>();
            this.f4836UK = new SparseBooleanArray();
            m5594nl();
        }

        private d(Bundle bundle) {
            super(bundle);
            c cVar = c.f4810Uw;
            m5597ac(bundle.getBoolean(c.m5575t(1000), cVar.f4825Uz));
            m5598ad(bundle.getBoolean(c.m5575t(1001), cVar.f4813UA));
            m5599ae(bundle.getBoolean(c.m5575t(1002), cVar.f4814UB));
            m5600af(bundle.getBoolean(c.m5575t(1003), cVar.f4815UC));
            m5601ag(bundle.getBoolean(c.m5575t(1004), cVar.f4816UD));
            m5602ah(bundle.getBoolean(c.m5575t(1005), cVar.f4817UE));
            m5603ai(bundle.getBoolean(c.m5575t(1006), cVar.f4818UF));
            m5610eR(bundle.getInt(c.m5575t(1007), cVar.f4824Uy));
            m5604aj(bundle.getBoolean(c.m5575t(1008), cVar.f4819UG));
            m5605ak(bundle.getBoolean(c.m5575t(1009), cVar.f4820UH));
            m5606al(bundle.getBoolean(c.m5575t(1010), cVar.f4821UI));
            this.f4835UJ = new SparseArray<>();
            m5579B(bundle);
            this.f4836UK = m5585f(bundle.getIntArray(c.m5575t(1014)));
        }

        /* renamed from: ac */
        public d m5597ac(boolean z) {
            this.f4838Uz = z;
            return this;
        }

        /* renamed from: ad */
        public d m5598ad(boolean z) {
            this.f4826UA = z;
            return this;
        }

        /* renamed from: ae */
        public d m5599ae(boolean z) {
            this.f4827UB = z;
            return this;
        }

        @Override // com.applovin.exoplayer2.p061j.C1350i.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public d mo5607b(Context context, boolean z) {
            super.mo5607b(context, z);
            return this;
        }

        @Override // com.applovin.exoplayer2.p061j.C1350i.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public d mo5609d(int i2, int i3, boolean z) {
            super.mo5609d(i2, i3, z);
            return this;
        }

        /* renamed from: af */
        public d m5600af(boolean z) {
            this.f4828UC = z;
            return this;
        }

        /* renamed from: ag */
        public d m5601ag(boolean z) {
            this.f4829UD = z;
            return this;
        }

        /* renamed from: ah */
        public d m5602ah(boolean z) {
            this.f4830UE = z;
            return this;
        }

        /* renamed from: ai */
        public d m5603ai(boolean z) {
            this.f4831UF = z;
            return this;
        }

        @Override // com.applovin.exoplayer2.p061j.C1350i.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public d mo5612g(Context context) {
            super.mo5612g(context);
            return this;
        }

        /* renamed from: eR */
        public d m5610eR(int i2) {
            this.f4837Uy = i2;
            return this;
        }

        /* renamed from: aj */
        public d m5604aj(boolean z) {
            this.f4832UG = z;
            return this;
        }

        /* renamed from: ak */
        public d m5605ak(boolean z) {
            this.f4833UH = z;
            return this;
        }

        /* renamed from: al */
        public d m5606al(boolean z) {
            this.f4834UI = z;
            return this;
        }

        /* renamed from: a */
        public final d m5595a(int i2, C1259ad c1259ad, e eVar) {
            Map<C1259ad, e> map = this.f4835UJ.get(i2);
            if (map == null) {
                map = new HashMap<>();
                this.f4835UJ.put(i2, map);
            }
            if (map.containsKey(c1259ad) && C1392ai.m5926r(map.get(c1259ad), eVar)) {
                return this;
            }
            map.put(c1259ad, eVar);
            return this;
        }

        @Override // com.applovin.exoplayer2.p061j.C1350i.a
        /* renamed from: nk, reason: merged with bridge method [inline-methods] */
        public c mo5614nm() {
            return new c(this);
        }

        /* renamed from: nl */
        private void m5594nl() {
            this.f4838Uz = true;
            this.f4826UA = false;
            this.f4827UB = true;
            this.f4828UC = true;
            this.f4829UD = false;
            this.f4830UE = false;
            this.f4831UF = false;
            this.f4837Uy = 0;
            this.f4832UG = true;
            this.f4833UH = false;
            this.f4834UI = true;
        }

        /* renamed from: B */
        private void m5579B(Bundle bundle) {
            int[] intArray = bundle.getIntArray(c.m5575t(1011));
            List m5939a = C1395c.m5939a(C1259ad.f4126br, bundle.getParcelableArrayList(c.m5575t(PointerIconCompat.TYPE_NO_DROP)), AbstractC0992s.m3514ga());
            SparseArray m5936a = C1395c.m5936a(e.f4839br, (SparseArray<Bundle>) bundle.getSparseParcelableArray(c.m5575t(1013)), new SparseArray());
            if (intArray == null || intArray.length != m5939a.size()) {
                return;
            }
            for (int i2 = 0; i2 < intArray.length; i2++) {
                m5595a(intArray[i2], (C1259ad) m5939a.get(i2), (e) m5936a.get(i2));
            }
        }

        /* renamed from: f */
        private SparseBooleanArray m5585f(int[] iArr) {
            if (iArr == null) {
                return new SparseBooleanArray();
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(iArr.length);
            for (int i2 : iArr) {
                sparseBooleanArray.append(i2, true);
            }
            return sparseBooleanArray;
        }
    }

    /* renamed from: com.applovin.exoplayer2.j.c$c */
    public static final class c extends C1350i implements InterfaceC1211g {

        /* renamed from: Uw */
        public static final c f4810Uw;

        /* renamed from: Ux */
        @Deprecated
        public static final c f4811Ux;

        /* renamed from: br */
        public static final InterfaceC1211g.a<c> f4812br;

        /* renamed from: UA */
        public final boolean f4813UA;

        /* renamed from: UB */
        public final boolean f4814UB;

        /* renamed from: UC */
        public final boolean f4815UC;

        /* renamed from: UD */
        public final boolean f4816UD;

        /* renamed from: UE */
        public final boolean f4817UE;

        /* renamed from: UF */
        public final boolean f4818UF;

        /* renamed from: UG */
        public final boolean f4819UG;

        /* renamed from: UH */
        public final boolean f4820UH;

        /* renamed from: UI */
        public final boolean f4821UI;

        /* renamed from: UJ */
        private final SparseArray<Map<C1259ad, e>> f4822UJ;

        /* renamed from: UK */
        private final SparseBooleanArray f4823UK;

        /* renamed from: Uy */
        public final int f4824Uy;

        /* renamed from: Uz */
        public final boolean f4825Uz;

        static {
            c mo5614nm = new d().mo5614nm();
            f4810Uw = mo5614nm;
            f4811Ux = mo5614nm;
            f4812br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.j.c$c$$ExternalSyntheticLambda0
                @Override // com.applovin.exoplayer2.InterfaceC1211g.a
                public final InterfaceC1211g fromBundle(Bundle bundle) {
                    C1344c.c m5569A;
                    m5569A = C1344c.c.m5569A(bundle);
                    return m5569A;
                }
            };
        }

        /* renamed from: e */
        public static c m5574e(Context context) {
            return new d(context).mo5614nm();
        }

        private c(d dVar) {
            super(dVar);
            this.f4825Uz = dVar.f4838Uz;
            this.f4813UA = dVar.f4826UA;
            this.f4814UB = dVar.f4827UB;
            this.f4815UC = dVar.f4828UC;
            this.f4816UD = dVar.f4829UD;
            this.f4817UE = dVar.f4830UE;
            this.f4818UF = dVar.f4831UF;
            this.f4824Uy = dVar.f4837Uy;
            this.f4819UG = dVar.f4832UG;
            this.f4820UH = dVar.f4833UH;
            this.f4821UI = dVar.f4834UI;
            this.f4822UJ = dVar.f4835UJ;
            this.f4823UK = dVar.f4836UK;
        }

        /* renamed from: eQ */
        public final boolean m5578eQ(int i2) {
            return this.f4823UK.get(i2);
        }

        /* renamed from: a */
        public final boolean m5576a(int i2, C1259ad c1259ad) {
            Map<C1259ad, e> map = this.f4822UJ.get(i2);
            return map != null && map.containsKey(c1259ad);
        }

        /* renamed from: b */
        public final e m5577b(int i2, C1259ad c1259ad) {
            Map<C1259ad, e> map = this.f4822UJ.get(i2);
            if (map != null) {
                return map.get(c1259ad);
            }
            return null;
        }

        @Override // com.applovin.exoplayer2.p061j.C1350i
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            return super.equals(cVar) && this.f4825Uz == cVar.f4825Uz && this.f4813UA == cVar.f4813UA && this.f4814UB == cVar.f4814UB && this.f4815UC == cVar.f4815UC && this.f4816UD == cVar.f4816UD && this.f4817UE == cVar.f4817UE && this.f4818UF == cVar.f4818UF && this.f4824Uy == cVar.f4824Uy && this.f4819UG == cVar.f4819UG && this.f4820UH == cVar.f4820UH && this.f4821UI == cVar.f4821UI && m5571a(this.f4823UK, cVar.f4823UK) && m5570a(this.f4822UJ, cVar.f4822UJ);
        }

        @Override // com.applovin.exoplayer2.p061j.C1350i
        public int hashCode() {
            return ((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f4825Uz ? 1 : 0)) * 31) + (this.f4813UA ? 1 : 0)) * 31) + (this.f4814UB ? 1 : 0)) * 31) + (this.f4815UC ? 1 : 0)) * 31) + (this.f4816UD ? 1 : 0)) * 31) + (this.f4817UE ? 1 : 0)) * 31) + (this.f4818UF ? 1 : 0)) * 31) + this.f4824Uy) * 31) + (this.f4819UG ? 1 : 0)) * 31) + (this.f4820UH ? 1 : 0)) * 31) + (this.f4821UI ? 1 : 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: A */
        public static /* synthetic */ c m5569A(Bundle bundle) {
            return new d(bundle).mo5614nm();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: t */
        public static String m5575t(int i2) {
            return Integer.toString(i2, 36);
        }

        /* renamed from: a */
        private static boolean m5571a(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i2 = 0; i2 < size; i2++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i2)) < 0) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: a */
        private static boolean m5570a(SparseArray<Map<C1259ad, e>> sparseArray, SparseArray<Map<C1259ad, e>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i2 = 0; i2 < size; i2++) {
                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i2));
                if (indexOfKey < 0 || !m5572a(sparseArray.valueAt(i2), sparseArray2.valueAt(indexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: a */
        private static boolean m5572a(Map<C1259ad, e> map, Map<C1259ad, e> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<C1259ad, e> entry : map.entrySet()) {
                C1259ad key = entry.getKey();
                if (!map2.containsKey(key) || !C1392ai.m5926r(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: com.applovin.exoplayer2.j.c$e */
    public static final class e implements InterfaceC1211g {

        /* renamed from: br */
        public static final InterfaceC1211g.a<e> f4839br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.j.c$e$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.InterfaceC1211g.a
            public final InterfaceC1211g fromBundle(Bundle bundle) {
                C1344c.e m5615C;
                m5615C = C1344c.e.m5615C(bundle);
                return m5615C;
            }
        };

        /* renamed from: UL */
        public final int f4840UL;

        /* renamed from: Ue */
        public final int[] f4841Ue;

        /* renamed from: bs */
        public final int f4842bs;

        /* renamed from: fR */
        public final int f4843fR;

        public e(int i2, int[] iArr, int i3) {
            this.f4840UL = i2;
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            this.f4841Ue = copyOf;
            this.f4843fR = iArr.length;
            this.f4842bs = i3;
            Arrays.sort(copyOf);
        }

        public int hashCode() {
            return (((this.f4840UL * 31) + Arrays.hashCode(this.f4841Ue)) * 31) + this.f4842bs;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.f4840UL == eVar.f4840UL && Arrays.equals(this.f4841Ue, eVar.f4841Ue) && this.f4842bs == eVar.f4842bs;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: C */
        public static /* synthetic */ e m5615C(Bundle bundle) {
            boolean z = false;
            int i2 = bundle.getInt(m5616t(0), -1);
            int[] intArray = bundle.getIntArray(m5616t(1));
            int i3 = bundle.getInt(m5616t(2), -1);
            if (i2 >= 0 && i3 >= 0) {
                z = true;
            }
            C1383a.checkArgument(z);
            C1383a.checkNotNull(intArray);
            return new e(i2, intArray, i3);
        }

        /* renamed from: t */
        private static String m5616t(int i2) {
            return Integer.toString(i2, 36);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ int m5555b(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    @Deprecated
    public C1344c() {
        this(c.f4810Uw, new C1342a.b());
    }

    public C1344c(Context context) {
        this(context, new C1342a.b());
    }

    public C1344c(Context context, InterfaceC1345d.b bVar) {
        this(c.m5574e(context), bVar);
    }

    public C1344c(c cVar, InterfaceC1345d.b bVar) {
        this.f4792Uj = bVar;
        this.f4793Uk = new AtomicReference<>(cVar);
    }

    @Override // com.applovin.exoplayer2.p061j.AbstractC1347f
    /* renamed from: a */
    protected final Pair<C0902at[], InterfaceC1345d[]> mo5561a(AbstractC1347f.a aVar, int[][][] iArr, int[] iArr2, InterfaceC1277p.a aVar2, AbstractC0935ba abstractC0935ba) throws C1446p {
        c cVar = this.f4793Uk.get();
        int m5626np = aVar.m5626np();
        InterfaceC1345d.a[] m5564a = m5564a(aVar, iArr, iArr2, cVar);
        int i2 = 0;
        while (true) {
            if (i2 >= m5626np) {
                break;
            }
            int m5624eS = aVar.m5624eS(i2);
            if (cVar.m5578eQ(i2) || cVar.f4880VB.contains(Integer.valueOf(m5624eS))) {
                m5564a[i2] = null;
            } else {
                C1259ad m5625eT = aVar.m5625eT(i2);
                if (cVar.m5576a(i2, m5625eT)) {
                    e m5577b = cVar.m5577b(i2, m5625eT);
                    m5564a[i2] = m5577b != null ? new InterfaceC1345d.a(m5625eT.m4933eb(m5577b.f4840UL), m5577b.f4841Ue, m5577b.f4842bs) : null;
                }
            }
            i2++;
        }
        InterfaceC1345d[] mo5531a = this.f4792Uj.mo5531a(m5564a, m5657nq(), aVar2, abstractC0935ba);
        C0902at[] c0902atArr = new C0902at[m5626np];
        for (int i3 = 0; i3 < m5626np; i3++) {
            boolean z = true;
            if ((cVar.m5578eQ(i3) || cVar.f4880VB.contains(Integer.valueOf(aVar.m5624eS(i3)))) || (aVar.m5624eS(i3) != -2 && mo5531a[i3] == null)) {
                z = false;
            }
            c0902atArr[i3] = z ? C0902at.f1843hh : null;
        }
        if (cVar.f4820UH) {
            m5548a(aVar, iArr, c0902atArr, mo5531a);
        }
        return Pair.create(c0902atArr, mo5531a);
    }

    /* renamed from: a */
    protected InterfaceC1345d.a[] m5564a(AbstractC1347f.a aVar, int[][][] iArr, int[] iArr2, c cVar) throws C1446p {
        int i2;
        String str;
        int i3;
        a aVar2;
        String str2;
        int i4;
        int m5626np = aVar.m5626np();
        InterfaceC1345d.a[] aVarArr = new InterfaceC1345d.a[m5626np];
        int i5 = 0;
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 >= m5626np) {
                break;
            }
            if (2 == aVar.m5624eS(i6)) {
                if (!z) {
                    InterfaceC1345d.a m5563a = m5563a(aVar.m5625eT(i6), iArr[i6], iArr2[i6], cVar, true);
                    aVarArr[i6] = m5563a;
                    z = m5563a != null;
                }
                i7 |= aVar.m5625eT(i6).f4129fR <= 0 ? 0 : 1;
            }
            i6++;
        }
        a aVar3 = null;
        String str3 = null;
        int i8 = -1;
        int i9 = 0;
        while (i9 < m5626np) {
            if (i2 == aVar.m5624eS(i9)) {
                i3 = i8;
                aVar2 = aVar3;
                str2 = str3;
                i4 = i9;
                Pair<InterfaceC1345d.a, a> m5565b = m5565b(aVar.m5625eT(i9), iArr[i9], iArr2[i9], cVar, cVar.f4821UI || i7 == 0);
                if (m5565b != null && (aVar2 == null || ((a) m5565b.second).compareTo(aVar2) > 0)) {
                    if (i3 != -1) {
                        aVarArr[i3] = null;
                    }
                    InterfaceC1345d.a aVar4 = (InterfaceC1345d.a) m5565b.first;
                    aVarArr[i4] = aVar4;
                    str3 = aVar4.f4860Ud.m4928dZ(aVar4.f4861Ue[0]).f5530dq;
                    aVar3 = (a) m5565b.second;
                    i8 = i4;
                    i9 = i4 + 1;
                    i2 = 1;
                }
            } else {
                i3 = i8;
                aVar2 = aVar3;
                str2 = str3;
                i4 = i9;
            }
            i8 = i3;
            aVar3 = aVar2;
            str3 = str2;
            i9 = i4 + 1;
            i2 = 1;
        }
        String str4 = str3;
        f fVar = null;
        int i10 = -1;
        while (i5 < m5626np) {
            int m5624eS = aVar.m5624eS(i5);
            if (m5624eS != 1) {
                if (m5624eS != 2) {
                    if (m5624eS == 3) {
                        str = str4;
                        Pair<InterfaceC1345d.a, f> m5560a = m5560a(aVar.m5625eT(i5), iArr[i5], cVar, str);
                        if (m5560a != null && (fVar == null || ((f) m5560a.second).compareTo(fVar) > 0)) {
                            if (i10 != -1) {
                                aVarArr[i10] = null;
                            }
                            aVarArr[i5] = (InterfaceC1345d.a) m5560a.first;
                            fVar = (f) m5560a.second;
                            i10 = i5;
                        }
                    } else {
                        aVarArr[i5] = m5562a(m5624eS, aVar.m5625eT(i5), iArr[i5], cVar);
                    }
                }
                str = str4;
            } else {
                str = str4;
            }
            i5++;
            str4 = str;
        }
        return aVarArr;
    }

    /* renamed from: a */
    protected InterfaceC1345d.a m5563a(C1259ad c1259ad, int[][] iArr, int i2, c cVar, boolean z) throws C1446p {
        InterfaceC1345d.a m5545a = (cVar.f4879VA || cVar.f4901Vz || !z) ? null : m5545a(c1259ad, iArr, i2, cVar);
        return m5545a == null ? m5546a(c1259ad, iArr, cVar) : m5545a;
    }

    /* renamed from: a */
    private static InterfaceC1345d.a m5545a(C1259ad c1259ad, int[][] iArr, int i2, c cVar) {
        C1259ad c1259ad2 = c1259ad;
        c cVar2 = cVar;
        int i3 = cVar2.f4814UB ? 24 : 16;
        boolean z = cVar2.f4813UA && (i2 & i3) != 0;
        int i4 = 0;
        while (i4 < c1259ad2.f4129fR) {
            C1258ac m4933eb = c1259ad2.m4933eb(i4);
            int i5 = i4;
            int[] m5553a = m5553a(m4933eb, iArr[i4], z, i3, cVar2.f4881Vf, cVar2.f4882Vg, cVar2.f4883Vh, cVar2.f4884Vi, cVar2.f4885Vj, cVar2.f4886Vk, cVar2.f4887Vl, cVar2.f4888Vm, cVar2.f4889Vn, cVar2.f4890Vo, cVar2.f4891Vp);
            if (m5553a.length > 0) {
                return new InterfaceC1345d.a(m4933eb, m5553a);
            }
            i4 = i5 + 1;
            c1259ad2 = c1259ad;
            cVar2 = cVar;
        }
        return null;
    }

    /* renamed from: a */
    private static int[] m5553a(C1258ac c1258ac, int[] iArr, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, boolean z2) {
        String str;
        int i13;
        int i14;
        HashSet hashSet;
        if (c1258ac.f4124fR < 2) {
            return f4789Ug;
        }
        List<Integer> m5547a = m5547a(c1258ac, i11, i12, z2);
        if (m5547a.size() < 2) {
            return f4789Ug;
        }
        if (z) {
            str = null;
        } else {
            HashSet hashSet2 = new HashSet();
            String str2 = null;
            int i15 = 0;
            int i16 = 0;
            while (i16 < m5547a.size()) {
                String str3 = c1258ac.m4928dZ(m5547a.get(i16).intValue()).f5539dz;
                if (hashSet2.add(str3)) {
                    i13 = i15;
                    i14 = i16;
                    hashSet = hashSet2;
                    int m5541a = m5541a(c1258ac, iArr, i2, str3, i3, i4, i5, i6, i7, i8, i9, i10, m5547a);
                    if (m5541a > i13) {
                        i15 = m5541a;
                        str2 = str3;
                        i16 = i14 + 1;
                        hashSet2 = hashSet;
                    }
                } else {
                    i13 = i15;
                    i14 = i16;
                    hashSet = hashSet2;
                }
                i15 = i13;
                i16 = i14 + 1;
                hashSet2 = hashSet;
            }
            str = str2;
        }
        m5556b(c1258ac, iArr, i2, str, i3, i4, i5, i6, i7, i8, i9, i10, m5547a);
        return m5547a.size() < 2 ? f4789Ug : C1002c.m3595f(m5547a);
    }

    /* renamed from: a */
    private static int m5541a(C1258ac c1258ac, int[] iArr, int i2, String str, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, List<Integer> list) {
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            int intValue = list.get(i12).intValue();
            if (m5550a(c1258ac.m4928dZ(intValue), str, iArr[intValue], i2, i3, i4, i5, i6, i7, i8, i9, i10)) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: b */
    private static void m5556b(C1258ac c1258ac, int[] iArr, int i2, String str, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int intValue = list.get(size).intValue();
            if (!m5550a(c1258ac.m4928dZ(intValue), str, iArr[intValue], i2, i3, i4, i5, i6, i7, i8, i9, i10)) {
                list.remove(size);
            }
        }
    }

    /* renamed from: a */
    private static boolean m5550a(C1468v c1468v, String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        if ((c1468v.f5532ds & 16384) != 0 || !m5557n(i2, false) || (i2 & i3) == 0) {
            return false;
        }
        if (str != null && !C1392ai.m5926r(c1468v.f5539dz, str)) {
            return false;
        }
        if (c1468v.f5513dE != -1 && (i8 > c1468v.f5513dE || c1468v.f5513dE > i4)) {
            return false;
        }
        if (c1468v.height == -1 || (i9 <= c1468v.height && c1468v.height <= i5)) {
            return (c1468v.f5514dF == -1.0f || (((float) i10) <= c1468v.f5514dF && c1468v.f5514dF <= ((float) i6))) && c1468v.f5535dv != -1 && i11 <= c1468v.f5535dv && c1468v.f5535dv <= i7;
        }
        return false;
    }

    /* renamed from: a */
    private static InterfaceC1345d.a m5546a(C1259ad c1259ad, int[][] iArr, c cVar) {
        int i2 = -1;
        C1258ac c1258ac = null;
        g gVar = null;
        for (int i3 = 0; i3 < c1259ad.f4129fR; i3++) {
            C1258ac m4933eb = c1259ad.m4933eb(i3);
            List<Integer> m5547a = m5547a(m4933eb, cVar.f4889Vn, cVar.f4890Vo, cVar.f4891Vp);
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < m4933eb.f4124fR; i4++) {
                C1468v m4928dZ = m4933eb.m4928dZ(i4);
                if ((m4928dZ.f5532ds & 16384) == 0 && m5557n(iArr2[i4], cVar.f4819UG)) {
                    g gVar2 = new g(m4928dZ, cVar, iArr2[i4], m5547a.contains(Integer.valueOf(i4)));
                    if ((gVar2.f4853UP || cVar.f4825Uz) && (gVar == null || gVar2.compareTo(gVar) > 0)) {
                        c1258ac = m4933eb;
                        i2 = i4;
                        gVar = gVar2;
                    }
                }
            }
        }
        if (c1258ac == null) {
            return null;
        }
        return new InterfaceC1345d.a(c1258ac, i2);
    }

    /* renamed from: b */
    protected Pair<InterfaceC1345d.a, a> m5565b(C1259ad c1259ad, int[][] iArr, int i2, c cVar, boolean z) throws C1446p {
        InterfaceC1345d.a aVar = null;
        a aVar2 = null;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < c1259ad.f4129fR; i5++) {
            C1258ac m4933eb = c1259ad.m4933eb(i5);
            int[] iArr2 = iArr[i5];
            for (int i6 = 0; i6 < m4933eb.f4124fR; i6++) {
                if (m5557n(iArr2[i6], cVar.f4819UG)) {
                    a aVar3 = new a(m4933eb.m4928dZ(i6), cVar, iArr2[i6]);
                    if ((aVar3.f4794Ul || cVar.f4815UC) && (aVar2 == null || aVar3.compareTo(aVar2) > 0)) {
                        i3 = i5;
                        i4 = i6;
                        aVar2 = aVar3;
                    }
                }
            }
        }
        if (i3 == -1) {
            return null;
        }
        C1258ac m4933eb2 = c1259ad.m4933eb(i3);
        if (!cVar.f4879VA && !cVar.f4901Vz && z) {
            int[] m5552a = m5552a(m4933eb2, iArr[i3], i4, cVar.f4896Vu, cVar.f4816UD, cVar.f4817UE, cVar.f4818UF);
            if (m5552a.length > 1) {
                aVar = new InterfaceC1345d.a(m4933eb2, m5552a);
            }
        }
        if (aVar == null) {
            aVar = new InterfaceC1345d.a(m4933eb2, i4);
        }
        return Pair.create(aVar, (a) C1383a.checkNotNull(aVar2));
    }

    /* renamed from: a */
    private static int[] m5552a(C1258ac c1258ac, int[] iArr, int i2, int i3, boolean z, boolean z2, boolean z3) {
        C1468v m4928dZ = c1258ac.m4928dZ(i2);
        int[] iArr2 = new int[c1258ac.f4124fR];
        int i4 = 0;
        for (int i5 = 0; i5 < c1258ac.f4124fR; i5++) {
            if (i5 == i2 || m5549a(c1258ac.m4928dZ(i5), iArr[i5], m4928dZ, i3, z, z2, z3)) {
                iArr2[i4] = i5;
                i4++;
            }
        }
        return Arrays.copyOf(iArr2, i4);
    }

    /* renamed from: a */
    private static boolean m5549a(C1468v c1468v, int i2, C1468v c1468v2, int i3, boolean z, boolean z2, boolean z3) {
        if (!m5557n(i2, false) || c1468v.f5535dv == -1 || c1468v.f5535dv > i3) {
            return false;
        }
        if (!z3 && (c1468v.f5520dL == -1 || c1468v.f5520dL != c1468v2.f5520dL)) {
            return false;
        }
        if (z || (c1468v.f5539dz != null && TextUtils.equals(c1468v.f5539dz, c1468v2.f5539dz))) {
            return z2 || (c1468v.f5521dM != -1 && c1468v.f5521dM == c1468v2.f5521dM);
        }
        return false;
    }

    /* renamed from: a */
    protected Pair<InterfaceC1345d.a, f> m5560a(C1259ad c1259ad, int[][] iArr, c cVar, String str) throws C1446p {
        int i2 = -1;
        C1258ac c1258ac = null;
        f fVar = null;
        for (int i3 = 0; i3 < c1259ad.f4129fR; i3++) {
            C1258ac m4933eb = c1259ad.m4933eb(i3);
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < m4933eb.f4124fR; i4++) {
                if (m5557n(iArr2[i4], cVar.f4819UG)) {
                    f fVar2 = new f(m4933eb.m4928dZ(i4), cVar, iArr2[i4], str);
                    if (fVar2.f4847Ul && (fVar == null || fVar2.compareTo(fVar) > 0)) {
                        c1258ac = m4933eb;
                        i2 = i4;
                        fVar = fVar2;
                    }
                }
            }
        }
        if (c1258ac == null) {
            return null;
        }
        return Pair.create(new InterfaceC1345d.a(c1258ac, i2), (f) C1383a.checkNotNull(fVar));
    }

    /* renamed from: a */
    protected InterfaceC1345d.a m5562a(int i2, C1259ad c1259ad, int[][] iArr, c cVar) throws C1446p {
        C1258ac c1258ac = null;
        b bVar = null;
        int i3 = 0;
        for (int i4 = 0; i4 < c1259ad.f4129fR; i4++) {
            C1258ac m4933eb = c1259ad.m4933eb(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < m4933eb.f4124fR; i5++) {
                if (m5557n(iArr2[i5], cVar.f4819UG)) {
                    b bVar2 = new b(m4933eb.m4928dZ(i5), iArr2[i5]);
                    if (bVar == null || bVar2.compareTo(bVar) > 0) {
                        c1258ac = m4933eb;
                        i3 = i5;
                        bVar = bVar2;
                    }
                }
            }
        }
        if (c1258ac == null) {
            return null;
        }
        return new InterfaceC1345d.a(c1258ac, i3);
    }

    /* renamed from: a */
    private static void m5548a(AbstractC1347f.a aVar, int[][][] iArr, C0902at[] c0902atArr, InterfaceC1345d[] interfaceC1345dArr) {
        boolean z;
        boolean z2 = false;
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < aVar.m5626np(); i4++) {
            int m5624eS = aVar.m5624eS(i4);
            InterfaceC1345d interfaceC1345d = interfaceC1345dArr[i4];
            if ((m5624eS == 1 || m5624eS == 2) && interfaceC1345d != null && m5551a(iArr[i4], aVar.m5625eT(i4), interfaceC1345d)) {
                if (m5624eS == 1) {
                    if (i3 != -1) {
                        z = false;
                        break;
                    }
                    i3 = i4;
                } else {
                    if (i2 != -1) {
                        z = false;
                        break;
                    }
                    i2 = i4;
                }
            }
        }
        z = true;
        if (i3 != -1 && i2 != -1) {
            z2 = true;
        }
        if (z && z2) {
            C0902at c0902at = new C0902at(true);
            c0902atArr[i3] = c0902at;
            c0902atArr[i2] = c0902at;
        }
    }

    /* renamed from: a */
    private static boolean m5551a(int[][] iArr, C1259ad c1259ad, InterfaceC1345d interfaceC1345d) {
        if (interfaceC1345d == null) {
            return false;
        }
        int m4932a = c1259ad.m4932a(interfaceC1345d.mo5537nf());
        for (int i2 = 0; i2 < interfaceC1345d.mo5536kD(); i2++) {
            if (InterfaceC0901as.CC.m2779ag(iArr[m4932a][interfaceC1345d.mo5535eP(i2)]) != 32) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: n */
    protected static boolean m5557n(int i2, boolean z) {
        int m2778af = InterfaceC0901as.CC.m2778af(i2);
        return m2778af == 4 || (z && m2778af == 3);
    }

    /* renamed from: aI */
    protected static String m5554aI(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C7963C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    /* renamed from: a */
    protected static int m5542a(C1468v c1468v, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(c1468v.f5530dq)) {
            return 4;
        }
        String m5554aI = m5554aI(str);
        String m5554aI2 = m5554aI(c1468v.f5530dq);
        if (m5554aI2 == null || m5554aI == null) {
            return (z && m5554aI2 == null) ? 1 : 0;
        }
        if (m5554aI2.startsWith(m5554aI) || m5554aI.startsWith(m5554aI2)) {
            return 3;
        }
        return C1392ai.m5915m(m5554aI2, "-")[0].equals(C1392ai.m5915m(m5554aI, "-")[0]) ? 2 : 0;
    }

    /* renamed from: a */
    private static List<Integer> m5547a(C1258ac c1258ac, int i2, int i3, boolean z) {
        ArrayList arrayList = new ArrayList(c1258ac.f4124fR);
        for (int i4 = 0; i4 < c1258ac.f4124fR; i4++) {
            arrayList.add(Integer.valueOf(i4));
        }
        if (i2 != Integer.MAX_VALUE && i3 != Integer.MAX_VALUE) {
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < c1258ac.f4124fR; i6++) {
                C1468v m4928dZ = c1258ac.m4928dZ(i6);
                if (m4928dZ.f5513dE > 0 && m4928dZ.height > 0) {
                    Point m5544a = m5544a(z, i2, i3, m4928dZ.f5513dE, m4928dZ.height);
                    int i7 = m4928dZ.f5513dE * m4928dZ.height;
                    if (m4928dZ.f5513dE >= ((int) (m5544a.x * 0.98f)) && m4928dZ.height >= ((int) (m5544a.y * 0.98f)) && i7 < i5) {
                        i5 = i7;
                    }
                }
            }
            if (i5 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int m6650bS = c1258ac.m4928dZ(((Integer) arrayList.get(size)).intValue()).m6650bS();
                    if (m6650bS == -1 || m6650bS > i5) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000d, code lost:
    
        if ((r6 > r7) != (r4 > r5)) goto L13;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Point m5544a(boolean r3, int r4, int r5, int r6, int r7) {
        /*
            if (r3 == 0) goto L10
            r3 = 1
            r0 = 0
            if (r6 <= r7) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            if (r4 <= r5) goto Lc
            goto Ld
        Lc:
            r3 = 0
        Ld:
            if (r1 == r3) goto L10
            goto L13
        L10:
            r2 = r5
            r5 = r4
            r4 = r2
        L13:
            int r3 = r6 * r4
            int r0 = r7 * r5
            if (r3 < r0) goto L23
            android.graphics.Point r3 = new android.graphics.Point
            int r4 = com.applovin.exoplayer2.p063l.C1392ai.m5845N(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L23:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = com.applovin.exoplayer2.p063l.C1392ai.m5845N(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p061j.C1344c.m5544a(boolean, int, int, int, int):android.graphics.Point");
    }

    /* renamed from: com.applovin.exoplayer2.j.c$g */
    protected static final class g implements Comparable<g> {

        /* renamed from: UP */
        public final boolean f4853UP;

        /* renamed from: UQ */
        private final boolean f4854UQ;

        /* renamed from: UR */
        private final int f4855UR;

        /* renamed from: Um */
        private final c f4856Um;

        /* renamed from: Un */
        private final boolean f4857Un;

        /* renamed from: Uu */
        private final int f4858Uu;

        /* renamed from: dv */
        private final int f4859dv;

        public g(C1468v c1468v, c cVar, int i2, boolean z) {
            this.f4856Um = cVar;
            boolean z2 = true;
            int i3 = 0;
            this.f4853UP = z && (c1468v.f5513dE == -1 || c1468v.f5513dE <= cVar.f4881Vf) && ((c1468v.height == -1 || c1468v.height <= cVar.f4882Vg) && ((c1468v.f5514dF == -1.0f || c1468v.f5514dF <= ((float) cVar.f4883Vh)) && (c1468v.f5535dv == -1 || c1468v.f5535dv <= cVar.f4884Vi)));
            if (!z || ((c1468v.f5513dE != -1 && c1468v.f5513dE < cVar.f4885Vj) || ((c1468v.height != -1 && c1468v.height < cVar.f4886Vk) || ((c1468v.f5514dF != -1.0f && c1468v.f5514dF < cVar.f4887Vl) || (c1468v.f5535dv != -1 && c1468v.f5535dv < cVar.f4888Vm))))) {
                z2 = false;
            }
            this.f4854UQ = z2;
            this.f4857Un = C1344c.m5557n(i2, false);
            this.f4859dv = c1468v.f5535dv;
            this.f4855UR = c1468v.m6650bS();
            while (true) {
                if (i3 >= cVar.f4892Vq.size()) {
                    i3 = Integer.MAX_VALUE;
                    break;
                } else if (c1468v.f5539dz != null && c1468v.f5539dz.equals(cVar.f4892Vq.get(i3))) {
                    break;
                } else {
                    i3++;
                }
            }
            this.f4858Uu = i3;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(g gVar) {
            AbstractC0958ai mo3348gO = (this.f4853UP && this.f4857Un) ? C1344c.f4790Uh : C1344c.f4790Uh.mo3348gO();
            return AbstractC0987n.m3489fP().mo3495d(this.f4857Un, gVar.f4857Un).mo3495d(this.f4853UP, gVar.f4853UP).mo3495d(this.f4854UQ, gVar.f4854UQ).mo3493a(Integer.valueOf(this.f4858Uu), Integer.valueOf(gVar.f4858Uu), AbstractC0958ai.m3354gP().mo3348gO()).mo3493a(Integer.valueOf(this.f4859dv), Integer.valueOf(gVar.f4859dv), this.f4856Um.f4901Vz ? C1344c.f4790Uh.mo3348gO() : C1344c.f4791Ui).mo3493a(Integer.valueOf(this.f4855UR), Integer.valueOf(gVar.f4855UR), mo3348gO).mo3493a(Integer.valueOf(this.f4859dv), Integer.valueOf(gVar.f4859dv), mo3348gO).mo3496fQ();
        }
    }

    /* renamed from: com.applovin.exoplayer2.j.c$a */
    protected static final class a implements Comparable<a> {

        /* renamed from: Ul */
        public final boolean f4794Ul;

        /* renamed from: Um */
        private final c f4795Um;

        /* renamed from: Un */
        private final boolean f4796Un;

        /* renamed from: Uo */
        private final int f4797Uo;

        /* renamed from: Up */
        private final int f4798Up;

        /* renamed from: Uq */
        private final int f4799Uq;

        /* renamed from: Ur */
        private final int f4800Ur;

        /* renamed from: Us */
        private final int f4801Us;

        /* renamed from: Ut */
        private final boolean f4802Ut;

        /* renamed from: Uu */
        private final int f4803Uu;

        /* renamed from: dL */
        private final int f4804dL;

        /* renamed from: dM */
        private final int f4805dM;

        /* renamed from: dq */
        private final String f4806dq;

        /* renamed from: dv */
        private final int f4807dv;

        public a(C1468v c1468v, c cVar, int i2) {
            int i3;
            int i4;
            int i5;
            this.f4795Um = cVar;
            this.f4806dq = C1344c.m5554aI(c1468v.f5530dq);
            int i6 = 0;
            this.f4796Un = C1344c.m5557n(i2, false);
            int i7 = 0;
            while (true) {
                i3 = Integer.MAX_VALUE;
                if (i7 >= cVar.f4893Vr.size()) {
                    i7 = Integer.MAX_VALUE;
                    i4 = 0;
                    break;
                } else {
                    i4 = C1344c.m5542a(c1468v, cVar.f4893Vr.get(i7), false);
                    if (i4 > 0) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.f4798Up = i7;
            this.f4797Uo = i4;
            this.f4799Uq = Integer.bitCount(c1468v.f5532ds & cVar.f4894Vs);
            boolean z = true;
            this.f4802Ut = (c1468v.f5531dr & 1) != 0;
            this.f4804dL = c1468v.f5520dL;
            this.f4805dM = c1468v.f5521dM;
            this.f4807dv = c1468v.f5535dv;
            if ((c1468v.f5535dv != -1 && c1468v.f5535dv > cVar.f4896Vu) || (c1468v.f5520dL != -1 && c1468v.f5520dL > cVar.f4895Vt)) {
                z = false;
            }
            this.f4794Ul = z;
            String[] m5922qa = C1392ai.m5922qa();
            int i8 = 0;
            while (true) {
                if (i8 >= m5922qa.length) {
                    i8 = Integer.MAX_VALUE;
                    i5 = 0;
                    break;
                } else {
                    i5 = C1344c.m5542a(c1468v, m5922qa[i8], false);
                    if (i5 > 0) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            this.f4800Ur = i8;
            this.f4801Us = i5;
            while (true) {
                if (i6 < cVar.f4897Vv.size()) {
                    if (c1468v.f5539dz != null && c1468v.f5539dz.equals(cVar.f4897Vv.get(i6))) {
                        i3 = i6;
                        break;
                    }
                    i6++;
                } else {
                    break;
                }
            }
            this.f4803Uu = i3;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            AbstractC0958ai mo3348gO = (this.f4794Ul && this.f4796Un) ? C1344c.f4790Uh : C1344c.f4790Uh.mo3348gO();
            AbstractC0987n mo3493a = AbstractC0987n.m3489fP().mo3495d(this.f4796Un, aVar.f4796Un).mo3493a(Integer.valueOf(this.f4798Up), Integer.valueOf(aVar.f4798Up), AbstractC0958ai.m3354gP().mo3348gO()).mo3498r(this.f4797Uo, aVar.f4797Uo).mo3498r(this.f4799Uq, aVar.f4799Uq).mo3495d(this.f4794Ul, aVar.f4794Ul).mo3493a(Integer.valueOf(this.f4803Uu), Integer.valueOf(aVar.f4803Uu), AbstractC0958ai.m3354gP().mo3348gO()).mo3493a(Integer.valueOf(this.f4807dv), Integer.valueOf(aVar.f4807dv), this.f4795Um.f4901Vz ? C1344c.f4790Uh.mo3348gO() : C1344c.f4791Ui).mo3495d(this.f4802Ut, aVar.f4802Ut).mo3493a(Integer.valueOf(this.f4800Ur), Integer.valueOf(aVar.f4800Ur), AbstractC0958ai.m3354gP().mo3348gO()).mo3498r(this.f4801Us, aVar.f4801Us).mo3493a(Integer.valueOf(this.f4804dL), Integer.valueOf(aVar.f4804dL), mo3348gO).mo3493a(Integer.valueOf(this.f4805dM), Integer.valueOf(aVar.f4805dM), mo3348gO);
            Integer valueOf = Integer.valueOf(this.f4807dv);
            Integer valueOf2 = Integer.valueOf(aVar.f4807dv);
            if (!C1392ai.m5926r(this.f4806dq, aVar.f4806dq)) {
                mo3348gO = C1344c.f4791Ui;
            }
            return mo3493a.mo3493a(valueOf, valueOf2, mo3348gO).mo3496fQ();
        }
    }

    /* renamed from: com.applovin.exoplayer2.j.c$f */
    protected static final class f implements Comparable<f> {

        /* renamed from: UM */
        private final boolean f4844UM;

        /* renamed from: UN */
        private final int f4845UN;

        /* renamed from: UO */
        private final boolean f4846UO;

        /* renamed from: Ul */
        public final boolean f4847Ul;

        /* renamed from: Un */
        private final boolean f4848Un;

        /* renamed from: Uo */
        private final int f4849Uo;

        /* renamed from: Up */
        private final int f4850Up;

        /* renamed from: Uq */
        private final int f4851Uq;

        /* renamed from: Uv */
        private final boolean f4852Uv;

        public f(C1468v c1468v, c cVar, int i2, String str) {
            AbstractC0992s<String> abstractC0992s;
            int i3;
            boolean z = false;
            this.f4848Un = C1344c.m5557n(i2, false);
            int i4 = c1468v.f5531dr & (~cVar.f4824Uy);
            this.f4852Uv = (i4 & 1) != 0;
            this.f4844UM = (i4 & 2) != 0;
            if (cVar.f4898Vw.isEmpty()) {
                abstractC0992s = AbstractC0992s.m3517u("");
            } else {
                abstractC0992s = cVar.f4898Vw;
            }
            int i5 = 0;
            while (true) {
                if (i5 >= abstractC0992s.size()) {
                    i5 = Integer.MAX_VALUE;
                    i3 = 0;
                    break;
                } else {
                    i3 = C1344c.m5542a(c1468v, abstractC0992s.get(i5), cVar.f4900Vy);
                    if (i3 > 0) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            this.f4850Up = i5;
            this.f4849Uo = i3;
            int bitCount = Integer.bitCount(c1468v.f5532ds & cVar.f4899Vx);
            this.f4851Uq = bitCount;
            this.f4846UO = (c1468v.f5532ds & 1088) != 0;
            int m5542a = C1344c.m5542a(c1468v, str, C1344c.m5554aI(str) == null);
            this.f4845UN = m5542a;
            if (i3 > 0 || ((cVar.f4898Vw.isEmpty() && bitCount > 0) || this.f4852Uv || (this.f4844UM && m5542a > 0))) {
                z = true;
            }
            this.f4847Ul = z;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(f fVar) {
            AbstractC0987n mo3498r = AbstractC0987n.m3489fP().mo3495d(this.f4848Un, fVar.f4848Un).mo3493a(Integer.valueOf(this.f4850Up), Integer.valueOf(fVar.f4850Up), AbstractC0958ai.m3354gP().mo3348gO()).mo3498r(this.f4849Uo, fVar.f4849Uo).mo3498r(this.f4851Uq, fVar.f4851Uq).mo3495d(this.f4852Uv, fVar.f4852Uv).mo3493a(Boolean.valueOf(this.f4844UM), Boolean.valueOf(fVar.f4844UM), this.f4849Uo == 0 ? AbstractC0958ai.m3354gP() : AbstractC0958ai.m3354gP().mo3348gO()).mo3498r(this.f4845UN, fVar.f4845UN);
            if (this.f4851Uq == 0) {
                mo3498r = mo3498r.mo3494c(this.f4846UO, fVar.f4846UO);
            }
            return mo3498r.mo3496fQ();
        }
    }

    /* renamed from: com.applovin.exoplayer2.j.c$b */
    protected static final class b implements Comparable<b> {

        /* renamed from: Un */
        private final boolean f4808Un;

        /* renamed from: Uv */
        private final boolean f4809Uv;

        public b(C1468v c1468v, int i2) {
            this.f4809Uv = (c1468v.f5531dr & 1) != 0;
            this.f4808Un = C1344c.m5557n(i2, false);
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return AbstractC0987n.m3489fP().mo3495d(this.f4808Un, bVar.f4808Un).mo3495d(this.f4809Uv, bVar.f4809Uv).mo3496fQ();
        }
    }
}
