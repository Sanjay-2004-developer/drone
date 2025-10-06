package com.applovin.exoplayer2.i.g;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import com.applovin.exoplayer2.i.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* loaded from: classes.dex */
final class d {
    public final long Gi;
    public final String JN;
    private final String[] SA;
    public final String SB;
    public final String SC;
    public final d SD;
    private final HashMap<String, Integer> SE;
    private final HashMap<String, Integer> SF;
    private List<d> SG;
    public final boolean Sx;
    public final long Sy;
    public final g Sz;
    public final String tag;

    public static d as(String str) {
        return new d(null, f.at(str), C.TIME_UNSET, C.TIME_UNSET, null, null, "", null, null);
    }

    public static d a(String str, long j2, long j3, g gVar, String[] strArr, String str2, String str3, d dVar) {
        return new d(str, null, j2, j3, gVar, strArr, str2, str3, dVar);
    }

    private d(String str, String str2, long j2, long j3, g gVar, String[] strArr, String str3, String str4, d dVar) {
        this.tag = str;
        this.JN = str2;
        this.SC = str4;
        this.Sz = gVar;
        this.SA = strArr;
        this.Sx = str2 != null;
        this.Gi = j2;
        this.Sy = j3;
        this.SB = (String) com.applovin.exoplayer2.l.a.checkNotNull(str3);
        this.SD = dVar;
        this.SE = new HashMap<>();
        this.SF = new HashMap<>();
    }

    public boolean bh(long j2) {
        long j3 = this.Gi;
        return (j3 == C.TIME_UNSET && this.Sy == C.TIME_UNSET) || (j3 <= j2 && this.Sy == C.TIME_UNSET) || ((j3 == C.TIME_UNSET && j2 < this.Sy) || (j3 <= j2 && j2 < this.Sy));
    }

    public void a(d dVar) {
        if (this.SG == null) {
            this.SG = new ArrayList();
        }
        this.SG.add(dVar);
    }

    public d eC(int i2) {
        List<d> list = this.SG;
        if (list == null) {
            throw new IndexOutOfBoundsException();
        }
        return list.get(i2);
    }

    public int mE() {
        List<d> list = this.SG;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long[] mF() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i2 = 0;
        a(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i2] = it.next().longValue();
            i2++;
        }
        return jArr;
    }

    private void a(TreeSet<Long> treeSet, boolean z) {
        boolean equals = "p".equals(this.tag);
        boolean equals2 = TtmlNode.TAG_DIV.equals(this.tag);
        if (z || equals || (equals2 && this.SC != null)) {
            long j2 = this.Gi;
            if (j2 != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j2));
            }
            long j3 = this.Sy;
            if (j3 != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j3));
            }
        }
        if (this.SG == null) {
            return;
        }
        for (int i2 = 0; i2 < this.SG.size(); i2++) {
            this.SG.get(i2).a(treeSet, z || equals);
        }
    }

    public String[] mG() {
        return this.SA;
    }

    public List<com.applovin.exoplayer2.i.a> a(long j2, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        a(j2, this.SB, arrayList);
        TreeMap treeMap = new TreeMap();
        a(j2, false, this.SB, (Map<String, a.C0043a>) treeMap);
        a(j2, map, map2, this.SB, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                e eVar = (e) com.applovin.exoplayer2.l.a.checkNotNull(map2.get(pair.first));
                arrayList2.add(new a.C0043a().a(decodeByteArray).o(eVar.Od).eg(0).b(eVar.Oa, 0).ef(eVar.Oc).p(eVar.SH).q(eVar.SJ).ei(eVar.Ol).lU());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            e eVar2 = (e) com.applovin.exoplayer2.l.a.checkNotNull(map2.get(entry.getKey()));
            a.C0043a c0043a = (a.C0043a) entry.getValue();
            a((SpannableStringBuilder) com.applovin.exoplayer2.l.a.checkNotNull(c0043a.lQ()));
            c0043a.b(eVar2.Oa, eVar2.Ob);
            c0043a.ef(eVar2.Oc);
            c0043a.o(eVar2.Od);
            c0043a.p(eVar2.SH);
            c0043a.c(eVar2.Ok, eVar2.Oj);
            c0043a.ei(eVar2.Ol);
            arrayList2.add(c0043a.lU());
        }
        return arrayList2;
    }

    private void a(long j2, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.SB)) {
            str = this.SB;
        }
        if (bh(j2) && TtmlNode.TAG_DIV.equals(this.tag) && this.SC != null) {
            list.add(new Pair<>(str, this.SC));
            return;
        }
        for (int i2 = 0; i2 < mE(); i2++) {
            eC(i2).a(j2, str, list);
        }
    }

    private void a(long j2, boolean z, String str, Map<String, a.C0043a> map) {
        this.SE.clear();
        this.SF.clear();
        if ("metadata".equals(this.tag)) {
            return;
        }
        if (!"".equals(this.SB)) {
            str = this.SB;
        }
        if (this.Sx && z) {
            a(str, map).append((CharSequence) com.applovin.exoplayer2.l.a.checkNotNull(this.JN));
            return;
        }
        if (TtmlNode.TAG_BR.equals(this.tag) && z) {
            a(str, map).append('\n');
            return;
        }
        if (bh(j2)) {
            for (Map.Entry<String, a.C0043a> entry : map.entrySet()) {
                this.SE.put(entry.getKey(), Integer.valueOf(((CharSequence) com.applovin.exoplayer2.l.a.checkNotNull(entry.getValue().lQ())).length()));
            }
            boolean equals = "p".equals(this.tag);
            for (int i2 = 0; i2 < mE(); i2++) {
                eC(i2).a(j2, z || equals, str, map);
            }
            if (equals) {
                f.b(a(str, map));
            }
            for (Map.Entry<String, a.C0043a> entry2 : map.entrySet()) {
                this.SF.put(entry2.getKey(), Integer.valueOf(((CharSequence) com.applovin.exoplayer2.l.a.checkNotNull(entry2.getValue().lQ())).length()));
            }
        }
    }

    private static SpannableStringBuilder a(String str, Map<String, a.C0043a> map) {
        if (!map.containsKey(str)) {
            a.C0043a c0043a = new a.C0043a();
            c0043a.m(new SpannableStringBuilder());
            map.put(str, c0043a);
        }
        return (SpannableStringBuilder) com.applovin.exoplayer2.l.a.checkNotNull(map.get(str).lQ());
    }

    private void a(long j2, Map<String, g> map, Map<String, e> map2, String str, Map<String, a.C0043a> map3) {
        int i2;
        if (bh(j2)) {
            String str2 = "".equals(this.SB) ? str : this.SB;
            Iterator<Map.Entry<String, Integer>> it = this.SF.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int intValue = this.SE.containsKey(key) ? this.SE.get(key).intValue() : 0;
                int intValue2 = next.getValue().intValue();
                if (intValue != intValue2) {
                    a(map, (a.C0043a) com.applovin.exoplayer2.l.a.checkNotNull(map3.get(key)), intValue, intValue2, ((e) com.applovin.exoplayer2.l.a.checkNotNull(map2.get(str2))).Ol);
                }
            }
            for (i2 = 0; i2 < mE(); i2++) {
                eC(i2).a(j2, map, map2, str2, map3);
            }
        }
    }

    private void a(Map<String, g> map, a.C0043a c0043a, int i2, int i3, int i4) {
        g a2 = f.a(this.Sz, this.SA, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c0043a.lQ();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            c0043a.m(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (a2 != null) {
            f.a(spannableStringBuilder2, i2, i3, a2, this.SD, map, i4);
            if ("p".equals(this.tag)) {
                if (a2.mP() != Float.MAX_VALUE) {
                    c0043a.r((a2.mP() * (-90.0f)) / 100.0f);
                }
                if (a2.mT() != null) {
                    c0043a.a(a2.mT());
                }
                if (a2.mU() != null) {
                    c0043a.b(a2.mU());
                }
            }
        }
    }

    private static void a(SpannableStringBuilder spannableStringBuilder) {
        for (a aVar : (a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), "");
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
