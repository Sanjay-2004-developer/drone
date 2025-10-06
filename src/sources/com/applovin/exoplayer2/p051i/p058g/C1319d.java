package com.applovin.exoplayer2.p051i.p058g;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p063l.C1383a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* renamed from: com.applovin.exoplayer2.i.g.d */
/* loaded from: classes.dex */
final class C1319d {

    /* renamed from: Gi */
    public final long f4631Gi;

    /* renamed from: JN */
    public final String f4632JN;

    /* renamed from: SA */
    private final String[] f4633SA;

    /* renamed from: SB */
    public final String f4634SB;

    /* renamed from: SC */
    public final String f4635SC;

    /* renamed from: SD */
    public final C1319d f4636SD;

    /* renamed from: SE */
    private final HashMap<String, Integer> f4637SE;

    /* renamed from: SF */
    private final HashMap<String, Integer> f4638SF;

    /* renamed from: SG */
    private List<C1319d> f4639SG;

    /* renamed from: Sx */
    public final boolean f4640Sx;

    /* renamed from: Sy */
    public final long f4641Sy;

    /* renamed from: Sz */
    public final C1322g f4642Sz;
    public final String tag;

    /* renamed from: as */
    public static C1319d m5364as(String str) {
        return new C1319d(null, C1321f.m5375at(str), C7963C.TIME_UNSET, C7963C.TIME_UNSET, null, null, "", null, null);
    }

    /* renamed from: a */
    public static C1319d m5357a(String str, long j2, long j3, C1322g c1322g, String[] strArr, String str2, String str3, C1319d c1319d) {
        return new C1319d(str, null, j2, j3, c1322g, strArr, str2, str3, c1319d);
    }

    private C1319d(String str, String str2, long j2, long j3, C1322g c1322g, String[] strArr, String str3, String str4, C1319d c1319d) {
        this.tag = str;
        this.f4632JN = str2;
        this.f4635SC = str4;
        this.f4642Sz = c1322g;
        this.f4633SA = strArr;
        this.f4640Sx = str2 != null;
        this.f4631Gi = j2;
        this.f4641Sy = j3;
        this.f4634SB = (String) C1383a.checkNotNull(str3);
        this.f4636SD = c1319d;
        this.f4637SE = new HashMap<>();
        this.f4638SF = new HashMap<>();
    }

    /* renamed from: bh */
    public boolean m5367bh(long j2) {
        long j3 = this.f4631Gi;
        return (j3 == C7963C.TIME_UNSET && this.f4641Sy == C7963C.TIME_UNSET) || (j3 <= j2 && this.f4641Sy == C7963C.TIME_UNSET) || ((j3 == C7963C.TIME_UNSET && j2 < this.f4641Sy) || (j3 <= j2 && j2 < this.f4641Sy));
    }

    /* renamed from: a */
    public void m5366a(C1319d c1319d) {
        if (this.f4639SG == null) {
            this.f4639SG = new ArrayList();
        }
        this.f4639SG.add(c1319d);
    }

    /* renamed from: eC */
    public C1319d m5368eC(int i2) {
        List<C1319d> list = this.f4639SG;
        if (list == null) {
            throw new IndexOutOfBoundsException();
        }
        return list.get(i2);
    }

    /* renamed from: mE */
    public int m5369mE() {
        List<C1319d> list = this.f4639SG;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: mF */
    public long[] m5370mF() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i2 = 0;
        m5363a(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i2] = it.next().longValue();
            i2++;
        }
        return jArr;
    }

    /* renamed from: a */
    private void m5363a(TreeSet<Long> treeSet, boolean z) {
        boolean equals = "p".equals(this.tag);
        boolean equals2 = TtmlNode.TAG_DIV.equals(this.tag);
        if (z || equals || (equals2 && this.f4635SC != null)) {
            long j2 = this.f4631Gi;
            if (j2 != C7963C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j2));
            }
            long j3 = this.f4641Sy;
            if (j3 != C7963C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j3));
            }
        }
        if (this.f4639SG == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f4639SG.size(); i2++) {
            this.f4639SG.get(i2).m5363a(treeSet, z || equals);
        }
    }

    /* renamed from: mG */
    public String[] m5371mG() {
        return this.f4633SA;
    }

    /* renamed from: a */
    public List<C1289a> m5365a(long j2, Map<String, C1322g> map, Map<String, C1320e> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        m5358a(j2, this.f4634SB, arrayList);
        TreeMap treeMap = new TreeMap();
        m5360a(j2, false, this.f4634SB, (Map<String, C1289a.a>) treeMap);
        m5359a(j2, map, map2, this.f4634SB, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                C1320e c1320e = (C1320e) C1383a.checkNotNull(map2.get(pair.first));
                arrayList2.add(new C1289a.a().m5191a(decodeByteArray).m5206o(c1320e.f4646Od).m5197eg(0).m5193b(c1320e.f4643Oa, 0).m5196ef(c1320e.f4645Oc).m5207p(c1320e.f4650SH).m5208q(c1320e.f4651SJ).m5199ei(c1320e.f4649Ol).m5204lU());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C1320e c1320e2 = (C1320e) C1383a.checkNotNull(map2.get(entry.getKey()));
            C1289a.a aVar = (C1289a.a) entry.getValue();
            m5361a((SpannableStringBuilder) C1383a.checkNotNull(aVar.m5200lQ()));
            aVar.m5193b(c1320e2.f4643Oa, c1320e2.f4644Ob);
            aVar.m5196ef(c1320e2.f4645Oc);
            aVar.m5206o(c1320e2.f4646Od);
            aVar.m5207p(c1320e2.f4650SH);
            aVar.m5195c(c1320e2.f4648Ok, c1320e2.f4647Oj);
            aVar.m5199ei(c1320e2.f4649Ol);
            arrayList2.add(aVar.m5204lU());
        }
        return arrayList2;
    }

    /* renamed from: a */
    private void m5358a(long j2, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.f4634SB)) {
            str = this.f4634SB;
        }
        if (m5367bh(j2) && TtmlNode.TAG_DIV.equals(this.tag) && this.f4635SC != null) {
            list.add(new Pair<>(str, this.f4635SC));
            return;
        }
        for (int i2 = 0; i2 < m5369mE(); i2++) {
            m5368eC(i2).m5358a(j2, str, list);
        }
    }

    /* renamed from: a */
    private void m5360a(long j2, boolean z, String str, Map<String, C1289a.a> map) {
        this.f4637SE.clear();
        this.f4638SF.clear();
        if ("metadata".equals(this.tag)) {
            return;
        }
        if (!"".equals(this.f4634SB)) {
            str = this.f4634SB;
        }
        if (this.f4640Sx && z) {
            m5356a(str, map).append((CharSequence) C1383a.checkNotNull(this.f4632JN));
            return;
        }
        if (TtmlNode.TAG_BR.equals(this.tag) && z) {
            m5356a(str, map).append('\n');
            return;
        }
        if (m5367bh(j2)) {
            for (Map.Entry<String, C1289a.a> entry : map.entrySet()) {
                this.f4637SE.put(entry.getKey(), Integer.valueOf(((CharSequence) C1383a.checkNotNull(entry.getValue().m5200lQ())).length()));
            }
            boolean equals = "p".equals(this.tag);
            for (int i2 = 0; i2 < m5369mE(); i2++) {
                m5368eC(i2).m5360a(j2, z || equals, str, map);
            }
            if (equals) {
                C1321f.m5377b(m5356a(str, map));
            }
            for (Map.Entry<String, C1289a.a> entry2 : map.entrySet()) {
                this.f4638SF.put(entry2.getKey(), Integer.valueOf(((CharSequence) C1383a.checkNotNull(entry2.getValue().m5200lQ())).length()));
            }
        }
    }

    /* renamed from: a */
    private static SpannableStringBuilder m5356a(String str, Map<String, C1289a.a> map) {
        if (!map.containsKey(str)) {
            C1289a.a aVar = new C1289a.a();
            aVar.m5205m(new SpannableStringBuilder());
            map.put(str, aVar);
        }
        return (SpannableStringBuilder) C1383a.checkNotNull(map.get(str).m5200lQ());
    }

    /* renamed from: a */
    private void m5359a(long j2, Map<String, C1322g> map, Map<String, C1320e> map2, String str, Map<String, C1289a.a> map3) {
        int i2;
        if (m5367bh(j2)) {
            String str2 = "".equals(this.f4634SB) ? str : this.f4634SB;
            Iterator<Map.Entry<String, Integer>> it = this.f4638SF.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int intValue = this.f4637SE.containsKey(key) ? this.f4637SE.get(key).intValue() : 0;
                int intValue2 = next.getValue().intValue();
                if (intValue != intValue2) {
                    m5362a(map, (C1289a.a) C1383a.checkNotNull(map3.get(key)), intValue, intValue2, ((C1320e) C1383a.checkNotNull(map2.get(str2))).f4649Ol);
                }
            }
            for (i2 = 0; i2 < m5369mE(); i2++) {
                m5368eC(i2).m5359a(j2, map, map2, str2, map3);
            }
        }
    }

    /* renamed from: a */
    private void m5362a(Map<String, C1322g> map, C1289a.a aVar, int i2, int i3, int i4) {
        C1322g m5373a = C1321f.m5373a(this.f4642Sz, this.f4633SA, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) aVar.m5200lQ();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            aVar.m5205m(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (m5373a != null) {
            C1321f.m5374a(spannableStringBuilder2, i2, i3, m5373a, this.f4636SD, map, i4);
            if ("p".equals(this.tag)) {
                if (m5373a.m5403mP() != Float.MAX_VALUE) {
                    aVar.m5209r((m5373a.m5403mP() * (-90.0f)) / 100.0f);
                }
                if (m5373a.m5407mT() != null) {
                    aVar.m5192a(m5373a.m5407mT());
                }
                if (m5373a.m5408mU() != null) {
                    aVar.m5194b(m5373a.m5408mU());
                }
            }
        }
    }

    /* renamed from: a */
    private static void m5361a(SpannableStringBuilder spannableStringBuilder) {
        for (C1316a c1316a : (C1316a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C1316a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c1316a), spannableStringBuilder.getSpanEnd(c1316a), "");
        }
        for (int i2 = 0; i2 < spannableStringBuilder.length(); i2++) {
            if (spannableStringBuilder.charAt(i2) == ' ') {
                int i3 = i2 + 1;
                int i4 = i3;
                while (i4 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i4) == ' ') {
                    i4++;
                }
                int i5 = i4 - i3;
                if (i5 > 0) {
                    spannableStringBuilder.delete(i2, i5 + i2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i6 = 0; i6 < spannableStringBuilder.length() - 1; i6++) {
            if (spannableStringBuilder.charAt(i6) == '\n') {
                int i7 = i6 + 1;
                if (spannableStringBuilder.charAt(i7) == ' ') {
                    spannableStringBuilder.delete(i7, i6 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i8 = 0; i8 < spannableStringBuilder.length() - 1; i8++) {
            if (spannableStringBuilder.charAt(i8) == ' ') {
                int i9 = i8 + 1;
                if (spannableStringBuilder.charAt(i9) == '\n') {
                    spannableStringBuilder.delete(i8, i9);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }
}
