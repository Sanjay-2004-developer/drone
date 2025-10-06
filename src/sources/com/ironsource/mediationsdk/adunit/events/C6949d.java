package com.ironsource.mediationsdk.adunit.events;

import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.events.AbstractC7031b;
import com.ironsource.mediationsdk.events.C7034e;
import com.ironsource.mediationsdk.events.C7038i;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.adunit.events.d */
/* loaded from: classes3.dex */
public class C6949d {

    /* renamed from: a */
    private final int f15143a = -1;

    /* renamed from: b */
    private final IronSource.AD_UNIT f15144b;

    /* renamed from: c */
    private final b f15145c;

    /* renamed from: d */
    private InterfaceC6948c f15146d;

    /* renamed from: e */
    private AbstractC7031b f15147e;

    /* renamed from: f */
    public C6952g f15148f;

    /* renamed from: g */
    public C6953h f15149g;

    /* renamed from: h */
    public C6954i f15150h;

    /* renamed from: i */
    public C6950e f15151i;

    /* renamed from: j */
    public C6946a f15152j;

    /* renamed from: k */
    public C6955j f15153k;

    /* renamed from: l */
    private Map<EnumC6947b, a> f15154l;

    /* renamed from: m */
    private Map<EnumC6947b, a> f15155m;

    /* renamed from: n */
    private Map<EnumC6947b, a> f15156n;

    /* renamed from: o */
    private Map<EnumC6947b, a> f15157o;

    /* renamed from: com.ironsource.mediationsdk.adunit.events.d$a */
    private static class a {

        /* renamed from: a */
        private final int f15158a;

        /* renamed from: b */
        private final int f15159b;

        public a(int i2, int i3) {
            this.f15158a = i2;
            this.f15159b = i3;
        }

        /* renamed from: a */
        int m20829a(b bVar) {
            return b.MEDIATION.equals(bVar) ? this.f15158a : this.f15159b;
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.events.d$b */
    public enum b {
        MEDIATION,
        PROVIDER
    }

    public C6949d(IronSource.AD_UNIT ad_unit, b bVar, InterfaceC6948c interfaceC6948c) {
        this.f15144b = ad_unit;
        this.f15145c = bVar;
        this.f15146d = interfaceC6948c;
        m20820a(ad_unit);
        m20825b();
        this.f15148f = new C6952g(this);
        this.f15149g = new C6953h(this);
        this.f15150h = new C6954i(this);
        this.f15151i = new C6950e(this);
        this.f15152j = new C6946a(this);
        this.f15153k = new C6955j(this);
    }

    /* renamed from: a */
    private int m20819a(EnumC6947b enumC6947b) {
        try {
            if (IronSource.AD_UNIT.INTERSTITIAL.equals(this.f15144b) && this.f15154l.containsKey(enumC6947b)) {
                return this.f15154l.get(enumC6947b).m20829a(this.f15145c);
            }
            if (IronSource.AD_UNIT.REWARDED_VIDEO.equals(this.f15144b) && this.f15155m.containsKey(enumC6947b)) {
                return this.f15155m.get(enumC6947b).m20829a(this.f15145c);
            }
            if (IronSource.AD_UNIT.BANNER.equals(this.f15144b) && this.f15156n.containsKey(enumC6947b)) {
                return this.f15156n.get(enumC6947b).m20829a(this.f15145c);
            }
            if (IronSource.AD_UNIT.NATIVE_AD.equals(this.f15144b) && this.f15157o.containsKey(enumC6947b)) {
                return this.f15157o.get(enumC6947b).m20829a(this.f15145c);
            }
            return -1;
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    /* renamed from: a */
    private void m20820a(IronSource.AD_UNIT ad_unit) {
        this.f15147e = (ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO) || ad_unit.equals(IronSource.AD_UNIT.OFFERWALL)) ? C7038i.m21482i() : C7034e.m21481i();
    }

    /* renamed from: d */
    private void m20821d() {
        HashMap hashMap = new HashMap();
        this.f15157o = hashMap;
        hashMap.put(EnumC6947b.INIT_STARTED, new a(IronSourceConstants.NT_MANAGER_INIT_STARTED, -1));
        this.f15157o.put(EnumC6947b.INIT_ENDED, new a(IronSourceConstants.NT_MANAGER_INIT_ENDED, -1));
        this.f15157o.put(EnumC6947b.PLACEMENT_CAPPED, new a(IronSourceConstants.NT_PLACEMENT_CAPPED, -1));
        this.f15157o.put(EnumC6947b.AUCTION_REQUEST, new a(IronSourceConstants.NT_AUCTION_REQUEST, -1));
        this.f15157o.put(EnumC6947b.AUCTION_SUCCESS, new a(IronSourceConstants.NT_AUCTION_SUCCESS, -1));
        this.f15157o.put(EnumC6947b.AUCTION_FAILED, new a(IronSourceConstants.NT_AUCTION_FAILED, -1));
        this.f15157o.put(EnumC6947b.AUCTION_FAILED_NO_CANDIDATES, new a(IronSourceConstants.NT_AUCTION_FAILED, -1));
        this.f15157o.put(EnumC6947b.AUCTION_REQUEST_WATERFALL, new a(IronSourceConstants.NT_AUCTION_REQUEST_WATERFALL, -1));
        this.f15157o.put(EnumC6947b.AUCTION_RESULT_WATERFALL, new a(IronSourceConstants.NT_AUCTION_RESPONSE_WATERFALL, -1));
        this.f15157o.put(EnumC6947b.INIT_SUCCESS, new a(-1, -1));
        this.f15157o.put(EnumC6947b.INIT_FAILED, new a(-1, -1));
        this.f15157o.put(EnumC6947b.AD_OPENED, new a(IronSourceConstants.NT_CALLBACK_SHOW, IronSourceConstants.NT_INSTANCE_SHOW));
        this.f15157o.put(EnumC6947b.AD_CLICKED, new a(IronSourceConstants.NT_CALLBACK_CLICK, IronSourceConstants.NT_INSTANCE_CLICK));
        this.f15157o.put(EnumC6947b.LOAD_AD, new a(IronSourceConstants.NT_LOAD, IronSourceConstants.NT_INSTANCE_LOAD));
        this.f15157o.put(EnumC6947b.LOAD_AD_SUCCESS, new a(IronSourceConstants.NT_CALLBACK_LOAD_SUCCESS, IronSourceConstants.NT_INSTANCE_LOAD_SUCCESS));
        this.f15157o.put(EnumC6947b.LOAD_AD_FAILED_WITH_REASON, new a(IronSourceConstants.NT_CALLBACK_LOAD_ERROR, IronSourceConstants.NT_INSTANCE_LOAD_ERROR));
        this.f15157o.put(EnumC6947b.LOAD_AD_NO_FILL, new a(-1, IronSourceConstants.NT_INSTANCE_LOAD_NO_FILL));
        this.f15157o.put(EnumC6947b.AD_UNIT_CAPPED, new a(IronSourceConstants.NT_AD_UNIT_CAPPED, -1));
        this.f15157o.put(EnumC6947b.COLLECT_TOKEN, new a(IronSourceConstants.NT_COLLECT_TOKENS, IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN));
        this.f15157o.put(EnumC6947b.COLLECT_TOKENS_COMPLETED, new a(IronSourceConstants.NT_COLLECT_TOKENS_COMPLETED, -1));
        this.f15157o.put(EnumC6947b.COLLECT_TOKENS_FAILED, new a(IronSourceConstants.NT_COLLECT_TOKENS_FAILED, -1));
        this.f15157o.put(EnumC6947b.INSTANCE_COLLECT_TOKEN, new a(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN, -1));
        this.f15157o.put(EnumC6947b.INSTANCE_COLLECT_TOKEN_SUCCESS, new a(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_SUCCESS, IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_SUCCESS));
        this.f15157o.put(EnumC6947b.INSTANCE_COLLECT_TOKEN_FAILED, new a(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_FAILED, IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_FAILED));
        this.f15157o.put(EnumC6947b.INSTANCE_COLLECT_TOKEN_TIMED_OUT, new a(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_TIMED_OUT, IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_TIMED_OUT));
        this.f15157o.put(EnumC6947b.DESTROY_AD, new a(IronSourceConstants.NT_DESTROY, IronSourceConstants.NT_INSTANCE_DESTROY));
        this.f15157o.put(EnumC6947b.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_NT_PROVIDER_SETTINGS_MISSING, IronSourceConstants.TROUBLESHOOTING_NT_PROVIDER_SETTINGS_MISSING));
        this.f15157o.put(EnumC6947b.TROUBLESHOOT_BIDDING_DATA_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_NT_BIDDING_DATA_MISSING, IronSourceConstants.TROUBLESHOOTING_NT_BIDDING_DATA_MISSING));
        this.f15157o.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_INIT_SUCCESS, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_INIT_SUCCESS));
        this.f15157o.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_INIT_FAILED, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_INIT_FAILED));
        this.f15157o.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_AUCTION_SUCCESS, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_AUCTION_SUCCESS));
        this.f15157o.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_AUCTION_FAILED, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_AUCTION_FAILED));
        this.f15157o.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_LOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_LOAD_SUCCESS));
        this.f15157o.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_LOAD_FAILED));
        this.f15157o.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_TIMEOUT, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_TIMEOUT, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_TIMEOUT));
        this.f15157o.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_OPENED, new a(IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_OPENED, IronSourceConstants.TROUBLESHOOTING_NT_UNEXPECTED_OPENED));
        this.f15157o.put(EnumC6947b.TROUBLESHOOT_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_NT_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_NT_INTERNAL_ERROR));
        this.f15157o.put(EnumC6947b.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR));
        this.f15157o.put(EnumC6947b.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR, new a(88002, 88002));
        this.f15157o.put(EnumC6947b.TROUBLESHOOT_NOTIFICATION_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_NT_NOTIFICATIONS_ERROR, -1));
    }

    /* renamed from: a */
    void m20822a() {
        HashMap hashMap = new HashMap();
        this.f15156n = hashMap;
        hashMap.put(EnumC6947b.INIT_STARTED, new a(IronSourceConstants.BN_MANAGER_INIT_STARTED, -1));
        this.f15156n.put(EnumC6947b.INIT_ENDED, new a(IronSourceConstants.BN_MANAGER_INIT_ENDED, -1));
        this.f15156n.put(EnumC6947b.PLACEMENT_CAPPED, new a(IronSourceConstants.BN_PLACEMENT_CAPPED, -1));
        this.f15156n.put(EnumC6947b.AUCTION_REQUEST, new a(IronSourceConstants.BN_AUCTION_REQUEST, -1));
        this.f15156n.put(EnumC6947b.AUCTION_SUCCESS, new a(IronSourceConstants.BN_AUCTION_SUCCESS, -1));
        this.f15156n.put(EnumC6947b.AUCTION_FAILED, new a(IronSourceConstants.BN_AUCTION_FAILED, -1));
        this.f15156n.put(EnumC6947b.AUCTION_FAILED_NO_CANDIDATES, new a(IronSourceConstants.BN_AUCTION_FAILED, -1));
        this.f15156n.put(EnumC6947b.AUCTION_REQUEST_WATERFALL, new a(IronSourceConstants.BN_AUCTION_REQUEST_WATERFALL, -1));
        this.f15156n.put(EnumC6947b.AUCTION_RESULT_WATERFALL, new a(IronSourceConstants.BN_AUCTION_RESPONSE_WATERFALL, -1));
        this.f15156n.put(EnumC6947b.INIT_SUCCESS, new a(-1, -1));
        this.f15156n.put(EnumC6947b.INIT_FAILED, new a(-1, -1));
        this.f15156n.put(EnumC6947b.AD_OPENED, new a(IronSourceConstants.BN_CALLBACK_SHOW, 3009));
        this.f15156n.put(EnumC6947b.AD_CLICKED, new a(IronSourceConstants.BN_CALLBACK_CLICK, 3008));
        this.f15156n.put(EnumC6947b.LOAD_AD, new a(3001, 3002));
        this.f15156n.put(EnumC6947b.RELOAD_AD, new a(IronSourceConstants.BN_RELOAD, IronSourceConstants.BN_INSTANCE_RELOAD));
        this.f15156n.put(EnumC6947b.LOAD_AD_SUCCESS, new a(IronSourceConstants.BN_CALLBACK_LOAD_SUCCESS, 3005));
        this.f15156n.put(EnumC6947b.RELOAD_AD_SUCCESS, new a(IronSourceConstants.BN_CALLBACK_RELOAD_SUCCESS, IronSourceConstants.BN_INSTANCE_RELOAD_SUCCESS));
        this.f15156n.put(EnumC6947b.LOAD_AD_FAILED_WITH_REASON, new a(IronSourceConstants.BN_CALLBACK_LOAD_ERROR, 3300));
        this.f15156n.put(EnumC6947b.RELOAD_AD_FAILED_WITH_REASON, new a(IronSourceConstants.BN_CALLBACK_RELOAD_ERROR, IronSourceConstants.BN_INSTANCE_RELOAD_ERROR));
        this.f15156n.put(EnumC6947b.LOAD_AD_NO_FILL, new a(-1, 3306));
        this.f15156n.put(EnumC6947b.RELOAD_AD_NO_FILL, new a(-1, IronSourceConstants.BN_INSTANCE_RELOAD_NO_FILL));
        this.f15156n.put(EnumC6947b.AD_UNIT_CAPPED, new a(IronSourceConstants.BN_AD_UNIT_CAPPED, -1));
        this.f15156n.put(EnumC6947b.COLLECT_TOKEN, new a(IronSourceConstants.BN_COLLECT_TOKENS, -1));
        this.f15156n.put(EnumC6947b.COLLECT_TOKENS_COMPLETED, new a(IronSourceConstants.BN_COLLECT_TOKENS_COMPLETED, -1));
        this.f15156n.put(EnumC6947b.COLLECT_TOKENS_FAILED, new a(IronSourceConstants.BN_COLLECT_TOKENS_FAILED, -1));
        this.f15156n.put(EnumC6947b.INSTANCE_COLLECT_TOKEN, new a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN, -1));
        this.f15156n.put(EnumC6947b.INSTANCE_COLLECT_TOKEN_SUCCESS, new a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_SUCCESS, IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_SUCCESS));
        this.f15156n.put(EnumC6947b.INSTANCE_COLLECT_TOKEN_FAILED, new a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_FAILED, IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_FAILED));
        this.f15156n.put(EnumC6947b.INSTANCE_COLLECT_TOKEN_TIMED_OUT, new a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_TIMED_OUT, IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_TIMED_OUT));
        this.f15156n.put(EnumC6947b.DESTROY_AD, new a(IronSourceConstants.BN_DESTROY, 3305));
        this.f15156n.put(EnumC6947b.SKIP_RELOAD_AD, new a(IronSourceConstants.BN_SKIP_RELOAD, -1));
        this.f15156n.put(EnumC6947b.AD_LEFT_APPLICATION, new a(IronSourceConstants.BN_CALLBACK_LEAVE_APP, 3304));
        this.f15156n.put(EnumC6947b.AD_PRESENT_SCREEN, new a(IronSourceConstants.BN_CALLBACK_PRESENT_SCREEN, IronSourceConstants.BN_INSTANCE_PRESENT_SCREEN));
        this.f15156n.put(EnumC6947b.AD_DISMISS_SCREEN, new a(IronSourceConstants.BN_CALLBACK_DISMISS_SCREEN, IronSourceConstants.BN_INSTANCE_DISMISS_SCREEN));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_BN_PROVIDER_SETTINGS_MISSING, IronSourceConstants.TROUBLESHOOTING_BN_PROVIDER_SETTINGS_MISSING));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_BIDDING_DATA_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_BN_BIDDING_DATA_MISSING, IronSourceConstants.TROUBLESHOOTING_BN_BIDDING_DATA_MISSING));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_INIT_SUCCESS, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_INIT_SUCCESS));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_INIT_FAILED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_INIT_FAILED));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_AUCTION_SUCCESS, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_AUCTION_SUCCESS));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_AUCTION_FAILED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_AUCTION_FAILED));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_LOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_LOAD_SUCCESS));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_LOAD_FAILED));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_RELOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_RELOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_RELOAD_SUCCESS));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_RELOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_RELOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_RELOAD_FAILED));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_TIMEOUT, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_TIMEOUT, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_TIMEOUT));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_OPENED, new a(IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_OPENED, IronSourceConstants.TROUBLESHOOTING_BN_UNEXPECTED_OPENED));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_BN_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_BN_INTERNAL_ERROR));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR, new a(88002, 88002));
        this.f15156n.put(EnumC6947b.TROUBLESHOOT_NOTIFICATION_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_BN_NOTIFICATIONS_ERROR, -1));
    }

    /* renamed from: a */
    protected void m20823a(EnumC6947b enumC6947b, Map<String, Object> map) {
        m20824a(enumC6947b, map, System.currentTimeMillis());
    }

    /* renamed from: a */
    protected void m20824a(EnumC6947b enumC6947b, Map<String, Object> map, long j2) {
        int m20819a = m20819a(enumC6947b);
        if (-1 == m20819a) {
            return;
        }
        HashMap hashMap = new HashMap();
        InterfaceC6948c interfaceC6948c = this.f15146d;
        if (interfaceC6948c != null) {
            hashMap.putAll(interfaceC6948c.mo20818a(enumC6947b));
        }
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        this.f15147e.mo20696a(new C6924b(m20819a, j2, new JSONObject(hashMap)));
    }

    /* renamed from: b */
    void m20825b() {
        m20826c();
        m20827e();
        m20822a();
        m20821d();
    }

    /* renamed from: c */
    void m20826c() {
        HashMap hashMap = new HashMap();
        this.f15154l = hashMap;
        hashMap.put(EnumC6947b.INIT_STARTED, new a(IronSourceConstants.IS_MANAGER_INIT_STARTED, -1));
        this.f15154l.put(EnumC6947b.INIT_ENDED, new a(IronSourceConstants.IS_MANAGER_INIT_ENDED, -1));
        this.f15154l.put(EnumC6947b.SESSION_CAPPED, new a(-1, IronSourceConstants.IS_CAP_SESSION));
        this.f15154l.put(EnumC6947b.PLACEMENT_CAPPED, new a(IronSourceConstants.IS_CAP_PLACEMENT, -1));
        this.f15154l.put(EnumC6947b.AUCTION_REQUEST, new a(2000, -1));
        this.f15154l.put(EnumC6947b.AUCTION_SUCCESS, new a(IronSourceConstants.IS_AUCTION_SUCCESS, -1));
        this.f15154l.put(EnumC6947b.AUCTION_FAILED, new a(IronSourceConstants.IS_AUCTION_FAILED, -1));
        this.f15154l.put(EnumC6947b.AUCTION_FAILED_NO_CANDIDATES, new a(IronSourceConstants.IS_AUCTION_FAILED, -1));
        this.f15154l.put(EnumC6947b.AUCTION_REQUEST_WATERFALL, new a(IronSourceConstants.IS_AUCTION_REQUEST_WATERFALL, -1));
        this.f15154l.put(EnumC6947b.AUCTION_RESULT_WATERFALL, new a(IronSourceConstants.IS_RESULT_WATERFALL, -1));
        this.f15154l.put(EnumC6947b.INIT_SUCCESS, new a(-1, -1));
        this.f15154l.put(EnumC6947b.INIT_FAILED, new a(-1, -1));
        this.f15154l.put(EnumC6947b.SHOW_AD_SUCCESS, new a(-1, 2202));
        this.f15154l.put(EnumC6947b.AD_OPENED, new a(-1, 2005));
        this.f15154l.put(EnumC6947b.AD_CLOSED, new a(-1, 2204));
        this.f15154l.put(EnumC6947b.AD_CLICKED, new a(-1, 2006));
        this.f15154l.put(EnumC6947b.LOAD_AD, new a(2001, 2002));
        this.f15154l.put(EnumC6947b.LOAD_AD_SUCCESS, new a(2004, 2003));
        this.f15154l.put(EnumC6947b.LOAD_AD_FAILED_WITH_REASON, new a(IronSourceConstants.IS_CALLBACK_LOAD_ERROR, 2200));
        this.f15154l.put(EnumC6947b.LOAD_AD_NO_FILL, new a(-1, 2213));
        this.f15154l.put(EnumC6947b.SHOW_AD, new a(2100, 2201));
        this.f15154l.put(EnumC6947b.SHOW_AD_FAILED, new a(IronSourceConstants.IS_CALLBACK_AD_SHOW_ERROR, 2203));
        this.f15154l.put(EnumC6947b.AD_UNIT_CAPPED, new a(2303, -1));
        this.f15154l.put(EnumC6947b.COLLECT_TOKEN, new a(IronSourceConstants.IS_COLLECT_TOKENS, -1));
        this.f15154l.put(EnumC6947b.COLLECT_TOKENS_COMPLETED, new a(IronSourceConstants.IS_COLLECT_TOKENS_COMPLETED, -1));
        this.f15154l.put(EnumC6947b.COLLECT_TOKENS_FAILED, new a(IronSourceConstants.IS_COLLECT_TOKENS_FAILED, -1));
        this.f15154l.put(EnumC6947b.INSTANCE_COLLECT_TOKEN, new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN, -1));
        this.f15154l.put(EnumC6947b.INSTANCE_COLLECT_TOKEN_SUCCESS, new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_SUCCESS, -1));
        this.f15154l.put(EnumC6947b.INSTANCE_COLLECT_TOKEN_FAILED, new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_FAILED, -1));
        this.f15154l.put(EnumC6947b.INSTANCE_COLLECT_TOKEN_TIMED_OUT, new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT, -1));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_IS_PROVIDER_SETTINGS_MISSING, IronSourceConstants.TROUBLESHOOTING_IS_PROVIDER_SETTINGS_MISSING));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_BIDDING_DATA_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_IS_BIDDING_DATA_MISSING, IronSourceConstants.TROUBLESHOOTING_IS_BIDDING_DATA_MISSING));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_INIT_SUCCESS, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_INIT_SUCCESS));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_INIT_FAILED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_INIT_FAILED));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_AUCTION_SUCCESS, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_AUCTION_SUCCESS));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_AUCTION_FAILED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_AUCTION_FAILED));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_LOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_LOAD_SUCCESS));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_LOAD_FAILED));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_SHOW_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_SHOW_FAILED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_SHOW_FAILED));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_CLOSED, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_CLOSED, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_CLOSED));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_TIMEOUT, new a(IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_TIMEOUT, IronSourceConstants.TROUBLESHOOTING_IS_UNEXPECTED_TIMEOUT));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_IS_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_IS_INTERNAL_ERROR));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR, new a(88002, 88002));
        this.f15154l.put(EnumC6947b.TROUBLESHOOT_NOTIFICATION_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_IS_NOTIFICATIONS_ERROR, -1));
    }

    /* renamed from: e */
    void m20827e() {
        HashMap hashMap = new HashMap();
        this.f15155m = hashMap;
        hashMap.put(EnumC6947b.INIT_STARTED, new a(IronSourceConstants.RV_MANAGER_INIT_STARTED, -1));
        this.f15155m.put(EnumC6947b.INIT_ENDED, new a(IronSourceConstants.RV_MANAGER_INIT_ENDED, -1));
        this.f15155m.put(EnumC6947b.SESSION_CAPPED, new a(-1, IronSourceConstants.RV_CAP_SESSION));
        this.f15155m.put(EnumC6947b.PLACEMENT_CAPPED, new a(IronSourceConstants.RV_CAP_PLACEMENT, -1));
        this.f15155m.put(EnumC6947b.AUCTION_REQUEST, new a(IronSourceConstants.RV_AUCTION_REQUEST, -1));
        this.f15155m.put(EnumC6947b.AUCTION_SUCCESS, new a(IronSourceConstants.RV_AUCTION_SUCCESS, -1));
        this.f15155m.put(EnumC6947b.AUCTION_FAILED, new a(IronSourceConstants.RV_AUCTION_FAILED, -1));
        this.f15155m.put(EnumC6947b.AUCTION_FAILED_NO_CANDIDATES, new a(IronSourceConstants.RV_AUCTION_FAILED, -1));
        this.f15155m.put(EnumC6947b.AUCTION_REQUEST_WATERFALL, new a(IronSourceConstants.RV_AUCTION_REQUEST_WATERFALL, -1));
        this.f15155m.put(EnumC6947b.AUCTION_RESULT_WATERFALL, new a(IronSourceConstants.RV_AUCTION_RESPONSE_WATERFALL, -1));
        this.f15155m.put(EnumC6947b.INIT_SUCCESS, new a(-1, -1));
        this.f15155m.put(EnumC6947b.INIT_FAILED, new a(-1, -1));
        this.f15155m.put(EnumC6947b.AD_VISIBLE, new a(-1, 1206));
        this.f15155m.put(EnumC6947b.AD_OPENED, new a(-1, 1005));
        this.f15155m.put(EnumC6947b.AD_CLOSED, new a(-1, 1203));
        this.f15155m.put(EnumC6947b.AD_STARTED, new a(-1, IronSourceConstants.RV_INSTANCE_STARTED));
        this.f15155m.put(EnumC6947b.AD_ENDED, new a(-1, IronSourceConstants.RV_INSTANCE_ENDED));
        this.f15155m.put(EnumC6947b.AD_CLICKED, new a(-1, 1006));
        this.f15155m.put(EnumC6947b.AD_REWARDED, new a(-1, 1010));
        this.f15155m.put(EnumC6947b.AD_AVAILABILITY_CHANGED_TRUE, new a(IronSourceConstants.RV_CALLBACK_AVAILABILITY_TRUE, IronSourceConstants.RV_INSTANCE_AVAILABILITY_TRUE));
        this.f15155m.put(EnumC6947b.AD_AVAILABILITY_CHANGED_FALSE, new a(IronSourceConstants.RV_CALLBACK_AVAILABILITY_FALSE, IronSourceConstants.RV_INSTANCE_AVAILABILITY_FALSE));
        this.f15155m.put(EnumC6947b.LOAD_AD, new a(1000, 1001));
        this.f15155m.put(EnumC6947b.LOAD_AD_SUCCESS, new a(1003, 1002));
        this.f15155m.put(EnumC6947b.LOAD_AD_FAILED, new a(-1, 1200));
        this.f15155m.put(EnumC6947b.LOAD_AD_FAILED_WITH_REASON, new a(IronSourceConstants.RV_MEDIATION_LOAD_ERROR, IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON));
        this.f15155m.put(EnumC6947b.LOAD_AD_NO_FILL, new a(-1, 1213));
        this.f15155m.put(EnumC6947b.SHOW_AD, new a(IronSourceConstants.RV_API_SHOW_CALLED, 1201));
        this.f15155m.put(EnumC6947b.SHOW_AD_CHANCE, new a(-1, IronSourceConstants.RV_INSTANCE_SHOW_CHANCE));
        this.f15155m.put(EnumC6947b.SHOW_AD_FAILED, new a(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, 1202));
        this.f15155m.put(EnumC6947b.AD_UNIT_CAPPED, new a(IronSourceConstants.RV_AD_UNIT_CAPPED, -1));
        this.f15155m.put(EnumC6947b.COLLECT_TOKEN, new a(IronSourceConstants.RV_COLLECT_TOKENS, -1));
        this.f15155m.put(EnumC6947b.COLLECT_TOKENS_COMPLETED, new a(IronSourceConstants.RV_COLLECT_TOKENS_COMPLETED, -1));
        this.f15155m.put(EnumC6947b.COLLECT_TOKENS_FAILED, new a(IronSourceConstants.RV_COLLECT_TOKENS_FAILED, -1));
        this.f15155m.put(EnumC6947b.INSTANCE_COLLECT_TOKEN, new a(1020, -1));
        this.f15155m.put(EnumC6947b.INSTANCE_COLLECT_TOKEN_SUCCESS, new a(1021, 1021));
        this.f15155m.put(EnumC6947b.INSTANCE_COLLECT_TOKEN_FAILED, new a(1022, 1022));
        this.f15155m.put(EnumC6947b.INSTANCE_COLLECT_TOKEN_TIMED_OUT, new a(1023, 1023));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_RV_PROVIDER_SETTINGS_MISSING, IronSourceConstants.TROUBLESHOOTING_RV_PROVIDER_SETTINGS_MISSING));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_BIDDING_DATA_MISSING, new a(IronSourceConstants.TROUBLESHOOTING_RV_BIDDING_DATA_MISSING, IronSourceConstants.TROUBLESHOOTING_RV_BIDDING_DATA_MISSING));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_INIT_SUCCESS, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_INIT_SUCCESS));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_INIT_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_INIT_FAILED));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_AUCTION_SUCCESS, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_AUCTION_SUCCESS));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_AUCTION_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_AUCTION_FAILED));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_LOAD_SUCCESS, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_LOAD_SUCCESS));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_LOAD_FAILED));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_SHOW_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_SHOW_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_SHOW_FAILED));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_TIMEOUT, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_TIMEOUT, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_TIMEOUT));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_UNEXPECTED_CLOSED, new a(IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_CLOSED, IronSourceConstants.TROUBLESHOOTING_RV_UNEXPECTED_CLOSED));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_LOAD_FAILED, new a(IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED, IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_RV_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_RV_INTERNAL_ERROR));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_ADAPTER_REPOSITORY_INTERNAL_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR, IronSourceConstants.TROUBLESHOOTING_ADAPTER_REPOSITORY_INTERNAL_ERROR));
        this.f15155m.put(EnumC6947b.TROUBLESHOOTING_WATERFALL_OVERHEAD, new a(IronSourceConstants.TROUBLESHOOTING_RV_WATERFALL_OVERHEAD, IronSourceConstants.TROUBLESHOOTING_RV_WATERFALL_OVERHEAD));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_NOTIFICATION_ERROR, new a(IronSourceConstants.TROUBLESHOOTING_RV_NOTIFICATIONS_ERROR, -1));
        this.f15155m.put(EnumC6947b.TROUBLESHOOT_AD_EXPIRED, new a(IronSourceConstants.TROUBLESHOOTING_RV_AD_EXPIRED, IronSourceConstants.TROUBLESHOOTING_RV_AD_EXPIRED));
    }

    /* renamed from: f */
    public void m20828f() {
        this.f15146d = null;
        this.f15150h = null;
        this.f15151i = null;
        this.f15148f = null;
        this.f15149g = null;
        this.f15152j = null;
        this.f15153k = null;
    }
}
