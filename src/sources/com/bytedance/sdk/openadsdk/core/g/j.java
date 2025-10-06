package com.bytedance.sdk.openadsdk.core.g;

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
/* loaded from: classes2.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private final String f6193a;

    /* renamed from: b, reason: collision with root package name */
    private final URL f6194b;

    /* renamed from: c, reason: collision with root package name */
    private final String f6195c;

    /* renamed from: d, reason: collision with root package name */
    private final String f6196d;

    private j(String str, String str2, String str3, String str4) throws MalformedURLException {
        this.f6193a = str2;
        this.f6194b = new URL(str);
        this.f6195c = str3;
        this.f6196d = str4;
    }

    public String a() {
        return this.f6193a;
    }

    public String b() {
        return this.f6195c;
    }

    public URL c() {
        return this.f6194b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (a(this.f6193a, jVar.f6193a) && a(this.f6194b, jVar.f6194b) && a(this.f6195c, jVar.f6195c)) {
            return a(this.f6196d, jVar.f6196d);
        }
        return false;
    }

    public int hashCode() {
        String str = this.f6193a;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f6194b.hashCode()) * 31;
        String str2 = this.f6195c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f6196d;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    private boolean a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public JSONObject d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apiFramework", CampaignEx.KEY_OMID);
            jSONObject.put("javascriptResourceUrl", this.f6194b.toString());
            if (!TextUtils.isEmpty(this.f6193a)) {
                jSONObject.put("vendorKey", this.f6193a);
            }
            if (!TextUtils.isEmpty(this.f6195c)) {
                jSONObject.put("verificationParameters", this.f6195c);
            }
            if (!TextUtils.isEmpty(this.f6196d)) {
                jSONObject.put("verificationNotExecuted", this.f6196d);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static j a(String str, String str2, String str3, String str4, String str5) {
        if (CampaignEx.KEY_OMID.equalsIgnoreCase(str) && !TextUtils.isEmpty(str2)) {
            try {
                return new j(str2, str3, str4, str5);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static j a(JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("apiFramework");
            String optString2 = jSONObject.optString("javascriptResourceUrl");
            if (CampaignEx.KEY_OMID.equalsIgnoreCase(optString) && !TextUtils.isEmpty(optString2)) {
                return new j(optString2, jSONObject.optString("vendorKey"), jSONObject.optString("verificationParameters"), jSONObject.optString("verificationNotExecuted"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static Set<j> a(JSONArray jSONArray) {
        HashSet hashSet = new HashSet();
        if (jSONArray == null) {
            return hashSet;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                hashSet.add(a(jSONArray.getJSONObject(i2)));
            } catch (Throwable unused) {
            }
        }
        return hashSet;
    }
}
