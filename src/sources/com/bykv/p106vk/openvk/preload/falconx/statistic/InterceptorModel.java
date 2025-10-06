package com.bykv.p106vk.openvk.preload.falconx.statistic;

import android.os.SystemClock;
import com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1943c;
import com.mbridge.msdk.foundation.download.database.DownloadModel;

/* loaded from: classes.dex */
public class InterceptorModel {

    /* renamed from: ac */
    @InterfaceC1943c(m10722a = "ac")
    public String f6561ac;

    @InterfaceC1943c(m10722a = "access_key")
    public String accessKey;

    @InterfaceC1943c(m10722a = "channel")
    public String channel;

    @InterfaceC1943c(m10722a = "err_code")
    public String errCode;

    @InterfaceC1943c(m10722a = "err_msg")
    public String errMsg;

    @InterfaceC1943c(m10722a = "log_id")
    public String logId;

    @InterfaceC1943c(m10722a = "mime_type")
    public String mimeType;

    @InterfaceC1943c(m10722a = "offline_duration")
    public Long offlineDuration;

    @InterfaceC1943c(m10722a = "offline_rule")
    public String offlineRule;

    @InterfaceC1943c(m10722a = "offline_status")
    public Integer offlineStatus;

    @InterfaceC1943c(m10722a = "online_duration")
    public Long onlineDuration;

    @InterfaceC1943c(m10722a = "page_url")
    public String pageUrl;

    @InterfaceC1943c(m10722a = "pkg_version")
    public Long pkgVersion;

    @InterfaceC1943c(m10722a = "res_root_dir")
    public String resRootDir;
    public Long startTime = Long.valueOf(SystemClock.uptimeMillis());

    @InterfaceC1943c(m10722a = DownloadModel.RESOURCE_URL)
    public String url;

    public void setErrorCode(String str) {
        this.errCode = str;
    }

    public void setErrorMsg(String str) {
        this.errMsg = str;
    }

    public void loadFinish(boolean z) {
        if (z) {
            this.offlineDuration = Long.valueOf(SystemClock.uptimeMillis() - this.startTime.longValue());
            this.offlineStatus = 1;
        } else {
            this.offlineStatus = 0;
        }
    }
}
