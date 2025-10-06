package com.iab.omid.library.applovin.adsession;

import com.iab.omid.library.applovin.utils.C6573c;
import com.iab.omid.library.applovin.utils.C6577g;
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
        C6577g.m19379a(str, "VendorKey is null or empty");
        C6577g.m19377a(url, "ResourceURL is null");
        C6577g.m19379a(str2, "VerificationParameters is null or empty");
        return new VerificationScriptResource(str, url, str2);
    }

    public static VerificationScriptResource createVerificationScriptResourceWithoutParameters(URL url) {
        C6577g.m19377a(url, "ResourceURL is null");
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
        C6573c.m19354a(jSONObject, "vendorKey", this.vendorKey);
        C6573c.m19354a(jSONObject, "resourceUrl", this.resourceUrl.toString());
        C6573c.m19354a(jSONObject, "verificationParameters", this.verificationParameters);
        return jSONObject;
    }
}
