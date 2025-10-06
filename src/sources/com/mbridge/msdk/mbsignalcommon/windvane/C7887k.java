package com.mbridge.msdk.mbsignalcommon.windvane;

import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.C7712aa;

/* compiled from: WindVaneWebViewChromeClient.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.windvane.k */
/* loaded from: classes3.dex */
public final class C7887k extends WebChromeClient {

    /* renamed from: a */
    WindVaneWebView f21957a;

    /* renamed from: b */
    private InterfaceC7880d f21958b;

    public C7887k(WindVaneWebView windVaneWebView) {
        this.f21957a = windVaneWebView;
    }

    /* renamed from: a */
    public final void m27090a(InterfaceC7880d interfaceC7880d) {
        this.f21958b = interfaceC7880d;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        C7712aa.m26198d("H5_ENTRY", str2 + "");
        InterfaceC7879c signalCommunication = this.f21957a.getSignalCommunication();
        if (signalCommunication == null || str3 == null || !signalCommunication.mo27069a(str3)) {
            return false;
        }
        signalCommunication.mo27070b(str2);
        jsPromptResult.confirm("");
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i2) {
        super.onProgressChanged(webView, i2);
        InterfaceC7880d interfaceC7880d = this.f21958b;
        if (interfaceC7880d != null) {
            interfaceC7880d.mo26615b(webView, i2);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage.messageLevel() != ConsoleMessage.MessageLevel.LOG) {
            return super.onConsoleMessage(consoleMessage);
        }
        InterfaceC7879c signalCommunication = this.f21957a.getSignalCommunication();
        if (signalCommunication != null && consoleMessage != null) {
            String message = consoleMessage.message();
            if (TextUtils.isEmpty(message) || !message.startsWith("mv://")) {
                return false;
            }
            C7712aa.m26192a("H5_ENTRY", "onConsoleMessage: message.length() = " + message.length() + " " + message);
            if (message.contains("wv_hybrid:") && signalCommunication.mo27069a("wv_hybrid:")) {
                String substring = message.substring(0, message.lastIndexOf(" ") + 1);
                C7712aa.m26192a("H5_ENTRY", "message = " + substring);
                signalCommunication.mo27070b(substring);
                return true;
            }
        }
        return super.onConsoleMessage(consoleMessage);
    }
}
