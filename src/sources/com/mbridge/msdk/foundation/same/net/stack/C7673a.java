package com.mbridge.msdk.foundation.same.net.stack;

import com.ironsource.mediationsdk.config.VersionInfo;
import com.mbridge.msdk.foundation.same.net.AbstractC7667j;
import com.mbridge.msdk.foundation.same.net.p345a.C7633a;
import com.mbridge.msdk.foundation.same.net.p345a.C7634b;
import com.mbridge.msdk.foundation.same.net.p345a.C7635c;
import com.mbridge.msdk.foundation.same.net.p350f.C7652b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import org.chromium.net.CronetEngine;
import org.chromium.net.UploadDataProviders;
import org.chromium.net.UrlRequest;

/* compiled from: CronetStack.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.stack.a */
/* loaded from: classes3.dex */
public final class C7673a implements InterfaceC7674b {

    /* renamed from: a */
    private CronetEngine f20847a;

    /* renamed from: b */
    private BlockingQueue<C7634b> f20848b = new ArrayBlockingQueue(2, true);

    public C7673a() {
        C7712aa.m26198d("CronetStack", "Cronet stack init.");
        this.f20847a = C7633a.m25770a().m25773b();
    }

    @Override // com.mbridge.msdk.foundation.same.net.stack.InterfaceC7674b
    public final C7652b performRequest(AbstractC7667j<?> abstractC7667j) throws IOException {
        int i2;
        C7634b poll;
        C7712aa.m26198d("CronetStack", "CronetStack request start : " + abstractC7667j.m25870b() + " " + m25906a(abstractC7667j));
        int m25879l = abstractC7667j.m25879l();
        int m25878k = abstractC7667j.m25878k();
        if (m25879l == 0) {
            m25879l = 30000;
        }
        if (m25878k == 0) {
            m25878k = 30000;
        }
        C7712aa.m26198d("CronetStack", "Cronet writeTimeout : " + m25879l + " readTimeout : " + m25878k);
        UrlRequest.Builder newUrlRequestBuilder = this.f20847a.newUrlRequestBuilder(abstractC7667j.m25870b(), new C7635c(this.f20848b), C7633a.m25770a().m25774c());
        int mo25799h = abstractC7667j.mo25799h();
        if (mo25799h != 1) {
            i2 = 4;
            if (mo25799h != 3 && mo25799h != 4) {
                i2 = 3;
            }
        } else {
            i2 = 2;
        }
        UrlRequest.Builder allowDirectExecutor = newUrlRequestBuilder.setPriority(i2).setHttpMethod(m25906a(abstractC7667j)).allowDirectExecutor();
        if (abstractC7667j.m25874e() != null) {
            for (Map.Entry<String, String> entry : abstractC7667j.m25874e().entrySet()) {
                allowDirectExecutor.addHeader(entry.getKey(), entry.getValue());
            }
        }
        if (abstractC7667j.mo25808f() != null) {
            allowDirectExecutor.setUploadDataProvider(UploadDataProviders.create(abstractC7667j.mo25808f()), C7633a.m25770a().m25774c());
        }
        UrlRequest build = allowDirectExecutor.build();
        build.start();
        try {
            poll = this.f20848b.poll(m25879l, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
            Thread.currentThread().interrupt();
        }
        if (poll == null) {
            m25907a(build, abstractC7667j);
            this.f20848b.clear();
            C7712aa.m26198d("CronetStack", "Request cancel because request timeout");
            throw new IOException("request timeout.");
        }
        if (poll.m25776a() == 0) {
            poll = this.f20848b.poll(m25878k, TimeUnit.MILLISECONDS);
        }
        r4 = poll.m25776a() == 1 ? poll.m25777b() : null;
        if (poll.m25776a() == 2) {
            throw new IOException(poll.m25778c());
        }
        if (r4 == null) {
            m25907a(build, abstractC7667j);
            this.f20848b.clear();
            C7712aa.m26198d("CronetStack", "response cancel because response timeout");
            throw new IOException("Response timeout.");
        }
        C7712aa.m26198d("CronetStack", "HttpResponse : " + r4.m25811a() + " content : " + r4.m25813c().toString());
        return r4;
    }

    /* renamed from: a */
    private void m25907a(UrlRequest urlRequest, AbstractC7667j<?> abstractC7667j) {
        if (urlRequest != null) {
            urlRequest.cancel();
        }
        if (abstractC7667j != null) {
            abstractC7667j.m25872c();
        }
    }

    /* renamed from: a */
    private String m25906a(AbstractC7667j<?> abstractC7667j) {
        switch (abstractC7667j.m25860a()) {
            case 0:
                return "GET";
            case 1:
                return "POST";
            case 2:
                return "PUT";
            case 3:
                return "DELETE";
            case 4:
                return VersionInfo.GIT_BRANCH;
            case 5:
                return "OPTIONS";
            case 6:
                return "TRACE";
            case 7:
                return "PATCH";
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }
}
