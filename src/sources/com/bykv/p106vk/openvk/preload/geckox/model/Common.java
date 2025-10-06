package com.bykv.p106vk.openvk.preload.geckox.model;

import android.os.Build;
import com.amazon.device.ads.DtbConstants;
import com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1943c;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* loaded from: classes.dex */
public class Common {

    /* renamed from: ac */
    @InterfaceC1943c(m10722a = "ac")
    public String f6718ac;

    @InterfaceC1943c(m10722a = "aid")
    public long aid;

    @InterfaceC1943c(m10722a = "app_name")
    public String appName;

    @InterfaceC1943c(m10722a = "app_version")
    public String appVersion;

    @InterfaceC1943c(m10722a = "device_id")
    public String deviceId;

    @InterfaceC1943c(m10722a = "device_model")
    public String deviceModel;

    @InterfaceC1943c(m10722a = "device_platform")
    public String devicePlatform;

    /* renamed from: os */
    @InterfaceC1943c(m10722a = "os")
    public int f6719os = 0;

    @InterfaceC1943c(m10722a = "os_version")
    public String osVersion;

    @InterfaceC1943c(m10722a = TtmlNode.TAG_REGION)
    public String region;

    @InterfaceC1943c(m10722a = "sdk_version")
    public String sdkVersion;

    @InterfaceC1943c(m10722a = "uid")
    public String uid;

    public Common(long j2, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        sb.append(Build.VERSION.SDK_INT);
        this.osVersion = sb.toString();
        this.deviceModel = Build.MODEL;
        this.devicePlatform = DtbConstants.NATIVE_OS_NAME;
        this.sdkVersion = "2.0.3-rc.9-pangle";
        this.aid = j2;
        this.appVersion = str;
        this.deviceId = str2;
        this.appName = str3;
        this.f6718ac = str4;
    }

    public Common(long j2, String str, String str2, String str3, String str4, String str5, String str6) {
        StringBuilder sb = new StringBuilder();
        sb.append(Build.VERSION.SDK_INT);
        this.osVersion = sb.toString();
        this.deviceModel = Build.MODEL;
        this.devicePlatform = DtbConstants.NATIVE_OS_NAME;
        this.sdkVersion = "2.0.3-rc.9-pangle";
        this.aid = j2;
        this.appVersion = str;
        this.deviceId = str2;
        this.appName = str3;
        this.f6718ac = str4;
        this.uid = str5;
        this.region = str6;
    }
}
