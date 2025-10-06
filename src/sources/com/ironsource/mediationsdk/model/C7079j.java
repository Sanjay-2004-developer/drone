package com.ironsource.mediationsdk.model;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.adquality.C6944a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.p312c.C7354f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0005BY\b\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010'\u001a\u0004\u0018\u00010#\u0012\b\u0010+\u001a\u0004\u0018\u00010(¢\u0006\u0004\b,\u0010-J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b\u000b\u0010!R\u0019\u0010'\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010+\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b%\u0010)\u001a\u0004\b\u0005\u0010*¨\u0006."}, m29324d2 = {"Lcom/ironsource/mediationsdk/model/j;", "", "", "toString", "Lcom/ironsource/mediationsdk/model/v;", "a", "Lcom/ironsource/mediationsdk/model/v;", "g", "()Lcom/ironsource/mediationsdk/model/v;", "rewardedVideoConfigurations", "Lcom/ironsource/mediationsdk/model/m;", "b", "Lcom/ironsource/mediationsdk/model/m;", "d", "()Lcom/ironsource/mediationsdk/model/m;", "interstitialConfigurations", "Lcom/ironsource/mediationsdk/model/p;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Lcom/ironsource/mediationsdk/model/p;", C7354f.f19060a, "()Lcom/ironsource/mediationsdk/model/p;", "offerwallConfigurations", "Lcom/ironsource/mediationsdk/model/h;", "Lcom/ironsource/mediationsdk/model/h;", "()Lcom/ironsource/mediationsdk/model/h;", "bannerConfigurations", "Lcom/ironsource/mediationsdk/model/n;", "e", "Lcom/ironsource/mediationsdk/model/n;", "()Lcom/ironsource/mediationsdk/model/n;", "nativeAdConfigurations", "Lcom/ironsource/mediationsdk/model/c;", "Lcom/ironsource/mediationsdk/model/c;", "()Lcom/ironsource/mediationsdk/model/c;", "applicationConfigurations", "Lcom/ironsource/mediationsdk/model/x;", "Lcom/ironsource/mediationsdk/model/x;", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "()Lcom/ironsource/mediationsdk/model/x;", "testSuiteSettings", "Lcom/ironsource/mediationsdk/adquality/a;", "Lcom/ironsource/mediationsdk/adquality/a;", "()Lcom/ironsource/mediationsdk/adquality/a;", "adQualityConfigurations", "<init>", "(Lcom/ironsource/mediationsdk/model/v;Lcom/ironsource/mediationsdk/model/m;Lcom/ironsource/mediationsdk/model/p;Lcom/ironsource/mediationsdk/model/h;Lcom/ironsource/mediationsdk/model/n;Lcom/ironsource/mediationsdk/model/c;Lcom/ironsource/mediationsdk/model/x;Lcom/ironsource/mediationsdk/adquality/a;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.model.j */
/* loaded from: classes3.dex */
public final class C7079j {

    /* renamed from: a, reason: from kotlin metadata */
    private final C7091v rewardedVideoConfigurations;

    /* renamed from: b, reason: from kotlin metadata */
    private final C7082m interstitialConfigurations;

    /* renamed from: c, reason: from kotlin metadata */
    private final C7085p offerwallConfigurations;

    /* renamed from: d, reason: from kotlin metadata */
    private final C7077h bannerConfigurations;

    /* renamed from: e, reason: from kotlin metadata */
    private final C7083n nativeAdConfigurations;

    /* renamed from: f, reason: from kotlin metadata */
    private final C7072c applicationConfigurations;

    /* renamed from: g, reason: from kotlin metadata */
    private final C7093x testSuiteSettings;

    /* renamed from: h, reason: from kotlin metadata */
    private final C6944a adQualityConfigurations;

    @Metadata(m29323d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bC\u0010DJ\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u0006\u0010\u0004\u001a\u00020\u0014J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0012HÆ\u0003Ji\u0010\u0004\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\t\u0010\u001d\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001f\u001a\u00020\u001eHÖ\u0001J\u0013\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010%\"\u0004\b\u0011\u0010&R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010'\u001a\u0004\b(\u0010)\"\u0004\b\u0011\u0010*R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010+\u001a\u0004\b,\u0010-\"\u0004\b\u0011\u0010.R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010/\u001a\u0004\b0\u00101\"\u0004\b\u0011\u00102R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u00103\u001a\u0004\b4\u00105\"\u0004\b\u0011\u00106R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u00107\u001a\u0004\b8\u00109\"\u0004\b\u0011\u0010:R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010;\u001a\u0004\b<\u0010=\"\u0004\b\u0004\u0010>R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010?\u001a\u0004\b@\u0010A\"\u0004\b\u0011\u0010B¨\u0006E"}, m29324d2 = {"Lcom/ironsource/mediationsdk/model/j$a;", "", "Lcom/ironsource/mediationsdk/model/v;", "rewardedVideoConfigurations", "a", "Lcom/ironsource/mediationsdk/model/m;", "interstitialConfigurations", "Lcom/ironsource/mediationsdk/model/p;", "offerwallConfigurations", "Lcom/ironsource/mediationsdk/model/h;", "bannerConfigurations", "Lcom/ironsource/mediationsdk/model/n;", "nativeAdConfigurations", "Lcom/ironsource/mediationsdk/model/c;", "applicationConfigurations", "Lcom/ironsource/mediationsdk/model/x;", "testSuiteSettings", "b", "Lcom/ironsource/mediationsdk/adquality/a;", "adQualityConfigurations", "Lcom/ironsource/mediationsdk/model/j;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "d", "e", C7354f.f19060a, "g", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "i", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/ironsource/mediationsdk/model/v;", "p", "()Lcom/ironsource/mediationsdk/model/v;", "(Lcom/ironsource/mediationsdk/model/v;)V", "Lcom/ironsource/mediationsdk/model/m;", ApsMetricsDataMap.APSMETRICS_FIELD_METRICS, "()Lcom/ironsource/mediationsdk/model/m;", "(Lcom/ironsource/mediationsdk/model/m;)V", "Lcom/ironsource/mediationsdk/model/p;", "o", "()Lcom/ironsource/mediationsdk/model/p;", "(Lcom/ironsource/mediationsdk/model/p;)V", "Lcom/ironsource/mediationsdk/model/h;", "l", "()Lcom/ironsource/mediationsdk/model/h;", "(Lcom/ironsource/mediationsdk/model/h;)V", "Lcom/ironsource/mediationsdk/model/n;", "n", "()Lcom/ironsource/mediationsdk/model/n;", "(Lcom/ironsource/mediationsdk/model/n;)V", "Lcom/ironsource/mediationsdk/model/c;", CampaignEx.JSON_KEY_AD_K, "()Lcom/ironsource/mediationsdk/model/c;", "(Lcom/ironsource/mediationsdk/model/c;)V", "Lcom/ironsource/mediationsdk/model/x;", "q", "()Lcom/ironsource/mediationsdk/model/x;", "(Lcom/ironsource/mediationsdk/model/x;)V", "Lcom/ironsource/mediationsdk/adquality/a;", "j", "()Lcom/ironsource/mediationsdk/adquality/a;", "(Lcom/ironsource/mediationsdk/adquality/a;)V", "<init>", "(Lcom/ironsource/mediationsdk/model/v;Lcom/ironsource/mediationsdk/model/m;Lcom/ironsource/mediationsdk/model/p;Lcom/ironsource/mediationsdk/model/h;Lcom/ironsource/mediationsdk/model/n;Lcom/ironsource/mediationsdk/model/c;Lcom/ironsource/mediationsdk/model/x;Lcom/ironsource/mediationsdk/adquality/a;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.model.j$a */
    public static final /* data */ class a {

        /* renamed from: a, reason: from kotlin metadata */
        private C7091v rewardedVideoConfigurations;

        /* renamed from: b, reason: from kotlin metadata */
        private C7082m interstitialConfigurations;

        /* renamed from: c, reason: from kotlin metadata */
        private C7085p offerwallConfigurations;

        /* renamed from: d, reason: from kotlin metadata */
        private C7077h bannerConfigurations;

        /* renamed from: e, reason: from kotlin metadata */
        private C7083n nativeAdConfigurations;

        /* renamed from: f, reason: from kotlin metadata */
        private C7072c applicationConfigurations;

        /* renamed from: g, reason: from kotlin metadata */
        private C7093x testSuiteSettings;

        /* renamed from: h, reason: from kotlin metadata */
        private C6944a adQualityConfigurations;

        public a() {
            this(null, null, null, null, null, null, null, null, 255, null);
        }

        public a(C7091v c7091v, C7082m c7082m, C7085p c7085p, C7077h c7077h, C7083n c7083n, C7072c c7072c, C7093x c7093x, C6944a c6944a) {
            this.rewardedVideoConfigurations = c7091v;
            this.interstitialConfigurations = c7082m;
            this.offerwallConfigurations = c7085p;
            this.bannerConfigurations = c7077h;
            this.nativeAdConfigurations = c7083n;
            this.applicationConfigurations = c7072c;
            this.testSuiteSettings = c7093x;
            this.adQualityConfigurations = c6944a;
        }

        public /* synthetic */ a(C7091v c7091v, C7082m c7082m, C7085p c7085p, C7077h c7077h, C7083n c7083n, C7072c c7072c, C7093x c7093x, C6944a c6944a, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : c7091v, (i2 & 2) != 0 ? null : c7082m, (i2 & 4) != 0 ? null : c7085p, (i2 & 8) != 0 ? null : c7077h, (i2 & 16) != 0 ? null : c7083n, (i2 & 32) != 0 ? null : c7072c, (i2 & 64) != 0 ? null : c7093x, (i2 & 128) == 0 ? c6944a : null);
        }

        /* renamed from: a */
        public final a m21967a(C6944a adQualityConfigurations) {
            this.adQualityConfigurations = adQualityConfigurations;
            return this;
        }

        /* renamed from: a */
        public final a m21968a(C7072c applicationConfigurations) {
            this.applicationConfigurations = applicationConfigurations;
            return this;
        }

        /* renamed from: a */
        public final a m21969a(C7077h bannerConfigurations) {
            this.bannerConfigurations = bannerConfigurations;
            return this;
        }

        /* renamed from: a */
        public final a m21970a(C7082m interstitialConfigurations) {
            this.interstitialConfigurations = interstitialConfigurations;
            return this;
        }

        /* renamed from: a */
        public final a m21971a(C7083n nativeAdConfigurations) {
            this.nativeAdConfigurations = nativeAdConfigurations;
            return this;
        }

        /* renamed from: a */
        public final a m21972a(C7085p offerwallConfigurations) {
            this.offerwallConfigurations = offerwallConfigurations;
            return this;
        }

        /* renamed from: a */
        public final a m21973a(C7091v rewardedVideoConfigurations) {
            this.rewardedVideoConfigurations = rewardedVideoConfigurations;
            return this;
        }

        /* renamed from: a */
        public final a m21974a(C7091v rewardedVideoConfigurations, C7082m interstitialConfigurations, C7085p offerwallConfigurations, C7077h bannerConfigurations, C7083n nativeAdConfigurations, C7072c applicationConfigurations, C7093x testSuiteSettings, C6944a adQualityConfigurations) {
            return new a(rewardedVideoConfigurations, interstitialConfigurations, offerwallConfigurations, bannerConfigurations, nativeAdConfigurations, applicationConfigurations, testSuiteSettings, adQualityConfigurations);
        }

        /* renamed from: a */
        public final C7079j m21975a() {
            return new C7079j(this.rewardedVideoConfigurations, this.interstitialConfigurations, this.offerwallConfigurations, this.bannerConfigurations, this.nativeAdConfigurations, this.applicationConfigurations, this.testSuiteSettings, this.adQualityConfigurations, null);
        }

        /* renamed from: a */
        public final void m21976a(C7093x c7093x) {
            this.testSuiteSettings = c7093x;
        }

        /* renamed from: b */
        public final a m21977b(C7093x testSuiteSettings) {
            this.testSuiteSettings = testSuiteSettings;
            return this;
        }

        /* renamed from: b, reason: from getter */
        public final C7091v getRewardedVideoConfigurations() {
            return this.rewardedVideoConfigurations;
        }

        /* renamed from: b */
        public final void m21979b(C6944a c6944a) {
            this.adQualityConfigurations = c6944a;
        }

        /* renamed from: b */
        public final void m21980b(C7072c c7072c) {
            this.applicationConfigurations = c7072c;
        }

        /* renamed from: b */
        public final void m21981b(C7077h c7077h) {
            this.bannerConfigurations = c7077h;
        }

        /* renamed from: b */
        public final void m21982b(C7082m c7082m) {
            this.interstitialConfigurations = c7082m;
        }

        /* renamed from: b */
        public final void m21983b(C7083n c7083n) {
            this.nativeAdConfigurations = c7083n;
        }

        /* renamed from: b */
        public final void m21984b(C7085p c7085p) {
            this.offerwallConfigurations = c7085p;
        }

        /* renamed from: b */
        public final void m21985b(C7091v c7091v) {
            this.rewardedVideoConfigurations = c7091v;
        }

        /* renamed from: c, reason: from getter */
        public final C7082m getInterstitialConfigurations() {
            return this.interstitialConfigurations;
        }

        /* renamed from: d, reason: from getter */
        public final C7085p getOfferwallConfigurations() {
            return this.offerwallConfigurations;
        }

        /* renamed from: e, reason: from getter */
        public final C7077h getBannerConfigurations() {
            return this.bannerConfigurations;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.areEqual(this.rewardedVideoConfigurations, aVar.rewardedVideoConfigurations) && Intrinsics.areEqual(this.interstitialConfigurations, aVar.interstitialConfigurations) && Intrinsics.areEqual(this.offerwallConfigurations, aVar.offerwallConfigurations) && Intrinsics.areEqual(this.bannerConfigurations, aVar.bannerConfigurations) && Intrinsics.areEqual(this.nativeAdConfigurations, aVar.nativeAdConfigurations) && Intrinsics.areEqual(this.applicationConfigurations, aVar.applicationConfigurations) && Intrinsics.areEqual(this.testSuiteSettings, aVar.testSuiteSettings) && Intrinsics.areEqual(this.adQualityConfigurations, aVar.adQualityConfigurations);
        }

        /* renamed from: f, reason: from getter */
        public final C7083n getNativeAdConfigurations() {
            return this.nativeAdConfigurations;
        }

        /* renamed from: g, reason: from getter */
        public final C7072c getApplicationConfigurations() {
            return this.applicationConfigurations;
        }

        /* renamed from: h, reason: from getter */
        public final C7093x getTestSuiteSettings() {
            return this.testSuiteSettings;
        }

        public int hashCode() {
            C7091v c7091v = this.rewardedVideoConfigurations;
            int hashCode = (c7091v == null ? 0 : c7091v.hashCode()) * 31;
            C7082m c7082m = this.interstitialConfigurations;
            int hashCode2 = (hashCode + (c7082m == null ? 0 : c7082m.hashCode())) * 31;
            C7085p c7085p = this.offerwallConfigurations;
            int hashCode3 = (hashCode2 + (c7085p == null ? 0 : c7085p.hashCode())) * 31;
            C7077h c7077h = this.bannerConfigurations;
            int hashCode4 = (hashCode3 + (c7077h == null ? 0 : c7077h.hashCode())) * 31;
            C7083n c7083n = this.nativeAdConfigurations;
            int hashCode5 = (hashCode4 + (c7083n == null ? 0 : c7083n.hashCode())) * 31;
            C7072c c7072c = this.applicationConfigurations;
            int hashCode6 = (hashCode5 + (c7072c == null ? 0 : c7072c.hashCode())) * 31;
            C7093x c7093x = this.testSuiteSettings;
            int hashCode7 = (hashCode6 + (c7093x == null ? 0 : c7093x.hashCode())) * 31;
            C6944a c6944a = this.adQualityConfigurations;
            return hashCode7 + (c6944a != null ? c6944a.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final C6944a getAdQualityConfigurations() {
            return this.adQualityConfigurations;
        }

        /* renamed from: j */
        public final C6944a m21993j() {
            return this.adQualityConfigurations;
        }

        /* renamed from: k */
        public final C7072c m21994k() {
            return this.applicationConfigurations;
        }

        /* renamed from: l */
        public final C7077h m21995l() {
            return this.bannerConfigurations;
        }

        /* renamed from: m */
        public final C7082m m21996m() {
            return this.interstitialConfigurations;
        }

        /* renamed from: n */
        public final C7083n m21997n() {
            return this.nativeAdConfigurations;
        }

        /* renamed from: o */
        public final C7085p m21998o() {
            return this.offerwallConfigurations;
        }

        /* renamed from: p */
        public final C7091v m21999p() {
            return this.rewardedVideoConfigurations;
        }

        /* renamed from: q */
        public final C7093x m22000q() {
            return this.testSuiteSettings;
        }

        public String toString() {
            return "Builder(rewardedVideoConfigurations=" + this.rewardedVideoConfigurations + ", interstitialConfigurations=" + this.interstitialConfigurations + ", offerwallConfigurations=" + this.offerwallConfigurations + ", bannerConfigurations=" + this.bannerConfigurations + ", nativeAdConfigurations=" + this.nativeAdConfigurations + ", applicationConfigurations=" + this.applicationConfigurations + ", testSuiteSettings=" + this.testSuiteSettings + ", adQualityConfigurations=" + this.adQualityConfigurations + ')';
        }
    }

    private C7079j(C7091v c7091v, C7082m c7082m, C7085p c7085p, C7077h c7077h, C7083n c7083n, C7072c c7072c, C7093x c7093x, C6944a c6944a) {
        this.rewardedVideoConfigurations = c7091v;
        this.interstitialConfigurations = c7082m;
        this.offerwallConfigurations = c7085p;
        this.bannerConfigurations = c7077h;
        this.nativeAdConfigurations = c7083n;
        this.applicationConfigurations = c7072c;
        this.testSuiteSettings = c7093x;
        this.adQualityConfigurations = c6944a;
    }

    public /* synthetic */ C7079j(C7091v c7091v, C7082m c7082m, C7085p c7085p, C7077h c7077h, C7083n c7083n, C7072c c7072c, C7093x c7093x, C6944a c6944a, DefaultConstructorMarker defaultConstructorMarker) {
        this(c7091v, c7082m, c7085p, c7077h, c7083n, c7072c, c7093x, c6944a);
    }

    /* renamed from: a, reason: from getter */
    public final C6944a getAdQualityConfigurations() {
        return this.adQualityConfigurations;
    }

    /* renamed from: b, reason: from getter */
    public final C7072c getApplicationConfigurations() {
        return this.applicationConfigurations;
    }

    /* renamed from: c, reason: from getter */
    public final C7077h getBannerConfigurations() {
        return this.bannerConfigurations;
    }

    /* renamed from: d, reason: from getter */
    public final C7082m getInterstitialConfigurations() {
        return this.interstitialConfigurations;
    }

    /* renamed from: e, reason: from getter */
    public final C7083n getNativeAdConfigurations() {
        return this.nativeAdConfigurations;
    }

    /* renamed from: f, reason: from getter */
    public final C7085p getOfferwallConfigurations() {
        return this.offerwallConfigurations;
    }

    /* renamed from: g, reason: from getter */
    public final C7091v getRewardedVideoConfigurations() {
        return this.rewardedVideoConfigurations;
    }

    /* renamed from: h, reason: from getter */
    public final C7093x getTestSuiteSettings() {
        return this.testSuiteSettings;
    }

    public String toString() {
        return "configurations(\n" + this.rewardedVideoConfigurations + '\n' + this.interstitialConfigurations + '\n' + this.bannerConfigurations + '\n' + this.nativeAdConfigurations + ')';
    }
}
