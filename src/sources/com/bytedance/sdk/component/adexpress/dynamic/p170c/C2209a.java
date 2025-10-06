package com.bytedance.sdk.component.adexpress.dynamic.p170c;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2203e;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2204f;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.p164b.C2161m;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.DebugKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ComputeRuler.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.c.a */
/* loaded from: classes2.dex */
public class C2209a {

    /* renamed from: a */
    public Map<String, c> f7332a = new HashMap();

    /* renamed from: b */
    public Map<String, c> f7333b = new HashMap();

    /* renamed from: c */
    public Map<String, c> f7334c = new HashMap();

    /* renamed from: d */
    private double f7335d = Math.random();

    /* renamed from: e */
    private double f7336e;

    /* renamed from: f */
    private int f7337f;

    /* renamed from: g */
    private double f7338g;

    /* renamed from: h */
    private String f7339h;

    /* renamed from: i */
    private C2161m f7340i;

    public C2209a(double d2, int i2, double d3, String str, C2161m c2161m) {
        this.f7336e = d2;
        this.f7337f = i2;
        this.f7338g = d3;
        this.f7339h = str;
        this.f7340i = c2161m;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00da  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.adexpress.dynamic.p170c.C2209a.c m11995a(com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h r13, float r14, float r15) {
        /*
            r12 = this;
            com.bytedance.sdk.component.adexpress.dynamic.b.e r0 = r13.m11963j()
            java.lang.String r0 = r0.m11697c()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            if (r0 == 0) goto L23
            com.bytedance.sdk.component.adexpress.dynamic.b.e r0 = r13.m11963j()
            com.bytedance.sdk.component.adexpress.dynamic.b.f r0 = r0.m11700e()
            java.lang.String r0 = r0.m11755ae()
            if (r0 != 0) goto L23
            com.bytedance.sdk.component.adexpress.dynamic.c.a$c r13 = new com.bytedance.sdk.component.adexpress.dynamic.c.a$c
            r13.<init>(r1, r1)
            return r13
        L23:
            com.bytedance.sdk.component.adexpress.dynamic.b.e r0 = r13.m11963j()
            java.lang.String r0 = r0.m11694b()
            java.lang.String r2 = "creative-playable-bait"
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 == 0) goto L39
            com.bytedance.sdk.component.adexpress.dynamic.c.a$c r13 = new com.bytedance.sdk.component.adexpress.dynamic.c.a$c
            r13.<init>(r1, r1)
            return r13
        L39:
            float r0 = r13.m11961h()
            float r1 = r13.m11962i()
            com.bytedance.sdk.component.adexpress.dynamic.b.e r2 = r13.m11963j()
            com.bytedance.sdk.component.adexpress.dynamic.b.f r2 = r2.m11700e()
            java.lang.String r3 = r2.m11705A()
            java.lang.String r2 = r2.m11877z()
            int r4 = r13.m11966m()
            float r4 = (float) r4
            int r5 = r13.m11967n()
            float r5 = (float) r5
            float r6 = r13.m11968o()
            float r7 = r13.m11969p()
            java.lang.String r8 = "fixed"
            boolean r9 = android.text.TextUtils.equals(r3, r8)
            java.lang.String r10 = "flex"
            java.lang.String r11 = "auto"
            if (r9 == 0) goto L86
            float r14 = java.lang.Math.min(r0, r14)
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto Lb7
            float r0 = r14 - r6
            float r1 = r15 - r7
            com.bytedance.sdk.component.adexpress.dynamic.c.a$c r13 = r12.m11998b(r13, r0, r1)
            float r13 = r13.f7350b
        L83:
            float r1 = r13 + r7
            goto Lb7
        L86:
            boolean r9 = android.text.TextUtils.equals(r3, r11)
            if (r9 == 0) goto L9f
            float r14 = r14 - r6
            float r0 = r15 - r7
            com.bytedance.sdk.component.adexpress.dynamic.c.a$c r13 = r12.m11998b(r13, r14, r0)
            float r14 = r13.f7349a
            float r14 = r14 + r6
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto Lb7
            float r13 = r13.f7350b
            goto L83
        L9f:
            boolean r3 = android.text.TextUtils.equals(r3, r10)
            if (r3 == 0) goto Lb6
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto Lb7
            float r0 = r14 - r6
            float r1 = r15 - r7
            com.bytedance.sdk.component.adexpress.dynamic.c.a$c r13 = r12.m11998b(r13, r0, r1)
            float r13 = r13.f7350b
            goto L83
        Lb6:
            r14 = r0
        Lb7:
            java.lang.String r13 = "scale"
            boolean r13 = android.text.TextUtils.equals(r2, r13)
            if (r13 == 0) goto Lda
            float r13 = r14 - r4
            float r13 = r13 / r1
            int r13 = java.lang.Math.round(r13)
            float r13 = (float) r13
            float r13 = r13 + r5
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r0 <= 0) goto Ld8
            float r13 = r15 - r5
            float r13 = r13 * r1
            int r13 = java.lang.Math.round(r13)
            float r13 = (float) r13
            float r14 = r13 + r4
            goto Lee
        Ld8:
            r15 = r13
            goto Lee
        Lda:
            boolean r13 = android.text.TextUtils.equals(r2, r8)
            if (r13 == 0) goto Le6
            float r1 = r1 + r5
            float r15 = java.lang.Math.min(r1, r15)
            goto Lee
        Le6:
            boolean r13 = android.text.TextUtils.equals(r2, r10)
            if (r13 == 0) goto Led
            goto Lee
        Led:
            r15 = r1
        Lee:
            com.bytedance.sdk.component.adexpress.dynamic.c.a$c r13 = new com.bytedance.sdk.component.adexpress.dynamic.c.a$c
            r13.<init>()
            r13.f7349a = r14
            r13.f7350b = r15
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.p170c.C2209a.m11995a(com.bytedance.sdk.component.adexpress.dynamic.b.h, float, float):com.bytedance.sdk.component.adexpress.dynamic.c.a$c");
    }

    /* renamed from: b */
    public c m11998b(C2206h c2206h, float f2, float f3) {
        c cVar = new c();
        if (c2206h.m11963j().m11700e() == null) {
            return cVar;
        }
        c m11991e = m11991e(c2206h, f2, f3);
        float f4 = m11991e.f7349a;
        float f5 = m11991e.f7350b;
        cVar.f7349a = Math.min(f4, f2);
        cVar.f7350b = Math.min(f5, f3);
        return cVar;
    }

    /* renamed from: e */
    private c m11991e(C2206h c2206h, float f2, float f3) {
        String str = c2206h.m11950c() + "_" + f2 + "_" + f3;
        if (this.f7334c.containsKey(str)) {
            return this.f7334c.get(str);
        }
        c m11993f = m11993f(c2206h, f2, f3);
        this.f7334c.put(str, m11993f);
        return m11993f;
    }

    /* renamed from: f */
    private c m11993f(C2206h c2206h, float f2, float f3) {
        new c();
        C2204f m11700e = c2206h.m11963j().m11700e();
        c2206h.m11963j().m11697c();
        m11700e.m11731V();
        float m11855r = m11700e.m11855r();
        int m11730U = m11700e.m11730U();
        double m11729T = m11700e.m11729T();
        int m11732W = m11700e.m11732W();
        boolean m11723N = m11700e.m11723N();
        boolean m11733X = m11700e.m11733X();
        int m11724O = m11700e.m11724O();
        b bVar = new b();
        bVar.f7344a = m11855r;
        bVar.f7345b = m11730U;
        bVar.f7346c = m11732W;
        bVar.f7347d = m11729T;
        bVar.f7348e = f2;
        return m11977a(c2206h.m11963j().m11697c(), bVar, m11723N, m11733X, m11724O, c2206h);
    }

    /* renamed from: a */
    private c m11977a(String str, b bVar, boolean z, boolean z2, int i2, C2206h c2206h) {
        return C2218j.m12038a(str, c2206h.m11963j().m11694b(), b.m12001a(bVar).toString(), z, z2, i2, c2206h, this.f7336e, this.f7337f, this.f7338g, this.f7339h, this.f7340i);
    }

    /* renamed from: c */
    public c m11999c(C2206h c2206h, float f2, float f3) {
        if (c2206h == null) {
            return null;
        }
        c m11994a = m11994a(c2206h);
        if (m11994a != null && (m11994a.f7349a != 0.0f || m11994a.f7350b != 0.0f)) {
            return m11994a;
        }
        c m12000d = m12000d(c2206h, f2, f3);
        m11978a(c2206h, m12000d);
        return m12000d;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0123  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.adexpress.dynamic.p170c.C2209a.c m12000d(com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h r21, float r22, float r23) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.p170c.C2209a.m12000d(com.bytedance.sdk.component.adexpress.dynamic.b.h, float, float):com.bytedance.sdk.component.adexpress.dynamic.c.a$c");
    }

    /* renamed from: a */
    private void m11979a(List<List<C2206h>> list, float f2, float f3) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<List<C2206h>> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (m11982a(it.next(), false)) {
                z = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (List<C2206h> list2 : list) {
            a aVar = new a();
            boolean m11982a = m11982a(list2, !z);
            aVar.f7341a = m11982a ? 1.0f : m11983b(list2, f2, f3).f7350b;
            aVar.f7342b = !m11982a;
            arrayList.add(aVar);
        }
        List<a> m12035a = C2217i.m12035a(f3, arrayList);
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (((a) arrayList.get(i2)).f7341a != m12035a.get(i2).f7341a) {
                List<C2206h> list3 = list.get(i2);
                m11987c(list3);
                m11983b(list3, f2, m12035a.get(i2).f7341a);
            }
        }
    }

    /* renamed from: b */
    private boolean m11985b(List<C2206h> list) {
        boolean z;
        List<List<C2206h>> m11970q;
        Iterator<C2206h> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (TextUtils.equals(it.next().m11963j().m11700e().m11705A(), "flex")) {
                z = true;
                break;
            }
        }
        if (z) {
            return true;
        }
        while (true) {
            boolean z2 = false;
            for (C2206h c2206h : list) {
                if (TextUtils.equals(c2206h.m11963j().m11700e().m11705A(), DebugKt.DEBUG_PROPERTY_VALUE_AUTO) && (m11970q = c2206h.m11970q()) != null) {
                    int i2 = 0;
                    for (List<C2206h> list2 : m11970q) {
                        i2++;
                        if (!m11985b(list2)) {
                            break;
                        }
                        if (i2 == list2.size()) {
                            z2 = true;
                        }
                    }
                }
            }
            return z2;
        }
    }

    /* renamed from: b */
    private c m11983b(List<C2206h> list, float f2, float f3) {
        c m11996a = m11996a(list);
        if (m11996a != null && (m11996a.f7349a != 0.0f || m11996a.f7350b != 0.0f)) {
            return m11996a;
        }
        c m11986c = m11986c(list, f2, f3);
        m11981a(list, m11986c);
        return m11986c;
    }

    /* renamed from: c */
    private c m11986c(List<C2206h> list, float f2, float f3) {
        float f4;
        m11989d(list);
        c cVar = new c();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C2206h c2206h : list) {
            C2204f m11700e = c2206h.m11963j().m11700e();
            if (m11700e.m11734Y() == 1 || m11700e.m11734Y() == 2) {
                arrayList.add(c2206h);
            }
            if (m11700e.m11734Y() != 1 && m11700e.m11734Y() != 2) {
                arrayList2.add(c2206h);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m11999c((C2206h) it.next(), f2, f3);
        }
        if (arrayList2.size() <= 0) {
            return cVar;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<C2206h> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Float.valueOf(m11999c(it2.next(), f2, f3).f7349a));
        }
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList2.size()) {
                break;
            }
            C2206h c2206h2 = arrayList2.get(i2);
            String m11705A = c2206h2.m11963j().m11700e().m11705A();
            float m11961h = c2206h2.m11961h();
            boolean equals = TextUtils.equals(m11705A, "flex");
            if (TextUtils.equals(m11705A, DebugKt.DEBUG_PROPERTY_VALUE_AUTO)) {
                List<List<C2206h>> m11970q = c2206h2.m11970q();
                if (m11970q != null && m11970q.size() > 0) {
                    Iterator<List<C2206h>> it3 = m11970q.iterator();
                    while (it3.hasNext()) {
                        if (m11985b(it3.next())) {
                            equals = true;
                            break;
                        }
                    }
                }
                equals = false;
            }
            a aVar = new a();
            if (!equals) {
                m11961h = ((Float) arrayList3.get(i2)).floatValue();
            }
            aVar.f7341a = m11961h;
            aVar.f7342b = !equals;
            if (equals) {
                f4 = ((Float) arrayList3.get(i2)).floatValue();
            }
            aVar.f7343c = f4;
            arrayList4.add(aVar);
            i2++;
        }
        m11980a(arrayList4, f2, arrayList2);
        List<a> m12035a = C2217i.m12035a(f2, arrayList4);
        float f5 = 0.0f;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            f5 += m12035a.get(i3).f7341a;
            if (((Float) arrayList3.get(i3)).floatValue() != m12035a.get(i3).f7341a) {
                m11990d(arrayList2.get(i3));
            }
        }
        Iterator<C2206h> it4 = arrayList2.iterator();
        int i4 = 0;
        boolean z = false;
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            i4++;
            if (!m11984b(it4.next())) {
                z = false;
                break;
            }
            if (i4 == arrayList2.size()) {
                z = true;
            }
        }
        f4 = z ? f3 : 0.0f;
        ArrayList arrayList5 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            C2206h c2206h3 = arrayList2.get(i5);
            c m11999c = m11999c(c2206h3, m12035a.get(i5).f7341a, f3);
            if (!m11984b(c2206h3)) {
                f4 = Math.max(f4, m11999c.f7350b);
            }
            arrayList5.add(m11999c);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            arrayList6.add(Float.valueOf(((c) it5.next()).f7350b));
        }
        if (!z) {
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                C2206h c2206h4 = arrayList2.get(i6);
                if (m11984b(c2206h4) && ((Float) arrayList6.get(i6)).floatValue() != f4) {
                    m11990d(c2206h4);
                    m11999c(c2206h4, m12035a.get(i6).f7341a, f4);
                }
            }
        }
        cVar.f7349a = f5;
        cVar.f7350b = f4;
        return cVar;
    }

    /* renamed from: b */
    private boolean m11984b(C2206h c2206h) {
        if (c2206h == null) {
            return false;
        }
        if (TextUtils.equals(c2206h.m11963j().m11700e().m11877z(), "flex")) {
            return true;
        }
        return m11988c(c2206h);
    }

    /* renamed from: c */
    private boolean m11988c(C2206h c2206h) {
        List<List<C2206h>> m11970q;
        if (!c2206h.m11971r() && TextUtils.equals(c2206h.m11963j().m11700e().m11877z(), DebugKt.DEBUG_PROPERTY_VALUE_AUTO) && (m11970q = c2206h.m11970q()) != null && m11970q.size() > 0) {
            if (m11970q.size() == 1) {
                Iterator<C2206h> it = m11970q.get(0).iterator();
                while (it.hasNext()) {
                    if (!m11984b(it.next())) {
                        return false;
                    }
                }
                return true;
            }
            Iterator<List<C2206h>> it2 = m11970q.iterator();
            while (it2.hasNext()) {
                if (m11982a(it2.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m11982a(List<C2206h> list, boolean z) {
        boolean z2;
        for (C2206h c2206h : list) {
            C2204f m11700e = c2206h.m11963j().m11700e();
            String m11877z = m11700e.m11877z();
            if (TextUtils.equals(m11877z, "flex") || (z && ((TextUtils.equals(m11700e.m11705A(), "flex") && TextUtils.equals(m11700e.m11877z(), "scale") && C2203e.f7215a.get(c2206h.m11963j().m11694b()).intValue() == 7) || TextUtils.equals(m11877z, "flex")))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        if (z2) {
            return true;
        }
        Iterator<C2206h> it = list.iterator();
        while (it.hasNext()) {
            if (m11988c(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m11980a(List<a> list, float f2, List<C2206h> list2) {
        float f3 = 0.0f;
        for (a aVar : list) {
            if (aVar.f7342b) {
                f3 += aVar.f7341a;
            }
        }
        if (f3 > f2) {
            int i2 = 0;
            for (int i3 = 0; i3 < list2.size(); i3++) {
                if (list.get(i3).f7342b && list2.get(i3).m11973t()) {
                    i2++;
                }
            }
            if (i2 > 0) {
                float ceil = (float) (Math.ceil(((f3 - f2) / i2) * 1000.0f) / 1000.0d);
                for (int i4 = 0; i4 < list2.size(); i4++) {
                    a aVar2 = list.get(i4);
                    if (aVar2.f7342b && list2.get(i4).m11973t()) {
                        aVar2.f7341a -= ceil;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m11997a() {
        this.f7334c.clear();
        this.f7332a.clear();
        this.f7333b.clear();
    }

    /* renamed from: a */
    public c m11994a(C2206h c2206h) {
        return this.f7332a.get(m11992e(c2206h));
    }

    /* renamed from: a */
    public c m11996a(List<C2206h> list) {
        return this.f7333b.get(m11989d(list));
    }

    /* renamed from: d */
    private void m11990d(C2206h c2206h) {
        this.f7332a.remove(m11992e(c2206h));
        List<List<C2206h>> m11970q = c2206h.m11970q();
        if (m11970q == null || m11970q.size() <= 0) {
            return;
        }
        Iterator<List<C2206h>> it = m11970q.iterator();
        while (it.hasNext()) {
            m11987c(it.next());
        }
    }

    /* renamed from: c */
    private void m11987c(List<C2206h> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f7333b.remove(m11989d(list));
        Iterator<C2206h> it = list.iterator();
        while (it.hasNext()) {
            m11990d(it.next());
        }
    }

    /* renamed from: e */
    private String m11992e(C2206h c2206h) {
        return c2206h.m11950c();
    }

    /* renamed from: d */
    private String m11989d(List<C2206h> list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            String m11950c = list.get(i2).m11950c();
            if (i2 < list.size() - 1) {
                sb.append(m11950c);
                sb.append("-");
            } else {
                sb.append(m11950c);
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    private void m11978a(C2206h c2206h, c cVar) {
        this.f7332a.put(m11992e(c2206h), cVar);
    }

    /* renamed from: a */
    private void m11981a(List<C2206h> list, c cVar) {
        this.f7333b.put(m11989d(list), cVar);
    }

    /* compiled from: ComputeRuler.java */
    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.c.a$c */
    static class c {

        /* renamed from: a */
        float f7349a;

        /* renamed from: b */
        float f7350b;

        public c() {
        }

        public c(float f2, float f3) {
            this.f7349a = f2;
            this.f7350b = f3;
        }

        public String toString() {
            return "UnitSize{width=" + this.f7349a + ", height=" + this.f7350b + AbstractJsonLexerKt.END_OBJ;
        }
    }

    /* compiled from: ComputeRuler.java */
    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.c.a$b */
    static class b {

        /* renamed from: a */
        float f7344a;

        /* renamed from: b */
        int f7345b;

        /* renamed from: c */
        int f7346c;

        /* renamed from: d */
        double f7347d;

        /* renamed from: e */
        float f7348e;

        b() {
        }

        /* renamed from: a */
        static JSONObject m12001a(b bVar) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_SIZE, bVar.f7344a);
                jSONObject.put("letterSpacing", bVar.f7345b);
                jSONObject.put("lineHeight", bVar.f7347d);
                jSONObject.put("maxWidth", bVar.f7348e);
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_WEIGHT, bVar.f7346c);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            return jSONObject;
        }
    }

    /* compiled from: ComputeRuler.java */
    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.c.a$a */
    static class a implements Cloneable {

        /* renamed from: a */
        float f7341a;

        /* renamed from: b */
        boolean f7342b;

        /* renamed from: c */
        float f7343c;

        a() {
        }

        public Object clone() {
            try {
                return (a) super.clone();
            } catch (CloneNotSupportedException e2) {
                e2.printStackTrace();
                return null;
            }
        }
    }
}
