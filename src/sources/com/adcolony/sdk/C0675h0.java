package com.adcolony.sdk;

import com.adcolony.sdk.C0666e0;
import org.json.JSONException;

/* renamed from: com.adcolony.sdk.h0 */
/* loaded from: classes.dex */
class C0675h0 {

    /* renamed from: a */
    private String f509a;

    /* renamed from: b */
    private C0670f1 f510b;

    C0675h0(C0670f1 c0670f1) {
        if (c0670f1 == null) {
            try {
                c0670f1 = new C0670f1();
            } catch (JSONException e2) {
                new C0666e0.a().m427a("JSON Error in ADCMessage constructor: ").m427a(e2.toString()).m428a(C0666e0.f464i);
                return;
            }
        }
        this.f510b = c0670f1;
        this.f509a = c0670f1.m480e("m_type");
    }

    /* renamed from: a */
    C0675h0 m538a(C0670f1 c0670f1) {
        try {
            C0675h0 c0675h0 = new C0675h0("reply", this.f510b.m470b("m_origin"), c0670f1);
            c0675h0.f510b.m472b("m_id", this.f510b.m470b("m_id"));
            return c0675h0;
        } catch (JSONException e2) {
            new C0666e0.a().m427a("JSON error in ADCMessage's createReply(): ").m427a(e2.toString()).m428a(C0666e0.f464i);
            return new C0675h0("JSONException", 0);
        }
    }

    /* renamed from: b */
    void m540b(C0670f1 c0670f1) {
        if (c0670f1 == null) {
            c0670f1 = new C0670f1();
        }
        this.f510b = c0670f1;
    }

    /* renamed from: c */
    void m541c() {
        C0653a.m157a(this.f509a, this.f510b);
    }

    /* renamed from: b */
    String m539b() {
        return this.f509a;
    }

    /* renamed from: a */
    C0670f1 m537a() {
        return this.f510b;
    }

    C0675h0(String str, int i2) {
        try {
            this.f509a = str;
            C0670f1 c0670f1 = new C0670f1();
            this.f510b = c0670f1;
            c0670f1.m472b("m_target", i2);
        } catch (JSONException e2) {
            new C0666e0.a().m427a("JSON Error in ADCMessage constructor: ").m427a(e2.toString()).m428a(C0666e0.f464i);
        }
    }

    C0675h0(String str, int i2, C0670f1 c0670f1) {
        try {
            this.f509a = str;
            c0670f1 = c0670f1 == null ? new C0670f1() : c0670f1;
            this.f510b = c0670f1;
            c0670f1.m472b("m_target", i2);
        } catch (JSONException e2) {
            new C0666e0.a().m427a("JSON Error in ADCMessage constructor: ").m427a(e2.toString()).m428a(C0666e0.f464i);
        }
    }
}
