package com.adcolony.sdk;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.adcolony.sdk.n0 */
/* loaded from: classes.dex */
class C0687n0 {

    /* renamed from: a */
    private final int f655a;

    /* renamed from: b */
    private final List<a> f656b = new ArrayList();

    /* renamed from: com.adcolony.sdk.n0$a */
    static class a {

        /* renamed from: a */
        private final String f657a;

        /* renamed from: b */
        private final String f658b;

        /* renamed from: c */
        private final int f659c;

        /* renamed from: d */
        private final String[] f660d;

        /* renamed from: e */
        private final String[] f661e;

        /* renamed from: f */
        private final List<b> f662f = new ArrayList();

        /* renamed from: g */
        private final List<c> f663g = new ArrayList();

        /* renamed from: h */
        private final d f664h;

        /* renamed from: i */
        private final Map<String, String> f665i;

        a(C0670f1 c0670f1) throws JSONException {
            this.f657a = c0670f1.m480e("stream");
            this.f658b = c0670f1.m480e("table_name");
            this.f659c = c0670f1.m459a("max_rows", 10000);
            C0667e1 m489l = c0670f1.m489l("event_types");
            this.f660d = m489l != null ? C0660c0.m322a(m489l) : new String[0];
            C0667e1 m489l2 = c0670f1.m489l("request_types");
            this.f661e = m489l2 != null ? C0660c0.m322a(m489l2) : new String[0];
            for (C0670f1 c0670f12 : C0660c0.m330b(c0670f1.m476c("columns"))) {
                this.f662f.add(new b(c0670f12));
            }
            for (C0670f1 c0670f13 : C0660c0.m330b(c0670f1.m476c("indexes"))) {
                this.f663g.add(new c(c0670f13, this.f658b));
            }
            C0670f1 m491n = c0670f1.m491n("ttl");
            this.f664h = m491n != null ? new d(m491n) : null;
            this.f665i = c0670f1.m490m("queries").m482f();
        }

        /* renamed from: c */
        int m729c() {
            return this.f659c;
        }

        /* renamed from: d */
        String m730d() {
            return this.f657a;
        }

        /* renamed from: e */
        Map<String, String> m731e() {
            return this.f665i;
        }

        /* renamed from: f */
        String m732f() {
            return this.f658b;
        }

        /* renamed from: g */
        d m733g() {
            return this.f664h;
        }

        /* renamed from: a */
        List<b> m727a() {
            return this.f662f;
        }

        /* renamed from: b */
        List<c> m728b() {
            return this.f663g;
        }
    }

    /* renamed from: com.adcolony.sdk.n0$b */
    static class b {

        /* renamed from: a */
        private final String f666a;

        /* renamed from: b */
        private final String f667b;

        /* renamed from: c */
        private final Object f668c;

        b(C0670f1 c0670f1) throws JSONException {
            this.f666a = c0670f1.m480e("name");
            this.f667b = c0670f1.m480e("type");
            this.f668c = c0670f1.m492o("default");
        }

        /* renamed from: a */
        Object m734a() {
            return this.f668c;
        }

        /* renamed from: b */
        String m735b() {
            return this.f666a;
        }

        /* renamed from: c */
        String m736c() {
            return this.f667b;
        }
    }

    /* renamed from: com.adcolony.sdk.n0$c */
    static class c {

        /* renamed from: a */
        private final String f669a;

        /* renamed from: b */
        private final String[] f670b;

        c(C0670f1 c0670f1, String str) throws JSONException {
            this.f669a = str + "_" + c0670f1.m480e("name");
            this.f670b = C0660c0.m322a(c0670f1.m476c("columns"));
        }

        /* renamed from: a */
        String[] m737a() {
            return this.f670b;
        }

        /* renamed from: b */
        String m738b() {
            return this.f669a;
        }
    }

    /* renamed from: com.adcolony.sdk.n0$d */
    static class d {

        /* renamed from: a */
        private final long f671a;

        /* renamed from: b */
        private final String f672b;

        d(C0670f1 c0670f1) throws JSONException {
            this.f671a = c0670f1.m479d("seconds");
            this.f672b = c0670f1.m480e("column");
        }

        /* renamed from: a */
        String m739a() {
            return this.f672b;
        }

        /* renamed from: b */
        long m740b() {
            return this.f671a;
        }
    }

    C0687n0(C0670f1 c0670f1) throws JSONException {
        this.f655a = c0670f1.m470b("version");
        for (C0670f1 c0670f12 : C0660c0.m330b(c0670f1.m476c(IjkMediaMeta.IJKM_KEY_STREAMS))) {
            this.f656b.add(new a(c0670f12));
        }
    }

    /* renamed from: a */
    static C0687n0 m721a(C0670f1 c0670f1) {
        try {
            return new C0687n0(c0670f1);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: b */
    int m724b() {
        return this.f655a;
    }

    /* renamed from: a */
    List<a> m723a() {
        return this.f656b;
    }

    /* renamed from: a */
    a m722a(String str) {
        if (str.isEmpty()) {
            return null;
        }
        for (a aVar : this.f656b) {
            for (String str2 : aVar.f660d) {
                if (str.equals(str2)) {
                    return aVar;
                }
            }
            for (String str3 : aVar.f661e) {
                if (str.equals(str3)) {
                    return aVar;
                }
            }
        }
        return null;
    }
}
