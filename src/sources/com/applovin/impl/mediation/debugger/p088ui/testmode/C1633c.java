package com.applovin.impl.mediation.debugger.p088ui.testmode;

import com.applovin.impl.sdk.C1757k;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.utils.C1796e;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.debugger.ui.testmode.c */
/* loaded from: classes.dex */
public class C1633c {
    private List<String> aun;

    /* renamed from: iV */
    private boolean f5605iV;
    private final C1760n sdk;

    public C1633c(C1760n c1760n) {
        this.sdk = c1760n;
        this.f5605iV = ((Boolean) c1760n.m9176b((C1711d<C1711d<Boolean>>) C1711d.aRO, (C1711d<Boolean>) false)).booleanValue() || C1796e.m9639X(C1760n.getApplicationContext()).m9641dy("applovin.sdk.is_test_environment") || AppLovinSdkUtils.isEmulator();
        c1760n.m9179b(C1711d.aRO);
    }

    public boolean isEnabled() {
        return this.f5605iV;
    }

    /* renamed from: xj */
    public boolean m8091xj() {
        List<String> list = this.aun;
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* renamed from: xk */
    public List<String> m8092xk() {
        return this.aun;
    }

    /* renamed from: bT */
    public void m8089bT(String str) {
        if (StringUtils.isValidString(str)) {
            m8088C(Collections.singletonList(str));
        } else {
            m8088C(null);
        }
    }

    /* renamed from: C */
    public void m8088C(List<String> list) {
        if (list == null && this.aun == null) {
            return;
        }
        if (list == null || !list.equals(this.aun)) {
            this.aun = list;
            m8087xm();
        }
    }

    /* renamed from: xl */
    public void m8093xl() {
        this.sdk.m9169a((C1711d<C1711d<Boolean>>) C1711d.aRO, (C1711d<Boolean>) true);
    }

    /* renamed from: f */
    public void m8090f(JSONObject jSONObject) {
        String m9633KR;
        boolean m9442Da;
        if (this.f5605iV) {
            return;
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "test_mode_idfas", new JSONArray());
        if (this.sdk.m9112BV() != null) {
            m9633KR = this.sdk.m9111BU().m9487DM().m9633KR();
            m9442Da = this.sdk.m9111BU().m9501Da();
        } else {
            m9633KR = this.sdk.m9110BS().m9447Di().m9633KR();
            m9442Da = this.sdk.m9110BS().m9442Da();
        }
        this.f5605iV = m9442Da || JsonUtils.containsCaseInsensitiveString(m9633KR, jSONArray);
    }

    /* renamed from: xm */
    private void m8087xm() {
        C1757k m9145Ch = this.sdk.m9145Ch();
        if (this.f5605iV) {
            m9145Ch.m9020H(this.aun);
        } else {
            m9145Ch.m9019G(this.aun);
        }
    }
}
