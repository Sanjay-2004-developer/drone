package com.applovin.impl.sdk.p103c;

import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.sdk.c.a */
/* loaded from: classes.dex */
public class C1708a<T> extends C1709b<T> {
    public static final C1709b<String> aJe = m8705d("afi", "");
    public static final C1709b<Long> aJf = m8705d("afi_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(5)));
    public static final C1709b<String> aJg = m8705d("mediation_endpoint", "https://ms.applovin.com/");
    public static final C1709b<String> aJh = m8705d("mediation_backup_endpoint", "https://ms.applvn.com/");
    public static final C1709b<Long> aJi = m8705d("fetch_next_ad_retry_delay_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(2)));
    public static final C1709b<Long> aJj = m8705d("fetch_next_ad_timeout_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(30)));
    public static final C1709b<Long> aJk = m8705d("fetch_mediation_debugger_info_timeout_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(7)));
    public static final C1709b<Boolean> aJl = m8705d("auto_init_mediation_debugger", true);
    public static final C1709b<String> aJm = m8705d("postback_macros", "{\"{MCODE}\":\"mcode\",\"{BCODE}\":\"bcode\",\"{ICODE}\":\"icode\",\"{SCODE}\":\"scode\"}");
    public static final C1709b<Long> aJn = m8705d("max_signal_provider_latency_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(30)));
    public static final C1709b<Long> aJo = m8705d("default_adapter_timeout_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(10)));
    public static final C1709b<Long> aJp = m8705d("ad_refresh_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(30)));
    public static final C1709b<Long> aJq = m8705d("ad_load_failure_refresh_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(30)));
    public static final C1709b<String> aJr = m8705d("ad_load_failure_refresh_ignore_error_codes", "204");
    public static final C1709b<Long> aJs = m8705d("refresh_ad_on_app_resume_elapsed_threshold_ms", 0L);
    public static final C1709b<Boolean> aJt = m8705d("refresh_ad_view_timer_responds_to_background", true);
    public static final C1709b<Boolean> aJu = m8705d("refresh_ad_view_timer_responds_to_store_kit", true);
    public static final C1709b<Boolean> aJv = m8705d("refresh_ad_view_timer_responds_to_window_visibility_changed", false);
    public static final C1709b<Boolean> aJw = m8705d("avrsponse", false);
    public static final C1709b<Boolean> aJx = m8705d(AppLovinSdkExtraParameterKey.ALLOW_IMMEDIATE_AUTO_REFRESH_PAUSE, false);
    public static final C1709b<Long> aJy = m8705d("fullscreen_display_delay_ms", 0L);
    public static final C1709b<Boolean> aJz = m8705d("susaode", false);
    public static final C1709b<Long> aJA = m8705d("ahdm", 500L);
    public static final C1709b<Long> aJB = m8705d("ad_view_refresh_precache_request_viewability_undesired_flags", 246L);
    public static final C1709b<Boolean> aJC = m8705d("ad_view_refresh_precache_request_enabled", true);
    public static final C1709b<Boolean> aJD = m8705d("ssvaal", false);
    public static final C1709b<Boolean> aJE = m8705d("fabsina", false);
    public static final C1709b<Boolean> aJF = m8705d("fabsiaif", false);
    public static final C1709b<Long> aJG = m8705d("famttl_ms", 0L);
    public static final C1709b<Long> aJH = m8705d("ad_expiration_ms", Long.valueOf(TimeUnit.HOURS.toMillis(4)));
    public static final C1709b<Long> aJI = m8705d("native_ad_expiration_ms", Long.valueOf(TimeUnit.HOURS.toMillis(4)));
    public static final C1709b<Boolean> aJJ = m8705d("rena", true);
    public static final C1709b<Boolean> aJK = m8705d("native_downscale_icon_fix", false);
    public static final C1709b<Long> aJL = m8705d("fullscreen_ad_displayed_timeout_ms", -1L);
    public static final C1709b<Long> aJM = m8705d("freast_ms", -1L);
    public static final C1709b<Long> aJN = m8705d("ad_hidden_timeout_ms", -1L);
    public static final C1709b<Boolean> aJO = m8705d("schedule_ad_hidden_on_ad_dismiss", false);
    public static final C1709b<Boolean> aJP = m8705d("schedule_ad_hidden_on_single_task_app_relaunch", false);
    public static final C1709b<Long> aJQ = m8705d("ad_hidden_on_ad_dismiss_callback_delay_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(1)));
    public static final C1709b<Boolean> aJR = m8705d("proe", false);
    public static final C1709b<Integer> aJS = m8705d("mute_state", 2);
    public static final C1709b<String> aJT = m8705d("saf", "");
    public static final C1709b<String> aJU = m8705d("saui", "");
    public static final C1709b<Integer> aJV = m8705d("mra", -1);
    public static final C1709b<String> aJW = m8705d("mra_af", "INTER,REWARDED,REWARDED_INTER,BANNER,LEADER,MREC");
    public static final C1709b<Boolean> aJX = m8705d("fadiafase", true);
    public static final C1709b<Boolean> aJY = m8705d("fadwvcv", true);
    public static final C1709b<Boolean> aJZ = m8705d("bfarud", false);
    public static final C1709b<Boolean> aKa = m8705d("inacc", Boolean.valueOf(AbstractC1812u.m9889N((List<String>) Arrays.asList("com.textmeinc.textme", "com.textmeinc.freetone", "com.textmeinc.textme3", "com.jaumo", "com.jaumo.casual", "com.pinkapp", "com.jaumo.mature", "com.jaumo.prime", "com.jaumo.gay", "com.jaumo.lesbian"))));
    public static final C1709b<String> aKb = m8705d("pbataipaf", "");
    public static final C1709b<Long> aKc = m8705d("bwt_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(30)));
    public static final C1709b<Long> aKd = m8705d("twt_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(30)));
    public static final C1709b<Long> aKe = m8705d("adiets_sec", Long.valueOf(TimeUnit.MINUTES.toSeconds(1)));
    public static final C1709b<Boolean> aKf = m8705d("fetch_mediated_ad_gzip", true);
    public static final C1709b<Boolean> aKg = m8705d("max_postback_gzip", true);
}
