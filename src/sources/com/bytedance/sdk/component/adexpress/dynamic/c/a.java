package com.bytedance.sdk.component.adexpress.dynamic.c;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.b.m;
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
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public Map<String, c> f2710a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public Map<String, c> f2711b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public Map<String, c> f2712c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private double f2713d = Math.random();

    /* renamed from: e, reason: collision with root package name */
    private double f2714e;

    /* renamed from: f, reason: collision with root package name */
    private int f2715f;

    /* renamed from: g, reason: collision with root package name */
    private double f2716g;

    /* renamed from: h, reason: collision with root package name */
    private String f2717h;

    /* renamed from: i, reason: collision with root package name */
    private m f2718i;

    public a(double d2, int i2, double d3, String str, m mVar) {
        this.f2714e = d2;
        this.f2715f = i2;
        this.f2716g = d3;
        this.f2717h = str;
        this.f2718i = mVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.adexpress.dynamic.c.a.c a(com.bytedance.sdk.component.adexpress.dynamic.b.h r13, float r14, float r15) {
        /*
            r12 = this;
            com.bytedance.sdk.component.adexpress.dynamic.b.e r0 = r13.j()
            java.lang.String r0 = r0.c()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            if (r0 == 0) goto L23
            com.bytedance.sdk.component.adexpress.dynamic.b.e r0 = r13.j()
            com.bytedance.sdk.component.adexpress.dynamic.b.f r0 = r0.e()
            java.lang.String r0 = r0.ae()
            if (r0 != 0) goto L23
            com.bytedance.sdk.component.adexpress.dynamic.c.a$c r13 = new com.bytedance.sdk.component.adexpress.dynamic.c.a$c
            r13.<init>(r1, r1)
            return r13
        L23:
            com.bytedance.sdk.component.adexpress.dynamic.b.e r0 = r13.j()
            java.lang.String r0 = r0.b()
            java.lang.String r2 = "creative-playable-bait"
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 == 0) goto L39
            com.bytedance.sdk.component.adexpress.dynamic.c.a$c r13 = new com.bytedance.sdk.component.adexpress.dynamic.c.a$c
            r13.<init>(r1, r1)
            return r13
        L39:
            float r0 = r13.h()
            float r1 = r13.i()
            com.bytedance.sdk.component.adexpress.dynamic.b.e r2 = r13.j()
            com.bytedance.sdk.component.adexpress.dynamic.b.f r2 = r2.e()
            java.lang.String r3 = r2.A()
            java.lang.String r2 = r2.z()
            int r4 = r13.m()
            float r4 = (float) r4
            int r5 = r13.n()
            float r5 = (float) r5
            float r6 = r13.o()
            float r7 = r13.p()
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
            com.bytedance.sdk.component.adexpress.dynamic.c.a$c r13 = r12.b(r13, r0, r1)
            float r13 = r13.f2728b
        L83:
            float r1 = r13 + r7
            goto Lb7
        L86:
            boolean r9 = android.text.TextUtils.equals(r3, r11)
            if (r9 == 0) goto L9f
            float r14 = r14 - r6
            float r0 = r15 - r7
            com.bytedance.sdk.component.adexpress.dynamic.c.a$c r13 = r12.b(r13, r14, r0)
            float r14 = r13.f2727a
            float r14 = r14 + r6
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto Lb7
            float r13 = r13.f2728b
            goto L83
        L9f:
            boolean r3 = android.text.TextUtils.equals(r3, r10)
            if (r3 == 0) goto Lb6
            boolean r0 = android.text.TextUtils.equals(r2, r11)
            if (r0 == 0) goto Lb7
            float r0 = r14 - r6
            float r1 = r15 - r7
            com.bytedance.sdk.component.adexpress.dynamic.c.a$c r13 = r12.b(r13, r0, r1)
            float r13 = r13.f2728b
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
            r13.f2727a = r14
            r13.f2728b = r15
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.c.a.a(com.bytedance.sdk.component.adexpress.dynamic.b.h, float, float):com.bytedance.sdk.component.adexpress.dynamic.c.a$c");
    }

    public c b(com.bytedance.sdk.component.adexpress.dynamic.b.h hVar, float f2, float f3) {
        c cVar = new c();
        if (hVar.j().e() == null) {
            return cVar;
        }
        c e2 = e(hVar, f2, f3);
        float f4 = e2.f2727a;
        float f5 = e2.f2728b;
        cVar.f2727a = Math.min(f4, f2);
        cVar.f2728b = Math.min(f5, f3);
        return cVar;
    }

    private c e(com.bytedance.sdk.component.adexpress.dynamic.b.h hVar, float f2, float f3) {
        String str = hVar.c() + "_" + f2 + "_" + f3;
        if (this.f2712c.containsKey(str)) {
            return this.f2712c.get(str);
        }
        c f4 = f(hVar, f2, f3);
        this.f2712c.put(str, f4);
        return f4;
    }

    private c f(com.bytedance.sdk.component.adexpress.dynamic.b.h hVar, float f2, float f3) {
        new c();
        com.bytedance.sdk.component.adexpress.dynamic.b.f e2 = hVar.j().e();
        hVar.j().c();
        e2.V();
        float r2 = e2.r();
        int U = e2.U();
        double T = e2.T();
        int W = e2.W();
        boolean N = e2.N();
        boolean X = e2.X();
        int O = e2.O();
        b bVar = new b();
        bVar.f2722a = r2;
        bVar.f2723b = U;
        bVar.f2724c = W;
        bVar.f2725d = T;
        bVar.f2726e = f2;
        return a(hVar.j().c(), bVar, N, X, O, hVar);
    }

    private c a(String str, b bVar, boolean z, boolean z2, int i2, com.bytedance.sdk.component.adexpress.dynamic.b.h hVar) {
        return j.a(str, hVar.j().b(), b.a(bVar).toString(), z, z2, i2, hVar, this.f2714e, this.f2715f, this.f2716g, this.f2717h, this.f2718i);
    }

    public c c(com.bytedance.sdk.component.adexpress.dynamic.b.h hVar, float f2, float f3) {
        if (hVar == null) {
            return null;
        }
        c a2 = a(hVar);
        if (a2 != null && (a2.f2727a != 0.0f || a2.f2728b != 0.0f)) {
            return a2;
        }
        c d2 = d(hVar, f2, f3);
        a(hVar, d2);
        return d2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.adexpress.dynamic.c.a.c d(com.bytedance.sdk.component.adexpress.dynamic.b.h r21, float r22, float r23) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.c.a.d(com.bytedance.sdk.component.adexpress.dynamic.b.h, float, float):com.bytedance.sdk.component.adexpress.dynamic.c.a$c");
    }

    private void a(List<List<com.bytedance.sdk.component.adexpress.dynamic.b.h>> list, float f2, float f3) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.b.h>> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (a(it.next(), false)) {
                z = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list2 : list) {
            C0109a c0109a = new C0109a();
            boolean a2 = a(list2, !z);
            c0109a.f2719a = a2 ? 1.0f : b(list2, f2, f3).f2728b;
            c0109a.f2720b = !a2;
            arrayList.add(c0109a);
        }
        List<C0109a> a3 = i.a(f3, arrayList);
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (((C0109a) arrayList.get(i2)).f2719a != a3.get(i2).f2719a) {
                List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list3 = list.get(i2);
                c(list3);
                b(list3, f2, a3.get(i2).f2719a);
            }
        }
    }

    private boolean b(List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list) {
        boolean z;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.b.h>> q2;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.b.h> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (TextUtils.equals(it.next().j().e().A(), "flex")) {
                z = true;
                break;
            }
        }
        if (z) {
            return true;
        }
        while (true) {
            boolean z2 = false;
            for (com.bytedance.sdk.component.adexpress.dynamic.b.h hVar : list) {
                if (TextUtils.equals(hVar.j().e().A(), DebugKt.DEBUG_PROPERTY_VALUE_AUTO) && (q2 = hVar.q()) != null) {
                    int i2 = 0;
                    for (List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list2 : q2) {
                        i2++;
                        if (!b(list2)) {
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

    private c b(List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list, float f2, float f3) {
        c a2 = a(list);
        if (a2 != null && (a2.f2727a != 0.0f || a2.f2728b != 0.0f)) {
            return a2;
        }
        c c2 = c(list, f2, f3);
        a(list, c2);
        return c2;
    }

    private c c(List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list, float f2, float f3) {
        float f4;
        d(list);
        c cVar = new c();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.bytedance.sdk.component.adexpress.dynamic.b.h hVar : list) {
            com.bytedance.sdk.component.adexpress.dynamic.b.f e2 = hVar.j().e();
            if (e2.Y() == 1 || e2.Y() == 2) {
                arrayList.add(hVar);
            }
            if (e2.Y() != 1 && e2.Y() != 2) {
                arrayList2.add(hVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c((com.bytedance.sdk.component.adexpress.dynamic.b.h) it.next(), f2, f3);
        }
        if (arrayList2.size() <= 0) {
            return cVar;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.b.h> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Float.valueOf(c(it2.next(), f2, f3).f2727a));
        }
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList2.size()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.b.h hVar2 = arrayList2.get(i2);
            String A = hVar2.j().e().A();
            float h2 = hVar2.h();
            boolean equals = TextUtils.equals(A, "flex");
            if (TextUtils.equals(A, DebugKt.DEBUG_PROPERTY_VALUE_AUTO)) {
                List<List<com.bytedance.sdk.component.adexpress.dynamic.b.h>> q2 = hVar2.q();
                if (q2 != null && q2.size() > 0) {
                    Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.b.h>> it3 = q2.iterator();
                    while (it3.hasNext()) {
                        if (b(it3.next())) {
                            equals = true;
                            break;
                        }
                    }
                }
                equals = false;
            }
            C0109a c0109a = new C0109a();
            if (!equals) {
                h2 = ((Float) arrayList3.get(i2)).floatValue();
            }
            c0109a.f2719a = h2;
            c0109a.f2720b = !equals;
            if (equals) {
                f4 = ((Float) arrayList3.get(i2)).floatValue();
            }
            c0109a.f2721c = f4;
            arrayList4.add(c0109a);
            i2++;
        }
        a(arrayList4, f2, arrayList2);
        List<C0109a> a2 = i.a(f2, arrayList4);
        float f5 = 0.0f;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            f5 += a2.get(i3).f2719a;
            if (((Float) arrayList3.get(i3)).floatValue() != a2.get(i3).f2719a) {
                d(arrayList2.get(i3));
            }
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.b.h> it4 = arrayList2.iterator();
        int i4 = 0;
        boolean z = false;
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            i4++;
            if (!b(it4.next())) {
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
            com.bytedance.sdk.component.adexpress.dynamic.b.h hVar3 = arrayList2.get(i5);
            c c2 = c(hVar3, a2.get(i5).f2719a, f3);
            if (!b(hVar3)) {
                f4 = Math.max(f4, c2.f2728b);
            }
            arrayList5.add(c2);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            arrayList6.add(Float.valueOf(((c) it5.next()).f2728b));
        }
        if (!z) {
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                com.bytedance.sdk.component.adexpress.dynamic.b.h hVar4 = arrayList2.get(i6);
                if (b(hVar4) && ((Float) arrayList6.get(i6)).floatValue() != f4) {
                    d(hVar4);
                    c(hVar4, a2.get(i6).f2719a, f4);
                }
            }
        }
        cVar.f2727a = f5;
        cVar.f2728b = f4;
        return cVar;
    }

    private boolean b(com.bytedance.sdk.component.adexpress.dynamic.b.h hVar) {
        if (hVar == null) {
            return false;
        }
        if (TextUtils.equals(hVar.j().e().z(), "flex")) {
            return true;
        }
        return c(hVar);
    }

    private boolean c(com.bytedance.sdk.component.adexpress.dynamic.b.h hVar) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.b.h>> q2;
        if (!hVar.r() && TextUtils.equals(hVar.j().e().z(), DebugKt.DEBUG_PROPERTY_VALUE_AUTO) && (q2 = hVar.q()) != null && q2.size() > 0) {
            if (q2.size() == 1) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.b.h> it = q2.get(0).iterator();
                while (it.hasNext()) {
                    if (!b(it.next())) {
                        return false;
                    }
                }
                return true;
            }
            Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.b.h>> it2 = q2.iterator();
            while (it2.hasNext()) {
                if (a(it2.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean a(List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list, boolean z) {
        boolean z2;
        for (com.bytedance.sdk.component.adexpress.dynamic.b.h hVar : list) {
            com.bytedance.sdk.component.adexpress.dynamic.b.f e2 = hVar.j().e();
            String z3 = e2.z();
            if (TextUtils.equals(z3, "flex") || (z && ((TextUtils.equals(e2.A(), "flex") && TextUtils.equals(e2.z(), "scale") && com.bytedance.sdk.component.adexpress.dynamic.b.e.f2664a.get(hVar.j().b()).intValue() == 7) || TextUtils.equals(z3, "flex")))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        if (z2) {
            return true;
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.b.h> it = list.iterator();
        while (it.hasNext()) {
            if (c(it.next())) {
                return true;
            }
        }
        return false;
    }

    private void a(List<C0109a> list, float f2, List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list2) {
        float f3 = 0.0f;
        for (C0109a c0109a : list) {
            if (c0109a.f2720b) {
                f3 += c0109a.f2719a;
            }
        }
        if (f3 > f2) {
            int i2 = 0;
            for (int i3 = 0; i3 < list2.size(); i3++) {
                if (list.get(i3).f2720b && list2.get(i3).t()) {
                    i2++;
                }
            }
            if (i2 > 0) {
                float ceil = (float) (Math.ceil(((f3 - f2) / i2) * 1000.0f) / 1000.0d);
                for (int i4 = 0; i4 < list2.size(); i4++) {
                    C0109a c0109a2 = list.get(i4);
                    if (c0109a2.f2720b && list2.get(i4).t()) {
                        c0109a2.f2719a -= ceil;
                    }
                }
            }
        }
    }

    public void a() {
        this.f2712c.clear();
        this.f2710a.clear();
        this.f2711b.clear();
    }

    public c a(com.bytedance.sdk.component.adexpress.dynamic.b.h hVar) {
        return this.f2710a.get(e(hVar));
    }

    public c a(List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list) {
        return this.f2711b.get(d(list));
    }

    private void d(com.bytedance.sdk.component.adexpress.dynamic.b.h hVar) {
        this.f2710a.remove(e(hVar));
        List<List<com.bytedance.sdk.component.adexpress.dynamic.b.h>> q2 = hVar.q();
        if (q2 == null || q2.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.b.h>> it = q2.iterator();
        while (it.hasNext()) {
            c(it.next());
        }
    }

    private void c(List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f2711b.remove(d(list));
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.b.h> it = list.iterator();
        while (it.hasNext()) {
            d(it.next());
        }
    }

    private String e(com.bytedance.sdk.component.adexpress.dynamic.b.h hVar) {
        return hVar.c();
    }

    private String d(List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            String c2 = list.get(i2).c();
            if (i2 < list.size() - 1) {
                sb.append(c2);
                sb.append("-");
            } else {
                sb.append(c2);
            }
        }
        return sb.toString();
    }

    private void a(com.bytedance.sdk.component.adexpress.dynamic.b.h hVar, c cVar) {
        this.f2710a.put(e(hVar), cVar);
    }

    private void a(List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list, c cVar) {
        this.f2711b.put(d(list), cVar);
    }

    /* compiled from: ComputeRuler.java */
    static class c {

        /* renamed from: a, reason: collision with root package name */
        float f2727a;

        /* renamed from: b, reason: collision with root package name */
        float f2728b;

        public c() {
        }

        public c(float f2, float f3) {
            this.f2727a = f2;
            this.f2728b = f3;
        }

        public String toString() {
            return "UnitSize{width=" + this.f2727a + ", height=" + this.f2728b + AbstractJsonLexerKt.END_OBJ;
        }
    }

    /* compiled from: ComputeRuler.java */
    static class b {

        /* renamed from: a, reason: collision with root package name */
        float f2722a;

        /* renamed from: b, reason: collision with root package name */
        int f2723b;

        /* renamed from: c, reason: collision with root package name */
        int f2724c;

        /* renamed from: d, reason: collision with root package name */
        double f2725d;

        /* renamed from: e, reason: collision with root package name */
        float f2726e;

        b() {
        }

        static JSONObject a(b bVar) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_SIZE, bVar.f2722a);
                jSONObject.put("letterSpacing", bVar.f2723b);
                jSONObject.put("lineHeight", bVar.f2725d);
                jSONObject.put("maxWidth", bVar.f2726e);
                jSONObject.put(TtmlNode.ATTR_TTS_FONT_WEIGHT, bVar.f2724c);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            return jSONObject;
        }
    }

    /* compiled from: ComputeRuler.java */
    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.c.a$a, reason: collision with other inner class name */
    static class C0109a implements Cloneable {

        /* renamed from: a, reason: collision with root package name */
        float f2719a;

        /* renamed from: b, reason: collision with root package name */
        boolean f2720b;

        /* renamed from: c, reason: collision with root package name */
        float f2721c;

        C0109a() {
        }

        public Object clone() {
            try {
                return (C0109a) super.clone();
            } catch (CloneNotSupportedException e2) {
                e2.printStackTrace();
                return null;
            }
        }
    }
}
