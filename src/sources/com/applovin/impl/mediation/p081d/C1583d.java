package com.applovin.impl.mediation.p081d;

import android.net.Uri;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.mediation.p077b.C1566f;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.network.C1782h;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapterError;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.d.d */
/* loaded from: classes.dex */
public class C1583d extends AbstractRunnableC1729d {
    private final C1566f ami;
    private final String awv;
    private final String aww;
    private final Map<String, String> awx;
    private final Map<String, String> awy;
    private final MaxError awz;

    public C1583d(String str, Map<String, String> map, MaxError maxError, C1566f c1566f, C1760n c1760n, boolean z) {
        super("TaskFireMediationPostbacks", c1760n);
        this.awv = str;
        this.aww = str + "_urls";
        this.awx = AbstractC1812u.m9913a(map, c1760n);
        this.awz = maxError != null ? maxError : new MaxErrorImpl(-1);
        this.ami = c1566f;
        HashMap hashMap = new HashMap(7);
        hashMap.put("AppLovin-Event-Type", str);
        if (z) {
            hashMap.put("AppLovin-Ad-Network-Name", c1566f.m7484yA());
        }
        if (c1566f instanceof AbstractC1561a) {
            AbstractC1561a abstractC1561a = (AbstractC1561a) c1566f;
            hashMap.put("AppLovin-Ad-Unit-Id", abstractC1561a.getAdUnitId());
            hashMap.put("AppLovin-Ad-Format", abstractC1561a.getFormat().getLabel());
            if (z) {
                hashMap.put("AppLovin-Third-Party-Ad-Placement-ID", abstractC1561a.getThirdPartyAdPlacementId());
            }
        }
        if (maxError != null) {
            hashMap.put("AppLovin-Error-Code", String.valueOf(maxError.getCode()));
            hashMap.put("AppLovin-Error-Message", maxError.getMessage());
        }
        this.awy = hashMap;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<String> m7478bZ = this.ami.m7478bZ(this.aww);
        Map<String, String> m7664zG = m7664zG();
        Iterator<String> it = m7478bZ.iterator();
        while (it.hasNext()) {
            Uri parse = Uri.parse(m7662c(m7663c(it.next(), this.awx), this.awz));
            Uri.Builder clearQuery = parse.buildUpon().clearQuery();
            HashMap hashMap = new HashMap(m7664zG.size());
            for (String str : parse.getQueryParameterNames()) {
                String queryParameter = parse.getQueryParameter(str);
                if (m7664zG.containsKey(queryParameter)) {
                    hashMap.put(str, this.ami.m7479ca(m7664zG.get(queryParameter)));
                } else {
                    clearQuery.appendQueryParameter(str, queryParameter);
                }
            }
            m7661b(clearQuery.build().toString(), hashMap);
        }
    }

    /* renamed from: b */
    private void m7661b(String str, Map<String, Object> map) {
        getSdk().m9158Cu().m9333a(C1782h.m9338ID().m9375dd(str).m9374dc("POST").m9378o(this.awy).m9368aV(false).m9379p(map).m9369aW(((Boolean) this.sdk.m9165a(C1708a.aKg)).booleanValue()).m9367IF());
    }

    /* renamed from: zG */
    private Map<String, String> m7664zG() {
        try {
            return JsonUtils.toStringMap(new JSONObject((String) this.sdk.m9165a(C1708a.aJm)));
        } catch (JSONException unused) {
            return Collections.EMPTY_MAP;
        }
    }

    /* renamed from: c */
    private String m7663c(String str, Map<String, String> map) {
        for (String str2 : map.keySet()) {
            str = str.replace(str2, StringUtils.emptyIfNull(map.get(str2)));
        }
        return str;
    }

    /* renamed from: c */
    private String m7662c(String str, MaxError maxError) {
        int i2;
        String str2;
        if (maxError instanceof MaxAdapterError) {
            MaxAdapterError maxAdapterError = (MaxAdapterError) maxError;
            i2 = maxAdapterError.getMediatedNetworkErrorCode();
            str2 = maxAdapterError.getMediatedNetworkErrorMessage();
        } else {
            i2 = 0;
            str2 = "";
        }
        return str.replace("{ERROR_CODE}", String.valueOf(maxError.getCode())).replace("{ERROR_MESSAGE}", StringUtils.encodeUriString(maxError.getMessage())).replace("{THIRD_PARTY_SDK_ERROR_CODE}", String.valueOf(i2)).replace("{THIRD_PARTY_SDK_ERROR_MESSAGE}", StringUtils.encodeUriString(str2));
    }
}
