package com.unad.sdk.util;

import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: OkHttpTool.java */
/* renamed from: com.unad.sdk.util.b */
/* loaded from: classes4.dex */
public class C8712b {

    /* renamed from: a */
    private static OkHttpClient f25007a;

    /* compiled from: OkHttpTool.java */
    /* renamed from: com.unad.sdk.util.b$a */
    class a implements CookieJar {

        /* renamed from: a */
        private final HashMap<String, List<Cookie>> f25008a = new HashMap<>();

        a() {
        }

        @Override // okhttp3.CookieJar
        public List<Cookie> loadForRequest(HttpUrl httpUrl) {
            List<Cookie> list = this.f25008a.get(httpUrl.host());
            return list != null ? list : new ArrayList();
        }

        @Override // okhttp3.CookieJar
        public void saveFromResponse(HttpUrl httpUrl, List<Cookie> list) {
            this.f25008a.put(httpUrl.host(), list);
        }
    }

    /* compiled from: OkHttpTool.java */
    /* renamed from: com.unad.sdk.util.b$b */
    class b implements Callback {

        /* renamed from: a */
        final /* synthetic */ AbstractC8711a f25009a;

        b(AbstractC8711a abstractC8711a) {
            this.f25009a = abstractC8711a;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            this.f25009a.mo29189a(call, iOException);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            try {
                this.f25009a.mo29190a(call, response.body().string());
            } catch (Exception e2) {
                this.f25009a.mo29189a(call, e2);
            }
        }
    }

    static {
        new Handler(Looper.getMainLooper());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f25007a = builder.connectTimeout(20L, timeUnit).readTimeout(30L, timeUnit).cookieJar(new a()).build();
    }

    /* renamed from: a */
    public static void m29228a(String str, Map<String, String> map, AbstractC8711a abstractC8711a) {
        f25007a.newCall(new Request.Builder().url(str).get().build()).enqueue(new b(abstractC8711a));
    }
}
