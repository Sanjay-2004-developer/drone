package com.ironsource.mediationsdk.adunit.events;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final int f9199a = -1;

    /* renamed from: b, reason: collision with root package name */
    private final IronSource.AD_UNIT f9200b;

    /* renamed from: c, reason: collision with root package name */
    private final b f9201c;

    /* renamed from: d, reason: collision with root package name */
    private c f9202d;

    /* renamed from: e, reason: collision with root package name */
    private com.ironsource.mediationsdk.events.b f9203e;

    /* renamed from: f, reason: collision with root package name */
    public g f9204f;

    /* renamed from: g, reason: collision with root package name */
    public h f9205g;

    /* renamed from: h, reason: collision with root package name */
    public i f9206h;

    /* renamed from: i, reason: collision with root package name */
    public e f9207i;

    /* renamed from: j, reason: collision with root package name */
    public com.ironsource.mediationsdk.adunit.events.a f9208j;

    /* renamed from: k, reason: collision with root package name */
    public j f9209k;

    /* renamed from: l, reason: collision with root package name */
    private Map<com.ironsource.mediationsdk.adunit.events.b, a> f9210l;

    /* renamed from: m, reason: collision with root package name */
    private Map<com.ironsource.mediationsdk.adunit.events.b, a> f9211m;

    /* renamed from: n, reason: collision with root package name */
    private Map<com.ironsource.mediationsdk.adunit.events.b, a> f9212n;

    /* renamed from: o, reason: collision with root package name */
    private Map<com.ironsource.mediationsdk.adunit.events.b, a> f9213o;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f9214a;

        /* renamed from: b, reason: collision with root package name */
        private final int f9215b;

        public a(int i2, int i3) {
            this.f9214a = i2;
            this.f9215b = i3;
        }

        int a(b bVar) {
            return b.MEDIATION.equals(bVar) ? this.f9214a : this.f9215b;
        }
    }

    public enum b {
        MEDIATION,
        PROVIDER
    }

    public d(IronSource.AD_UNIT ad_unit, b bVar, c cVar) {
        this.f9200b = ad_unit;
        this.f9201c = bVar;
        this.f9202d = cVar;
        a(ad_unit);
        b();
        this.f9204f = new g(this);
        this.f9205g = new h(this);
        this.f9206h = new i(this);
        this.f9207i = new e(this);
        this.f9208j = new com.ironsource.mediationsdk.adunit.events.a(this);
        this.f9209k = new j(this);
    }

    private int a(com.ironsource.mediationsdk.adunit.events.b bVar) {
        try {
            if (IronSource.AD_UNIT.INTERSTITIAL.equals(this.f9200b) && this.f9210l.containsKey(bVar)) {
                return this.f9210l.get(bVar).a(this.f9201c);
            }
            if (IronSource.AD_UNIT.REWARDED_VIDEO.equals(this.f9200b) && this.f9211m.containsKey(bVar)) {
                return this.f9211m.get(bVar).a(this.f9201c);
            }
            if (IronSource.AD_UNIT.BANNER.equals(this.f9200b) && this.f9212n.containsKey(bVar)) {
                return this.f9212n.get(bVar).a(this.f9201c);
            }
            if (IronSource.AD_UNIT.NATIVE_AD.equals(this.f9200b) && this.f9213o.containsKey(bVar)) {
                return this.f9213o.get(bVar).a(this.f9201c);
            }
            return -1;
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    private void a(IronSource.AD_UNIT ad_unit) {
        this.f9203e = (ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO) || ad_unit.equals(IronSource.AD_UNIT.OFFERWALL)) ? com.ironsource.mediationsdk.events.i.i() : com.ironsource.mediationsdk.events.e.i();
    }

    private void d() {
        HashMap hashMap = new HashMap();
        this.f9213o = hashMap;
        hashMap.put(com.ironsource.mediationsdk.adunit.events.b.INIT_STARTED, new a(IronSourceConstants.NT_MANAGER_INIT_STARTED, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.INIT_ENDED, new a(IronSourceConstants.NT_MANAGER_INIT_ENDED, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.PLACEMENT_CAPPED, new a(IronSourceConstants.NT_PLACEMENT_CAPPED, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_REQUEST, new a(IronSourceConstants.NT_AUCTION_REQUEST, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_SUCCESS, new a(IronSourceConstants.NT_AUCTION_SUCCESS, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_FAILED, new a(IronSourceConstants.NT_AUCTION_FAILED, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_FAILED_NO_CANDIDATES, new a(IronSourceConstants.NT_AUCTION_FAILED, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_REQUEST_WATERFALL, new a(IronSourceConstants.NT_AUCTION_REQUEST_WATERFALL, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_RESULT_WATERFALL, new a(IronSourceConstants.NT_AUCTION_RESPONSE_WATERFALL, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.INIT_SUCCESS, new a(-1, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.INIT_FAILED, new a(-1, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.AD_OPENED, new a(IronSourceConstants.NT_CALLBACK_SHOW, IronSourceConstants.NT_INSTANCE_SHOW));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.AD_CLICKED, new a(IronSourceConstants.NT_CALLBACK_CLICK, IronSourceConstants.NT_INSTANCE_CLICK));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD, new a(IronSourceConstants.NT_LOAD, IronSourceConstants.NT_INSTANCE_LOAD));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_SUCCESS, new a(IronSourceConstants.NT_CALLBACK_LOAD_SUCCESS, IronSourceConstants.NT_INSTANCE_LOAD_SUCCESS));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_FAILED_WITH_REASON, new a(IronSourceConstants.NT_CALLBACK_LOAD_ERROR, IronSourceConstants.NT_INSTANCE_LOAD_ERROR));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_NO_FILL, new a(-1, IronSourceConstants.NT_INSTANCE_LOAD_NO_FILL));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.AD_UNIT_CAPPED, new a(IronSourceConstants.NT_AD_UNIT_CAPPED, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.COLLECT_TOKEN, new a(IronSourceConstants.NT_COLLECT_TOKENS, IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.COLLECT_TOKENS_COMPLETED, new a(IronSourceConstants.NT_COLLECT_TOKENS_COMPLETED, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.COLLECT_TOKENS_FAILED, new a(IronSourceConstants.NT_COLLECT_TOKENS_FAILED, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN, new a(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN, -1));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN_SUCCESS, new a(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_SUCCESS, IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_SUCCESS));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN_FAILED, new a(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_FAILED, IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_FAILED));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN_TIMED_OUT, new a(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_TIMED_OUT, IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_TIMED_OUT));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.DESTROY_AD, new a(IronSourceConstants.NT_DESTROY, IronSourceConstants.NT_INSTANCE_DESTROY));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_NT_PROVIDER_SETTINGS_MISSING, IronSourceConstants.TROUBLESHOOTING_NT_PROVIDER_SETTINGS_MISSING));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_BIDDING_DATA_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_NT_BIDDING_DATA_MISSING, IronSourceConstants.TROUBLESHOOTING_NT_BIDDING_DATA_MISSING));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_INIT_SUCCESS, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_INIT_SUCCESS));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_INIT_FAILED, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_INIT_FAILED));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_AUCTION_SUCCESS, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_AUCTION_SUCCESS));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_AUCTION_FAILED, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_AUCTION_FAILED));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_LOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_LOAD_SUCCESS));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_LOAD_FAILED));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_TIMEOUT, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_TIMEOUT, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_TIMEOUT));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_OPENED, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_OPENED, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_OPENED));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_NT_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_NT_INTERNAL_ERROR));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR, new a(88002, 88002));
        this.f9213o.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_NOTIFICATION_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_NT_NOTIFICATIONS_ERROR, -1));
    }

    void a() {
        HashMap hashMap = new HashMap();
        this.f9212n = hashMap;
        hashMap.put(com.ironsource.mediationsdk.adunit.events.b.INIT_STARTED, new a(IronSourceConstants.BN_MANAGER_INIT_STARTED, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.INIT_ENDED, new a(IronSourceConstants.BN_MANAGER_INIT_ENDED, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.PLACEMENT_CAPPED, new a(IronSourceConstants.BN_PLACEMENT_CAPPED, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_REQUEST, new a(IronSourceConstants.BN_AUCTION_REQUEST, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_SUCCESS, new a(IronSourceConstants.BN_AUCTION_SUCCESS, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_FAILED, new a(IronSourceConstants.BN_AUCTION_FAILED, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_FAILED_NO_CANDIDATES, new a(IronSourceConstants.BN_AUCTION_FAILED, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_REQUEST_WATERFALL, new a(IronSourceConstants.BN_AUCTION_REQUEST_WATERFALL, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_RESULT_WATERFALL, new a(IronSourceConstants.BN_AUCTION_RESPONSE_WATERFALL, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.INIT_SUCCESS, new a(-1, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.INIT_FAILED, new a(-1, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.AD_OPENED, new a(IronSourceConstants.BN_CALLBACK_SHOW, 3009));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.AD_CLICKED, new a(IronSourceConstants.BN_CALLBACK_CLICK, 3008));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD, new a(3001, 3002));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.RELOAD_AD, new a(IronSourceConstants.BN_RELOAD, IronSourceConstants.BN_INSTANCE_RELOAD));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_SUCCESS, new a(IronSourceConstants.BN_CALLBACK_LOAD_SUCCESS, 3005));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.RELOAD_AD_SUCCESS, new a(IronSourceConstants.BN_CALLBACK_RELOAD_SUCCESS, IronSourceConstants.BN_INSTANCE_RELOAD_SUCCESS));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_FAILED_WITH_REASON, new a(IronSourceConstants.BN_CALLBACK_LOAD_ERROR, 3300));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.RELOAD_AD_FAILED_WITH_REASON, new a(IronSourceConstants.BN_CALLBACK_RELOAD_ERROR, IronSourceConstants.BN_INSTANCE_RELOAD_ERROR));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_NO_FILL, new a(-1, 3306));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.RELOAD_AD_NO_FILL, new a(-1, IronSourceConstants.BN_INSTANCE_RELOAD_NO_FILL));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.AD_UNIT_CAPPED, new a(IronSourceConstants.BN_AD_UNIT_CAPPED, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.COLLECT_TOKEN, new a(IronSourceConstants.BN_COLLECT_TOKENS, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.COLLECT_TOKENS_COMPLETED, new a(IronSourceConstants.BN_COLLECT_TOKENS_COMPLETED, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.COLLECT_TOKENS_FAILED, new a(IronSourceConstants.BN_COLLECT_TOKENS_FAILED, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN, new a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN_SUCCESS, new a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_SUCCESS, IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_SUCCESS));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN_FAILED, new a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_FAILED, IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_FAILED));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN_TIMED_OUT, new a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_TIMED_OUT, IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_TIMED_OUT));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.DESTROY_AD, new a(IronSourceConstants.BN_DESTROY, 3305));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.SKIP_RELOAD_AD, new a(IronSourceConstants.BN_SKIP_RELOAD, -1));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.AD_LEFT_APPLICATION, new a(IronSourceConstants.BN_CALLBACK_LEAVE_APP, 3304));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.AD_PRESENT_SCREEN, new a(IronSourceConstants.BN_CALLBACK_PRESENT_SCREEN, IronSourceConstants.BN_INSTANCE_PRESENT_SCREEN));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.AD_DISMISS_SCREEN, new a(IronSourceConstants.BN_CALLBACK_DISMISS_SCREEN, IronSourceConstants.BN_INSTANCE_DISMISS_SCREEN));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_BN_PROVIDER_SETTINGS_MISSING, IronSourceConstants.TROUBLESHOOTING_BN_PROVIDER_SETTINGS_MISSING));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_BIDDING_DATA_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_BN_BIDDING_DATA_MISSING, IronSourceConstants.TROUBLESHOOTING_BN_BIDDING_DATA_MISSING));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_INIT_SUCCESS, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_INIT_SUCCESS));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_INIT_FAILED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_INIT_FAILED));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_AUCTION_SUCCESS, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_AUCTION_SUCCESS));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_AUCTION_FAILED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_AUCTION_FAILED));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_LOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_LOAD_SUCCESS));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_LOAD_FAILED));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_RELOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_RELOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_RELOAD_SUCCESS));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_RELOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_RELOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_RELOAD_FAILED));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_TIMEOUT, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_TIMEOUT, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_TIMEOUT));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_OPENED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_OPENED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_OPENED));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_BN_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_BN_INTERNAL_ERROR));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR, new a(88002, 88002));
        this.f9212n.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_NOTIFICATION_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_BN_NOTIFICATIONS_ERROR, -1));
    }

    protected void a(com.ironsource.mediationsdk.adunit.events.b bVar, Map<String, Object> map) {
        a(bVar, map, System.currentTimeMillis());
    }

    protected void a(com.ironsource.mediationsdk.adunit.events.b bVar, Map<String, Object> map, long j2) {
        int a2 = a(bVar);
        if (-1 == a2) {
            return;
        }
        HashMap hashMap = new HashMap();
        c cVar = this.f9202d;
        if (cVar != null) {
            hashMap.putAll(cVar.a(bVar));
        }
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        this.f9203e.a(new com.ironsource.eventsmodule.b(a2, j2, new JSONObject(hashMap)));
    }

    void b() {
        c();
        e();
        a();
        d();
    }

    void c() {
        HashMap hashMap = new HashMap();
        this.f9210l = hashMap;
        hashMap.put(com.ironsource.mediationsdk.adunit.events.b.INIT_STARTED, new a(IronSourceConstants.IS_MANAGER_INIT_STARTED, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.INIT_ENDED, new a(IronSourceConstants.IS_MANAGER_INIT_ENDED, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.SESSION_CAPPED, new a(-1, IronSourceConstants.IS_CAP_SESSION));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.PLACEMENT_CAPPED, new a(IronSourceConstants.IS_CAP_PLACEMENT, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_REQUEST, new a(2000, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_SUCCESS, new a(IronSourceConstants.IS_AUCTION_SUCCESS, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_FAILED, new a(IronSourceConstants.IS_AUCTION_FAILED, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_FAILED_NO_CANDIDATES, new a(IronSourceConstants.IS_AUCTION_FAILED, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_REQUEST_WATERFALL, new a(IronSourceConstants.IS_AUCTION_REQUEST_WATERFALL, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_RESULT_WATERFALL, new a(IronSourceConstants.IS_RESULT_WATERFALL, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.INIT_SUCCESS, new a(-1, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.INIT_FAILED, new a(-1, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.SHOW_AD_SUCCESS, new a(-1, 2202));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.AD_OPENED, new a(-1, 2005));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.AD_CLOSED, new a(-1, 2204));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.AD_CLICKED, new a(-1, 2006));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD, new a(2001, 2002));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_SUCCESS, new a(2004, 2003));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_FAILED_WITH_REASON, new a(IronSourceConstants.IS_CALLBACK_LOAD_ERROR, 2200));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_NO_FILL, new a(-1, 2213));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.SHOW_AD, new a(2100, 2201));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.SHOW_AD_FAILED, new a(IronSourceConstants.IS_CALLBACK_AD_SHOW_ERROR, 2203));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.AD_UNIT_CAPPED, new a(2303, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.COLLECT_TOKEN, new a(IronSourceConstants.IS_COLLECT_TOKENS, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.COLLECT_TOKENS_COMPLETED, new a(IronSourceConstants.IS_COLLECT_TOKENS_COMPLETED, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.COLLECT_TOKENS_FAILED, new a(IronSourceConstants.IS_COLLECT_TOKENS_FAILED, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN, new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN_SUCCESS, new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_SUCCESS, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN_FAILED, new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_FAILED, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN_TIMED_OUT, new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT, -1));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_IS_PROVIDER_SETTINGS_MISSING, IronSourceConstants.TROUBLESHOOTING_IS_PROVIDER_SETTINGS_MISSING));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_BIDDING_DATA_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_IS_BIDDING_DATA_MISSING, IronSourceConstants.TROUBLESHOOTING_IS_BIDDING_DATA_MISSING));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_INIT_SUCCESS, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_INIT_SUCCESS));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_INIT_FAILED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_INIT_FAILED));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_AUCTION_SUCCESS, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_AUCTION_SUCCESS));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_AUCTION_FAILED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_AUCTION_FAILED));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_LOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_LOAD_SUCCESS));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_LOAD_FAILED));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_SHOW_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_SHOW_FAILED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_SHOW_FAILED));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_CLOSED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_CLOSED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_CLOSED));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_TIMEOUT, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_TIMEOUT, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_TIMEOUT));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_IS_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_IS_INTERNAL_ERROR));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR, new a(88002, 88002));
        this.f9210l.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_NOTIFICATION_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_IS_NOTIFICATIONS_ERROR, -1));
    }

    void e() {
        HashMap hashMap = new HashMap();
        this.f9211m = hashMap;
        hashMap.put(com.ironsource.mediationsdk.adunit.events.b.INIT_STARTED, new a(IronSourceConstants.RV_MANAGER_INIT_STARTED, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.INIT_ENDED, new a(IronSourceConstants.RV_MANAGER_INIT_ENDED, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.SESSION_CAPPED, new a(-1, IronSourceConstants.RV_CAP_SESSION));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.PLACEMENT_CAPPED, new a(IronSourceConstants.RV_CAP_PLACEMENT, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_REQUEST, new a(IronSourceConstants.RV_AUCTION_REQUEST, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_SUCCESS, new a(IronSourceConstants.RV_AUCTION_SUCCESS, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_FAILED, new a(IronSourceConstants.RV_AUCTION_FAILED, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_FAILED_NO_CANDIDATES, new a(IronSourceConstants.RV_AUCTION_FAILED, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_REQUEST_WATERFALL, new a(IronSourceConstants.RV_AUCTION_REQUEST_WATERFALL, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AUCTION_RESULT_WATERFALL, new a(IronSourceConstants.RV_AUCTION_RESPONSE_WATERFALL, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.INIT_SUCCESS, new a(-1, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.INIT_FAILED, new a(-1, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AD_VISIBLE, new a(-1, 1206));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AD_OPENED, new a(-1, 1005));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AD_CLOSED, new a(-1, 1203));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AD_STARTED, new a(-1, IronSourceConstants.RV_INSTANCE_STARTED));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AD_ENDED, new a(-1, IronSourceConstants.RV_INSTANCE_ENDED));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AD_CLICKED, new a(-1, 1006));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AD_REWARDED, new a(-1, 1010));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AD_AVAILABILITY_CHANGED_TRUE, new a(IronSourceConstants.RV_CALLBACK_AVAILABILITY_TRUE, IronSourceConstants.RV_INSTANCE_AVAILABILITY_TRUE));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AD_AVAILABILITY_CHANGED_FALSE, new a(IronSourceConstants.RV_CALLBACK_AVAILABILITY_FALSE, IronSourceConstants.RV_INSTANCE_AVAILABILITY_FALSE));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD, new a(1000, 1001));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_SUCCESS, new a(1003, 1002));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_FAILED, new a(-1, 1200));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_FAILED_WITH_REASON, new a(IronSourceConstants.RV_MEDIATION_LOAD_ERROR, IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_NO_FILL, new a(-1, 1213));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.SHOW_AD, new a(IronSourceConstants.RV_API_SHOW_CALLED, 1201));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.SHOW_AD_CHANCE, new a(-1, IronSourceConstants.RV_INSTANCE_SHOW_CHANCE));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.SHOW_AD_FAILED, new a(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, 1202));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.AD_UNIT_CAPPED, new a(IronSourceConstants.RV_AD_UNIT_CAPPED, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.COLLECT_TOKEN, new a(IronSourceConstants.RV_COLLECT_TOKENS, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.COLLECT_TOKENS_COMPLETED, new a(IronSourceConstants.RV_COLLECT_TOKENS_COMPLETED, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.COLLECT_TOKENS_FAILED, new a(IronSourceConstants.RV_COLLECT_TOKENS_FAILED, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN, new a(1020, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN_SUCCESS, new a(1021, 1021));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN_FAILED, new a(1022, 1022));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.INSTANCE_COLLECT_TOKEN_TIMED_OUT, new a(1023, 1023));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_RV_PROVIDER_SETTINGS_MISSING, IronSourceConstants.TROUBLESHOOTING_RV_PROVIDER_SETTINGS_MISSING));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_BIDDING_DATA_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_RV_BIDDING_DATA_MISSING, IronSourceConstants.TROUBLESHOOTING_RV_BIDDING_DATA_MISSING));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_INIT_SUCCESS, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_INIT_SUCCESS));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_INIT_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_INIT_FAILED));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_AUCTION_SUCCESS, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_AUCTION_SUCCESS));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_AUCTION_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_AUCTION_FAILED));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_LOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_LOAD_SUCCESS));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_LOAD_FAILED));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_SHOW_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_SHOW_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_SHOW_FAILED));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_TIMEOUT, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_TIMEOUT, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_TIMEOUT));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_UNEXPECTED_CLOSED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_CLOSED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_CLOSED));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_RV_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_RV_INTERNAL_ERROR));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOTING_WATERFALL_OVERHEAD, new a(IronSourceConstants.TROUBLESHOOTING_RV_WATERFALL_OVERHEAD, IronSourceConstants.TROUBLESHOOTING_RV_WATERFALL_OVERHEAD));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_NOTIFICATION_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_RV_NOTIFICATIONS_ERROR, -1));
        this.f9211m.put(com.ironsource.mediationsdk.adunit.events.b.TROUBLESHOOT_AD_EXPIRED, new a(IronSourceConstants.TROUBLESHOOTING_RV_AD_EXPIRED, IronSourceConstants.TROUBLESHOOTING_RV_AD_EXPIRED));
    }

    public void f() {
        this.f9202d = null;
        this.f9206h = null;
        this.f9207i = null;
        this.f9204f = null;
        this.f9205g = null;
        this.f9208j = null;
        this.f9209k = null;
    }
}
