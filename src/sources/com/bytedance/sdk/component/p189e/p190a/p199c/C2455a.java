package com.bytedance.sdk.component.p189e.p190a.p199c;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f;
import com.bytedance.sdk.component.p189e.p190a.p195b.C2453d;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import com.bytedance.sdk.component.p189e.p190a.p200d.p201a.C2460a;
import com.google.android.gms.ads.AdError;
import com.ironsource.mediationsdk.utils.C7152n;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.p424ui.AdActivity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: EventDebugUtils.java */
/* renamed from: com.bytedance.sdk.component.e.a.c.a */
/* loaded from: classes2.dex */
public class C2455a {

    /* renamed from: a */
    private static final LinkedList<String> f8455a = new LinkedList<>();

    /* renamed from: b */
    private static final LinkedList<String> f8456b = new LinkedList<>();

    /* renamed from: c */
    private static final LinkedList<String> f8457c = new LinkedList<>();

    /* renamed from: d */
    private static final LinkedList<String> f8458d = new LinkedList<>();

    /* renamed from: e */
    private static final Map<String, Integer> f8459e = new HashMap();

    /* renamed from: f */
    private static HashMap<String, Integer> f8460f = null;

    /* renamed from: g */
    private static String f8461g = "upload_init";

    /* renamed from: h */
    private static int f8462h = 0;

    /* renamed from: i */
    private static int f8463i = 0;

    /* renamed from: a */
    public static String m13011a(int i2) {
        switch (i2) {
            case 1:
                return "flush once";
            case 2:
                return "flush memory db";
            case 3:
                return "flush memory";
            case 4:
                return "new event";
            case 5:
                return "server busy";
            case 6:
                return "empty message";
            case 7:
                return "net error";
            default:
                return "default";
        }
    }

    /* renamed from: a */
    public static void m13013a() {
        if (f8460f != null) {
            return;
        }
        String[] strArr = {"first_view", "open_splash", "ad_landing_webview_init", "show_failed_topview", "adstyle_template_show", "splash_init_monitor_first", "download_video_succeed", "shake_skip", "receive", "video_over_auto", "render_time", "splash_ad", "preload_start", CampaignEx.JSON_NATIVE_VIDEO_MUTE, "covered", "download_image_failed", "splash_init_monitor_all", "preload_success_time", "download_video_start_sdk", "download_video_count", "not_showing_reason", "download_image_succeed", "load_video_success", "launch_covered", "download_video_prepare", "download_video_start", "boarding", "ad_wap_stat", "splash_pick", "preload_fail", "should_show", "adstyle_template_fill", CampaignEx.JSON_NATIVE_VIDEO_UNMUTE, "preload_success", "show_failed", "stop_showing_monitor", "download_video_no_download", "track_url", "download_creative_duration", "adstyle_template_render", "download_video_count_splash_sdk", "landing_preload_finish", "adstyle_template_load", "load_ad_duration", "client_false_show", "client_false", "download_video_failed", "data_invalid", "topview_boarding", "topview_start_download", "topview_show_confirmed", "splash_start_download", "topview_show_rejected", "splash_no_download", "redownload_video_count", "topview_other_show", "topview_no_download", "ad_selected", "invalid_model", "topview_deliver", "ad_no_selected", "topview_ad_download_retry_label", AdActivity.REQUEST_KEY_EXTRA, C7152n.f16851Y1, "parse_finished", "front_performance", "ad_resp", "ad_resp_nodata", "preload_finish", "transit_show", "splash_switch", "block_splash_F2", "render_picture_time", "network_type", "play_start_error", "load_video_error", "render_picture_timeout", "py_loading_success", "download_status", "first_screen_load_finish", "landing_preload_failed", "data_received", "preload_result", "show_result", "reponse", "valid_time", "brand_satefy_context", "topview_ad_link_fail_label", "end_feed_request", "start_feed_request", "set_feed_data", "delayinstall_conflict_with_back_dialog", "clean_fetch_apk_head_failed", "cleanspace_download_after_quite_clean", "fps_too_low", "open_policy", "landing_perf_stats", "preload_topview", "show_effect_start", "dislike_monitor", "hour_show", "hour_skip", "triggered", "click_sound_switch", "enter_loft", "download_resume", "install_view_result", "contiguous_ad_event", "contiguous_ad_remove_event", "report_monitor", "open_landing_blank", "dynamic_ad", "report_load_failed", "ad_download_failed", "download_video_start_first_sdk", "splash_receive", "video_play", "clean_fetch_apk_head_switch_close", "label_external_permission", "pause_reserve_wifi_switch_status", "landing_download_dialog_show", "download_connect", "download_uncompleted", "pause_reserve_wifi_dialog_show", "download_io", "pause_reserve_wifi_confirm", "skvc_load_time", "segment_io", "click_no", "pause_reserve_wifi_cancel_on_wifi", "udp_stop", "mma_url", "error_save_sp", "download_notification_try_show", "ttd_pref_monitor", "item_above_the_fold_stay_time", "ttdownloader_unity", "bdad_query_log", "bdad_load_finish", "bdad_load", "bdad_load_fail", AdError.UNDEFINED_DOMAIN, "valid_stock", "show_filter", "splash_pk_result", "endcard_page_info", "page_on_create", "statistics_feed_docker", "show_search_card_word", "ad_new_video_render_start_label", "ad_new_video_play_start_label", "ad_new_video_ad_patch_data_set_null_label", "ad_new_video_ad_patch_play_label", "ad_new_video_ad_patch_render_label", "debug_touch_start", "try_second_request", "egg_unzip_success", "tap_2", "anti_0_result", "anti_2_result", "egg_unzip_no_start", "preload_no_start", "bind_impression_212202", "guide_auth_dialog_cancel", "show_im_entry", "sub_reco_impression_v2", "sync_request_log_mask", "no_send_sync_request", "load_timeout", "send_sync_request", "sync_request_not_show", "show_subv_tt_video_food", "track", "custom_event", "rd_landing_page_stat", "update_local_data", "showlimit", "upload_result", "debug_othershow", "debug_otherclick", "ad_show_time", "push_launch", "union_send_duplicate", "mnpl_js_finish_load", "mnpl_resource_finish_load", "mnpl_material_render_timeout", "mnpl_render_timing", "mnpl_vedio_interactive_timegap", "click_non_rectify_area", "start_impression", "end_impression", "picture_render_time", "splash_stop_show", "skip_post", "skan_show_start", "skan_show_end", "load_video_start", "rifle_ad_monitor", "download_video_redownload", "splash_video_quality", "splash_video_end", "splash_video_pause", "splash_video_failed", "adtrace_start_clear", "adtrace_clear_past_data", "adtrace_end_clear", "adtrace_write_success", "adtrace_write_failed", "adtrace_read_result", "adtrace_read_success", "adtrace_read_failed", "pick_model", "cache_model", "adtrace_reparse_file", "deeplink_failed_all", "ad_live_degenerate", "ad_live_miss", "live_play_fail", "sko_show_success", "sko_show_fail", "commerce_apps_open", "commerce_apps_jump", "pic_card_show", "live_ad_card_render_finish", "adtrace_select", "received_card_status", "live_ad_page_load_success", "mp_download_result", "download_video_cancel", "jump_count", "adtrace_try_show", "show_cart_entrance", "live_ad_page_load_fail", "click_interacted", "pop_up", "pop_up_cancel", "stream_loadtime", "mnpl_guide_comp_render", "thirdquartile", "customer_feed_pause", "customer_play_start", "customer_feed_break", "click_area_log", "customer_feed_continue", "customer_feed_play", "mnpl_resource_start_preload", "mnpl_resource_finish_preload", "customer_feed_over", "get_preload_ad", "web_inspect_status", "web_report_status", "preload_begin", "preload_end", "open_begin", "open_end", "pangle_live_sdk_monitor", "success", "rifle_load_state", "rifle_uri_load_state", "component_init", "component_release", "ad_lynx_download_sendAdLog", "dynamic2_render", "lynx_card_show", "pop_up_download", "live_shelf_commodity_show", "unity_fe_click", "enter_ads_explain", "adx_ads_switch", "personal_ads_switch", "qc_product_picture_cancel", "qc_product_picture_save", "qc_product_picture_press", "qc_product_detail_show", "qc_price_instruction_click", "qc_edit_sku_num_click", "service_description_page_duration", "enter_business_qualification_page ", "service_description_page_show", "order_words_fe", "qc_payment_mode_show", "qc_click_ali_pay", "qc_district_addr_click", "qc_auto_information_add", "qc_dial_consult_cancel_btn_click", "qc_dial_consult_show", "qc_maomadeng_click", "qc_maomadeng_show", "slide_product_big_picture", "qc_service_description_close", "appstore_manager_request", "preload_video_result", "preload_video_start", "adtrace_bind", "topview_ad_link_match_event", "skip_leisure_interact_render", "click_start_download", "ad_lynx_landing_page_exception", "lynx_page_res_download_monitor_event", "live_fail", "live_over", "render_live_picture_success", "render_live_picture_fail", "live_play_success", "live_play_close", "item_play_pver", "ad_gap_info", "item_play_over", "has_period_first_chance", "enter_live_auto", "mnpl_material_video_scene_show", "ad_rerank", "in_web_click", "post_request_failed", "destroy", "bidding_load", "bidding_receive", "in_web_scroll", "tobsdk_livesdk_live_show", "xigua_ad_rerank", "applink_unity", "top_ad_show", "top_button_show", "skip_button_show", "skip_click", "shake_show", "skip_result", "show_personal_compliance_button_click", "personal_compliance_click", "ad_click_result", "ad_preload_video", "popup_show", "topview_feed_down", "qr_scan", "qr_show", "topview_popup_show", "topview_feed_over", "topview_feed_show", "feed_down", "engine_ad_send", "permission_click", "policy_click", "download_start_click", "mini_playable_style_report", "load_detect", "aweme_show_info", "click_convert_anchor_detail_page", "click_anchor_gift_button", "show_anchor_gift_page", "click_anchor_gift_card", "show_anchor_gift_card", "anchor_convert_button", "show_anchor_page", "search_result_click", "sdk_session_launch", "not_use_app_link_sdk", "click_ios_check", "auto_open", "bind_click_area", "page_load", "show_finish", "next_fresh", "play_ready", "splash_pk_time", "unshow", "feed_show_failed", "othershow_cancel", "lu_cache", "realtime_splash_result", "channel_override_result", "internal_jump_live_status", "mnpl_video_play_backward", "splash_enter_foreground", "splash_enter_background", "button_light", "long_press", "webview_material_missing_key_error", "live_life_project_click_card", "mnpl_click_event", "show_anchor_convert_button", "bdar_log_info", "bdar_ad_request", "bdar_lynx_template_load_time", "bdar_lynx_fallback", "bdar_fetch_template_data", "bdar_lynx_render_time", "bdar_video_play_effective", "bdar_video_first_frame", "bdar_lynx_jsb_error", "invalidate_back_url_monitor_event", "lynx_page_plugin_exception_event", "live_custom_interaction", "pinch", "if_splash_card", "splash_card_show", "card_show_fail", "splash_card_click", "splash_card_close", "wind_icon_click", "excluded", "show_error", "toutiao_ad_receive", "show_ad", "toutiao_ad_excluded", "close_card", "lynx_status", "qpon_join", "apk_download_user", "comment_key_word_show", "v3_show_ad", "show_wish_button", "enterSection", "single_comment_show", "enter_product_detail", "xigua_ad_request", "qpon_apply", "splash_total_duration", "splash_render_duration", "download_template_duration", "homepage_hot", "homepage_follow", "homepage_fresh", "video_play_success", "general_search", "video_render_cost", "single_ad_render_cost", "unexpected_accurate_pause", "mnpl_interact_skip", "web_report_request_url", "web_report_init_status", "first_request", "video_ended", "mnpl_script_error", "open_wechat_failed_shake", "open_wechat_shacke", "open_wechat_success_shake", "options_popup", "close_pers_ads_type", "check_closed_type", "ad_guide_panel", "learn_ads", "learn_adx_ads", "learn_pers_ads", "resume_closed_type", "twist", "open_wechat_shake"};
        f8460f = new HashMap<>(446);
        for (int i2 = 0; i2 < 446; i2++) {
            f8460f.put(strArr[i2], 1);
        }
    }

    /* renamed from: b */
    private static synchronized String m13023b(String str) {
        String sb;
        synchronized (C2455a.class) {
            LinkedList<String> linkedList = f8456b;
            if (linkedList.size() >= 10) {
                linkedList.removeFirst();
                linkedList.add(str);
            } else {
                linkedList.add(str);
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = linkedList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(",");
            }
            sb = sb2.toString();
        }
        return sb;
    }

    /* renamed from: c */
    private static synchronized String m13026c(String str) {
        String sb;
        synchronized (C2455a.class) {
            LinkedList<String> linkedList = f8457c;
            if (linkedList.size() >= 10) {
                linkedList.removeFirst();
                linkedList.add(str);
            } else {
                linkedList.add(str);
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = linkedList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(",");
            }
            sb = sb2.toString();
        }
        return sb;
    }

    /* renamed from: f */
    private static synchronized String m13033f() {
        String sb;
        synchronized (C2455a.class) {
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = f8458d.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(",");
            }
            sb = sb2.toString();
        }
        return sb;
    }

    /* renamed from: d */
    private static synchronized void m13029d(String str) {
        synchronized (C2455a.class) {
            LinkedList<String> linkedList = f8458d;
            if (linkedList.size() >= 10) {
                linkedList.removeFirst();
                linkedList.add(str);
            } else {
                linkedList.add(str);
            }
        }
    }

    /* renamed from: a */
    public static String m13012a(InterfaceC2459a interfaceC2459a) {
        if (interfaceC2459a == null || interfaceC2459a.mo13086g() == null || m13027c()) {
            return null;
        }
        if (interfaceC2459a.mo13077b() == 3) {
            return interfaceC2459a.mo13086g().optString(NotificationCompat.CATEGORY_EVENT);
        }
        return interfaceC2459a.mo13086g().optString("label");
    }

    /* renamed from: b */
    public static String m13022b(InterfaceC2459a interfaceC2459a) {
        if (interfaceC2459a == null || interfaceC2459a.mo13086g() == null || m13027c()) {
            return null;
        }
        return interfaceC2459a.mo13086g().optString("type");
    }

    /* renamed from: c */
    public static int m13025c(InterfaceC2459a interfaceC2459a) {
        if (interfaceC2459a == null || interfaceC2459a.mo13086g() == null || !m13024b()) {
            return -1;
        }
        try {
            return new JSONObject(interfaceC2459a.mo13086g().optString("event_extra")).optInt("stats_index");
        } catch (JSONException e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    /* renamed from: d */
    public static synchronized int m13028d(InterfaceC2459a interfaceC2459a) {
        synchronized (C2455a.class) {
            if (interfaceC2459a != null) {
                if (interfaceC2459a.mo13086g() != null) {
                    if (!m13024b()) {
                        return 0;
                    }
                    try {
                        return new JSONObject(interfaceC2459a.mo13086g().optString("ad_extra_data")).optInt("sdk_event_self_count");
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return 0;
                    }
                }
            }
            return 0;
        }
    }

    /* renamed from: e */
    public static String m13031e(InterfaceC2459a interfaceC2459a) {
        if (interfaceC2459a == null || interfaceC2459a.mo13086g() == null || m13027c()) {
            return null;
        }
        String optString = interfaceC2459a.mo13086g().optString("log_extra");
        if (!TextUtils.isEmpty(optString)) {
            try {
                return new JSONObject(optString).optString("req_id");
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public static boolean m13021a(String str) {
        HashMap<String, Integer> hashMap = f8460f;
        if (hashMap == null || str == null) {
            return false;
        }
        return hashMap.containsKey(str);
    }

    /* renamed from: a */
    public static void m13016a(List<InterfaceC2459a> list, int i2) {
        try {
            if (C2480i.m13173g().m13201p().mo13129h()) {
                for (InterfaceC2459a interfaceC2459a : list) {
                    if (interfaceC2459a != null && interfaceC2459a.mo13088i() != 0) {
                        long currentTimeMillis = System.currentTimeMillis() - interfaceC2459a.mo13088i();
                        C2453d.f8438d.m12890R().incrementAndGet();
                        C2453d.f8438d.m12895W().getAndAdd(currentTimeMillis);
                        interfaceC2459a.mo13082c(System.currentTimeMillis());
                    }
                    if (interfaceC2459a != null) {
                        m13034f(interfaceC2459a);
                    }
                }
                C2453d.f8438d.m12892T().getAndAdd(list.size());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: f */
    public static void m13034f(InterfaceC2459a interfaceC2459a) {
        try {
            if (interfaceC2459a.mo13083d() == 0 && C2480i.m13173g().m13201p() != null && C2480i.m13173g().m13201p().mo13120a()) {
                JSONObject mo13086g = interfaceC2459a.mo13086g();
                String m13012a = m13012a(interfaceC2459a);
                if (m13021a(m13012a)) {
                    return;
                }
                m13031e(interfaceC2459a);
                String optString = mo13086g.optString("ad_extra_data");
                if (!TextUtils.isEmpty(optString)) {
                    JSONObject jSONObject = new JSONObject(optString);
                    if (TextUtils.isEmpty(jSONObject.optString("will_send_labels"))) {
                        jSONObject.put("will_send_labels", m13026c(m13012a + "_" + m13037i(interfaceC2459a)));
                        jSONObject.put("send_success_valid_labels", m13033f());
                    }
                    mo13086g.put("ad_extra_data", jSONObject.toString());
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("will_send_labels", m13026c(m13012a + "_" + m13037i(interfaceC2459a)));
                jSONObject2.put("send_success_valid_labels", m13033f());
                mo13086g.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception e2) {
            C2457c.m13047d(e2.getMessage());
        }
    }

    /* renamed from: g */
    public static void m13035g(InterfaceC2459a interfaceC2459a) {
        try {
            if (C2480i.m13173g().m13201p().mo13129h()) {
                C2453d.f8438d.m12900a(System.currentTimeMillis() - interfaceC2459a.mo13087h());
                interfaceC2459a.mo13079b(System.currentTimeMillis());
                if (interfaceC2459a.mo13083d() == 0 && C2480i.m13173g().m13201p() != null && C2480i.m13173g().m13201p().mo13120a()) {
                    String m13012a = m13012a(interfaceC2459a);
                    if (m13021a(m13012a)) {
                        return;
                    }
                    JSONObject mo13086g = interfaceC2459a.mo13086g();
                    String optString = interfaceC2459a.mo13086g().optString("ad_extra_data");
                    if (!TextUtils.isEmpty(optString)) {
                        JSONObject jSONObject = new JSONObject(optString);
                        if (TextUtils.isEmpty(jSONObject.optString("save_success_labels"))) {
                            jSONObject.put("save_success_labels", m13023b(m13012a + "_" + m13037i(interfaceC2459a)));
                        }
                        mo13086g.put("ad_extra_data", jSONObject.toString());
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("save_success_labels", m13023b(m13012a + "_" + m13037i(interfaceC2459a)));
                    mo13086g.put("ad_extra_data", jSONObject2.toString());
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public static boolean m13024b() {
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        return m13201p != null && m13201p.mo13128g() == 0;
    }

    /* renamed from: c */
    public static boolean m13027c() {
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        return m13201p != null && m13201p.mo13128g() == 2;
    }

    /* renamed from: d */
    public static boolean m13030d() {
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        return m13201p != null && m13201p.mo13128g() == 1;
    }

    /* renamed from: e */
    public static boolean m13032e() {
        return m13024b() || m13030d();
    }

    /* renamed from: a */
    public static void m13019a(JSONObject jSONObject, C2460a c2460a) {
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (m13201p != null && m13201p.mo13123b() && m13032e()) {
            C2457c.m13041a("log_show_query :" + jSONObject.optString("label") + " " + ((int) c2460a.mo13084e()));
        }
    }

    /* renamed from: a */
    public static void m13017a(List<InterfaceC2459a> list, int i2, String str) {
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (m13201p == null || !m13201p.mo13123b() || list == null || m13027c()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (InterfaceC2459a interfaceC2459a : list) {
            if (interfaceC2459a.mo13083d() == 0) {
                JSONObject mo13086g = interfaceC2459a.mo13086g();
                String m13012a = m13012a(interfaceC2459a);
                if (interfaceC2459a.mo13077b() == 3) {
                    if (mo13086g != null) {
                        m13012a = mo13086g.optString(NotificationCompat.CATEGORY_EVENT);
                    }
                    sb.append(" [v3:");
                    sb.append(m13012a);
                    sb.append("] ");
                } else {
                    long m13036h = m13036h(interfaceC2459a);
                    long m13037i = m13037i(interfaceC2459a);
                    int m13028d = m13028d(interfaceC2459a);
                    sb.append(" [");
                    sb.append(m13036h);
                    sb.append("_");
                    sb.append(m13012a);
                    if (m13037i != 0) {
                        sb.append("_");
                        sb.append(m13037i);
                    }
                    if (m13028d == 0) {
                        sb.append("] ");
                    } else {
                        sb.append("_");
                        sb.append(m13028d);
                        sb.append("] ");
                    }
                }
                z = true;
            } else if (interfaceC2459a.mo13083d() == 1) {
                String m13022b = m13022b(interfaceC2459a);
                int m13025c = m13025c(interfaceC2459a);
                sb.append(" [");
                sb.append(m13025c);
                sb.append("_");
                sb.append(m13022b);
                sb.append("] ");
            }
        }
        if (z) {
            C2457c.m13046c("_upload", "ads:" + ((Object) sb) + m13011a(i2) + "," + str + ",total:" + list.size());
            return;
        }
        C2457c.m13046c("_upload", "stats:" + ((Object) sb) + m13011a(i2) + "," + str + ",total:" + list.size());
    }

    /* renamed from: a */
    private static void m13015a(InterfaceC2459a interfaceC2459a, String str, InterfaceC2470f interfaceC2470f) {
        String m13012a = m13012a(interfaceC2459a);
        if (m13021a(m13012a)) {
            return;
        }
        String m13031e = m13031e(interfaceC2459a);
        if (interfaceC2459a.mo13083d() == 0 && interfaceC2470f.mo13120a()) {
            m13029d(m13012a + "_" + m13037i(interfaceC2459a) + "_" + m13031e + "_" + str);
        }
    }

    /* renamed from: h */
    public static long m13036h(InterfaceC2459a interfaceC2459a) {
        if (interfaceC2459a == null || interfaceC2459a.mo13086g() == null || !m13024b()) {
            return 0L;
        }
        try {
            return new JSONObject(interfaceC2459a.mo13086g().optString("ad_extra_data")).optLong("sdk_event_index");
        } catch (Exception e2) {
            C2457c.m13047d(e2.getMessage());
            return 0L;
        }
    }

    /* renamed from: i */
    public static long m13037i(InterfaceC2459a interfaceC2459a) {
        if (interfaceC2459a == null || interfaceC2459a.mo13086g() == null || !m13024b()) {
            return 0L;
        }
        try {
            return new JSONObject(interfaceC2459a.mo13086g().optString("ad_extra_data")).optLong("sdk_event_valid_index");
        } catch (Exception e2) {
            C2457c.m13047d(e2.getMessage());
            return 0L;
        }
    }

    /* renamed from: a */
    public static void m13020a(boolean z, int i2, InterfaceC2459a interfaceC2459a) {
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (m13027c() || m13201p == null || !m13201p.mo13123b()) {
            return;
        }
        StringBuilder sb = new StringBuilder("needUpload:");
        sb.append(z);
        sb.append(",message:");
        sb.append(m13011a(i2));
        String m13022b = m13022b(interfaceC2459a);
        if (!TextUtils.isEmpty(m13022b)) {
            sb.append(",type:");
            sb.append(m13022b);
        }
        String m13012a = m13012a(interfaceC2459a);
        if (!TextUtils.isEmpty(m13012a)) {
            sb.append(",label:");
            sb.append(m13012a);
        }
        C2457c.m13046c("_save", sb.toString());
    }

    /* renamed from: k */
    private static String m13039k(InterfaceC2459a interfaceC2459a) {
        String optString;
        if (interfaceC2459a == null || interfaceC2459a.mo13086g() == null || !m13024b()) {
            return null;
        }
        JSONObject mo13086g = interfaceC2459a.mo13086g();
        if (interfaceC2459a.mo13083d() == 1) {
            optString = mo13086g.optString("event_extra");
        } else {
            optString = mo13086g.optString("ad_extra_data");
        }
        try {
            return new JSONObject(optString).optString("sdk_session_id");
        } catch (JSONException e2) {
            C2457c.m13047d(e2.getMessage());
            return null;
        }
    }

    /* renamed from: j */
    public static void m13038j(InterfaceC2459a interfaceC2459a) {
        try {
            if (m13024b()) {
                InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
                if (!TextUtils.isEmpty(interfaceC2459a.mo13081c())) {
                    C2456b.m13040a(C2453d.f8438d.m12897Y(), 1);
                }
                if (m13201p == null || !m13201p.mo13123b()) {
                    return;
                }
                if (interfaceC2459a.mo13083d() == 1) {
                    C2457c.m13046c("_delete", "stats,[type:" + m13022b(interfaceC2459a) + ",index:" + m13025c(interfaceC2459a) + ",localId:" + interfaceC2459a.mo13081c() + ",sessionId:" + m13039k(interfaceC2459a) + C7198a.i.f17669e);
                    return;
                }
                if (interfaceC2459a.mo13083d() == 0) {
                    if (interfaceC2459a.mo13077b() == 3) {
                        if (interfaceC2459a.mo13086g() != null) {
                            String optString = interfaceC2459a.mo13086g().optString(NotificationCompat.CATEGORY_EVENT);
                            StringBuilder sb = new StringBuilder("v3,[label:");
                            sb.append(optString);
                            long m13036h = m13036h(interfaceC2459a);
                            if (m13036h != 0) {
                                sb.append(", index:");
                                sb.append(m13036h);
                            }
                            long m13037i = m13037i(interfaceC2459a);
                            if (m13037i != 0) {
                                sb.append(", validIndex:");
                                sb.append(m13037i);
                            }
                            sb.append(", localId:");
                            sb.append(interfaceC2459a.mo13081c());
                            sb.append(", sessionId:");
                            sb.append(m13039k(interfaceC2459a));
                            sb.append(C7198a.i.f17669e);
                            C2457c.m13046c("_delete", sb.toString());
                            return;
                        }
                        C2457c.m13046c("_delete", "v3_error");
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    long m13037i2 = m13037i(interfaceC2459a);
                    if (m13037i2 != 0) {
                        sb2.append("v1_core [label:");
                        sb2.append(m13012a(interfaceC2459a));
                    } else {
                        sb2.append("v1_debug [label:");
                        sb2.append(m13012a(interfaceC2459a));
                    }
                    long m13036h2 = m13036h(interfaceC2459a);
                    if (m13036h2 != 0) {
                        sb2.append(", index:");
                        sb2.append(m13036h2);
                    }
                    if (m13037i2 != 0) {
                        sb2.append(", validIndex:");
                        sb2.append(m13037i2);
                    }
                    sb2.append(", localId:");
                    sb2.append(interfaceC2459a.mo13081c());
                    sb2.append(", sessionId:");
                    sb2.append(m13039k(interfaceC2459a));
                    sb2.append(C7198a.i.f17669e);
                    C2457c.m13046c("_delete", sb2.toString());
                }
            }
        } catch (Exception e2) {
            C2457c.m13047d(e2.getMessage());
        }
    }

    /* renamed from: a */
    public static void m13014a(int i2, List<InterfaceC2459a> list, long j2) {
        if (C2480i.m13173g().m13201p().mo13129h()) {
            long currentTimeMillis = System.currentTimeMillis() - j2;
            C2457c.m13041a("uploadCost:" + currentTimeMillis);
            if (i2 == 200) {
                C2453d.f8438d.m12907ag().getAndAdd(currentTimeMillis);
                C2453d.f8438d.m12905ae().incrementAndGet();
                C2453d.f8438d.m12902ab().getAndAdd(list.size());
                C2453d.f8438d.m12885M().getAndAdd(list.size());
                return;
            }
            C2457c.m13047d("-------AdThread code is " + i2 + " error  ------------");
            if (i2 == -1) {
                C2453d.f8438d.m12903ac().getAndAdd(list.size());
            } else {
                C2453d.f8438d.m12889Q().getAndAdd(list.size());
            }
            C2453d.f8438d.m12908ah().getAndAdd(currentTimeMillis);
            C2453d.f8438d.m12906af().incrementAndGet();
        }
    }

    /* renamed from: a */
    public static void m13018a(List<InterfaceC2459a> list, String str) {
        try {
            InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
            if (m13201p == null || !m13201p.mo13129h() || list == null) {
                return;
            }
            for (InterfaceC2459a interfaceC2459a : list) {
                if (interfaceC2459a != null) {
                    m13015a(interfaceC2459a, str, m13201p);
                }
            }
        } catch (Exception e2) {
            C2457c.m13047d(e2.getMessage());
        }
    }
}
