package com.adcolony.sdk;

import android.content.Context;
import com.adcolony.sdk.C0666e0;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.regex.Matcher;
import kotlin.p433io.CloseableKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* renamed from: com.adcolony.sdk.e */
/* loaded from: classes.dex */
public final class C0665e extends C0678j {

    /* renamed from: G */
    private String f455G;

    /* renamed from: H */
    private String f456H;

    /* renamed from: com.adcolony.sdk.e$a */
    static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0665e.super.mo365c();
        }
    }

    public C0665e(Context context, int i2, C0675h0 c0675h0) {
        super(context, i2, c0675h0);
        this.f455G = "";
        this.f456H = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.adcolony.sdk.C0661c1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void mo363b(Exception exc) {
        new C0666e0.a().m427a(exc.getClass().toString()).m427a(" during metadata injection w/ metadata = ").m427a(C0660c0.m337h(getInfo(), "metadata")).m428a(C0666e0.f464i);
        AdColonyInterstitial remove = C0653a.m159b().m647c().m412f().remove(C0660c0.m337h(getInfo(), "ad_session_id"));
        if (remove == null) {
            return;
        }
        remove.m134p();
    }

    /* renamed from: p */
    private final String m422p() {
        String str;
        if (this.f456H.length() > 0) {
            return new Regex("script\\s*src\\s*=\\s*\"mraid.js\"").replaceFirst(this.f456H, "script src=\"file://" + getMraidFilepath() + '\"');
        }
        FileInputStream fileInputStream = new FileInputStream(this.f455G);
        try {
            StringBuilder sb = new StringBuilder(fileInputStream.available());
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr, 0, 1024);
                if (read < 0) {
                    break;
                }
                sb.append(new String(bArr, 0, read, Charsets.UTF_8));
            }
            if (StringsKt.contains$default((CharSequence) this.f455G, (CharSequence) ".html", false, 2, (Object) null)) {
                str = sb.toString();
            } else {
                str = "<html><script>" + ((Object) sb) + "</script></html>";
            }
            CloseableKt.closeFinally(fileInputStream, null);
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    @Override // com.adcolony.sdk.C0661c1
    /* renamed from: d */
    protected /* synthetic */ String mo366d(C0670f1 c0670f1) {
        return this.f456H.length() > 0 ? "" : super.mo366d(c0670f1);
    }

    @Override // com.adcolony.sdk.C0678j, com.adcolony.sdk.C0661c1, com.adcolony.sdk.C0658b1
    /* renamed from: i */
    protected /* synthetic */ void mo256i() {
        C0675h0 message = getMessage();
        C0670f1 m537a = message == null ? null : message.m537a();
        if (m537a == null) {
            m537a = C0660c0.m323b();
        }
        this.f455G = mo364c(m537a);
        this.f456H = C0660c0.m337h(m537a, "interstitial_html");
        super.mo256i();
    }

    @Override // com.adcolony.sdk.C0658b1
    /* renamed from: j */
    protected /* synthetic */ void mo257j() {
        try {
            C0675h0 message = getMessage();
            C0670f1 m537a = message == null ? null : message.m537a();
            if (m537a == null) {
                m537a = C0660c0.m323b();
            }
            String m337h = C0660c0.m337h(C0660c0.m335f(m537a, "info"), "metadata");
            String m359a = m359a(m422p(), C0660c0.m337h(C0660c0.m324b(m337h), "iab_filepath"));
            String replaceFirst = new Regex("var\\s*ADC_DEVICE_INFO\\s*=\\s*null\\s*;").replaceFirst(m359a, Matcher.quoteReplacement("var ADC_DEVICE_INFO = " + ((Object) m337h) + ';'));
            String mUrl = getMUrl();
            if (mUrl.length() == 0) {
                mUrl = getBaseUrl();
            }
            loadDataWithBaseURL(mUrl, replaceFirst, "text/html", null, null);
        } catch (IOException e2) {
            mo363b(e2);
        } catch (IllegalArgumentException e3) {
            mo363b(e3);
        } catch (IndexOutOfBoundsException e4) {
            mo363b(e4);
        }
    }

    @Override // com.adcolony.sdk.C0658b1
    /* renamed from: k */
    protected /* synthetic */ void mo258k() {
    }

    @Override // com.adcolony.sdk.C0661c1, com.adcolony.sdk.InterfaceC0681k0
    /* renamed from: c */
    public void mo365c() {
        if (getDestroyed()) {
            return;
        }
        C0711z0.m1056a(new a(), m367n() ? 1000L : 0L);
    }
}
