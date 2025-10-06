package com.apm.insight;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.apm.insight.p014f.C0779b;
import com.apm.insight.p018j.C0795b;
import com.apm.insight.p020l.C0828q;
import com.apm.insight.runtime.C0871o;
import com.apm.insight.runtime.ConfigManager;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class MonitorCrash {
    private static volatile boolean sAppMonitorCrashInit = false;
    Config mConfig;
    AttachUserData mCustomData;
    AttachUserData mCustomLongData;
    HeaderParams mParams;
    HashMap<String, String> mTagMap = new HashMap<>();

    public class Config {
        String mAid;
        String mChannel;
        String mDeviceId;
        String[] mPackageName;
        String mSSID;
        String[] mSoList;
        String[] mThreadList;
        String mUID;
        long mVersionInt = -1;
        String mVersionStr;

        public Config() {
        }

        public Config setChannel(String str) {
            this.mChannel = str;
            C0795b.m1510d();
            return this;
        }

        public Config setDeviceId(String str) {
            this.mDeviceId = str;
            C0795b.m1510d();
            return this;
        }

        public Config setPackageName(String str) {
            return setPackageName(str);
        }

        public Config setPackageName(String... strArr) {
            this.mPackageName = strArr;
            C0795b.m1510d();
            return this;
        }

        public Config setSSID(String str) {
            this.mSSID = str;
            C0795b.m1510d();
            return this;
        }

        public Config setSoList(String[] strArr) {
            this.mSoList = strArr;
            C0795b.m1510d();
            return this;
        }

        public Config setThreadList(String[] strArr) {
            this.mThreadList = strArr;
            C0795b.m1510d();
            return this;
        }

        public Config setUID(String str) {
            this.mUID = str;
            C0795b.m1510d();
            return this;
        }
    }

    public interface HeaderParams {
        Map<String, Object> getCommonParams();
    }

    private MonitorCrash(Context context, String str, long j2, String str2) {
        Config config = new Config();
        this.mConfig = config;
        config.mAid = str;
        this.mConfig.mVersionInt = j2;
        this.mConfig.mVersionStr = str2;
        C0786h.m1432a(context, this);
    }

    private MonitorCrash(String str, long j2, String str2, String... strArr) {
        Config config = new Config();
        this.mConfig = config;
        config.mAid = str;
        this.mConfig.mVersionInt = j2;
        this.mConfig.mVersionStr = str2;
        this.mConfig.mPackageName = strArr;
        C0786h.m1433a(this);
    }

    public static MonitorCrash init(Context context, String str, long j2, String str2) {
        if (sAppMonitorCrashInit) {
            return null;
        }
        synchronized (MonitorCrash.class) {
            if (sAppMonitorCrashInit) {
                return null;
            }
            sAppMonitorCrashInit = true;
            C0871o.m2100a(context, true, true, true, true, 0L);
            return new MonitorCrash(context, str, j2, str2);
        }
    }

    public static MonitorCrash initSDK(Context context, String str, long j2, String str2, String str3) {
        C0871o.m2100a(context, true, true, true, true, 0L);
        MonitorCrash monitorCrash = new MonitorCrash(str, j2, str2, str3);
        monitorCrash.config().setPackageName(str3);
        return monitorCrash;
    }

    public static MonitorCrash initSDK(Context context, String str, long j2, String str2, String str3, String[] strArr) {
        C0871o.m2100a(context, true, true, true, true, 0L);
        MonitorCrash monitorCrash = new MonitorCrash(str, j2, str2, str3);
        monitorCrash.config().setPackageName(str3).setSoList(strArr);
        return monitorCrash;
    }

    public static MonitorCrash initSDK(Context context, String str, long j2, String str2, String... strArr) {
        C0871o.m2100a(context, true, true, true, true, 0L);
        MonitorCrash monitorCrash = new MonitorCrash(str, j2, str2, strArr);
        monitorCrash.config().setPackageName(strArr);
        return monitorCrash;
    }

    public static MonitorCrash initSDK(Context context, String str, long j2, String str2, String[] strArr, String[] strArr2) {
        C0871o.m2100a(context, true, true, true, true, 0L);
        MonitorCrash monitorCrash = new MonitorCrash(str, j2, str2, strArr);
        monitorCrash.config().setPackageName(strArr).setSoList(strArr2);
        return monitorCrash;
    }

    public MonitorCrash addTags(String str, String str2) {
        this.mTagMap.put(str, str2);
        return this;
    }

    public Config config() {
        return this.mConfig;
    }

    public void registerCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        if (this == C0786h.f1180b) {
            C0871o.m2101a(iCrashCallback, crashType);
        } else {
            C0871o.m2101a((ICrashCallback) new C0749b(this.mConfig.mAid, iCrashCallback), crashType);
        }
    }

    public void registerOOMCallback(IOOMCallback iOOMCallback) {
        if (this == C0786h.f1180b) {
            C0871o.m2102a(iOOMCallback);
        } else {
            C0871o.m2102a(new C0749b(this.mConfig.mAid, iOOMCallback));
        }
    }

    public void reportCustomErr(String str, String str2, Throwable th) {
        C0779b.m1384a(this, th, str, true, null, str2, "core_exception_monitor");
    }

    public MonitorCrash setCustomDataCallback(AttachUserData attachUserData) {
        this.mCustomData = attachUserData;
        return this;
    }

    public MonitorCrash setReportUrl(String str) {
        int i2;
        if (TextUtils.isEmpty(str)) {
            return this;
        }
        int indexOf = str.indexOf("://");
        if (indexOf < 0) {
            str = DtbConstants.HTTPS + str;
            i2 = 8;
        } else {
            i2 = indexOf + 3;
        }
        int indexOf2 = str.indexOf("/", i2);
        if (indexOf2 >= 0) {
            str = str.substring(0, indexOf2);
        }
        C0828q.m1772a((Object) ("set url " + str));
        C0790i.m1488i().setLaunchCrashUrl(str + ConfigManager.EXCEPTION_URL_SUFFIX);
        C0790i.m1488i().setJavaCrashUploadUrl(str + ConfigManager.JAVA_URL_SUFFIX);
        C0790i.m1488i().setNativeCrashUrl(str + ConfigManager.NATIVE_URL_SUFFIX);
        C0790i.m1488i().setConfigUrl(str + ConfigManager.CONFIG_URL_SUFFIX);
        return this;
    }

    public MonitorCrash withOtherHeaders(HeaderParams headerParams) {
        this.mParams = headerParams;
        return this;
    }
}
