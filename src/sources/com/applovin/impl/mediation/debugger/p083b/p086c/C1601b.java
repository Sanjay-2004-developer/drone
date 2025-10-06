package com.applovin.impl.mediation.debugger.p083b.p086c;

import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.mediation.debugger.p082a.C1590b;
import com.applovin.impl.mediation.p096e.C1637c;
import com.applovin.impl.privacy.p099b.C1658c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxNativeAdAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.debugger.b.c.b */
/* loaded from: classes.dex */
public class C1601b implements AppLovinCommunicatorSubscriber, Comparable<C1601b> {
    private final a aoU;
    private int aoV;
    private final boolean aoW;
    private final boolean aoX;
    private final boolean aoY;
    private final boolean aoZ;
    private final boolean aov;
    private final String aow;
    private final boolean apa;
    private final boolean apb;
    private final boolean apc;
    private final boolean apd;
    private final boolean ape;
    private final boolean apf;
    private final boolean apg;
    private final String aph;
    private String api;
    private final String apj;
    private final String apk;
    private final String apl;
    private final String apm;
    private final int apn;
    private final List<MaxAdFormat> apo;
    private final List<C1602c> app;
    private final List<C1600a> apq;
    private final List<String> apr;
    private final List<String> aps;
    private final Map<MaxAdFormat, String> apt;
    private final boolean apu;
    private final C1658c apv;
    private final String apw;
    private final Map<MaxAdFormat, C1590b> apx;
    private final String name;
    private final C1760n sdk;

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "MediatedNetwork";
    }

    /* renamed from: com.applovin.impl.mediation.debugger.b.c.b$a */
    public enum a {
        MISSING("MISSING"),
        INCOMPLETE_INTEGRATION("INCOMPLETE INTEGRATION"),
        INVALID_INTEGRATION("INVALID INTEGRATION"),
        COMPLETE("COMPLETE");

        private final String apC;

        a(String str) {
            this.apC = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: vN */
        public String m7856vN() {
            return this.apC;
        }
    }

    /* renamed from: com.applovin.impl.mediation.debugger.b.c.b$b */
    public enum b {
        NOT_SUPPORTED("Not Supported", -65536, "This network does not support test mode."),
        INVALID_INTEGRATION("Invalid Integration", -65536, "Please address all the integration issue(s) marked in red above."),
        NOT_INITIALIZED("Not Initialized", -65536, "Please configure this network in your MAX dashboard."),
        DISABLED("Enable", -16776961, "Please re-launch the app to enable test ads."),
        READY("", -16776961, "");

        private final String apJ;
        private final int apK;
        private final String apL;

        b(String str, int i2, String str2) {
            this.apJ = str;
            this.apK = i2;
            this.apL = str2;
        }

        /* renamed from: vO */
        public String m7857vO() {
            return this.apJ;
        }

        /* renamed from: vP */
        public int m7858vP() {
            return this.apK;
        }

        /* renamed from: vQ */
        public String m7859vQ() {
            return this.apL;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0226 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0248  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1601b(org.json.JSONObject r22, com.applovin.impl.sdk.C1760n r23) {
        /*
            Method dump skipped, instructions count: 771
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.mediation.debugger.p083b.p086c.C1601b.<init>(org.json.JSONObject, com.applovin.impl.sdk.n):void");
    }

    /* renamed from: vl */
    public a m7840vl() {
        return this.aoU;
    }

    /* renamed from: vm */
    public int m7841vm() {
        return this.aoV;
    }

    /* renamed from: vn */
    public b m7842vn() {
        if (!this.apa) {
            return b.NOT_SUPPORTED;
        }
        if (this.aoU != a.COMPLETE && (this.aoU != a.INCOMPLETE_INTEGRATION || !m7843vo() || !m7844vp())) {
            return b.INVALID_INTEGRATION;
        }
        if (!this.sdk.m9133CE().isEnabled()) {
            return b.DISABLED;
        }
        if (this.apb && (this.aoV == MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() || this.aoV == MaxAdapter.InitializationStatus.INITIALIZING.getCode())) {
            return b.NOT_INITIALIZED;
        }
        return b.READY;
    }

    /* renamed from: vo */
    public boolean m7843vo() {
        return this.aoW;
    }

    /* renamed from: vp */
    public boolean m7844vp() {
        return this.aoX;
    }

    /* renamed from: vq */
    public boolean m7845vq() {
        return this.aoY;
    }

    /* renamed from: vr */
    public boolean m7846vr() {
        return this.aoU == a.MISSING && this.apc;
    }

    public String getName() {
        return this.name;
    }

    public String getDisplayName() {
        return this.aow;
    }

    public String getSdkVersion() {
        return this.api;
    }

    public String getAdapterVersion() {
        return this.apj;
    }

    /* renamed from: vs */
    public String m7847vs() {
        return this.apk;
    }

    /* renamed from: vt */
    public String m7848vt() {
        return this.aph;
    }

    /* renamed from: vu */
    public String m7849vu() {
        return this.apm;
    }

    /* renamed from: vv */
    public List<String> m7850vv() {
        return this.aps;
    }

    /* renamed from: vw */
    public List<String> m7851vw() {
        return this.apr;
    }

    /* renamed from: vx */
    public int m7852vx() {
        return this.apn;
    }

    /* renamed from: vy */
    public List<MaxAdFormat> m7853vy() {
        return this.apo;
    }

    /* renamed from: vz */
    public boolean m7854vz() {
        return this.apd;
    }

    /* renamed from: vA */
    public boolean m7828vA() {
        return this.ape;
    }

    /* renamed from: vB */
    public List<C1602c> m7829vB() {
        return this.app;
    }

    /* renamed from: vC */
    public List<C1600a> m7830vC() {
        return this.apq;
    }

    /* renamed from: vD */
    public boolean m7831vD() {
        return this.apg;
    }

    /* renamed from: vE */
    public boolean m7832vE() {
        return this.apu;
    }

    /* renamed from: vF */
    public Map<MaxAdFormat, String> m7833vF() {
        return this.apt;
    }

    /* renamed from: vG */
    public String m7834vG() {
        return this.apl;
    }

    /* renamed from: vH */
    public boolean m7835vH() {
        return this.apf;
    }

    /* renamed from: vI */
    public C1658c m7836vI() {
        return this.apv;
    }

    public final C1760n getSdk() {
        return this.sdk;
    }

    /* renamed from: vJ */
    public final String m7837vJ() {
        StringBuilder sb = new StringBuilder("\n---------- ");
        sb.append(this.name);
        sb.append(" ----------\nStatus  - ");
        sb.append(this.aoU.m7856vN());
        sb.append("\nSDK     - ");
        String str = "UNAVAILABLE";
        sb.append((!this.aoW || TextUtils.isEmpty(this.api)) ? "UNAVAILABLE" : this.api);
        sb.append("\nAdapter - ");
        if (this.aoX && !TextUtils.isEmpty(this.apj)) {
            str = this.apj;
        }
        sb.append(str);
        for (C1602c c1602c : m7829vB()) {
            if (!c1602c.m7861vk()) {
                sb.append("\n* MISSING ");
                sb.append(c1602c.getName());
                sb.append(": ");
                sb.append(c1602c.m7860vj());
            }
        }
        for (C1600a c1600a : m7830vC()) {
            if (!c1600a.m7820vk()) {
                sb.append("\n* MISSING ");
                sb.append(c1600a.getName());
                sb.append(": ");
                sb.append(c1600a.m7819vj());
            }
        }
        return sb.toString();
    }

    /* renamed from: uN */
    public boolean m7827uN() {
        return this.aov;
    }

    /* renamed from: vK */
    public String m7838vK() {
        return this.apw;
    }

    /* renamed from: vL */
    public Map<MaxAdFormat, C1590b> m7839vL() {
        return this.apx;
    }

    /* renamed from: vM */
    private a m7825vM() {
        a aVar;
        if (this.aoW) {
            if (this.aoX) {
                aVar = a.COMPLETE;
            } else if (this.aoZ) {
                aVar = a.MISSING;
            } else {
                aVar = a.INCOMPLETE_INTEGRATION;
            }
        } else if (this.aoX) {
            aVar = a.INCOMPLETE_INTEGRATION;
        } else {
            aVar = a.MISSING;
        }
        if (aVar == a.MISSING) {
            return aVar;
        }
        Iterator<C1602c> it = this.app.iterator();
        while (it.hasNext()) {
            if (!it.next().m7861vk()) {
                return a.INVALID_INTEGRATION;
            }
        }
        Iterator<C1600a> it2 = this.apq.iterator();
        while (it2.hasNext()) {
            if (!it2.next().m7820vk()) {
                return a.INVALID_INTEGRATION;
            }
        }
        return (!this.apg || C1760n.m9061CI()) ? aVar : a.INVALID_INTEGRATION;
    }

    /* renamed from: a */
    private List<MaxAdFormat> m7821a(MaxAdapter maxAdapter, boolean z) {
        ArrayList arrayList = new ArrayList(5);
        if (maxAdapter instanceof MaxInterstitialAdapter) {
            arrayList.add(MaxAdFormat.INTERSTITIAL);
        }
        if (maxAdapter instanceof MaxAppOpenAdapter) {
            arrayList.add(MaxAdFormat.APP_OPEN);
        }
        if (maxAdapter instanceof MaxRewardedAdapter) {
            arrayList.add(MaxAdFormat.REWARDED);
        }
        if (maxAdapter instanceof MaxRewardedInterstitialAdapter) {
            arrayList.add(MaxAdFormat.REWARDED_INTERSTITIAL);
        }
        if (maxAdapter instanceof MaxAdViewAdapter) {
            arrayList.add(MaxAdFormat.BANNER);
            arrayList.add(MaxAdFormat.LEADER);
            if (z) {
                arrayList.add(MaxAdFormat.MREC);
            }
        }
        if (maxAdapter instanceof MaxNativeAdAdapter) {
            arrayList.add(MaxAdFormat.NATIVE);
        }
        return arrayList;
    }

    /* renamed from: b */
    private List<C1602c> m7823b(JSONObject jSONObject, C1760n c1760n) {
        ArrayList arrayList = new ArrayList();
        if (this.aph.equals("com.applovin.mediation.adapters.AppLovinMediationAdapter")) {
            C1602c c1602c = new C1602c("com.google.android.gms.permission.AD_ID", "Please add\n<uses-permission android:name=\"com.google.android.gms.permission.AD_ID\" />\nto your AndroidManifest.xml", C1760n.getApplicationContext());
            if (c1602c.m7861vk()) {
                arrayList.add(c1602c);
            }
        }
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "permissions", new JSONObject());
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                arrayList.add(new C1602c(next, jSONObject2.getString(next), C1760n.getApplicationContext()));
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    private List<String> m7824e(JSONObject jSONObject) {
        return JsonUtils.optList(JsonUtils.getJSONArray(jSONObject, "supported_regions", null), null);
    }

    /* renamed from: a */
    private List<C1600a> m7822a(JSONObject jSONObject, String str, C1760n c1760n) {
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "dependencies", new JSONArray());
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "dependencies_v2", new JSONArray());
        ArrayList arrayList = new ArrayList(jSONArray.length() + jSONArray2.length());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null);
            if (jSONObject2 != null) {
                arrayList.add(new C1600a(jSONObject2, c1760n));
            }
        }
        for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONArray2, i3, (JSONObject) null);
            if (jSONObject3 != null && C1600a.m7818a(str, JsonUtils.getString(jSONObject3, "min_adapter_version", null), JsonUtils.getString(jSONObject3, "max_adapter_version", null))) {
                arrayList.add(new C1600a(jSONObject3, c1760n));
            }
        }
        return arrayList;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C1601b c1601b) {
        return this.aow.compareToIgnoreCase(c1601b.aow);
    }

    public String toString() {
        return "MediatedNetwork{name=" + this.name + ", displayName=" + this.aow + ", sdkAvailable=" + this.aoW + ", sdkVersion=" + this.api + ", adapterAvailable=" + this.aoX + ", adapterVersion=" + this.apj + "}";
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        String string = appLovinCommunicatorMessage.getMessageData().getString("adapter_class", "");
        if (this.aph.equals(string)) {
            this.aoV = appLovinCommunicatorMessage.getMessageData().getInt("init_status", 0);
            MaxAdapter m8115b = C1637c.m8115b(string, this.sdk);
            if (m8115b == null || this.api.equals(m8115b.getSdkVersion())) {
                return;
            }
            this.api = m8115b.getSdkVersion();
            this.sdk.m9145Ch().m9017A(this.api, string);
        }
    }
}
