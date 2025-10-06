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
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static OkHttpClient f17381a;

    /* compiled from: OkHttpTool.java */
    class a implements CookieJar {

        /* renamed from: a, reason: collision with root package name */
        private final HashMap<String, List<Cookie>> f17382a = new HashMap<>();

        a() {
        }

        @Override // okhttp3.CookieJar
        public List<Cookie> loadForRequest(HttpUrl httpUrl) {
            List<Cookie> list = this.f17382a.get(httpUrl.host());
            return list != null ? list : new ArrayList();
        }

        @Override // okhttp3.CookieJar
        public void saveFromResponse(HttpUrl httpUrl, List<Cookie> list) {
            this.f17382a.put(httpUrl.host(), list);
        }
    }

    /* compiled from: OkHttpTool.java */
    /* renamed from: com.unad.sdk.util.b$b, reason: collision with other inner class name */
    class C0311b implements Callback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.unad.sdk.util.a f17383a;

        C0311b(com.unad.sdk.util.a aVar) {
            this.f17383a = aVar;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            this.f17383a.a(call, iOException);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            try {
                this.f17383a.a(call, response.body().string());
            } catch (Exception e2) {
                this.f17383a.a(call, e2);
            }
        }
    }

    static {
        new Handler(Looper.getMainLooper());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f17381a = builder.connectTimeout(20L, timeUnit).readTimeout(30L, timeUnit).cookieJar(new a()).build();
    }

    public static void a(String str, Map<String, String> map, com.unad.sdk.util.a aVar) {
        f17381a.newCall(new Request.Builder().url(str).get().build()).enqueue(new C0311b(aVar));
    }
}
