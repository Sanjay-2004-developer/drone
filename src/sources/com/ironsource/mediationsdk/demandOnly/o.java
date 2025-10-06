package com.ironsource.mediationsdk.demandOnly;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/ironsource/mediationsdk/demandOnly/o;", "", "a", "b", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "mediationsdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public interface o {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0018\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004¨\u0006\u001a"}, d2 = {"Lcom/ironsource/mediationsdk/demandOnly/o$a;", "", "", "b", "I", "LOAD_ALREADY_IN_PROGRESS", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "LOAD_TIMED_OUT", "d", "LOAD_NO_FILL", "e", "INSTANCE_LOAD_EMPTY_SERVER_DATA", com.mbridge.msdk.c.f.f12324a, "CODE_MISSING_CONFIGURATION", "g", "SHOW_DURING_SHOW", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "SHOW_DURING_LOAD", "i", "SHOW_NO_AVAILABLE_ADS", "j", "INSTANCE_LOAD_AUCTION_FAILED", CampaignEx.JSON_KEY_AD_K, "LOAD_ERROR", "<init>", "()V", "mediationsdk_release"}, k = 1, mv = {1, 8, 0})
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f9569a = new a();

        /* renamed from: b, reason: collision with root package name and from kotlin metadata */
        public static final int LOAD_ALREADY_IN_PROGRESS = 1053;

        /* renamed from: c, reason: collision with root package name and from kotlin metadata */
        public static final int LOAD_TIMED_OUT = 1055;

        /* renamed from: d, reason: collision with root package name and from kotlin metadata */
        public static final int LOAD_NO_FILL = 1058;

        /* renamed from: e, reason: collision with root package name and from kotlin metadata */
        public static final int INSTANCE_LOAD_EMPTY_SERVER_DATA = 1062;

        /* renamed from: f, reason: collision with root package name and from kotlin metadata */
        public static final int CODE_MISSING_CONFIGURATION = 1063;

        /* renamed from: g, reason: collision with root package name and from kotlin metadata */
        public static final int SHOW_DURING_SHOW = 1067;

        /* renamed from: h, reason: collision with root package name and from kotlin metadata */
        public static final int SHOW_DURING_LOAD = 1068;

        /* renamed from: i, reason: collision with root package name and from kotlin metadata */
        public static final int SHOW_NO_AVAILABLE_ADS = 1069;

        /* renamed from: j, reason: collision with root package name and from kotlin metadata */
        public static final int INSTANCE_LOAD_AUCTION_FAILED = 1070;

        /* renamed from: k, reason: collision with root package name and from kotlin metadata */
        public static final int LOAD_ERROR = 1071;

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b$\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004R\u0014\u0010\u001f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004R\u0014\u0010!\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0004R\u0014\u0010#\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0004¨\u0006&"}, d2 = {"Lcom/ironsource/mediationsdk/demandOnly/o$b;", "", "", "b", "I", "LOAD", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "LOAD_SUCCESS", "d", "OPENED", "e", "CLICKED", com.mbridge.msdk.c.f.f12324a, "REWARDED", "g", "LOAD_FAILED", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "SHOW", "i", "SHOW_FAILED", "j", "CLOSED", CampaignEx.JSON_KEY_AD_K, "VISIBLE", "l", "LOAD_NO_FILL", ApsMetricsDataMap.APSMETRICS_FIELD_METRICS, "READY_TRUE", "n", "READY_FALSE", "o", "NOT_FOUND_IN_AVAILABILITY_CHECK", "p", "NOT_FOUND_IN_LOAD", "q", "NOT_FOUND_IN_SHOW", "<init>", "()V", "mediationsdk_release"}, k = 1, mv = {1, 8, 0})
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final b f9580a = new b();

        /* renamed from: b, reason: collision with root package name and from kotlin metadata */
        public static final int LOAD = 1001;

        /* renamed from: c, reason: collision with root package name and from kotlin metadata */
        public static final int LOAD_SUCCESS = 1002;

        /* renamed from: d, reason: collision with root package name and from kotlin metadata */
        public static final int OPENED = 1005;

        /* renamed from: e, reason: collision with root package name and from kotlin metadata */
        public static final int CLICKED = 1006;

        /* renamed from: f, reason: collision with root package name and from kotlin metadata */
        public static final int REWARDED = 1010;

        /* renamed from: g, reason: collision with root package name and from kotlin metadata */
        public static final int LOAD_FAILED = 1200;

        /* renamed from: h, reason: collision with root package name and from kotlin metadata */
        public static final int SHOW = 1201;

        /* renamed from: i, reason: collision with root package name and from kotlin metadata */
        public static final int SHOW_FAILED = 1202;

        /* renamed from: j, reason: collision with root package name and from kotlin metadata */
        public static final int CLOSED = 1203;

        /* renamed from: k, reason: collision with root package name and from kotlin metadata */
        public static final int VISIBLE = 1206;

        /* renamed from: l, reason: collision with root package name and from kotlin metadata */
        public static final int LOAD_NO_FILL = 1213;

        /* renamed from: m, reason: collision with root package name and from kotlin metadata */
        public static final int READY_TRUE = 1210;

        /* renamed from: n, reason: collision with root package name and from kotlin metadata */
        public static final int READY_FALSE = 1211;

        /* renamed from: o, reason: collision with root package name and from kotlin metadata */
        public static final int NOT_FOUND_IN_AVAILABILITY_CHECK = 1500;

        /* renamed from: p, reason: collision with root package name and from kotlin metadata */
        public static final int NOT_FOUND_IN_LOAD = 1503;

        /* renamed from: q, reason: collision with root package name and from kotlin metadata */
        public static final int NOT_FOUND_IN_SHOW = 1507;

        private b() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004¨\u0006\u0018"}, d2 = {"Lcom/ironsource/mediationsdk/demandOnly/o$c;", "", "", "b", "I", "INSTANCE_LOAD_WITH_ADM", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "INSTANCE_LOAD_SUCCESS", "d", "INSTANCE_LOAD_FAILED", "e", "INSTANCE_AUCTION_FAILED", com.mbridge.msdk.c.f.f12324a, "INSTANCE_AUCTION_SUCCESS", "g", "INSTANCE_AUCTION_RESPONSE_WATERFALL", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "INSTANCE_AUCTION_REQUEST", "i", "INSTANCE_AUCTION_REQUEST_WATERFALL", "j", "AUCTION_SUCCESSFUL_RECOVERY_ERROR", "<init>", "()V", "mediationsdk_release"}, k = 1, mv = {1, 8, 0})
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final c f9597a = new c();

        /* renamed from: b, reason: collision with root package name and from kotlin metadata */
        public static final int INSTANCE_LOAD_WITH_ADM = 81002;

        /* renamed from: c, reason: collision with root package name and from kotlin metadata */
        public static final int INSTANCE_LOAD_SUCCESS = 81003;

        /* renamed from: d, reason: collision with root package name and from kotlin metadata */
        public static final int INSTANCE_LOAD_FAILED = 81110;

        /* renamed from: e, reason: collision with root package name and from kotlin metadata */
        public static final int INSTANCE_AUCTION_FAILED = 81300;

        /* renamed from: f, reason: collision with root package name and from kotlin metadata */
        public static final int INSTANCE_AUCTION_SUCCESS = 81301;

        /* renamed from: g, reason: collision with root package name and from kotlin metadata */
        public static final int INSTANCE_AUCTION_RESPONSE_WATERFALL = 81302;

        /* renamed from: h, reason: collision with root package name and from kotlin metadata */
        public static final int INSTANCE_AUCTION_REQUEST = 81500;

        /* renamed from: i, reason: collision with root package name and from kotlin metadata */
        public static final int INSTANCE_AUCTION_REQUEST_WATERFALL = 81510;

        /* renamed from: j, reason: collision with root package name and from kotlin metadata */
        public static final int AUCTION_SUCCESSFUL_RECOVERY_ERROR = 88002;

        private c() {
        }
    }
}
