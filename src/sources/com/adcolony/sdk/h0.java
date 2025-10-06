package com.adcolony.sdk;

import com.adcolony.sdk.e0;
import org.json.JSONException;

/* loaded from: classes.dex */
class h0 {

    /* renamed from: a, reason: collision with root package name */
    private String f411a;

    /* renamed from: b, reason: collision with root package name */
    private f1 f412b;

    h0(f1 f1Var) {
        if (f1Var == null) {
            try {
                f1Var = new f1();
            } catch (JSONException e2) {
                new e0.a().a("JSON Error in ADCMessage constructor: ").a(e2.toString()).a(e0.f366i);
                return;
            }
        }
        this.f412b = f1Var;
        this.f411a = f1Var.e("m_type");
    }

    h0 a(f1 f1Var) {
        try {
            h0 h0Var = new h0("reply", this.f412b.b("m_origin"), f1Var);
            h0Var.f412b.b("m_id", this.f412b.b("m_id"));
            return h0Var;
        } catch (JSONException e2) {
            new e0.a().a("JSON error in ADCMessage's createReply(): ").a(e2.toString()).a(e0.f366i);
            return new h0("JSONException", 0);
        }
    }

    void b(f1 f1Var) {
        if (f1Var == null) {
            f1Var = new f1();
        }
        this.f412b = f1Var;
    }

    void c() {
        a.a(this.f411a, this.f412b);
    }

    String b() {
        return this.f411a;
    }

    f1 a() {
        return this.f412b;
    }

    h0(String str, int i2) {
        try {
            this.f411a = str;
            f1 f1Var = new f1();
            this.f412b = f1Var;
            f1Var.b("m_target", i2);
        } catch (JSONException e2) {
            new e0.a().a("JSON Error in ADCMessage constructor: ").a(e2.toString()).a(e0.f366i);
        }
    }

    h0(String str, int i2, f1 f1Var) {
        try {
            this.f411a = str;
            f1Var = f1Var == null ? new f1() : f1Var;
            this.f412b = f1Var;
            f1Var.b("m_target", i2);
        } catch (JSONException e2) {
            new e0.a().a("JSON Error in ADCMessage constructor: ").a(e2.toString()).a(e0.f366i);
        }
    }
}
