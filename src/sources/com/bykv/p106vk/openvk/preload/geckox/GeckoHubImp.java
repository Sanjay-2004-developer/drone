package com.bykv.p106vk.openvk.preload.geckox;

import android.content.Context;
import android.webkit.WebResourceResponse;
import com.bykv.p106vk.openvk.preload.falconx.loader.C2018a;
import com.bykv.p106vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p106vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.p106vk.openvk.preload.geckox.net.INetWork;
import com.bykv.p106vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public class GeckoHubImp {

    /* renamed from: com.bykv.vk.openvk.preload.geckox.GeckoHubImp$a */
    static class C2020a {

        /* renamed from: a */
        private static GeckoHubImp f6562a = new GeckoHubImp();
    }

    public static GeckoHubImp inst(Context context) {
        C2040c.m10980a(context);
        return C2020a.f6562a;
    }

    private GeckoHubImp() {
    }

    public static void setRandomHost(String str) {
        C2040c.m10984a(str);
    }

    public void preload(String str, IStatisticMonitor iStatisticMonitor, Set<String> set, INetWork iNetWork) {
        C2040c.m10979a();
        C2040c.m10985a(str, iStatisticMonitor, set, iNetWork);
    }

    public C2018a getGeckoResLoader() {
        C2040c.m10979a();
        return C2040c.m10987b();
    }

    public void releaseGeckoResLoader(ILoader iLoader) {
        C2040c.m10979a();
        C2040c.m10983a(iLoader);
    }

    public WebResourceResponseModel findResAndMsg(ILoader iLoader, String str, String str2) {
        return C2040c.m10979a().m10989a(iLoader, str, str2);
    }

    public WebResourceResponse findRes(ILoader iLoader, String str, String str2) {
        return C2040c.m10979a().m10989a(iLoader, str, str2).getWebResourceResponse();
    }

    public int getResCount(ILoader iLoader, String str) {
        C2040c.m10979a();
        return C2040c.m10978a(iLoader, str);
    }

    public static void setThreadPoolExecutor(ThreadPoolExecutor threadPoolExecutor) {
        C2031b.m10962a(threadPoolExecutor);
    }
}
