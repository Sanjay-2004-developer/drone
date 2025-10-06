package com.bytedance.sdk.openadsdk.core;

import androidx.appcompat.app.AppCompatDelegate;
import com.bytedance.sdk.component.utils.C2535s;
import com.inuker.bluetooth.library.Code;

/* compiled from: ErrorCode.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g */
/* loaded from: classes2.dex */
public class C2897g {
    /* renamed from: a */
    public static String m15677a(int i2) {
        try {
            if (i2 == -16) {
                return C2535s.m13523a(C2985o.m16723a(), "tt_error_ad_able_false_msg");
            }
            if (i2 == -15) {
                return C2535s.m13523a(C2985o.m16723a(), "tt_lack_android_manifest_configuration");
            }
            if (i2 == 117) {
                return "dynamic1 render time_out";
            }
            if (i2 == 118) {
                return "dynamic1 render error";
            }
            if (i2 == 127) {
                return "dynamic2 render time_out";
            }
            if (i2 == 128) {
                return "dynamic2 render error";
            }
            if (i2 == 201) {
                return C2535s.m13523a(C2985o.m16723a(), "tt_load_creative_icon_response_error");
            }
            if (i2 == 202) {
                return C2535s.m13523a(C2985o.m16723a(), "tt_load_creative_icon_error");
            }
            if (i2 == 10002) {
                return "load time out";
            }
            if (i2 == 10003) {
                return "resource error";
            }
            switch (i2) {
                case AppCompatDelegate.MODE_NIGHT_UNSPECIFIED /* -100 */:
                    return C2535s.m13523a(C2985o.m16723a(), "tt_init_setting_config_not_complete");
                case 113:
                    return "dynamic1 parse error";
                case 123:
                    return "dynamic2 parse error";
                case 20001:
                    return C2535s.m13523a(C2985o.m16723a(), "tt_no_ad");
                case 40026:
                    return C2535s.m13523a(C2985o.m16723a(), "tt_error_device_ip");
                case 40028:
                    return C2535s.m13523a(C2985o.m16723a(), "tt_error_update_version");
                case 40034:
                    return C2535s.m13523a(C2985o.m16723a(), "tt_error_bidding_type");
                case 40042:
                    return C2535s.m13523a(C2985o.m16723a(), "tt_error_interstitial_version");
                case 40052:
                    return C2535s.m13523a(C2985o.m16723a(), "tt_error_empty_content");
                case 50001:
                    return C2535s.m13523a(C2985o.m16723a(), "tt_sys_error");
                case 60007:
                    return C2535s.m13523a(C2985o.m16723a(), "tt_error_verify_reward");
                default:
                    switch (i2) {
                        case -12:
                            return C2535s.m13523a(C2985o.m16723a(), "tt_splash_not_have_cache_error");
                        case Code.REQUEST_UNKNOWN /* -11 */:
                            return C2535s.m13523a(C2985o.m16723a(), "tt_splash_cache_expired_error");
                        case -10:
                            return C2535s.m13523a(C2985o.m16723a(), "tt_splash_cache_parse_error");
                        case -9:
                            return C2535s.m13523a(C2985o.m16723a(), "tt_request_body_error");
                        case -8:
                            return C2535s.m13523a(C2985o.m16723a(), "tt_frequent_call_erroe");
                        case -7:
                            return C2535s.m13523a(C2985o.m16723a(), "tt_splash_ad_load_image_error");
                        case -6:
                            return C2535s.m13523a(C2985o.m16723a(), "tt_insert_ad_load_image_error");
                        case -5:
                            return C2535s.m13523a(C2985o.m16723a(), "tt_banner_ad_load_image_error");
                        case -4:
                            return C2535s.m13523a(C2985o.m16723a(), "tt_ad_data_error");
                        case -3:
                            return C2535s.m13523a(C2985o.m16723a(), "tt_no_ad_parse");
                        case -2:
                            return C2535s.m13523a(C2985o.m16723a(), "tt_net_error");
                        case -1:
                            return C2535s.m13523a(C2985o.m16723a(), "tt_parse_fail");
                        default:
                            switch (i2) {
                                case 101:
                                    return C2535s.m13523a(C2985o.m16723a(), "tt_render_render_parse_error");
                                case 102:
                                    return C2535s.m13523a(C2985o.m16723a(), "tt_render_main_template_invalid");
                                case 103:
                                    return C2535s.m13523a(C2985o.m16723a(), "tt_render_diff_template_invalid");
                                case 104:
                                    return C2535s.m13523a(C2985o.m16723a(), "tt_render_fail_meta_invalid");
                                case 105:
                                    return C2535s.m13523a(C2985o.m16723a(), "tt_render_fail_template_parse_error");
                                case 106:
                                    return C2535s.m13523a(C2985o.m16723a(), "tt_render_fail_unknown");
                                case 107:
                                    return C2535s.m13523a(C2985o.m16723a(), "tt_render_fail_timeout");
                                case 108:
                                    return C2535s.m13523a(C2985o.m16723a(), "tt_reder_ad_load_timeout");
                                case 109:
                                    return C2535s.m13523a(C2985o.m16723a(), "tt_template_load_fail");
                                default:
                                    switch (i2) {
                                        case 40000:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_content_type");
                                        case 40001:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_request_pb_error");
                                        case 40002:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_app_empty");
                                        case 40003:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_wap_empty");
                                        case 40004:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_adslot_empty");
                                        case 40005:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_adslot_size_empty");
                                        case 40006:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_adslot_id_error");
                                        case 40007:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_code_adcount_error");
                                        case 40008:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_image_size");
                                        case 40009:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_media_id");
                                        case 40010:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_media_type");
                                        case 40011:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_ad_type");
                                        case 40012:
                                        case 40017:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_access_method_pass");
                                        case 40013:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_splash_ad_type");
                                        case 40014:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_redirect");
                                        case 40015:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_request_invalid");
                                        case 40016:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_slot_id_app_id_differ");
                                        case 40018:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_package_name");
                                        case 40019:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_adtype_differ");
                                        case 40020:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_new_register_limit");
                                        case 40021:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_apk_sign_check_error");
                                        case 40022:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_origin_ad_error");
                                        case 40023:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_union_os_error");
                                        case 40024:
                                            return C2535s.m13523a(C2985o.m16723a(), "tt_error_union_sdk_too_old");
                                        default:
                                            switch (i2) {
                                                case 60001:
                                                    return C2535s.m13523a(C2985o.m16723a(), "tt_ror_code_show_event_error");
                                                case 60002:
                                                    return C2535s.m13523a(C2985o.m16723a(), "tt_error_code_click_event_error");
                                                default:
                                                    return C2535s.m13523a(C2985o.m16723a(), "tt_error_unknow");
                                            }
                                    }
                            }
                    }
            }
        } catch (Throwable unused) {
            return "";
        }
    }
}
