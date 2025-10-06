package com.mbridge.msdk.videocommon.download;

import android.net.Uri;
import android.text.TextUtils;
import com.iab.omid.library.mmadbridge.ScriptInjector;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a;
import com.mbridge.msdk.foundation.tools.C7723al;
import com.mbridge.msdk.foundation.tools.C7749x;
import com.mbridge.msdk.foundation.tools.C7750y;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p304a.C7312b;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import java.util.List;

/* compiled from: ResourceManager.java */
/* renamed from: com.mbridge.msdk.videocommon.download.k */
/* loaded from: classes4.dex */
public final class C8532k {

    /* renamed from: a */
    private static String f24522a = "ResourceManager";

    /* renamed from: b */
    private String f24523b;

    /* compiled from: ResourceManager.java */
    /* renamed from: com.mbridge.msdk.videocommon.download.k$a */
    private static class a {

        /* renamed from: a */
        public static C8532k f24525a = new C8532k(null);
    }

    /* synthetic */ C8532k(AnonymousClass1 anonymousClass1) {
        this();
    }

    private C8532k() {
        this.f24523b = C7614e.m25687b(EnumC7612c.MBRIDGE_700_RES);
    }

    /* renamed from: a */
    public static C8532k m28956a() {
        return a.f24525a;
    }

    /* compiled from: ResourceManager.java */
    /* renamed from: com.mbridge.msdk.videocommon.download.k$1, reason: invalid class name */
    final class AnonymousClass1 extends AbstractRunnableC7625a {

        /* renamed from: a */
        final /* synthetic */ C8532k f24524a;

        @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
        /* renamed from: b */
        public final void mo24573b() {
        }

        @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
        /* renamed from: a */
        public final void mo24570a() {
            C7750y.m26487c(this.f24524a.f24523b);
        }
    }

    /* renamed from: a */
    public final synchronized String m28960a(String str, byte[] bArr) {
        String message;
        String str2 = "unknow exception ";
        if (bArr != null) {
            try {
                if (bArr.length > 0) {
                    String str3 = this.f24523b + "/" + SameMD5.getMD5(C7723al.m26321b(str)) + ".zip";
                    File file = new File(str3);
                    if (C7750y.m26481a(bArr, file)) {
                        Uri parse = Uri.parse(str);
                        List<String> queryParameters = parse.getQueryParameters("nc");
                        if (queryParameters != null && queryParameters.size() != 0) {
                            str2 = m28958a(str, str3, file);
                        }
                        List<String> queryParameters2 = parse.getQueryParameters("md5filename");
                        if (queryParameters2 != null && queryParameters2.size() > 0) {
                            String str4 = queryParameters2.get(0);
                            if (!TextUtils.isEmpty(str4) && str4.equals(C7749x.m26473a(file))) {
                                str2 = m28958a(str, str3, file);
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        C7750y.m26482b(file);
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

    /* renamed from: a */
    private String m28958a(String str, String str2, File file) {
        String m26476a = C7750y.m26476a(str2, this.f24523b + "/" + SameMD5.getMD5(C7723al.m26321b(str)));
        return TextUtils.isEmpty(m26476a) ? C7750y.m26482b(file) : m26476a;
    }

    /* renamed from: a */
    public final String m28959a(String str) {
        String str2;
        String str3 = "";
        try {
            String str4 = this.f24523b + "/" + SameMD5.getMD5(C7723al.m26321b(str));
            List<String> queryParameters = Uri.parse(str).getQueryParameters("foldername");
            if (queryParameters == null || queryParameters.size() <= 0) {
                return null;
            }
            String str5 = queryParameters.get(0);
            if (TextUtils.isEmpty(str5)) {
                return null;
            }
            String str6 = str4 + "/" + str5 + "/" + str5 + ".html";
            if (!C7750y.m26480a(str6)) {
                return null;
            }
            try {
                C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
                if (m24393b != null && !TextUtils.isEmpty(m24393b.m24307aw())) {
                    File file = new File(str6);
                    C7750y.m26481a(C7312b.m23970c(ScriptInjector.injectScriptContentIntoHtml(MBridgeConstans.OMID_JS_SERVICE_CONTENT, C7750y.m26475a(file))).getBytes(), file);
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
