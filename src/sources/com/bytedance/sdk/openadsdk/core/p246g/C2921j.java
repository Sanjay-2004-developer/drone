package com.bytedance.sdk.openadsdk.core.p246g;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ViewabilityVendor.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.j */
/* loaded from: classes2.dex */
public class C2921j {

    /* renamed from: a */
    private final String f11149a;

    /* renamed from: b */
    private final URL f11150b;

    /* renamed from: c */
    private final String f11151c;

    /* renamed from: d */
    private final String f11152d;

    private C2921j(String str, String str2, String str3, String str4) throws MalformedURLException {
        this.f11149a = str2;
        this.f11150b = new URL(str);
        this.f11151c = str3;
        this.f11152d = str4;
    }

    /* renamed from: a */
    public String m15890a() {
        return this.f11149a;
    }

    /* renamed from: b */
    public String m15891b() {
        return this.f11151c;
    }

    /* renamed from: c */
    public URL m15892c() {
        return this.f11150b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2921j)) {
            return false;
        }
        C2921j c2921j = (C2921j) obj;
        if (m15889a(this.f11149a, c2921j.f11149a) && m15889a(this.f11150b, c2921j.f11150b) && m15889a(this.f11151c, c2921j.f11151c)) {
            return m15889a(this.f11152d, c2921j.f11152d);
        }
        return false;
    }

    public int hashCode() {
        String str = this.f11149a;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f11150b.hashCode()) * 31;
        String str2 = this.f11151c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f11152d;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    /* renamed from: a */
    private boolean m15889a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* renamed from: d */
    public JSONObject m15893d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apiFramework", CampaignEx.KEY_OMID);
            jSONObject.put("javascriptResourceUrl", this.f11150b.toString());
            if (!TextUtils.isEmpty(this.f11149a)) {
                jSONObject.put("vendorKey", this.f11149a);
            }
            if (!TextUtils.isEmpty(this.f11151c)) {
                jSONObject.put("verificationParameters", this.f11151c);
            }
            if (!TextUtils.isEmpty(this.f11152d)) {
                jSONObject.put("verificationNotExecuted", this.f11152d);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static C2921j m15886a(String str, String str2, String str3, String str4, String str5) {
        if (CampaignEx.KEY_OMID.equalsIgnoreCase(str) && !TextUtils.isEmpty(str2)) {
            try {
                return new C2921j(str2, str3, str4, str5);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static C2921j m15887a(JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("apiFramework");
            String optString2 = jSONObject.optString("javascriptResourceUrl");
            if (CampaignEx.KEY_OMID.equalsIgnoreCase(optString) && !TextUtils.isEmpty(optString2)) {
                return new C2921j(optString2, jSONObject.optString("vendorKey"), jSONObject.optString("verificationParameters"), jSONObject.optString("verificationNotExecuted"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: a */
    public static Set<C2921j> m15888a(JSONArray jSONArray) {
        HashSet hashSet = new HashSet();
        if (jSONArray == null) {
            return hashSet;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                hashSet.add(m15887a(jSONArray.getJSONObject(i2)));
            } catch (Throwable unused) {
            }
        }
        return hashSet;
    }
}
