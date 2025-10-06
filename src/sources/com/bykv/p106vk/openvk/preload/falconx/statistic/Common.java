package com.bykv.p106vk.openvk.preload.falconx.statistic;

import android.os.Build;
import com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1943c;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* loaded from: classes.dex */
public class Common {

    @InterfaceC1943c(m10722a = "app_version")
    public String appVersion;

    @InterfaceC1943c(m10722a = "device_id")
    public String deviceId;

    @InterfaceC1943c(m10722a = TtmlNode.TAG_REGION)
    public String region;

    @InterfaceC1943c(m10722a = "sdk_version")
    public String sdkVersion = "2.0.3-rc.9-pangle";

    @InterfaceC1943c(m10722a = "device_model")
    public String deviceModel = Build.MODEL;

    /* renamed from: os */
    @InterfaceC1943c(m10722a = "os")
    public int f6560os = 0;
}
