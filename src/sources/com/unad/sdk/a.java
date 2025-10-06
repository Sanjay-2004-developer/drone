package com.unad.sdk;

import android.content.Context;
import android.util.Log;
import com.google.gson.Gson;
import com.unad.sdk.tool.AdInfoListener;
import com.unad.sdk.util.GsonUtils;
import com.unad.sdk.util.IPSharedPreferencesUtil;
import okhttp3.Call;
import org.json.JSONObject;

/* compiled from: AdInfoManager.java */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static a f17342a = null;

    /* renamed from: b, reason: collision with root package name */
    protected static AdInfo f17343b = null;

    /* renamed from: c, reason: collision with root package name */
    protected static boolean f17344c = true;

    /* compiled from: AdInfoManager.java */
    /* renamed from: com.unad.sdk.a$a, reason: collision with other inner class name */
    class C0310a extends com.unad.sdk.util.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IPSharedPreferencesUtil f17345a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0310a(Context context, IPSharedPreferencesUtil iPSharedPreferencesUtil) {
            super(context);
            this.f17345a = iPSharedPreferencesUtil;
        }

        @Override // com.unad.sdk.util.a
        public void a(Call call, Exception exc) {
        }

        @Override // com.unad.sdk.util.a
        public void a(Call call, String str) {
            try {
                String string = new JSONObject(str).getString("result");
                this.f17345a.a(IPSharedPreferencesUtil.f17377b, string);
                UNAD.serviceId = string;
            } catch (Exception unused) {
            }
        }
    }

    private a() {
    }

    protected static a a() {
        if (f17342a == null) {
            f17342a = new a();
        }
        return f17342a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, String str) {
        if (context == null) {
            return;
        }
        try {
            IPSharedPreferencesUtil iPSharedPreferencesUtil = new IPSharedPreferencesUtil(context);
            if (f17343b != null) {
                iPSharedPreferencesUtil.a("ADINFO" + str, new Gson().toJson(f17343b));
            }
        } catch (Exception unused) {
        }
    }

    /* compiled from: AdInfoManager.java */
    class b extends com.unad.sdk.util.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f17346a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfoListener f17347b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f17348c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f17349d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f17350e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, boolean z, AdInfoListener adInfoListener, Context context2, String str, boolean z2) {
            super(context);
            this.f17346a = z;
            this.f17347b = adInfoListener;
            this.f17348c = context2;
            this.f17349d = str;
            this.f17350e = z2;
        }

        @Override // com.unad.sdk.util.a
        public void a(Call call, Exception exc) {
            AdInfoListener adInfoListener;
            if (this.f17346a && (adInfoListener = this.f17347b) != null) {
                adInfoListener.error("-1", exc.getMessage());
            }
            a.b(this.f17348c, this.f17349d);
        }

        @Override // com.unad.sdk.util.a
        public void a(Call call, String str) {
            AdInfoListener adInfoListener;
            AdInfoListener adInfoListener2;
            AdInfoListener adInfoListener3;
            try {
                AdInfo adInfo = (AdInfo) GsonUtils.GsonToBean(str, AdInfo.class);
                a.f17343b = adInfo;
                if (this.f17349d.equals(adInfo.getAppId())) {
                    Log.i("UNAD_SDK", "init file ok");
                    new IPSharedPreferencesUtil(this.f17348c).a("ADINFO" + this.f17349d, str);
                    if (this.f17346a && (adInfoListener3 = this.f17347b) != null) {
                        adInfoListener3.onAdLoadOk();
                    }
                } else {
                    Log.i("UNAD_SDK", "config error");
                    if (this.f17346a && (adInfoListener2 = this.f17347b) != null) {
                        adInfoListener2.error(a.f17343b.getStatus(), a.f17343b.getDes());
                    }
                }
                a.a(this.f17348c, this.f17349d);
            } catch (Exception e2) {
                e2.printStackTrace();
                if (this.f17346a && (adInfoListener = this.f17347b) != null) {
                    if (this.f17350e) {
                        adInfoListener.error("99999", "Network error or AppId is invalid!");
                    } else {
                        adInfoListener.error("-1", e2.toString() + " exception");
                    }
                }
                a.b(this.f17348c, this.f17349d);
            }
        }
    }

    protected static void a(String str, Context context, AdInfoListener adInfoListener, String str2) {
        IPSharedPreferencesUtil iPSharedPreferencesUtil = new IPSharedPreferencesUtil(context);
        String b2 = iPSharedPreferencesUtil.b("ADINFO" + str, "");
        if ("0".equals(str2)) {
            iPSharedPreferencesUtil.a("ADINFO" + str, "");
            b2 = "";
        }
        if ("".equals(b2)) {
            Log.i("UNAD_SDK", "file is null");
            f17344c = false;
            a(str, "https://unad.oss-accelerate.aliyuncs.com/" + str + ".json", context, true, adInfoListener, true);
            return;
        }
        try {
            f17343b = (AdInfo) GsonUtils.GsonToBean(b2, AdInfo.class);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        AdInfo adInfo = f17343b;
        if (adInfo != null && str.equals(adInfo.getAppId())) {
            String b3 = iPSharedPreferencesUtil.b(IPSharedPreferencesUtil.f17377b, "");
            if (!"".equals(b3)) {
                UNAD.serviceId = b3;
            }
            adInfoListener.onAdLoadOk();
            return;
        }
        f17344c = false;
        iPSharedPreferencesUtil.a("ADINFO" + str, "");
        a(str, "https://unad.oss-accelerate.aliyuncs.com/" + str + ".json", context, true, adInfoListener, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Context context, String str) {
        AdInfo adInfo;
        try {
            IPSharedPreferencesUtil iPSharedPreferencesUtil = new IPSharedPreferencesUtil(context);
            String b2 = iPSharedPreferencesUtil.b(IPSharedPreferencesUtil.f17377b, "");
            String str2 = "http://developer.adgo.link:8083/ad/serial/";
            if ("".equals(b2) && (adInfo = f17343b) != null && adInfo.isGetServiceId()) {
                if (f17343b.getIdServer() != null && f17343b.getIdServer().length() > 0) {
                    str2 = f17343b.getIdServer();
                }
                com.unad.sdk.util.b.a(str2 + str, null, new C0310a(context, iPSharedPreferencesUtil));
                return;
            }
            UNAD.serviceId = b2;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    protected static void a(Context context) {
        if (f17344c) {
            f17344c = false;
            String str = UNAD.APPID;
            if (str == null || str.length() <= 1) {
                return;
            }
            a(UNAD.APPID, "https://unad.oss-accelerate.aliyuncs.com/" + UNAD.APPID + ".json", context, false, null, false);
        }
    }

    private static void a(String str, String str2, Context context, boolean z, AdInfoListener adInfoListener, boolean z2) {
        com.unad.sdk.util.b.a(str2, null, new b(context, z, adInfoListener, context, str, z2));
    }
}
