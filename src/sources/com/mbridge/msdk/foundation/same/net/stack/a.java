package com.mbridge.msdk.foundation.same.net.stack;

import com.ironsource.mediationsdk.config.VersionInfo;
import com.mbridge.msdk.foundation.same.net.j;
import com.mbridge.msdk.foundation.tools.aa;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import org.chromium.net.CronetEngine;
import org.chromium.net.UploadDataProviders;
import org.chromium.net.UrlRequest;

/* compiled from: CronetStack.java */
/* loaded from: classes3.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    private CronetEngine f13945a;

    /* renamed from: b, reason: collision with root package name */
    private BlockingQueue<com.mbridge.msdk.foundation.same.net.a.b> f13946b = new ArrayBlockingQueue(2, true);

    public a() {
        aa.d("CronetStack", "Cronet stack init.");
        this.f13945a = com.mbridge.msdk.foundation.same.net.a.a.a().b();
    }

    @Override // com.mbridge.msdk.foundation.same.net.stack.b
    public final com.mbridge.msdk.foundation.same.net.f.b performRequest(j<?> jVar) throws IOException {
        int i2;
        com.mbridge.msdk.foundation.same.net.a.b poll;
        aa.d("CronetStack", "CronetStack request start : " + jVar.b() + " " + a(jVar));
        int l2 = jVar.l();
        int k2 = jVar.k();
        if (l2 == 0) {
            l2 = 30000;
        }
        if (k2 == 0) {
            k2 = 30000;
        }
        aa.d("CronetStack", "Cronet writeTimeout : " + l2 + " readTimeout : " + k2);
        UrlRequest.Builder newUrlRequestBuilder = this.f13945a.newUrlRequestBuilder(jVar.b(), new com.mbridge.msdk.foundation.same.net.a.c(this.f13946b), com.mbridge.msdk.foundation.same.net.a.a.a().c());
        int h2 = jVar.h();
        if (h2 != 1) {
            i2 = 4;
            if (h2 != 3 && h2 != 4) {
                i2 = 3;
            }
        } else {
            i2 = 2;
        }
        UrlRequest.Builder allowDirectExecutor = newUrlRequestBuilder.setPriority(i2).setHttpMethod(a(jVar)).allowDirectExecutor();
        if (jVar.e() != null) {
            for (Map.Entry<String, String> entry : jVar.e().entrySet()) {
                allowDirectExecutor.addHeader(entry.getKey(), entry.getValue());
            }
        }
        if (jVar.f() != null) {
            allowDirectExecutor.setUploadDataProvider(UploadDataProviders.create(jVar.f()), com.mbridge.msdk.foundation.same.net.a.a.a().c());
        }
        UrlRequest build = allowDirectExecutor.build();
        build.start();
        try {
            poll = this.f13946b.poll(l2, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
            Thread.currentThread().interrupt();
        }
        if (poll == null) {
            a(build, jVar);
            this.f13946b.clear();
            aa.d("CronetStack", "Request cancel because request timeout");
            throw new IOException("request timeout.");
        }
        if (poll.a() == 0) {
            poll = this.f13946b.poll(k2, TimeUnit.MILLISECONDS);
        }
        r4 = poll.a() == 1 ? poll.b() : null;
        if (poll.a() == 2) {
            throw new IOException(poll.c());
        }
        if (r4 == null) {
            a(build, jVar);
            this.f13946b.clear();
            aa.d("CronetStack", "response cancel because response timeout");
            throw new IOException("Response timeout.");
        }
        aa.d("CronetStack", "HttpResponse : " + r4.a() + " content : " + r4.c().toString());
        return r4;
    }

    private void a(UrlRequest urlRequest, j<?> jVar) {
        if (urlRequest != null) {
            urlRequest.cancel();
        }
        if (jVar != null) {
            jVar.c();
        }
    }

    private String a(j<?> jVar) {
        switch (jVar.a()) {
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
