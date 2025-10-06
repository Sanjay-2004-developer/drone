package com.mbridge.msdk.foundation.webview;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.fragment.BaseFragment;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.webview.BrowserView;

/* loaded from: classes3.dex */
public class WebViewFragment extends BaseFragment {
    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        BrowserView browserView = new BrowserView(getActivity());
        browserView.loadUrl(getActivity().getIntent().getExtras().getString(NotificationCompat.CATEGORY_MESSAGE));
        browserView.setListener(new BrowserView.InterfaceC7756a() { // from class: com.mbridge.msdk.foundation.webview.WebViewFragment.1
            @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
            /* renamed from: a */
            public final void mo23977a(WebView webView, int i2, String str, String str2) {
            }

            @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
            /* renamed from: a */
            public final void mo23978a(WebView webView, String str) {
            }

            @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
            /* renamed from: b */
            public final boolean mo23980b(WebView webView, String str) {
                return false;
            }

            @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
            /* renamed from: c */
            public final void mo23981c(WebView webView, String str) {
            }

            @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
            /* renamed from: a */
            public final void mo23976a() {
                WebViewFragment.this.getActivity().finish();
            }

            @Override // com.mbridge.msdk.foundation.webview.BrowserView.InterfaceC7756a
            /* renamed from: a */
            public final void mo23979a(WebView webView, String str, Bitmap bitmap) {
                if (C7716ae.a.m26238a(str) && C7716ae.a.m26237a(WebViewFragment.this.getActivity().getApplicationContext(), str, null)) {
                    WebViewFragment.this.getActivity().finish();
                }
            }
        });
        return browserView;
    }
}
