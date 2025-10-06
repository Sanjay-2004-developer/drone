package com.applovin.impl.sdk.p103c;

import java.util.HashSet;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.applovin.impl.sdk.c.d */
/* loaded from: classes.dex */
public class C1711d<T> {
    private final Class<T> aRT;
    private final String name;
    public static final C1711d<String> aRh = new C1711d<>("com.applovin.sdk.impl.isFirstRun", String.class);
    public static final C1711d<Boolean> aRi = new C1711d<>("com.applovin.sdk.launched_before", Boolean.class);
    public static final C1711d<String> aRj = new C1711d<>("com.applovin.sdk.latest_installed_version", String.class);
    public static final C1711d<Long> aRk = new C1711d<>("com.applovin.sdk.install_date", Long.class);
    public static final C1711d<String> aRl = new C1711d<>("com.applovin.sdk.user_id", String.class);
    public static final C1711d<String> aRm = new C1711d<>("com.applovin.sdk.compass_id", String.class);
    public static final C1711d<String> aRn = new C1711d<>("com.applovin.sdk.compass_random_token", String.class);
    public static final C1711d<String> aRo = new C1711d<>("com.applovin.sdk.applovin_random_token", String.class);
    public static final C1711d<String> aRp = new C1711d<>("com.applovin.sdk.device_test_group", String.class);
    public static final C1711d<Boolean> aRq = new C1711d<>("com.applovin.sdk.compliance.has_user_consent", Boolean.class);
    public static final C1711d<Boolean> aRr = new C1711d<>("com.applovin.sdk.compliance.is_age_restricted_user", Boolean.class);
    public static final C1711d<Boolean> aRs = new C1711d<>("com.applovin.sdk.compliance.is_do_not_sell", Boolean.class);
    public static final C1711d<Boolean> aRt = new C1711d<>("com.applovin.sdk.has_seen_but_not_accepted_privacy_policy", Boolean.class);
    public static final C1711d<?> aRu = new C1711d<>("IABTCF_CmpSdkID", Object.class);
    public static final C1711d<?> aRv = new C1711d<>("IABTCF_CmpSdkVersion", Object.class);
    public static final C1711d<?> aRw = new C1711d<>("IABTCF_gdprApplies", Object.class);
    public static final C1711d<String> aRx = new C1711d<>("IABTCF_TCString", String.class);
    public static final C1711d<String> aRy = new C1711d<>("IABTCF_AddtlConsent", String.class);
    public static final C1711d<String> aRz = new C1711d<>("IABTCF_VendorConsents", String.class);
    public static final C1711d<String> aRA = new C1711d<>("IABTCF_VendorLegitimateInterests", String.class);
    public static final C1711d<String> aRB = new C1711d<>("IABTCF_PurposeConsents", String.class);
    public static final C1711d<String> aRC = new C1711d<>("IABTCF_PurposeLegitimateInterests", String.class);
    public static final C1711d<String> aRD = new C1711d<>("com.applovin.sdk.stats", String.class);
    public static final C1711d<HashSet> aRE = new C1711d<>("com.applovin.sdk.task.stats", HashSet.class);
    public static final C1711d<String> aRF = new C1711d<>("com.applovin.sdk.network_response_code_mapping", String.class);
    public static final C1711d<String> aRG = new C1711d<>("com.applovin.sdk.event_tracking.super_properties", String.class);
    public static final C1711d<HashSet> aRH = new C1711d<>("com.applovin.sdk.ad.stats", HashSet.class);
    public static final C1711d<Integer> aRI = new C1711d<>("com.applovin.sdk.last_video_position", Integer.class);
    public static final C1711d<Boolean> aRJ = new C1711d<>("com.applovin.sdk.should_resume_video", Boolean.class);
    public static final C1711d<String> aRK = new C1711d<>("com.applovin.sdk.mediation.signal_providers", String.class);
    public static final C1711d<String> aRL = new C1711d<>("com.applovin.sdk.mediation.auto_init_adapters", String.class);
    public static final C1711d<String> aRM = new C1711d<>("com.applovin.sdk.persisted_data", String.class);
    public static final C1711d<String> aRN = new C1711d<>("com.applovin.sdk.mediation_provider", String.class);
    public static final C1711d<Boolean> aRO = new C1711d<>("com.applovin.sdk.mediation.test_mode_enabled", Boolean.class);
    public static final C1711d<String> aRP = new C1711d<>("com.applovin.sdk.user_agent", String.class);
    public static final C1711d<String> aRQ = new C1711d<>("com.applovin.sdk.last_os_version_user_agent_collected_for", String.class);
    public static final C1711d<String> aRR = new C1711d<>("com.taboola.api.user_id", String.class);
    public static final C1711d<Long> aRS = new C1711d<>("com.taboola.api.user_id_creation_date", Long.class);

    public C1711d(String str, Class<T> cls) {
        this.name = str;
        this.aRT = cls;
    }

    public String getName() {
        return this.name;
    }

    /* renamed from: JJ */
    public Class<T> m8719JJ() {
        return this.aRT;
    }

    public String toString() {
        return "Key{name='" + this.name + "', type=" + this.aRT + AbstractJsonLexerKt.END_OBJ;
    }
}
