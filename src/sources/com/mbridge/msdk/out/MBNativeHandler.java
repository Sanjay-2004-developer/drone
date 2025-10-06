package com.mbridge.msdk.out;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.p337db.C7544f;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.mbnative.p374c.C7826a;
import com.mbridge.msdk.mbnative.p376e.C7852a;
import com.mbridge.msdk.out.NativeListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MBNativeHandler extends MBCommonHandler implements BaseExtraInterfaceForHandler {
    private static final String TAG = "com.mbridge.msdk.out.MBNativeHandler";
    public static final String TEMPLATE_ID = "id";
    public static final String TEMPLATE_NUM = "ad_num";
    private static String mUnitID;
    private C7826a adListener;
    private C7357a clickControler;
    private Context context;
    private Map<String, Object> map;
    private C7852a nativeProvider;
    private List<NativeListener.Template> templateList;
    private NativeListener.NativeTrackingListener trackingListener;

    public void setMustBrowser(boolean z) {
        C7716ae.f21089a = z;
    }

    public MBNativeHandler(Context context) {
        this.adListener = new C7826a();
        this.context = context;
        if (C7535b.m25216d().m25238g() == null && context != null) {
            C7535b.m25216d().m25229b(context);
        }
        Map<String, Object> map = this.map;
        if (map == null || !map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID)) {
            return;
        }
        String str = (String) this.map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C7826a c7826a = this.adListener;
        if (c7826a != null) {
            c7826a.m26839a(str);
        }
        String m26295g = C7717af.m26295g(str);
        if (TextUtils.isEmpty(m26295g)) {
            return;
        }
        C7717af.m26261a(str, m26295g);
    }

    public MBNativeHandler(Map<String, Object> map, Context context) {
        super(map, context);
        this.adListener = new C7826a();
        this.context = context;
        this.map = map;
        if (C7535b.m25216d().m25238g() == null && context != null) {
            C7535b.m25216d().m25229b(context);
        }
        if (map != null) {
            try {
                if (map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID) && map.get(MBridgeConstans.PROPERTIES_UNIT_ID) != null && (map.get(MBridgeConstans.PROPERTIES_UNIT_ID) instanceof String) && map.containsKey(MBridgeConstans.NATIVE_VIDEO_WIDTH) && map.get(MBridgeConstans.NATIVE_VIDEO_WIDTH) != null && (map.get(MBridgeConstans.NATIVE_VIDEO_WIDTH) instanceof Integer) && map.containsKey(MBridgeConstans.NATIVE_VIDEO_HEIGHT) && map.get(MBridgeConstans.NATIVE_VIDEO_HEIGHT) != null) {
                    boolean z = map.get(MBridgeConstans.NATIVE_VIDEO_HEIGHT) instanceof Integer;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (map == null || !map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID)) {
            return;
        }
        String str = (String) map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C7826a c7826a = this.adListener;
        if (c7826a != null) {
            c7826a.m26839a(str);
        }
        String m26295g = C7717af.m26295g(str);
        if (TextUtils.isEmpty(m26295g)) {
            return;
        }
        C7717af.m26261a(str, m26295g);
    }

    public static Map<String, Object> getNativeProperties(String str, String str2) {
        HashMap hashMap = new HashMap();
        mUnitID = str2;
        hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
        String str3 = MBridgeConstans.PLACEMENT_ID;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        hashMap.put(str3, str);
        hashMap.put(MBridgeConstans.PLUGIN_NAME, new String[]{MBridgeConstans.PLUGIN_NATIVE});
        hashMap.put(MBridgeConstans.PROPERTIES_LAYOUT_TYPE, 0);
        return hashMap;
    }

    public void addTemplate(NativeListener.Template template) {
        if (template != null) {
            if (this.templateList == null) {
                this.templateList = new ArrayList();
            }
            this.templateList.add(template);
        }
    }

    public void handleResult(Campaign campaign, String str) {
        if (this.clickControler == null) {
            Map<String, Object> map = this.map;
            this.clickControler = new C7357a(this.context, map != null ? (String) map.get(MBridgeConstans.PROPERTIES_UNIT_ID) : null);
        }
        this.clickControler.m24485a(campaign, str);
    }

    public String buildTemplateString() {
        try {
            List<NativeListener.Template> list = this.templateList;
            if (list == null || list.size() <= 0) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (NativeListener.Template template : this.templateList) {
                stringBuffer.append("{\"id\":").append(template.getId() + ",").append("\"ad_num\":").append(template.getAdNum() + "},");
            }
            return "[{$native_info}]".replace("{$native_info}", stringBuffer.subSequence(0, stringBuffer.lastIndexOf(",")));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getTemplateString(List<NativeListener.Template> list) {
        if (list == null) {
            return null;
        }
        try {
            if (list.size() <= 0) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (NativeListener.Template template : list) {
                stringBuffer.append("{\"id\":").append(template.getId() + ",").append("\"ad_num\":").append(template.getAdNum() + "},");
            }
            return "[{$native_info}]".replace("{$native_info}", stringBuffer.subSequence(0, stringBuffer.lastIndexOf(",")));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.mbridge.msdk.out.MBCommonHandler
    public boolean load() {
        if (this.properties != null && this.properties.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID)) {
            loadMB();
            return true;
        }
        C7712aa.m26197c(TAG, "no unit id.");
        return true;
    }

    private boolean loadMB() {
        if (this.properties != null && this.properties.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID)) {
            List<NativeListener.Template> list = this.templateList;
            if (list != null && list.size() > 0) {
                try {
                    this.properties.put(MBridgeConstans.NATIVE_INFO, buildTemplateString());
                } catch (Exception unused) {
                    C7712aa.m26197c(TAG, "MBSDK set template error");
                }
            }
            try {
                this.properties.put(MBridgeConstans.PROPERTIES_HANDLER_CONTROLLER, this);
                if (this.nativeProvider == null) {
                    C7852a c7852a = new C7852a(this.adListener, this.trackingListener);
                    this.nativeProvider = c7852a;
                    c7852a.m26988a(this.context, (Resources) null, this.properties);
                }
                this.nativeProvider.m26987a();
                return true;
            } catch (Exception e2) {
                e2.printStackTrace();
                return true;
            }
        }
        C7712aa.m26197c(TAG, "no unit id.");
        return true;
    }

    public boolean loadFrame() {
        if (this.properties != null && this.properties.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID)) {
            loadMBFrame();
            return true;
        }
        C7712aa.m26197c(TAG, "no unit id.");
        return true;
    }

    private boolean loadMBFrame() {
        List<NativeListener.Template> list = this.templateList;
        if (list != null && list.size() > 0) {
            try {
                this.properties.put(MBridgeConstans.NATIVE_INFO, buildTemplateString());
            } catch (Exception unused) {
                C7712aa.m26197c(TAG, "MBSDK set template error");
            }
        }
        try {
            this.properties.put(MBridgeConstans.PROPERTIES_HANDLER_CONTROLLER, this);
            if (this.nativeProvider == null) {
                C7852a c7852a = new C7852a(this.adListener, this.trackingListener);
                this.nativeProvider = c7852a;
                c7852a.m26988a(this.context, (Resources) null, this.properties);
            }
            this.nativeProvider.m26994b();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return true;
        }
    }

    public void registerView(View view, Campaign campaign) {
        if (this.nativeProvider == null) {
            this.nativeProvider = new C7852a(this.adListener, this.trackingListener);
            if (this.properties != null) {
                this.properties.put(MBridgeConstans.PROPERTIES_HANDLER_CONTROLLER, this);
            }
            this.nativeProvider.m26988a(this.context, (Resources) null, this.properties);
        }
        this.nativeProvider.m26989a(view, campaign);
    }

    public void registerView(View view, List<View> list, Campaign campaign) {
        if (this.nativeProvider == null) {
            this.nativeProvider = new C7852a(this.adListener, this.trackingListener);
            if (this.properties != null) {
                this.properties.put(MBridgeConstans.PROPERTIES_HANDLER_CONTROLLER, this);
            }
            this.nativeProvider.m26988a(this.context, (Resources) null, this.properties);
        }
        this.nativeProvider.m26990a(view, list, campaign);
    }

    public void unregisterView(View view, Campaign campaign) {
        if (this.nativeProvider == null) {
            this.nativeProvider = new C7852a(this.adListener, this.trackingListener);
            if (this.properties != null) {
                this.properties.put(MBridgeConstans.PROPERTIES_HANDLER_CONTROLLER, this);
            }
            this.nativeProvider.m26988a(this.context, (Resources) null, this.properties);
        }
        this.nativeProvider.m26995b(view, campaign);
        C7535b.m25216d().m25223a(mUnitID);
    }

    public void unregisterView(View view, List<View> list, Campaign campaign) {
        if (this.nativeProvider == null) {
            this.nativeProvider = new C7852a(this.adListener, this.trackingListener);
            if (this.properties != null) {
                this.properties.put(MBridgeConstans.PROPERTIES_HANDLER_CONTROLLER, this);
            }
            this.nativeProvider.m26988a(this.context, (Resources) null, this.properties);
        }
        this.nativeProvider.m26996b(view, list, campaign);
        C7535b.m25216d().m25223a(mUnitID);
    }

    @Override // com.mbridge.msdk.out.MBCommonHandler
    public void release() {
        C7852a c7852a = this.nativeProvider;
        if (c7852a != null) {
            c7852a.m26998d();
        }
        this.trackingListener = null;
        C7535b.m25216d().m25223a(mUnitID);
    }

    public C7826a getAdListener() {
        return this.adListener;
    }

    public void setAdListener(NativeListener.NativeAdListener nativeAdListener) {
        C7826a c7826a = new C7826a(nativeAdListener);
        this.adListener = c7826a;
        c7826a.m26839a(mUnitID);
        C7852a c7852a = this.nativeProvider;
        if (c7852a != null) {
            c7852a.m26991a(this.adListener);
        }
    }

    public NativeListener.NativeTrackingListener getTrackingListener() {
        return this.trackingListener;
    }

    public void setTrackingListener(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.trackingListener = nativeTrackingListener;
        C7852a c7852a = this.nativeProvider;
        if (c7852a != null) {
            c7852a.m26992a(nativeTrackingListener);
        }
    }

    public static class KeyWordInfo {
        String keyWordPN;
        String keyWorkVN;

        public String getKeyWordPN() {
            return this.keyWordPN;
        }

        public void setKeyWordPN(String str) {
            this.keyWordPN = str;
        }

        public String getKeyWorkVN() {
            return this.keyWorkVN;
        }

        public void setKeyWorkVN(String str) {
            this.keyWorkVN = str;
        }

        public KeyWordInfo(String str, String str2) {
            this.keyWordPN = str;
            this.keyWorkVN = str2;
        }
    }

    public void clearVideoCache() {
        try {
            C7852a c7852a = this.nativeProvider;
            if (c7852a != null) {
                c7852a.m26997c();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void clearCacheByUnitid(String str) {
        try {
            if (C7722ak.m26317a(str)) {
                return;
            }
            C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g())).m25327c(str);
            C7535b.m25216d().m25223a(str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String getRequestId() {
        C7852a c7852a = this.nativeProvider;
        return c7852a != null ? c7852a.m26999e() : "";
    }

    public String getCreativeIdWithUnitId() {
        C7852a c7852a = this.nativeProvider;
        return c7852a != null ? c7852a.m27000f() : "";
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        C7535b.m25216d().m25224a(mUnitID, jSONObject);
    }
}
