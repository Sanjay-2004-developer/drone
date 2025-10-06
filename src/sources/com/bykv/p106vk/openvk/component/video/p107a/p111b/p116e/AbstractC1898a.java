package com.bykv.p106vk.openvk.component.video.p107a.p111b.p116e;

import com.bykv.p106vk.openvk.component.video.p107a.p111b.C1908i;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.InputStream;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: AbsResponseWrapper.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.e.a */
/* loaded from: classes.dex */
public abstract class AbstractC1898a {

    /* renamed from: a */
    List<C1908i.b> f5968a;

    /* renamed from: b */
    C1902e f5969b;

    /* renamed from: a */
    public abstract int mo10258a();

    /* renamed from: a */
    protected String m10260a(int i2) {
        switch (i2) {
            case 200:
                return "OK";
            case 201:
                return "Created";
            case 202:
                return "Accepted";
            case 203:
                return "Non-Authoritative";
            case 204:
                return "No Content";
            case 205:
                return "Reset Content";
            case 206:
                return "Partial Content";
            default:
                switch (i2) {
                    case IjkMediaCodecInfo.RANK_SECURE /* 300 */:
                        return "Multiple Choices";
                    case 301:
                        return "Moved Permanently";
                    case 302:
                        return "Temporary Redirect";
                    case 303:
                        return "See Other";
                    case 304:
                        return "Not Modified";
                    case 305:
                        return "Use Proxy";
                    default:
                        switch (i2) {
                            case 400:
                                return "Bad Request";
                            case TTAdConstant.MATE_IS_NULL_CODE /* 401 */:
                                return "Unauthorized";
                            case TTAdConstant.AD_ID_IS_NULL_CODE /* 402 */:
                                return "Payment Required";
                            case TTAdConstant.DEEPLINK_UNAVAILABLE_CODE /* 403 */:
                                return "Forbidden";
                            case TTAdConstant.DEEPLINK_FALLBACK_CODE /* 404 */:
                                return "Not Found";
                            case TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE /* 405 */:
                                return "Method Not Allowed";
                            case TTAdConstant.LANDING_PAGE_TYPE_CODE /* 406 */:
                                return "Not Acceptable";
                            case TTAdConstant.DOWNLOAD_APP_INFO_CODE /* 407 */:
                                return "Proxy Authentication Required";
                            case TTAdConstant.DOWNLOAD_URL_CODE /* 408 */:
                                return "Request Time-Out";
                            case TTAdConstant.IMAGE_LIST_CODE /* 409 */:
                                return "Conflict";
                            case TTAdConstant.IMAGE_LIST_SIZE_CODE /* 410 */:
                                return "Gone";
                            case TTAdConstant.IMAGE_CODE /* 411 */:
                                return "Length Required";
                            case TTAdConstant.IMAGE_URL_CODE /* 412 */:
                                return "Precondition Failed";
                            case TTAdConstant.VIDEO_INFO_CODE /* 413 */:
                                return "Request Entity Too Large";
                            case TTAdConstant.VIDEO_URL_CODE /* 414 */:
                                return "Request-URI Too Large";
                            case TTAdConstant.VIDEO_COVER_URL_CODE /* 415 */:
                                return "Unsupported Media Type";
                            default:
                                switch (i2) {
                                    case 500:
                                        return "Internal Server Error";
                                    case IronSourceError.ERROR_CODE_NO_CONFIGURATION_AVAILABLE /* 501 */:
                                        return "Not Implemented";
                                    case IronSourceError.ERROR_CODE_USING_CACHED_CONFIGURATION /* 502 */:
                                        return "Bad Gateway";
                                    case 503:
                                        return "Service Unavailable";
                                    case 504:
                                        return "Gateway Timeout";
                                    case IronSourceError.ERROR_CODE_KEY_NOT_SET /* 505 */:
                                        return "HTTP Version Not Supported";
                                    default:
                                        return "";
                                }
                        }
                }
        }
    }

    /* renamed from: a */
    public abstract String mo10261a(String str, String str2);

    /* renamed from: b */
    public abstract boolean mo10262b();

    /* renamed from: c */
    public abstract List<C1908i.b> mo10263c();

    /* renamed from: d */
    public abstract InputStream mo10264d();

    /* renamed from: e */
    public abstract String mo10265e();

    /* renamed from: f */
    public abstract String mo10266f();

    /* renamed from: g */
    public C1902e m10267g() {
        return this.f5969b;
    }

    /* renamed from: a */
    protected C1908i.b m10259a(String str) {
        List<C1908i.b> list;
        if (str != null && (list = this.f5968a) != null && list.size() > 0) {
            for (C1908i.b bVar : this.f5968a) {
                if (str.equals(bVar.f6039a)) {
                    return bVar;
                }
            }
        }
        return null;
    }
}
