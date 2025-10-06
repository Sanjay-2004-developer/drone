package com.iab.omid.library.bytedance2.adsession;

import com.iab.omid.library.bytedance2.utils.C6673c;
import com.iab.omid.library.bytedance2.utils.C6677g;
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
        C6677g.m19728a(str, "VendorKey is null or empty");
        C6677g.m19726a(url, "ResourceURL is null");
        C6677g.m19728a(str2, "VerificationParameters is null or empty");
        return new VerificationScriptResource(str, url, str2);
    }

    public static VerificationScriptResource createVerificationScriptResourceWithoutParameters(URL url) {
        C6677g.m19726a(url, "ResourceURL is null");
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
        C6673c.m19703a(jSONObject, "vendorKey", this.vendorKey);
        C6673c.m19703a(jSONObject, "resourceUrl", this.resourceUrl.toString());
        C6673c.m19703a(jSONObject, "verificationParameters", this.verificationParameters);
        return jSONObject;
    }
}
