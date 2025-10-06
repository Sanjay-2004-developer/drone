package com.mbridge.msdk.videocommon.download;

import android.text.TextUtils;
import com.iab.omid.library.mmadbridge.ScriptInjector;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a;
import com.mbridge.msdk.foundation.tools.C7723al;
import com.mbridge.msdk.foundation.tools.C7750y;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p304a.C7312b;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.io.File;

/* compiled from: HTMLResourceManager.java */
/* renamed from: com.mbridge.msdk.videocommon.download.h */
/* loaded from: classes4.dex */
public final class C8529h {

    /* renamed from: a */
    private String f24513a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HTMLResourceManager.java */
    /* renamed from: com.mbridge.msdk.videocommon.download.h$a */
    static class a {

        /* renamed from: a */
        public static C8529h f24515a = new C8529h(null);
    }

    /* synthetic */ C8529h(AnonymousClass1 anonymousClass1) {
        this();
    }

    private C8529h() {
        this.f24513a = C7614e.m25687b(EnumC7612c.MBRIDGE_700_HTML);
    }

    /* renamed from: a */
    public static C8529h m28940a() {
        return a.f24515a;
    }

    /* compiled from: HTMLResourceManager.java */
    /* renamed from: com.mbridge.msdk.videocommon.download.h$1, reason: invalid class name */
    final class AnonymousClass1 extends AbstractRunnableC7625a {

        /* renamed from: a */
        final /* synthetic */ C8529h f24514a;

        @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
        /* renamed from: b */
        public final void mo24573b() {
        }

        @Override // com.mbridge.msdk.foundation.same.p343e.AbstractRunnableC7625a
        /* renamed from: a */
        public final void mo24570a() {
            C7750y.m26487c(this.f24514a.f24513a);
        }
    }

    /* renamed from: a */
    public final boolean m28943a(String str, byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        try {
            if (bArr.length <= 0) {
                return false;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.f24513a);
            sb.append("/");
            sb.append(SameMD5.getMD5(C7723al.m26321b(str)));
            sb.append(".html");
            return C7750y.m26481a(bArr, new File(sb.toString()));
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public final String m28942a(String str) {
        try {
            String str2 = this.f24513a + "/" + SameMD5.getMD5(C7723al.m26321b(str)) + ".html";
            File file = new File(str2);
            if (!file.exists()) {
                return null;
            }
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (m24393b != null && !TextUtils.isEmpty(m24393b.m24307aw())) {
                C7750y.m26481a(C7312b.m23970c(ScriptInjector.injectScriptContentIntoHtml(MBridgeConstans.OMID_JS_SERVICE_CONTENT, C7750y.m26475a(file))).getBytes(), file);
            }
            return "file:////" + str2;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public final String m28944b(String str) {
        try {
            File file = new File(this.f24513a + "/" + SameMD5.getMD5(C7723al.m26321b(str)) + ".html");
            if (file.exists()) {
                return C7750y.m26475a(file);
            }
            return null;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }
}
