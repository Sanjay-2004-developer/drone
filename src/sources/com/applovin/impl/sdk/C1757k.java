package com.applovin.impl.sdk;

import android.os.Bundle;
import android.view.View;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.communicator.C1538c;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.mediation.p077b.AbstractC1565e;
import com.applovin.impl.mediation.p077b.C1562b;
import com.applovin.impl.mediation.p077b.C1564d;
import com.applovin.impl.mediation.p096e.C1637c;
import com.applovin.impl.sdk.network.C1775a;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.network.C1782h;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.utils.C7152n;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.k */
/* loaded from: classes.dex */
public class C1757k implements AppLovinCommunicatorPublisher, AppLovinCommunicatorSubscriber {
    private final AppLovinCommunicator agf;
    private final C1760n sdk;

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "applovin_sdk";
    }

    C1757k(C1760n c1760n) {
        this.sdk = c1760n;
        AppLovinCommunicator appLovinCommunicator = AppLovinCommunicator.getInstance(C1760n.getApplicationContext());
        this.agf = appLovinCommunicator;
        if (c1760n.m9120Bq() || !((Boolean) c1760n.m9165a(C1709b.aRd)).booleanValue()) {
            return;
        }
        appLovinCommunicator.m2209a(c1760n);
        appLovinCommunicator.subscribe(this, C1538c.akg);
    }

    /* renamed from: a */
    public void m9023a(JSONObject jSONObject, boolean z) {
        if (((Boolean) this.sdk.m9165a(C1709b.aRd)).booleanValue() && this.agf.hasSubscriber("safedk_init")) {
            Bundle bundle = new Bundle();
            bundle.putString(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.sdk.getSdkKey());
            bundle.putString("applovin_random_token", this.sdk.m9094BB());
            bundle.putString("compass_random_token", this.sdk.m9093BA());
            bundle.putString("device_type", AppLovinSdkUtils.isTablet(C1760n.getApplicationContext()) ? "tablet" : "phone");
            bundle.putString("init_success", String.valueOf(z));
            bundle.putParcelableArrayList("installed_mediation_adapters", JsonUtils.toBundle(C1637c.m8117f(this.sdk)));
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "communicator_settings", (JSONObject) null);
            Bundle bundle2 = (Bundle) bundle.clone();
            bundle2.putString("user_id", this.sdk.m9128Bz());
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject2, "safedk_settings", new JSONObject());
            if (!((Boolean) this.sdk.m9165a(C1709b.aRe)).booleanValue()) {
                JSONObject jSONObject4 = new JSONObject();
                JsonUtils.putBoolean(jSONObject4, "deactivated", true);
                JsonUtils.putJSONObject(jSONObject3, "safeDKDeactivation", jSONObject4);
            }
            bundle2.putBundle(C7043g.f15803f, JsonUtils.toBundle(jSONObject3));
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("CommunicatorService", "Sending \"safedk_init\" message: " + bundle);
            }
            m9027c(bundle2, "safedk_init");
        }
    }

    /* renamed from: z */
    public void m9029z(String str, String str2) {
        if (((Boolean) this.sdk.m9165a(C1709b.aRd)).booleanValue() && this.agf.hasSubscriber("user_info")) {
            Bundle bundle = new Bundle(2);
            bundle.putString("user_id", StringUtils.emptyIfNull(str));
            bundle.putString("applovin_random_token", str2);
            m9027c(bundle, "user_info");
        }
    }

    /* renamed from: a */
    public void m9021a(AbstractC1561a abstractC1561a, String str) {
        if (((Boolean) this.sdk.m9165a(C1709b.aRd)).booleanValue() && this.agf.hasSubscriber("max_ad_events")) {
            Bundle m9016k = m9016k(abstractC1561a);
            m9016k.putString("type", str);
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("CommunicatorService", "Sending \"max_ad_events\" message: " + m9016k);
            }
            m9027c(m9016k, "max_ad_events");
        }
    }

    /* renamed from: j */
    public void m9028j(AbstractC1561a abstractC1561a) {
        if (((Boolean) this.sdk.m9165a(C1709b.aRd)).booleanValue() && this.agf.hasSubscriber("max_revenue_events")) {
            Bundle m9016k = m9016k(abstractC1561a);
            m9016k.putAll(JsonUtils.toBundle(abstractC1561a.m7428xy()));
            m9016k.putString("country_code", this.sdk.getConfiguration().getCountryCode());
            BundleUtils.putStringIfValid("user_segment", this.sdk.getUserSegment().getName(), m9016k);
            m9027c(m9016k, "max_revenue_events");
        }
    }

    /* renamed from: b */
    public void m9024b(AbstractC1561a abstractC1561a, String str) {
        if (((Boolean) this.sdk.m9165a(C1709b.aRd)).booleanValue() && this.agf.hasSubscriber("ad_callback_blocked_after_hidden")) {
            Bundle m9016k = m9016k(abstractC1561a);
            m9016k.putString("callback_name", str);
            m9027c(m9016k, "ad_callback_blocked_after_hidden");
        }
    }

    /* renamed from: b */
    public void m9025b(MaxAdapter.InitializationStatus initializationStatus, String str) {
        if (((Boolean) this.sdk.m9165a(C1709b.aRd)).booleanValue() && this.agf.hasSubscriber("adapter_initialization_status")) {
            Bundle bundle = new Bundle();
            bundle.putString("adapter_class", str);
            bundle.putInt("init_status", initializationStatus.getCode());
            m9027c(bundle, "adapter_initialization_status");
        }
    }

    /* renamed from: Bd */
    public void m9018Bd() {
        if (((Boolean) this.sdk.m9165a(C1709b.aRd)).booleanValue() && this.agf.hasSubscriber("privacy_setting_updated")) {
            m9027c(new Bundle(), "privacy_setting_updated");
        }
    }

    /* renamed from: A */
    public void m9017A(String str, String str2) {
        if (((Boolean) this.sdk.m9165a(C1709b.aRd)).booleanValue() && this.agf.hasSubscriber("network_sdk_version_updated")) {
            Bundle bundle = new Bundle();
            bundle.putString("adapter_class", str2);
            bundle.putString("sdk_version", str);
            m9027c(bundle, "network_sdk_version_updated");
        }
    }

    /* renamed from: G */
    public void m9019G(List<String> list) {
        if (((Boolean) this.sdk.m9165a(C1709b.aRd)).booleanValue() && this.agf.hasSubscriber("live_networks_updated")) {
            if (list == null || list.isEmpty()) {
                m9027c(Bundle.EMPTY, "live_networks_updated");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("live_networks", new ArrayList<>(list));
            m9027c(bundle, "live_networks_updated");
        }
    }

    /* renamed from: H */
    public void m9020H(List<String> list) {
        if (((Boolean) this.sdk.m9165a(C1709b.aRd)).booleanValue() && this.agf.hasSubscriber("test_mode_networks_updated")) {
            if (list == null || list.isEmpty()) {
                m9027c(Bundle.EMPTY, "test_mode_networks_updated");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("test_mode_networks", new ArrayList<>(list));
            m9027c(bundle, "test_mode_networks_updated");
        }
    }

    /* renamed from: b */
    public void m9026b(String str, String str2, String str3) {
        if (((Boolean) this.sdk.m9165a(C1709b.aRd)).booleanValue() && this.agf.hasSubscriber("responses")) {
            String maybeConvertToIndentedString = JsonUtils.maybeConvertToIndentedString(str3, 2);
            String maybeConvertToIndentedString2 = JsonUtils.maybeConvertToIndentedString(str, 2);
            Bundle bundle = new Bundle();
            bundle.putString("request_url", str2);
            bundle.putString("request_body", maybeConvertToIndentedString);
            bundle.putString(C7152n.f16851Y1, maybeConvertToIndentedString2);
            m9027c(bundle, "responses");
        }
    }

    /* renamed from: a */
    public void m9022a(String str, String str2, int i2, Object obj, String str3, boolean z) {
        if (((Boolean) this.sdk.m9165a(C1709b.aRd)).booleanValue() && this.agf.hasSubscriber("receive_http_response")) {
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            bundle.putString("url", str2);
            bundle.putInt("code", i2);
            bundle.putBundle("body", JsonUtils.toBundle(obj));
            bundle.putBoolean("success", z);
            BundleUtils.putString("error_message", str3, bundle);
            m9027c(bundle, "receive_http_response");
        }
    }

    /* renamed from: c */
    public void m9027c(Bundle bundle, String str) {
        if (((Boolean) this.sdk.m9165a(C1709b.aRd)).booleanValue() && this.agf.hasSubscriber(str) && !this.sdk.m9120Bq()) {
            this.agf.getMessagingService().publish(CommunicatorMessageImpl.create(bundle, str, this));
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        long longValue;
        long longValue2;
        Map<String, Object> map;
        int i2;
        Map<String, Object> m9443Db;
        Map<String, Object> m9438CV;
        Map<String, Object> m9449a;
        if (((Boolean) this.sdk.m9165a(C1709b.aRd)).booleanValue()) {
            if ("send_http_request".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                Bundle messageData = appLovinCommunicatorMessage.getMessageData();
                Map<String, String> stringMap = BundleUtils.toStringMap(messageData.getBundle("query_params"));
                Map<String, Object> map2 = BundleUtils.toMap(messageData.getBundle("post_body"));
                Map<String, String> stringMap2 = BundleUtils.toStringMap(messageData.getBundle("headers"));
                String string = messageData.getString("id", "");
                if (!map2.containsKey(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY)) {
                    map2.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.sdk.getSdkKey());
                }
                this.sdk.m9158Cu().m9333a(new C1782h.a().m9375dd(messageData.getString("url")).m9376de(messageData.getString("backup_url")).m9377n(stringMap).m9379p(map2).m9378o(stringMap2).m9368aV(((Boolean) this.sdk.m9165a(C1709b.aPL)).booleanValue()).m9373db(string).m9367IF());
                return;
            }
            if ("send_http_request_v2".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                Bundle messageData2 = appLovinCommunicatorMessage.getMessageData();
                String string2 = messageData2.getString("http_method", "POST");
                if (messageData2.containsKey("timeout_sec")) {
                    longValue = TimeUnit.SECONDS.toMillis(messageData2.getLong("timeout_sec"));
                } else {
                    longValue = ((Long) this.sdk.m9165a(C1709b.aOc)).longValue();
                }
                int i3 = messageData2.getInt("retry_count", ((Integer) this.sdk.m9165a(C1709b.aOd)).intValue());
                if (messageData2.containsKey("retry_delay_sec")) {
                    longValue2 = TimeUnit.SECONDS.toMillis(messageData2.getLong("retry_delay_sec"));
                } else {
                    longValue2 = ((Long) this.sdk.m9165a(C1709b.aOe)).longValue();
                }
                Map<String, String> stringMap3 = BundleUtils.toStringMap(messageData2.getBundle("query_params"));
                long j2 = longValue2;
                if ("GET".equalsIgnoreCase(string2)) {
                    if (messageData2.getBoolean("include_data_collector_info", true)) {
                        if (this.sdk.m9112BV() != null) {
                            m9449a = this.sdk.m9112BV().m9463a(null, false, false);
                        } else {
                            m9449a = this.sdk.m9110BS().m9449a(null, false, false);
                        }
                        stringMap3.putAll(BundleUtils.toStringMap(CollectionUtils.toBundle(m9449a)));
                    }
                    i2 = i3;
                    map = null;
                } else {
                    map = BundleUtils.toMap(messageData2.getBundle("post_body"));
                    if (messageData2.getBoolean("include_data_collector_info", true)) {
                        if (this.sdk.m9112BV() != null) {
                            m9443Db = this.sdk.m9112BV().m9460DI();
                            m9438CV = this.sdk.m9112BV().m9458CV();
                        } else {
                            m9443Db = this.sdk.m9110BS().m9443Db();
                            m9438CV = this.sdk.m9110BS().m9438CV();
                        }
                        if (m9438CV.containsKey("idfv") && m9438CV.containsKey("idfv_scope")) {
                            i2 = i3;
                            String str = (String) m9438CV.get("idfv");
                            int intValue = ((Integer) m9438CV.get("idfv_scope")).intValue();
                            m9438CV.remove("idfv");
                            m9438CV.remove("idfv_scope");
                            m9443Db.put("idfv", str);
                            m9443Db.put("idfv_scope", Integer.valueOf(intValue));
                        } else {
                            i2 = i3;
                        }
                        m9443Db.put("server_installed_at", this.sdk.m9165a(C1709b.aKu));
                        m9443Db.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.sdk.getSdkKey());
                        map.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, m9443Db);
                        map.put(C7198a.h.f17559G, m9438CV);
                    } else {
                        i2 = i3;
                    }
                }
                this.sdk.m9106BO().m8929a(new C1775a(appLovinCommunicatorMessage.getPublisherId(), C1777c.m9227D(this.sdk).mo9259cW(messageData2.getString("url")).mo9261cY(messageData2.getString("backup_url")).mo9265k(stringMap3).mo9260cX(string2).mo9266l(BundleUtils.toStringMap(messageData2.getBundle("headers"))).mo9250K(map != null ? new JSONObject(map) : null).mo9263gF((int) longValue).mo9262gE(i2).mo9264gG((int) j2).mo9258ad(new JSONObject()).mo9255aS(messageData2.getBoolean("is_encoding_enabled", false)).mo9249Ig(), this.sdk), C1742q.b.MAIN);
                return;
            }
            if ("set_ad_request_query_params".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                this.sdk.m9096BD().addCustomQueryParams(AbstractC1812u.m9971s(BundleUtils.toMap(appLovinCommunicatorMessage.getMessageData())));
            } else if ("set_ad_request_post_body".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                this.sdk.m9096BD().setCustomPostBody(BundleUtils.toJSONObject(appLovinCommunicatorMessage.getMessageData()));
            } else if ("set_mediate_request_post_body_data".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                this.sdk.m9162Cy().setCustomPostBodyData(BundleUtils.toJSONObject(appLovinCommunicatorMessage.getMessageData()));
            }
        }
    }

    public boolean respondsToTopic(String str) {
        return C1538c.akg.contains(str);
    }

    /* renamed from: k */
    private Bundle m9016k(AbstractC1561a abstractC1561a) {
        View view;
        String str;
        Bundle bundle = new Bundle();
        bundle.putString("id", abstractC1561a.m7406xA());
        bundle.putString("network_name", abstractC1561a.m7484yA());
        bundle.putString("max_ad_unit_id", abstractC1561a.getAdUnitId());
        bundle.putString("third_party_ad_placement_id", abstractC1561a.getThirdPartyAdPlacementId());
        bundle.putString("ad_format", abstractC1561a.getFormat().getLabel());
        BundleUtils.putStringIfValid(CampaignEx.JSON_KEY_CREATIVE_ID, abstractC1561a.getCreativeId(), bundle);
        BundleUtils.putStringIfValid("adomain", abstractC1561a.m7407xB(), bundle);
        BundleUtils.putStringIfValid("dsp_name", abstractC1561a.getDspName(), bundle);
        if (abstractC1561a.m7411xF()) {
            BundleUtils.putStringIfValid("hybrid_ad_format", abstractC1561a.m7410xE().getLabel(), bundle);
        }
        if (abstractC1561a.m7409xD()) {
            bundle.putString("custom_js_network_name", abstractC1561a.getNetworkName());
        } else if ("CUSTOM_NETWORK_SDK".equalsIgnoreCase(abstractC1561a.m7484yA())) {
            bundle.putString("custom_sdk_network_name", abstractC1561a.getNetworkName());
        }
        bundle.putAll(JsonUtils.toBundle(abstractC1561a.m7426xw()));
        if (abstractC1561a instanceof AbstractC1565e) {
            if (abstractC1561a instanceof C1562b) {
                view = ((C1562b) abstractC1561a).getAdView();
            } else {
                if (abstractC1561a instanceof C1564d) {
                    C1564d c1564d = (C1564d) abstractC1561a;
                    if (!c1564d.m7454ur()) {
                        view = c1564d.m7455yl() != null ? c1564d.m7455yl() : c1564d.m7456ym();
                    }
                }
                view = null;
            }
            if (view != null) {
                str = view.getClass().getName() + '@' + Integer.toHexString(view.hashCode());
            } else {
                str = "N/A";
            }
            bundle.putString("ad_view", str);
        }
        return bundle;
    }
}
