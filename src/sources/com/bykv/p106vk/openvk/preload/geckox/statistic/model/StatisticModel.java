package com.bykv.p106vk.openvk.preload.geckox.statistic.model;

import com.bykv.p106vk.openvk.preload.geckox.model.Common;
import com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1943c;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class StatisticModel {

    @InterfaceC1943c(m10722a = "common")
    public Common common;

    @InterfaceC1943c(m10722a = "packages")
    public List<PackageStatisticModel> packages = new ArrayList();

    public static class PackageStatisticModel {

        /* renamed from: ac */
        @InterfaceC1943c(m10722a = "ac")
        public String f6733ac;

        @InterfaceC1943c(m10722a = "access_key")
        public String accessKey;

        @InterfaceC1943c(m10722a = "active_check_duration")
        public Long activeCheckDuration;

        @InterfaceC1943c(m10722a = "apply_duration")
        public Long applyDuration;

        @InterfaceC1943c(m10722a = "channel")
        public String channel;

        @InterfaceC1943c(m10722a = "clean_duration")
        public Long cleanDuration;

        @InterfaceC1943c(m10722a = "clean_strategy")
        public Integer cleanStrategy;

        @InterfaceC1943c(m10722a = "clean_type")
        public Integer cleanType;

        @InterfaceC1943c(m10722a = "download_duration")
        public Long downloadDuration;

        @InterfaceC1943c(m10722a = "download_fail_records")
        public List<DownloadFailRecords> downloadFailRecords;

        @InterfaceC1943c(m10722a = "download_retry_times")
        public Integer downloadRetryTimes;

        @InterfaceC1943c(m10722a = DownloadModel.DOWNLOAD_URL)
        public String downloadUrl;

        @InterfaceC1943c(m10722a = "err_code")
        public String errCode;

        @InterfaceC1943c(m10722a = "err_msg")
        public String errMsg;

        @InterfaceC1943c(m10722a = "group_name")
        public String groupName;

        /* renamed from: id */
        @InterfaceC1943c(m10722a = "id")
        public Long f6734id;

        @InterfaceC1943c(m10722a = "log_id")
        public String logId;

        @InterfaceC1943c(m10722a = "patch_id")
        public Long patchId;

        @InterfaceC1943c(m10722a = "stats_type")
        public Integer statsType;

        public static class DownloadFailRecords {

            @InterfaceC1943c(m10722a = C7198a.i.f17638C)
            public String domain;

            @InterfaceC1943c(m10722a = "reason")
            public String reason;

            public DownloadFailRecords(String str, String str2) {
                this.domain = str;
                this.reason = str2;
            }
        }
    }
}
