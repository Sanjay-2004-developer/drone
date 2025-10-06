package com.bykv.p106vk.openvk.preload.geckox.model;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1943c;
import com.google.android.gms.common.internal.ImagesContract;
import com.ironsource.sdk.constants.C7198a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class CheckRequestBodyModel {

    @InterfaceC1943c(m10722a = "common")
    private Common common;

    @InterfaceC1943c(m10722a = "custom")
    private Map<String, Map<String, Object>> custom;

    @InterfaceC1943c(m10722a = "deployment")
    private Map<String, List<ChannelInfo>> deployment;

    @InterfaceC1943c(m10722a = "deployments")
    private Map<String, Object> deployments;

    @InterfaceC1943c(m10722a = ImagesContract.LOCAL)
    private Map<String, Map<String, LocalChannel>> local;

    public static class Channels {

        @InterfaceC1943c(m10722a = "channels")
        public List<Channel> channels = new ArrayList();
    }

    public static class Group {

        @InterfaceC1943c(m10722a = "group_name")
        public String groupName;

        @InterfaceC1943c(m10722a = "target_channels")
        public List<TargetChannel> targetChannels;
    }

    public static class LocalChannel {

        @InterfaceC1943c(m10722a = "l_v")
        public Long localVersion;
    }

    public static class ProcessorParams {

        @InterfaceC1943c(m10722a = C7198a.i.f17638C)
        public String domain;
    }

    public void setDeployments(Map<String, Object> map) {
        this.deployments = map;
    }

    public void setLocal(Map<String, Map<String, LocalChannel>> map) {
        this.local = map;
    }

    public void setCustom(Map<String, Map<String, Object>> map) {
        this.custom = map;
    }

    public void setCommon(Common common) {
        this.common = common;
    }

    public void putChannelInfo(String str, List<ChannelInfo> list) {
        if (this.deployment == null) {
            this.deployment = new HashMap();
        }
        this.deployment.put(str, list);
    }

    public static class ChannelInfo {

        @InterfaceC1943c(m10722a = "channel")
        private String channel;

        @InterfaceC1943c(m10722a = "local_version")
        private long localVersion;

        public ChannelInfo(String str, long j2) {
            this.channel = str;
            this.localVersion = j2;
        }
    }

    public enum GroupType {
        NORMAL("normal"),
        HIGHPRIORITY("high_priority");

        private String value;

        GroupType(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }
    }

    public static class TargetChannel {

        @InterfaceC1943c(m10722a = ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM)
        public String channelName;

        @InterfaceC1943c(m10722a = "t_v")
        public Long targetVersion;

        public TargetChannel() {
        }

        public TargetChannel(String str) {
            this.channelName = str;
        }

        public TargetChannel(String str, Long l2) {
            this.channelName = str;
            this.targetVersion = l2;
        }
    }

    public static class Channel {

        @InterfaceC1943c(m10722a = ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM)
        String channelName;

        @InterfaceC1943c(m10722a = "l_v")
        public String localVersion;

        public Channel(String str) {
            this.channelName = str;
        }
    }
}
