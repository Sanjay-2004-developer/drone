package sg.bigo.ads.controller.p481a;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.environment.globaldata.C6894a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Map;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.controller.a.h */
/* loaded from: classes4.dex */
public final class C9154h {

    /* renamed from: a */
    private static final Map<String, String> f26675a;

    static {
        HashMap hashMap = new HashMap();
        f26675a = hashMap;
        hashMap.put(ApsMetricsDataMap.APSMETRICS_FIELD_ADFORMAT, "asia");
        hashMap.put(CampaignEx.JSON_KEY_AD_AL, "asia");
        hashMap.put("az", "asia");
        hashMap.put(ApsMetricsDataMap.APSMETRICS_FIELD_ADAPTEREVENT, "asia");
        hashMap.put("bh", "asia");
        hashMap.put("bd", "asia");
        hashMap.put("bt", "asia");
        hashMap.put("bn", "asia");
        hashMap.put("cn", "asia");
        hashMap.put("cy", "asia");
        hashMap.put("hk", "asia");
        hashMap.put("in", "asia");
        hashMap.put("id", "asia");
        hashMap.put("ir", "asia");
        hashMap.put("iq", "asia");
        hashMap.put("il", "asia");
        hashMap.put("jp", "asia");
        hashMap.put("jo", "asia");
        hashMap.put("kz", "asia");
        hashMap.put("kp", "asia");
        hashMap.put("kr", "asia");
        hashMap.put("kh", "asia");
        hashMap.put("kw", "asia");
        hashMap.put("la", "asia");
        hashMap.put("lb", "asia");
        hashMap.put("lu", "asia");
        hashMap.put("mo", "asia");
        hashMap.put("my", "asia");
        hashMap.put("mv", "asia");
        hashMap.put("mn", "asia");
        hashMap.put("np", "asia");
        hashMap.put("om", "asia");
        hashMap.put("pk", "asia");
        hashMap.put("ph", "asia");
        hashMap.put("qa", "asia");
        hashMap.put("sa", "asia");
        hashMap.put(C6894a.f14618J0, "asia");
        hashMap.put("sy", "asia");
        hashMap.put("tw", "asia");
        hashMap.put("tj", "asia");
        hashMap.put("th", "asia");
        hashMap.put("tm", "asia");
        hashMap.put("va", "asia");
        hashMap.put("vn", "asia");
        hashMap.put("ye", "asia");
        hashMap.put("au", "asia");
        hashMap.put("ck", "asia");
        hashMap.put("fj", "asia");
        hashMap.put("gu", "asia");
        hashMap.put("nz", "asia");
        hashMap.put("pg", "asia");
        hashMap.put("to", "asia");
        hashMap.put("at", "europe");
        hashMap.put(ApsMetricsDataMap.APSMETRICS_FIELD_BIDEVENT, "europe");
        hashMap.put("bg", "europe");
        hashMap.put("ch", "europe");
        hashMap.put("cz", "europe");
        hashMap.put("dk", "europe");
        hashMap.put(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "europe");
        hashMap.put("es", "europe");
        hashMap.put("ee", "europe");
        hashMap.put("fi", "europe");
        hashMap.put("fr", "europe");
        hashMap.put("gr", "europe");
        hashMap.put("gb", "europe");
        hashMap.put("hr", "europe");
        hashMap.put("hu", "europe");
        hashMap.put("is", "europe");
        hashMap.put(ApsMetricsDataMap.APSMETRICS_FIELD_IMPRESSIONEVENT, "europe");
        hashMap.put("it", "europe");
        hashMap.put("lv", "europe");
        hashMap.put("lt", "europe");
        hashMap.put("mt", "europe");
        hashMap.put("md", "europe");
        hashMap.put("mc", "europe");
        hashMap.put("nl", "europe");
        hashMap.put("no", "europe");
        hashMap.put("pl", "europe");
        hashMap.put("pt", "europe");
        hashMap.put("ro", "europe");
        hashMap.put("ru", "europe");
        hashMap.put("sm", "europe");
        hashMap.put("sk", "europe");
        hashMap.put("se", "europe");
        hashMap.put(C6894a.f14633R, "europe");
        hashMap.put("uk", "europe");
        hashMap.put("yu", "europe");
        hashMap.put("bs", "america");
        hashMap.put("bm", "america");
        hashMap.put(DownloadCommon.DOWNLOAD_REPORT_CANCEL, "america");
        hashMap.put("cr", "america");
        hashMap.put("cu", "america");
        hashMap.put("gd", "america");
        hashMap.put("gt", "america");
        hashMap.put(DownloadCommon.DOWNLOAD_REPORT_HOST, "america");
        hashMap.put("hn", "america");
        hashMap.put("jm", "america");
        hashMap.put("mx", "america");
        hashMap.put("ni", "america");
        hashMap.put("pa", "america");
        hashMap.put("us", "america");
        hashMap.put("ve", "america");
        hashMap.put("ar", "america");
        hashMap.put("bo", "america");
        hashMap.put(TtmlNode.TAG_BR, "america");
        hashMap.put("cl", "america");
        hashMap.put("co", "america");
        hashMap.put("ec", "america");
        hashMap.put("gy", "america");
        hashMap.put("py", "america");
        hashMap.put("pe", "america");
        hashMap.put("uy", "america");
    }

    /* renamed from: a */
    public static String m30866a(String str) {
        String str2;
        return (C9132q.m30789a((CharSequence) str) || (str2 = f26675a.get(str.toLowerCase())) == null) ? "" : str2;
    }
}
