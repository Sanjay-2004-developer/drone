package com.applovin.exoplayer2.p051i.p060i;

import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.i.i.i */
/* loaded from: classes.dex */
final class C1336i implements InterfaceC1312f {

    /* renamed from: Sc */
    private final long[] f4737Sc;

    /* renamed from: TM */
    private final List<C1332e> f4738TM;

    /* renamed from: TN */
    private final long[] f4739TN;

    public C1336i(List<C1332e> list) {
        this.f4738TM = Collections.unmodifiableList(new ArrayList(list));
        this.f4737Sc = new long[list.size() * 2];
        for (int i2 = 0; i2 < list.size(); i2++) {
            C1332e c1332e = list.get(i2);
            int i3 = i2 * 2;
            this.f4737Sc[i3] = c1332e.f4708Gi;
            this.f4737Sc[i3 + 1] = c1332e.f4710Sy;
        }
        long[] jArr = this.f4737Sc;
        long[] copyOf = Arrays.copyOf(jArr, jArr.length);
        this.f4739TN = copyOf;
        Arrays.sort(copyOf);
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: be */
    public int mo5266be(long j2) {
        int m5877b = C1392ai.m5877b(this.f4739TN, j2, false, false);
        if (m5877b < this.f4739TN.length) {
            return m5877b;
        }
        return -1;
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: lX */
    public int mo5269lX() {
        return this.f4739TN.length;
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: ej */
    public long mo5268ej(int i2) {
        C1383a.checkArgument(i2 >= 0);
        C1383a.checkArgument(i2 < this.f4739TN.length);
        return this.f4739TN[i2];
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: bf */
    public List<C1289a> mo5267bf(long j2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.f4738TM.size(); i2++) {
            long[] jArr = this.f4737Sc;
            int i3 = i2 * 2;
            if (jArr[i3] <= j2 && j2 < jArr[i3 + 1]) {
                C1332e c1332e = this.f4738TM.get(i2);
                if (c1332e.f4709Px.f4357Oa == -3.4028235E38f) {
                    arrayList2.add(c1332e);
                } else {
                    arrayList.add(c1332e.f4709Px);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: com.applovin.exoplayer2.i.i.i$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int m5509a;
                m5509a = C1336i.m5509a((C1332e) obj, (C1332e) obj2);
                return m5509a;
            }
        });
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            arrayList.add(((C1332e) arrayList2.get(i4)).f4709Px.m5155lP().m5193b((-1) - i4, 1).m5204lU());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ int m5509a(C1332e c1332e, C1332e c1332e2) {
        return Long.compare(c1332e.f4708Gi, c1332e2.f4708Gi);
    }
}
