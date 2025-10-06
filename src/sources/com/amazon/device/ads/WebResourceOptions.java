package com.amazon.device.ads;

/* loaded from: classes.dex */
public class WebResourceOptions {
    private static String cdnHost = null;
    private static String[] jsNames = {"aps-mraid.js", "dtb-m.js", "omsdk-v1.js"};
    private static boolean useLocalOnly = false;

    static void setCDNHost(String str) {
        if (str.equals(cdnHost) || cdnHost == null) {
            return;
        }
        cdnHost = str;
        DtbSharedPreferences.getInstance().resetWebResoucesLastPing();
        WebResourceService.getInstance().deleteWebDirContent();
    }

    static String getCDNHost(String str) {
        String str2 = cdnHost;
        if (str2 == null) {
            str2 = DtbConstants.DTB_WEB_RESOURCES;
        }
        if ("omsdk-v1.js".equals(str)) {
            str2 = "video-player.aps.amazon-adsystem.com/static/omsdk/" + DtbConstants.INTEGRATED_OM_VERSION;
        }
        if (str2.endsWith("/")) {
            return str2;
        }
        return str2 + "/";
    }

    static void setCDNResources(String[] strArr) {
        jsNames = strArr;
    }

    static String[] getCDNResources() {
        return jsNames;
    }

    static void setLocalSourcesOnly(boolean z) {
        useLocalOnly = z;
    }

    public static boolean isLocalSourcesOnly() {
        return useLocalOnly;
    }
}
