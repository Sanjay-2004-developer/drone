package com.applovin.impl.sdk.p103c;

import android.net.Uri;
import com.amazon.device.ads.DtbConstants;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.p075b.C1534n;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1807p;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.sdk.c.b */
/* loaded from: classes.dex */
public class C1709b<T> implements Comparable {
    private final T aKj;
    private final String name;
    private static final List<?> aKh = Arrays.asList(Boolean.class, Float.class, Integer.class, Long.class, String.class);
    private static final Map<String, C1709b<?>> aKi = new HashMap(512);
    public static final C1709b<Boolean> aKk = m8705d("is_disabled", false);
    public static final C1709b<String> aKl = m8705d("device_id", "");
    public static final C1709b<Boolean> aKm = m8705d("rss", true);
    public static final C1709b<Boolean> aKn = m8705d("rssoitf", false);
    public static final C1709b<String> aKo = m8705d("device_token", "");
    public static final C1709b<Long> aKp = m8705d("publisher_id", 0L);
    public static final C1709b<Boolean> aKq = m8705d("is_verbose_logging", false);
    public static final C1709b<String> aKr = m8705d("sc", "");
    public static final C1709b<String> aKs = m8705d("sc2", "");
    public static final C1709b<String> aKt = m8705d("sc3", "");
    public static final C1709b<String> aKu = m8705d("server_installed_at", "");
    public static final C1709b<Boolean> aKv = m8705d("pnrc", false);
    public static final C1709b<Boolean> aKw = m8705d("clear_completion_callback_on_failure", false);
    public static final C1709b<Long> aKx = m8705d("sicd_ms", 0L);
    public static final C1709b<Integer> aKy = m8705d("logcat_max_line_size", 1000);
    public static final C1709b<Integer> aKz = m8705d("stps", 2);
    public static final C1709b<Boolean> aKA = m8705d("exception_handler_enabled", true);
    public static final C1709b<Integer> aKB = m8705d("network_thread_count", 2);
    public static final C1709b<Integer> aKC = m8705d("aei", -1);
    public static final C1709b<Integer> aKD = m8705d("mei", -1);
    public static final C1709b<Boolean> aKE = m8705d("bdae", false);
    public static final C1709b<Boolean> aKF = m8705d("tewllm", true);
    public static final C1709b<Boolean> aKG = m8705d("lisvib", false);
    public static final C1709b<Boolean> aKH = m8705d("tewplosda", true);
    public static final C1709b<Boolean> aKI = m8705d("srwbe", false);
    public static final C1709b<Integer> aKJ = m8705d("malaera", -1);
    public static final C1709b<String> aKK = m8705d("eralaf", "");
    public static final C1709b<Boolean> aKL = m8705d("eraziie", false);
    public static final C1709b<String> aKM = m8705d("ps_atu", "");
    public static final C1709b<Boolean> aKN = m8705d("ah_cvc", true);
    public static final C1709b<Boolean> aKO = m8705d("ah_cdde", true);
    public static final C1709b<Boolean> aKP = m8705d("ah_crut", true);
    public static final C1709b<Boolean> aKQ = m8705d("init_omsdk", true);
    public static final C1709b<String> aKR = m8705d("omsdk_partner_name", "applovin");
    public static final C1709b<Boolean> aKS = m8705d("publisher_can_show_consent_dialog", true);
    public static final C1709b<String> aKT = m8705d("consent_dialog_url", "https://assets.applovin.com/gdpr/flow_v1/gdpr-flow-1.html");
    public static final C1709b<Boolean> aKU = m8705d("consent_dialog_immersive_mode_on", false);
    public static final C1709b<Long> aKV = m8705d("consent_dialog_show_from_alert_delay_ms", 450L);
    public static final C1709b<Boolean> aKW = m8705d("alert_consent_for_dialog_rejected", false);
    public static final C1709b<Boolean> aKX = m8705d("alert_consent_for_dialog_closed", false);
    public static final C1709b<Boolean> aKY = m8705d("alert_consent_for_dialog_closed_with_back_button", false);
    public static final C1709b<Boolean> aKZ = m8705d("alert_consent_after_init", false);
    public static final C1709b<Long> aLa = m8705d("alert_consent_after_init_interval_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(5)));
    public static final C1709b<Long> aLb = m8705d("alert_consent_after_dialog_rejection_interval_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(30)));
    public static final C1709b<Long> aLc = m8705d("alert_consent_after_dialog_close_interval_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(5)));
    public static final C1709b<Long> aLd = m8705d("alert_consent_after_dialog_close_with_back_button_interval_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(5)));
    public static final C1709b<Long> aLe = m8705d("alert_consent_after_cancel_interval_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(10)));
    public static final C1709b<Long> aLf = m8705d("alert_consent_reschedule_interval_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(5)));
    public static final C1709b<String> aLg = m8705d("text_alert_consent_title", "Make this App Better and Stay Free!");
    public static final C1709b<String> aLh = m8705d("text_alert_consent_body", "If you don't give us consent to use your data, you will be making our ability to support this app harder, which may negatively affect the user experience.");
    public static final C1709b<String> aLi = m8705d("text_alert_consent_yes_option", "I Agree");
    public static final C1709b<String> aLj = m8705d("text_alert_consent_no_option", "Cancel");
    public static final C1709b<Long> aLk = m8705d("ttc_max_click_duration_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(1)));
    public static final C1709b<Integer> aLl = m8705d("ttc_max_click_distance_dp", 10);
    public static final C1709b<Integer> aLm = m8705d("ttc_acrsv2a", Integer.valueOf(AppLovinTouchToClickListener.ClickRecognitionState.ACTION_DOWN.ordinal()));
    public static final C1709b<Integer> aLn = m8705d("ttc_acrsnv", Integer.valueOf(AppLovinTouchToClickListener.ClickRecognitionState.ACTION_DOWN.ordinal()));
    public static final C1709b<Integer> aLo = m8705d("ttc_acrsa", Integer.valueOf(AppLovinTouchToClickListener.ClickRecognitionState.ACTION_DOWN.ordinal()));
    public static final C1709b<Integer> aLp = m8705d("ttc_acrsn", Integer.valueOf(AppLovinTouchToClickListener.ClickRecognitionState.ACTION_DOWN.ordinal()));
    public static final C1709b<Integer> aLq = m8705d("ttc_edge_buffer_dp", 0);
    public static final C1709b<String> aLr = m8705d("whitelisted_postback_endpoints", "https://prod-a.applovin.com,https://rt.applovin.com/4.0/pix, https://rt.applvn.com/4.0/pix,https://ms.applovin.com/,https://ms.applvn.com/");
    public static final C1709b<String> aLs = m8705d("fetch_settings_endpoint", "https://ms.applovin.com/");
    public static final C1709b<String> aLt = m8705d("fetch_settings_backup_endpoint", "https://ms.applvn.com/");
    public static final C1709b<String> aLu = m8705d("adserver_endpoint", "https://a.applovin.com/");
    public static final C1709b<String> aLv = m8705d("adserver_backup_endpoint", "https://a.applvn.com/");
    public static final C1709b<String> aLw = m8705d("api_endpoint", "https://d.applovin.com/");
    public static final C1709b<String> aLx = m8705d("api_backup_endpoint", "https://d.applvn.com/");
    public static final C1709b<String> aLy = m8705d("event_tracking_endpoint_v2", "https://rt.applovin.com/");
    public static final C1709b<String> aLz = m8705d("event_tracking_backup_endpoint_v2", "https://rt.applvn.com/");
    public static final C1709b<String> aLA = m8705d("token_type_prefixes_r", "4!");
    public static final C1709b<String> aLB = m8705d("token_type_prefixes_arj", "json_v3!");
    public static final C1709b<String> aLC = m8705d("top_level_events", "landing,paused,resumed,cf_start,tos_ok,gdpr_ok,ref,rdf,checkout,iap");
    public static final C1709b<String> aLD = m8705d("valid_super_property_types", String.class.getName() + "," + Integer.class.getName() + "," + Long.class.getName() + "," + Double.class.getName() + "," + Float.class.getName() + "," + Date.class.getName() + "," + Uri.class.getName() + "," + List.class.getName() + "," + Map.class.getName());
    public static final C1709b<Boolean> aLE = m8705d("persist_super_properties", true);
    public static final C1709b<Integer> aLF = m8705d("super_property_string_max_length", 1024);
    public static final C1709b<Integer> aLG = m8705d("super_property_url_max_length", 1024);
    public static final C1709b<Boolean> aLH = m8705d("use_per_format_cache_queues", true);
    public static final C1709b<Boolean> aLI = m8705d("cache_cleanup_enabled", false);
    public static final C1709b<Long> aLJ = m8705d("cache_file_ttl_seconds", Long.valueOf(TimeUnit.DAYS.toSeconds(1)));
    public static final C1709b<Integer> aLK = m8705d("cache_max_size_mb", -1);
    public static final C1709b<String> aLL = m8705d("precache_delimiters", ")]', ");
    public static final C1709b<Boolean> aLM = m8705d("ad_resource_caching_enabled", true);
    public static final C1709b<String> aLN = m8705d("resource_cache_prefix", "https://vid.applovin.com/,https://stage-vid.applovin.com/,https://pdn.applovin.com/,https://stage-pdn.applovin.com/,https://img.applovin.com/,https://stage-img.applovin.com/,https://d.applovin.com/,https://assets.applovin.com/,https://stage-assets.applovin.com/,https://cdnjs.cloudflare.com/,http://vid.applovin.com/,http://stage-vid.applovin.com/,http://pdn.applovin.com/,http://stage-pdn.applovin.com/,http://img.applovin.com/,http://stage-img.applovin.com/,http://d.applovin.com/,http://assets.applovin.com/,http://stage-assets.applovin.com/,http://cdnjs.cloudflare.com/,http://u.appl.vn/,https://u.appl.vn/,https://res.applovin.com/,https://res1.applovin.com/,https://res2.applovin.com/,https://res3.applovin.com/,http://res.applovin.com/,http://res1.applovin.com/,http://res2.applovin.com/,http://res3.applovin.com/");
    public static final C1709b<String> aLO = m8705d("preserved_cached_assets", "sound_off.png,sound_on.png,closeOptOut.png,1381250003_28x28.png,zepto-1.1.3.min.js,jquery-2.1.1.min.js,jquery-1.9.1.min.js,jquery.knob.js");
    public static final C1709b<Integer> aLP = m8705d("resource_max_filename_length", 255);
    public static final C1709b<Boolean> aLQ = m8705d("ccrc", false);
    public static final C1709b<Integer> aLR = m8705d("mcct", 3);
    public static final C1709b<Integer> aLS = m8705d("mchct", 3);
    public static final C1709b<Boolean> aLT = m8705d("dficf", false);
    public static final C1709b<Boolean> aLU = m8705d("decr", false);
    public static final C1709b<Boolean> aLV = m8705d("dcrome", false);
    public static final C1709b<Boolean> aLW = m8705d("dcrobs", false);
    public static final C1709b<Boolean> aLX = m8705d("upcan", false);
    public static final C1709b<Boolean> aLY = m8705d("ugfnfhr", false);
    public static final C1709b<Boolean> aLZ = m8705d("lfeufc", false);
    public static final C1709b<Boolean> aMa = m8705d("pcro", false);
    public static final C1709b<Boolean> aMb = m8705d("efecobt", false);
    public static final C1709b<Boolean> aMc = m8705d("saewib", false);
    public static final C1709b<Long> aMd = m8705d("fsae_ms", -1L);
    public static final C1709b<Boolean> aMe = m8705d("raae", false);
    public static final C1709b<Integer> aMf = m8705d("vr_retry_count_v1", 1);
    public static final C1709b<Integer> aMg = m8705d("cr_retry_count_v1", 1);
    public static final C1709b<String> aMh = m8705d("text_incent_warning_title", "Attention!");
    public static final C1709b<String> aMi = m8705d("text_incent_warning_body", "You won’t get your reward if the video hasn’t finished.");
    public static final C1709b<String> aMj = m8705d("text_incent_warning_close_option", "Close");
    public static final C1709b<String> aMk = m8705d("text_incent_warning_continue_option", "Keep Watching");
    public static final C1709b<String> aMl = m8705d("text_incent_nonvideo_warning_title", "Attention!");
    public static final C1709b<String> aMm = m8705d("text_incent_nonvideo_warning_body", "You won’t get your reward if the game hasn’t finished.");
    public static final C1709b<String> aMn = m8705d("text_incent_nonvideo_warning_close_option", "Close");
    public static final C1709b<String> aMo = m8705d("text_incent_nonvideo_warning_continue_option", "Keep Playing");
    public static final C1709b<Integer> aMp = m8705d("close_button_touch_area", 0);
    public static final C1709b<Integer> aMq = m8705d("close_button_outside_touch_area", 0);
    public static final C1709b<Boolean> aMr = m8705d("creative_debugger_enabled", true);
    public static final C1709b<Long> aMs = m8705d("viewability_adview_imp_delay_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(1)));
    public static final C1709b<Integer> aMt = m8705d("viewability_adview_banner_min_width", Integer.valueOf(DtbConstants.DEFAULT_PLAYER_WIDTH));
    public static final C1709b<Integer> aMu = m8705d("viewability_adview_banner_min_height", Integer.valueOf(AppLovinAdSize.BANNER.getHeight()));
    public static final C1709b<Integer> aMv = m8705d("viewability_adview_mrec_min_width", Integer.valueOf(MaxAdFormat.MREC.getSize().getWidth()));
    public static final C1709b<Integer> aMw = m8705d("viewability_adview_mrec_min_height", Integer.valueOf(MaxAdFormat.MREC.getSize().getHeight()));
    public static final C1709b<Integer> aMx = m8705d("viewability_adview_leader_min_width", 728);
    public static final C1709b<Integer> aMy = m8705d("viewability_adview_leader_min_height", Integer.valueOf(AppLovinAdSize.LEADER.getHeight()));
    public static final C1709b<Integer> aMz = m8705d("viewability_adview_native_min_width", 0);
    public static final C1709b<Integer> aMA = m8705d("viewability_adview_native_min_height", 0);
    public static final C1709b<Float> aMB = m8705d("viewability_adview_min_alpha", Float.valueOf(10.0f));
    public static final C1709b<Long> aMC = m8705d("viewability_timer_min_visible_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(1)));
    public static final C1709b<Long> aMD = m8705d("viewability_timer_interval_ms", 100L);
    public static final C1709b<Integer> aME = m8705d("expandable_close_button_size", 27);
    public static final C1709b<Integer> aMF = m8705d("expandable_h_close_button_margin", 10);
    public static final C1709b<Integer> aMG = m8705d("expandable_t_close_button_margin", 10);
    public static final C1709b<Boolean> aMH = m8705d("expandable_lhs_close_button", false);
    public static final C1709b<Integer> aMI = m8705d("expandable_close_button_touch_area", 0);
    public static final C1709b<Boolean> aMJ = m8705d("iaad", false);
    public static final C1709b<String> aMK = m8705d("js_tag_schemes", "applovin,mopub");
    public static final C1709b<String> aML = m8705d("js_tag_load_success_hosts", "load,load_succeeded");
    public static final C1709b<String> aMM = m8705d("js_tag_load_failure_hosts", "failLoad,load_failed");
    public static final C1709b<Integer> aMN = m8705d("auxiliary_operations_threads", 1);
    public static final C1709b<Long> aMO = m8705d("fullscreen_ad_pending_display_state_timeout_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(10)));
    public static final C1709b<Long> aMP = m8705d("fullscreen_ad_showing_state_timeout_ms", Long.valueOf(TimeUnit.MINUTES.toMillis(2)));
    public static final C1709b<Boolean> aMQ = m8705d("lhs_close_button_video", false);
    public static final C1709b<Integer> aMR = m8705d("close_button_right_margin_video", 4);
    public static final C1709b<Integer> aMS = m8705d("close_button_size_video", 30);
    public static final C1709b<Integer> aMT = m8705d("close_button_top_margin_video", 8);
    public static final C1709b<Integer> aMU = m8705d("video_countdown_clock_margin", 10);
    public static final C1709b<Integer> aMV = m8705d("video_countdown_clock_gravity", 83);
    public static final C1709b<Integer> aMW = m8705d("countdown_clock_size", 32);
    public static final C1709b<Integer> aMX = m8705d("countdown_clock_stroke_size", 4);
    public static final C1709b<Integer> aMY = m8705d("countdown_clock_text_size", 28);
    public static final C1709b<Boolean> aMZ = m8705d("draw_countdown_clock", true);
    public static final C1709b<Long> aNa = m8705d("inter_display_delay", 200L);
    public static final C1709b<Long> aNb = m8705d("maximum_close_button_delay_seconds", 999L);
    public static final C1709b<Boolean> aNc = m8705d("respect_close_button", true);
    public static final C1709b<Boolean> aNd = m8705d("lhs_skip_button", true);
    public static final C1709b<Boolean> aNe = m8705d("mute_controls_enabled", false);
    public static final C1709b<Boolean> aNf = m8705d("allow_user_muting", true);
    public static final C1709b<Boolean> aNg = m8705d("mute_videos", false);
    public static final C1709b<Boolean> aNh = m8705d("show_mute_by_default", false);
    public static final C1709b<Boolean> aNi = m8705d("mute_with_user_settings", true);
    public static final C1709b<Integer> aNj = m8705d("mute_button_size", 32);
    public static final C1709b<Integer> aNk = m8705d("mute_button_margin", 10);
    public static final C1709b<Integer> aNl = m8705d("mute_button_gravity", 85);
    public static final C1709b<Long> aNm = m8705d("progress_bar_step", 25L);
    public static final C1709b<Integer> aNn = m8705d("progress_bar_scale", 10000);
    public static final C1709b<Integer> aNo = m8705d("progress_bar_vertical_padding", -8);
    public static final C1709b<Integer> aNp = m8705d("vs_buffer_indicator_size", 50);
    public static final C1709b<Boolean> aNq = m8705d("video_zero_length_as_computed", false);
    public static final C1709b<Long> aNr = m8705d("set_poststitial_muted_initial_delay_ms", 500L);
    public static final C1709b<Boolean> aNs = m8705d("fasuic", true);
    public static final C1709b<Boolean> aNt = m8705d("fsahrpg", true);
    public static final C1709b<Boolean> aNu = m8705d("eaafrwsoa", true);
    public static final C1709b<Long> aNv = m8705d("postitial_progress_bar_step_ms", 25L);
    public static final C1709b<Boolean> aNw = m8705d("postitial_progress_bar_on_bottom", true);
    public static final C1709b<Integer> aNx = m8705d("postitial_progress_bar_vertical_padding", -8);
    public static final C1709b<Integer> aNy = m8705d("postitial_progress_bar_scale", 10000);
    public static final C1709b<Boolean> aNz = m8705d("sutfaa", true);
    public static final C1709b<Boolean> aNA = m8705d("fahosu", false);
    public static final C1709b<Boolean> aNB = m8705d("nsuttcl", false);
    public static final C1709b<Integer> aNC = m8705d("submit_postback_timeout", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(10)));
    public static final C1709b<Integer> aND = m8705d("submit_postback_retries", 4);
    public static final C1709b<Integer> aNE = m8705d("max_postback_attempts", 3);
    public static final C1709b<Integer> aNF = m8705d("max_persisted_postbacks", 100);
    public static final C1709b<Integer> aNG = m8705d("submit_web_tracker_timeout", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(7)));
    public static final C1709b<Boolean> aNH = m8705d("sossp", false);
    public static final C1709b<Boolean> aNI = m8705d("spp", true);
    public static final C1709b<Boolean> aNJ = m8705d("retry_on_all_errors", false);
    public static final C1709b<Integer> aNK = m8705d("get_retry_delay_v1", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(10)));
    public static final C1709b<Integer> aNL = m8705d("http_connection_timeout", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(30)));
    public static final C1709b<Integer> aNM = m8705d("http_socket_timeout", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(20)));
    public static final C1709b<Boolean> aNN = m8705d("force_ssl", false);
    public static final C1709b<Integer> aNO = m8705d("fetch_ad_connection_timeout", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(30)));
    public static final C1709b<Integer> aNP = m8705d("fetch_ad_retry_count_v1", 1);
    public static final C1709b<Boolean> aNQ = m8705d("faer", false);
    public static final C1709b<Boolean> aNR = m8705d("faroae", false);
    public static final C1709b<Integer> aNS = m8705d("submit_data_retry_count_v1", 1);
    public static final C1709b<Integer> aNT = m8705d("response_buffer_size", 16000);
    public static final C1709b<Integer> aNU = m8705d("fetch_basic_settings_connection_timeout_ms", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(10)));
    public static final C1709b<Integer> aNV = m8705d("fetch_basic_settings_retry_count", 3);
    public static final C1709b<Boolean> aNW = m8705d("fetch_basic_settings_on_reconnect", false);
    public static final C1709b<Boolean> aNX = m8705d("skip_fetch_basic_settings_if_not_connected", false);
    public static final C1709b<Integer> aNY = m8705d("fetch_basic_settings_retry_delay_ms", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(2)));
    public static final C1709b<Boolean> aNZ = m8705d("idflrwbe", false);
    public static final C1709b<Boolean> aOa = m8705d("falawpr", false);
    public static final C1709b<Boolean> aOb = m8705d("sort_query_parameters", false);
    public static final C1709b<Long> aOc = m8705d("communicator_request_timeout_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(10)));
    public static final C1709b<Integer> aOd = m8705d("communicator_request_retry_count", 3);
    public static final C1709b<Long> aOe = m8705d("communicator_request_retry_delay_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(2)));
    public static final C1709b<Long> aOf = m8705d("rfbsd_ms", -1L);
    public static final C1709b<Long> aOg = m8705d("ehkpd_ms", 500L);
    public static final C1709b<Boolean> aOh = m8705d("rironc", false);
    public static final C1709b<Boolean> aOi = m8705d("rroncbd", false);
    public static final C1709b<Long> aOj = m8705d("wverc_ms", Long.valueOf(TimeUnit.SECONDS.toMillis(5)));
    public static final C1709b<Integer> aOk = m8705d("ad_session_minutes", 60);
    public static final C1709b<Boolean> aOl = m8705d("session_tracking_cooldown_on_event_fire", true);
    public static final C1709b<Long> aOm = m8705d("session_tracking_resumed_cooldown_minutes", 90L);
    public static final C1709b<Long> aOn = m8705d("session_tracking_paused_cooldown_minutes", 90L);
    public static final C1709b<Boolean> aOo = m8705d("dc_v2", false);
    public static final C1709b<Boolean> aOp = m8705d("dce", true);
    public static final C1709b<Boolean> aOq = m8705d("qq", false);
    public static final C1709b<Boolean> aOr = m8705d("qq1", true);
    public static final C1709b<Boolean> aOs = m8705d("qq2", true);
    public static final C1709b<Boolean> aOt = m8705d("qq3", true);
    public static final C1709b<Boolean> aOu = m8705d("qq4", true);
    public static final C1709b<Boolean> aOv = m8705d("qq5", true);
    public static final C1709b<Boolean> aOw = m8705d("qq6", true);
    public static final C1709b<Boolean> aOx = m8705d("qq7", true);
    public static final C1709b<Boolean> aOy = m8705d("qq8", true);
    public static final C1709b<Boolean> aOz = m8705d("qq9", false);
    public static final C1709b<Boolean> aOA = m8705d("qq10", true);
    public static final C1709b<Boolean> aOB = m8705d("qq11", true);
    public static final C1709b<Boolean> aOC = m8705d("pui", true);
    public static final C1709b<String> aOD = m8705d("plugin_version", "");
    public static final C1709b<Boolean> aOE = m8705d("hgn", true);
    public static final C1709b<Boolean> aOF = m8705d("cso", true);
    public static final C1709b<Boolean> aOG = m8705d("cfs", true);
    public static final C1709b<Boolean> aOH = m8705d("cmi", true);
    public static final C1709b<Boolean> aOI = m8705d("crat", true);
    public static final C1709b<Boolean> aOJ = m8705d("cvs", true);
    public static final C1709b<Boolean> aOK = m8705d("caf", true);
    public static final C1709b<Boolean> aOL = m8705d("cf", true);
    public static final C1709b<Boolean> aOM = m8705d("cmtl", true);
    public static final C1709b<Boolean> aON = m8705d("cnr", true);
    public static final C1709b<Boolean> aOO = m8705d("ccr", false);
    public static final C1709b<Boolean> aOP = m8705d("adr", true);
    public static final C1709b<Float> aOQ = m8705d("volume_normalization_factor", Float.valueOf(6.6666665f));
    public static final C1709b<Boolean> aOR = m8705d("system_user_agent_collection_enabled", false);
    public static final C1709b<Boolean> aOS = m8705d(AppLovinSdkExtraParameterKey.USER_AGENT_COLLECTION_ENABLED, false);
    public static final C1709b<Boolean> aOT = m8705d("collect_device_angle", true);
    public static final C1709b<Boolean> aOU = m8705d("collect_device_movement", true);
    public static final C1709b<Boolean> aOV = m8705d("cipc", true);
    public static final C1709b<Float> aOW = m8705d("movement_degradation", Float.valueOf(0.75f));
    public static final C1709b<Integer> aOX = m8705d("device_sensor_period_ms", 250);
    public static final C1709b<Boolean> aOY = m8705d("idcw", false);
    public static final C1709b<Integer> aOZ = m8705d("fetch_basic_settings_delay_ms", 1500);
    public static final C1709b<String> aPa = m8705d("mps", "");
    public static final C1709b<Integer> aPb = m8705d("mpsl", 3);
    public static final C1709b<String> aPc = m8705d("mpis", "com.applovin,dalvik,java,android,com.android");
    public static final C1709b<Boolean> aPd = m8705d("cmps", false);
    public static final C1709b<Integer> aPe = m8705d("dcttl_1_seconds", 5);
    public static final C1709b<Integer> aPf = m8705d("dcttl_2_seconds", 30);
    public static final C1709b<Integer> aPg = m8705d("dcttl_3_seconds", Integer.valueOf((int) TimeUnit.MINUTES.toSeconds(1)));
    public static final C1709b<Integer> aPh = m8705d("dcttl_4_seconds", Integer.valueOf((int) TimeUnit.MINUTES.toSeconds(30)));
    public static final C1709b<Integer> aPi = m8705d("dcttl_5_seconds", Integer.valueOf((int) TimeUnit.HOURS.toSeconds(1)));
    public static final C1709b<Integer> aPj = m8705d("dcttl_6_seconds", Integer.valueOf((int) TimeUnit.DAYS.toSeconds(1)));
    public static final C1709b<Boolean> aPk = m8705d("cclia", true);
    public static final C1709b<Long> aPl = m8705d("lccdm", 10L);
    public static final C1709b<Integer> aPm = m8705d("lmfd", 2);
    public static final C1709b<Boolean> aPn = m8705d("is_track_ad_info", true);
    public static final C1709b<Integer> aPo = m8705d("submit_ad_stats_max_count", 500);
    public static final C1709b<String> aPp = m8705d("vast_image_html", "<html><head><style>html,body{height:100%;width:100%}body{background-image:url({SOURCE});background-repeat:no-repeat;background-size:contain;background-position:center;}a{position:absolute;top:0;bottom:0;left:0;right:0}</style></head><body><a href=\"applovin://com.applovin.sdk/adservice/track_click_now\"></a></body></html>");
    public static final C1709b<String> aPq = m8705d("vast_link_html", "<html><head><style>html,body,iframe{height:100%;width:100%;}body{margin:0}iframe{border:0;overflow:hidden;position:absolute}</style></head><body><iframe src={SOURCE} frameborder=0></iframe></body></html>");
    public static final C1709b<Integer> aPr = m8705d("vast_max_response_length", 640000);
    public static final C1709b<Integer> aPs = m8705d("vast_max_wrapper_depth", 5);
    public static final C1709b<String> aPt = m8705d("vast_unsupported_video_extensions", "ogv,flv");
    public static final C1709b<String> aPu = m8705d("vast_unsupported_video_types", "video/ogg,video/x-flv");
    public static final C1709b<Boolean> aPv = m8705d("vast_validate_with_extension_if_no_video_type", true);
    public static final C1709b<Integer> aPw = m8705d("vast_video_selection_policy", Integer.valueOf(C1534n.a.MEDIUM.ordinal()));
    public static final C1709b<Integer> aPx = m8705d("vast_wrapper_resolution_retry_count_v1", 1);
    public static final C1709b<Integer> aPy = m8705d("vast_wrapper_resolution_connection_timeout", Integer.valueOf((int) TimeUnit.SECONDS.toMillis(30)));
    public static final C1709b<Integer> aPz = m8705d("vast_industry_icon_max_size", 20);
    public static final C1709b<Integer> aPA = m8705d("vast_industry_icon_margin", 12);
    public static final C1709b<Integer> aPB = m8705d("vast_industry_icon_gravity", 85);
    public static final C1709b<Integer> aPC = m8705d("vast_native_mute_button_size", 24);
    public static final C1709b<Integer> aPD = m8705d("vast_native_play_pause_button_size", 24);
    public static final C1709b<Integer> aPE = m8705d("vast_native_video_widget_padding", 6);
    public static final C1709b<Float> aPF = m8705d("vast_native_video_widget_alpha", Float.valueOf(0.5f));
    public static final C1709b<Boolean> aPG = m8705d("vast_native_video_widgets_enabled", true);
    public static final C1709b<Boolean> aPH = m8705d("vast_replay_video_upon_completion", true);
    public static final C1709b<Integer> aPI = m8705d("vast_replay_icon_size", 64);
    public static final C1709b<Boolean> aPJ = m8705d("vcjfhr", false);
    public static final C1709b<String> aPK = m8705d("vcjfhrr", "(?:<|%3C)script[^>]*src=\"(https[^\"]*\\.js[^\"]*)\".*?(?:>|%3E)");
    public static final C1709b<Boolean> aPL = m8705d("ree", true);
    public static final C1709b<Integer> aPM = m8705d("ree_t", Integer.valueOf(C1807p.a.DEFAULT.getValue()));
    public static final C1709b<Boolean> aPN = m8705d("btee", true);
    public static final C1709b<Integer> aPO = m8705d("btet", Integer.valueOf(C1807p.a.DEFAULT.getValue()));
    public static final C1709b<Boolean> aPP = m8705d("reetoa", false);
    public static final C1709b<Integer> aPQ = m8705d("reet_msfs", Integer.valueOf(C1807p.a.DEFAULT.getValue()));
    public static final C1709b<Integer> aPR = m8705d("reet_msma", Integer.valueOf(C1807p.a.V2.getValue()));
    public static final C1709b<Integer> aPS = m8705d("reet_msmd", Integer.valueOf(C1807p.a.DEFAULT.getValue()));
    public static final C1709b<Integer> aPT = m8705d("reet_asfp", Integer.valueOf(C1807p.a.DEFAULT.getValue()));
    public static final C1709b<Integer> aPU = m8705d("reet_asfg", Integer.valueOf(C1807p.a.DEFAULT.getValue()));
    public static final C1709b<Integer> aPV = m8705d("reet_aset", Integer.valueOf(C1807p.a.DEFAULT.getValue()));
    public static final C1709b<Integer> aPW = m8705d("reet_esdi", Integer.valueOf(C1807p.a.DEFAULT.getValue()));
    public static final C1709b<Integer> aPX = m8705d("reet_esrp", Integer.valueOf(C1807p.a.DEFAULT.getValue()));
    public static final C1709b<Boolean> aPY = m8705d("apdra", false);
    public static final C1709b<Boolean> aPZ = m8705d("apdrfs", false);
    public static final C1709b<Boolean> aQa = m8705d("apdrma", false);
    public static final C1709b<Boolean> aQb = m8705d("apdrmd", false);
    public static final C1709b<Boolean> aQc = m8705d("apdrfa", false);
    public static final C1709b<Boolean> aQd = m8705d("apdrev", false);
    public static final C1709b<Boolean> aQe = m8705d("apdrdi", false);
    public static final C1709b<Boolean> aQf = m8705d("apdrrp", false);
    public static final C1709b<Long> aQg = m8705d("server_timestamp_ms", 0L);
    public static final C1709b<Long> aQh = m8705d("device_timestamp_ms", 0L);
    public static final C1709b<Integer> aQi = m8705d("gzip_min_length", 0);
    public static final C1709b<Boolean> aQj = m8705d("gzip_encoding_default", false);
    public static final C1709b<Boolean> aQk = m8705d("fetch_settings_gzip", false);
    public static final C1709b<Boolean> aQl = m8705d("device_init_gzip", false);
    public static final C1709b<Boolean> aQm = m8705d("fetch_ad_gzip", false);
    public static final C1709b<Boolean> aQn = m8705d("event_tracking_gzip", false);
    public static final C1709b<Boolean> aQo = m8705d("reward_postback_gzip", false);
    public static final C1709b<Boolean> aQp = m8705d("handle_render_process_gone", true);
    public static final C1709b<Boolean> aQq = m8705d("rworpg", true);
    public static final C1709b<Boolean> aQr = m8705d("fdadaomr", true);
    public static final C1709b<Boolean> aQs = m8705d("teorpc", false);
    public static final C1709b<Boolean> aQt = m8705d("set_webview_render_process_client", false);
    public static final C1709b<Boolean> aQu = m8705d("disable_webview_hardware_acceleration", false);
    public static final C1709b<Boolean> aQv = m8705d("anr_detection_enabled", false);
    public static final C1709b<Long> aQw = m8705d("anr_trigger_millis", 4000L);
    public static final C1709b<Long> aQx = m8705d("anr_touch_millis", 3000L);
    public static final C1709b<Long> aQy = m8705d("anr_check_millis", 3000L);
    public static final C1709b<Boolean> aQz = m8705d("uobid", true);
    public static final C1709b<Boolean> aQA = m8705d("bvde", false);
    public static final C1709b<Long> aQB = m8705d("bvdidm", 1000L);
    public static final C1709b<Long> aQC = m8705d("bvdim", 4000L);
    public static final C1709b<Integer> aQD = m8705d("bvdrs", 10);
    public static final C1709b<Integer> aQE = m8705d("bvdct", 230);
    public static final C1709b<Boolean> aQF = m8705d("bvad", false);
    public static final C1709b<Boolean> aQG = m8705d("bvebb", true);
    public static final C1709b<Boolean> aQH = m8705d("bvscb", true);
    public static final C1709b<Boolean> aQI = m8705d("apsobt", true);
    public static final C1709b<Integer> aQJ = m8705d("tmtp", 1);
    public static final C1709b<Integer> aQK = m8705d("ntp", 5);
    public static final C1709b<Boolean> aQL = m8705d("uwtm", false);
    public static final C1709b<Boolean> aQM = m8705d("dwvvb", false);
    public static final C1709b<Boolean> aQN = m8705d("stcpc", true);
    public static final C1709b<Boolean> aQO = m8705d("stcic", true);
    public static final C1709b<Boolean> aQP = m8705d("ueeem", false);
    public static final C1709b<Boolean> aQQ = m8705d("upspfopsu", false);
    public static final C1709b<Boolean> aQR = m8705d("clacaf", false);
    public static final C1709b<Boolean> aQS = m8705d("qjscwwvl", false);
    public static final C1709b<String> aQT = m8705d("config_consent_dialog_state", "unknown");
    public static final C1709b<String> aQU = m8705d("country_code", "");
    public static final C1709b<String> aQV = m8705d("consent_flow_doc_url", "https://dash.applovin.com/documentation/mediation/android/getting-started/integration#enabling-max-built-in-consent-flow");
    public static final C1709b<String> aQW = m8705d("consent_flow_unity_doc_url", "https://dash.applovin.com/documentation/mediation/unity/getting-started/integration#max-built-in-consent-flow");
    public static final C1709b<Integer> aQX = m8705d("cfadtml", 20);
    public static final C1709b<Boolean> aQY = m8705d("ps_etr", false);
    public static final C1709b<Long> aQZ = m8705d("ps_tri_ms", Long.valueOf(TimeUnit.DAYS.toMillis(7)));
    public static final C1709b<Long> aRa = m8705d("ps_ftri_ms", -1L);
    public static final C1709b<Boolean> aRb = m8705d("ps_sroftr", false);
    public static final C1709b<Boolean> aRc = m8705d("ps_sroftrof", false);
    public static final C1709b<Boolean> aRd = m8705d("communicator_enabled", true);
    public static final C1709b<Boolean> aRe = m8705d("adse", true);

    public C1709b(String str, T t) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified");
        }
        if (t == null) {
            throw new IllegalArgumentException("No default value specified");
        }
        this.name = str;
        this.aKj = t;
    }

    public String getName() {
        return this.name;
    }

    /* renamed from: JD */
    public T m8706JD() {
        return this.aKj;
    }

    /* renamed from: af */
    public T m8707af(Object obj) {
        return (T) this.aKj.getClass().cast(obj);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (!(obj instanceof C1709b)) {
            return 0;
        }
        return this.name.compareTo(((C1709b) obj).getName());
    }

    /* renamed from: d */
    protected static <T> C1709b<T> m8705d(String str, T t) {
        if (t == null) {
            throw new IllegalArgumentException("No default value specified");
        }
        if (!aKh.contains(t.getClass())) {
            throw new IllegalArgumentException("Unsupported value type: " + t.getClass());
        }
        C1709b<T> c1709b = new C1709b<>(str, t);
        Map<String, C1709b<?>> map = aKi;
        if (map.containsKey(str)) {
            throw new IllegalArgumentException("Setting has already been used: " + str);
        }
        map.put(str, c1709b);
        return c1709b;
    }

    /* renamed from: JE */
    public static Collection<C1709b<?>> m8704JE() {
        return Collections.synchronizedCollection(aKi.values());
    }
}
