package com.applovin.exoplayer2.i.i;

import com.applovin.exoplayer2.l.ai;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
final class i implements com.applovin.exoplayer2.i.f {
    private final long[] Sc;
    private final List<e> TM;
    private final long[] TN;

    public i(List<e> list) {
        this.TM = Collections.unmodifiableList(new ArrayList(list));
        this.Sc = new long[list.size() * 2];
        for (int i2 = 0; i2 < list.size(); i2++) {
            e eVar = list.get(i2);
            int i3 = i2 * 2;
            this.Sc[i3] = eVar.Gi;
            this.Sc[i3 + 1] = eVar.Sy;
        }
        long[] jArr = this.Sc;
        long[] copyOf = Arrays.copyOf(jArr, jArr.length);
        this.TN = copyOf;
        Arrays.sort(copyOf);
    }

    @Override // com.applovin.exoplayer2.i.f
    public int be(long j2) {
        int b2 = ai.b(this.TN, j2, false, false);
        if (b2 < this.TN.length) {
            return b2;
        }
        return -1;
    }

    @Override // com.applovin.exoplayer2.i.f
    public int lX() {
        return this.TN.length;
    }

    @Override // com.applovin.exoplayer2.i.f
    public long ej(int i2) {
        com.applovin.exoplayer2.l.a.checkArgument(i2 >= 0);
        com.applovin.exoplayer2.l.a.checkArgument(i2 < this.TN.length);
        return this.TN[i2];
    }

    @Override // com.applovin.exoplayer2.i.f
    public List<com.applovin.exoplayer2.i.a> bf(long j2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.TM.size(); i2++) {
            long[] jArr = this.Sc;
            int i3 = i2 * 2;
            if (jArr[i3] <= j2 && j2 < jArr[i3 + 1]) {
                e eVar = this.TM.get(i2);
                if (eVar.Px.Oa == -3.4028235E38f) {
                    arrayList2.add(eVar);
                } else {
                    arrayList.add(eVar.Px);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: com.applovin.exoplayer2.i.i.i$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int a2;
                a2 = i.a((e) obj, (e) obj2);
                return a2;
            }
        });
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            arrayList.add(((e) arrayList2.get(i4)).Px.lP().b((-1) - i4, 1).lU());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(e eVar, e eVar2) {
        return Long.compare(eVar.Gi, eVar2.Gi);
    }
}
