package com.mbridge.msdk.videocommon.download;

import android.net.Uri;
import android.text.TextUtils;
import com.iab.omid.library.mmadbridge.ScriptInjector;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.al;
import com.mbridge.msdk.foundation.tools.x;
import com.mbridge.msdk.foundation.tools.y;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import java.util.List;

/* compiled from: ResourceManager.java */
/* loaded from: classes4.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private static String f16958a = "ResourceManager";

    /* renamed from: b, reason: collision with root package name */
    private String f16959b;

    /* compiled from: ResourceManager.java */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        public static k f16961a = new k(null);
    }

    /* synthetic */ k(AnonymousClass1 anonymousClass1) {
        this();
    }

    private k() {
        this.f16959b = com.mbridge.msdk.foundation.same.b.e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_RES);
    }

    public static k a() {
        return a.f16961a;
    }

    /* compiled from: ResourceManager.java */
    /* renamed from: com.mbridge.msdk.videocommon.download.k$1, reason: invalid class name */
    final class AnonymousClass1 extends com.mbridge.msdk.foundation.same.e.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f16960a;

        @Override // com.mbridge.msdk.foundation.same.e.a
        public final void b() {
        }

        @Override // com.mbridge.msdk.foundation.same.e.a
        public final void a() {
            y.c(this.f16960a.f16959b);
        }
    }

    public final synchronized String a(String str, byte[] bArr) {
        String message;
        String str2 = "unknow exception ";
        if (bArr != null) {
            try {
                if (bArr.length > 0) {
                    String str3 = this.f16959b + "/" + SameMD5.getMD5(al.b(str)) + ".zip";
                    File file = new File(str3);
                    if (y.a(bArr, file)) {
                        Uri parse = Uri.parse(str);
                        List<String> queryParameters = parse.getQueryParameters("nc");
                        if (queryParameters != null && queryParameters.size() != 0) {
                            str2 = a(str, str3, file);
                        }
                        List<String> queryParameters2 = parse.getQueryParameters("md5filename");
                        if (queryParameters2 != null && queryParameters2.size() > 0) {
                            String str4 = queryParameters2.get(0);
                            if (!TextUtils.isEmpty(str4) && str4.equals(x.a(file))) {
                                str2 = a(str, str3, file);
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        y.b(file);
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
                message = e2.getMessage();
            }
        }
        message = str2;
        return message;
    }

    private String a(String str, String str2, File file) {
        String a2 = y.a(str2, this.f16959b + "/" + SameMD5.getMD5(al.b(str)));
        return TextUtils.isEmpty(a2) ? y.b(file) : a2;
    }

    public final String a(String str) {
        String str2;
        String str3 = "";
        try {
            String str4 = this.f16959b + "/" + SameMD5.getMD5(al.b(str));
            List<String> queryParameters = Uri.parse(str).getQueryParameters("foldername");
            if (queryParameters == null || queryParameters.size() <= 0) {
                return null;
            }
            String str5 = queryParameters.get(0);
            if (TextUtils.isEmpty(str5)) {
                return null;
            }
            String str6 = str4 + "/" + str5 + "/" + str5 + ".html";
            if (!y.a(str6)) {
                return null;
            }
            try {
                com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
                if (b2 != null && !TextUtils.isEmpty(b2.aw())) {
                    File file = new File(str6);
                    y.a(com.mbridge.msdk.a.b.c(ScriptInjector.injectScriptContentIntoHtml(MBridgeConstans.OMID_JS_SERVICE_CONTENT, y.a(file))).getBytes(), file);
                }
                str2 = str.substring(str.indexOf("?") + 1);
            } catch (Exception unused) {
                str2 = "";
            }
            if (!TextUtils.isEmpty(str2)) {
                str3 = "?" + str2;
            }
            return AdPayload.FILE_SCHEME + str6 + str3;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            e2.printStackTrace();
            return null;
        }
    }
}
