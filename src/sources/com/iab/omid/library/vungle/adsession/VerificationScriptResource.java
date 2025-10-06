package com.iab.omid.library.vungle.adsession;

import com.iab.omid.library.vungle.utils.C6811c;
import com.iab.omid.library.vungle.utils.C6815g;
import java.net.URL;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class VerificationScriptResource {
    private final URL resourceUrl;
    private final String vendorKey;
    private final String verificationParameters;

    private VerificationScriptResource(String str, URL url, String str2) {
        this.vendorKey = str;
        this.resourceUrl = url;
        this.verificationParameters = str2;
    }

    public static VerificationScriptResource createVerificationScriptResourceWithParameters(String str, URL url, String str2) {
        C6815g.m20433a(str, "VendorKey is null or empty");
        C6815g.m20431a(url, "ResourceURL is null");
        C6815g.m20433a(str2, "VerificationParameters is null or empty");
        return new VerificationScriptResource(str, url, str2);
    }

    public static VerificationScriptResource createVerificationScriptResourceWithoutParameters(URL url) {
        C6815g.m20431a(url, "ResourceURL is null");
        return new VerificationScriptResource(null, url, null);
    }

    public URL getResourceUrl() {
        return this.resourceUrl;
    }

    public String getVendorKey() {
        return this.vendorKey;
    }

    public String getVerificationParameters() {
        return this.verificationParameters;
    }

    public JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        C6811c.m20408a(jSONObject, "vendorKey", this.vendorKey);
        C6811c.m20408a(jSONObject, "resourceUrl", this.resourceUrl.toString());
        C6811c.m20408a(jSONObject, "verificationParameters", this.verificationParameters);
        return jSONObject;
    }
}
