package com.unad.sdk;

import android.content.Context;
import android.util.Log;
import com.google.gson.Gson;
import com.unad.sdk.tool.AdInfoListener;
import com.unad.sdk.util.AbstractC8711a;
import com.unad.sdk.util.C8712b;
import com.unad.sdk.util.GsonUtils;
import com.unad.sdk.util.IPSharedPreferencesUtil;
import okhttp3.Call;
import org.json.JSONObject;

/* compiled from: AdInfoManager.java */
/* renamed from: com.unad.sdk.a */
/* loaded from: classes4.dex */
public class C8701a {

    /* renamed from: a */
    private static C8701a f24966a = null;

    /* renamed from: b */
    protected static AdInfo f24967b = null;

    /* renamed from: c */
    protected static boolean f24968c = true;

    /* compiled from: AdInfoManager.java */
    /* renamed from: com.unad.sdk.a$a */
    class a extends AbstractC8711a {

        /* renamed from: a */
        final /* synthetic */ IPSharedPreferencesUtil f24969a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, IPSharedPreferencesUtil iPSharedPreferencesUtil) {
            super(context);
            this.f24969a = iPSharedPreferencesUtil;
        }

        @Override // com.unad.sdk.util.AbstractC8711a
        /* renamed from: a */
        public void mo29189a(Call call, Exception exc) {
        }

        @Override // com.unad.sdk.util.AbstractC8711a
        /* renamed from: a */
        public void mo29190a(Call call, String str) {
            try {
                String string = new JSONObject(str).getString("result");
                this.f24969a.m29226a(IPSharedPreferencesUtil.f25002b, string);
                UNAD.serviceId = string;
            } catch (Exception unused) {
            }
        }
    }

    private C8701a() {
    }

    /* renamed from: a */
    protected static C8701a m29183a() {
        if (f24966a == null) {
            f24966a = new C8701a();
        }
        return f24966a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m29188b(Context context, String str) {
        if (context == null) {
            return;
        }
        try {
            IPSharedPreferencesUtil iPSharedPreferencesUtil = new IPSharedPreferencesUtil(context);
            if (f24967b != null) {
                iPSharedPreferencesUtil.m29226a("ADINFO" + str, new Gson().toJson(f24967b));
            }
        } catch (Exception unused) {
        }
    }

    /* compiled from: AdInfoManager.java */
    /* renamed from: com.unad.sdk.a$b */
    class b extends AbstractC8711a {

        /* renamed from: a */
        final /* synthetic */ boolean f24970a;

        /* renamed from: b */
        final /* synthetic */ AdInfoListener f24971b;

        /* renamed from: c */
        final /* synthetic */ Context f24972c;

        /* renamed from: d */
        final /* synthetic */ String f24973d;

        /* renamed from: e */
        final /* synthetic */ boolean f24974e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, boolean z, AdInfoListener adInfoListener, Context context2, String str, boolean z2) {
            super(context);
            this.f24970a = z;
            this.f24971b = adInfoListener;
            this.f24972c = context2;
            this.f24973d = str;
            this.f24974e = z2;
        }

        @Override // com.unad.sdk.util.AbstractC8711a
        /* renamed from: a */
        public void mo29189a(Call call, Exception exc) {
            AdInfoListener adInfoListener;
            if (this.f24970a && (adInfoListener = this.f24971b) != null) {
                adInfoListener.error("-1", exc.getMessage());
            }
            C8701a.m29188b(this.f24972c, this.f24973d);
        }

        @Override // com.unad.sdk.util.AbstractC8711a
        /* renamed from: a */
        public void mo29190a(Call call, String str) {
            AdInfoListener adInfoListener;
            AdInfoListener adInfoListener2;
            AdInfoListener adInfoListener3;
            try {
                AdInfo adInfo = (AdInfo) GsonUtils.GsonToBean(str, AdInfo.class);
                C8701a.f24967b = adInfo;
                if (this.f24973d.equals(adInfo.getAppId())) {
                    Log.i("UNAD_SDK", "init file ok");
                    new IPSharedPreferencesUtil(this.f24972c).m29226a("ADINFO" + this.f24973d, str);
                    if (this.f24970a && (adInfoListener3 = this.f24971b) != null) {
                        adInfoListener3.onAdLoadOk();
                    }
                } else {
                    Log.i("UNAD_SDK", "config error");
                    if (this.f24970a && (adInfoListener2 = this.f24971b) != null) {
                        adInfoListener2.error(C8701a.f24967b.getStatus(), C8701a.f24967b.getDes());
                    }
                }
                C8701a.m29185a(this.f24972c, this.f24973d);
            } catch (Exception e2) {
                e2.printStackTrace();
                if (this.f24970a && (adInfoListener = this.f24971b) != null) {
                    if (this.f24974e) {
                        adInfoListener.error("99999", "Network error or AppId is invalid!");
                    } else {
                        adInfoListener.error("-1", e2.toString() + " exception");
                    }
                }
                C8701a.m29188b(this.f24972c, this.f24973d);
            }
        }
    }

    /* renamed from: a */
    protected static void m29186a(String str, Context context, AdInfoListener adInfoListener, String str2) {
        IPSharedPreferencesUtil iPSharedPreferencesUtil = new IPSharedPreferencesUtil(context);
        String m29227b = iPSharedPreferencesUtil.m29227b("ADINFO" + str, "");
        if ("0".equals(str2)) {
            iPSharedPreferencesUtil.m29226a("ADINFO" + str, "");
            m29227b = "";
        }
        if ("".equals(m29227b)) {
            Log.i("UNAD_SDK", "file is null");
            f24968c = false;
            m29187a(str, "https://unad.oss-accelerate.aliyuncs.com/" + str + ".json", context, true, adInfoListener, true);
            return;
        }
        try {
            f24967b = (AdInfo) GsonUtils.GsonToBean(m29227b, AdInfo.class);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        AdInfo adInfo = f24967b;
        if (adInfo != null && str.equals(adInfo.getAppId())) {
            String m29227b2 = iPSharedPreferencesUtil.m29227b(IPSharedPreferencesUtil.f25002b, "");
            if (!"".equals(m29227b2)) {
                UNAD.serviceId = m29227b2;
            }
            adInfoListener.onAdLoadOk();
            return;
        }
        f24968c = false;
        iPSharedPreferencesUtil.m29226a("ADINFO" + str, "");
        m29187a(str, "https://unad.oss-accelerate.aliyuncs.com/" + str + ".json", context, true, adInfoListener, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m29185a(Context context, String str) {
        AdInfo adInfo;
        try {
            IPSharedPreferencesUtil iPSharedPreferencesUtil = new IPSharedPreferencesUtil(context);
            String m29227b = iPSharedPreferencesUtil.m29227b(IPSharedPreferencesUtil.f25002b, "");
            String str2 = "http://developer.adgo.link:8083/ad/serial/";
            if ("".equals(m29227b) && (adInfo = f24967b) != null && adInfo.isGetServiceId()) {
                if (f24967b.getIdServer() != null && f24967b.getIdServer().length() > 0) {
                    str2 = f24967b.getIdServer();
                }
                C8712b.m29228a(str2 + str, null, new a(context, iPSharedPreferencesUtil));
                return;
            }
            UNAD.serviceId = m29227b;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    protected static void m29184a(Context context) {
        if (f24968c) {
            f24968c = false;
            String str = UNAD.APPID;
            if (str == null || str.length() <= 1) {
                return;
            }
            m29187a(UNAD.APPID, "https://unad.oss-accelerate.aliyuncs.com/" + UNAD.APPID + ".json", context, false, null, false);
        }
    }

    /* renamed from: a */
    private static void m29187a(String str, String str2, Context context, boolean z, AdInfoListener adInfoListener, boolean z2) {
        C8712b.m29228a(str2, null, new b(context, z, adInfoListener, context, str, z2));
    }
}
