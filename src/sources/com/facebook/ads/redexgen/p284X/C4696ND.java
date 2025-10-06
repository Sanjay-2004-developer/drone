package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.ND */
/* loaded from: assets/audience_network.dex */
public class C4696ND {
    public static String[] A07 = {"FOFLIt4izaDLaQDOMIXk8qYNT283z5pM", "oiToeohcscvINDKXEsytRf9HFldaqPXB", "4ipPd9h88IiL3d99rWL92oIsRR1k6HBA", "hPx", "0GhefH5NzI2ypbPnqUG75Cq8VmhNX1", "2b6", "snO0JYp8WiAdMwbOevXppfTs6iFhTSIS", "awSLBYFe7Md8cHgboMT9P3Pgh1wlsZGE"};
    public final String A00 = C4696ND.class.getSimpleName();
    public final WeakReference<AtomicBoolean> A01;
    public final WeakReference<AtomicBoolean> A02;
    public final WeakReference<InterfaceC33370S> A03;
    public final WeakReference<InterfaceC4697NE> A04;
    public final WeakReference<C4906Qb> A05;
    public final WeakReference<C5065TA> A06;

    public C4696ND(C5065TA c5065ta, InterfaceC4697NE interfaceC4697NE, C4906Qb c4906Qb, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, C5371YA c5371ya) {
        this.A06 = new WeakReference<>(c5065ta);
        this.A04 = new WeakReference<>(interfaceC4697NE);
        this.A05 = new WeakReference<>(c4906Qb);
        this.A01 = new WeakReference<>(atomicBoolean);
        this.A02 = new WeakReference<>(atomicBoolean2);
        this.A03 = new WeakReference<>(c5371ya.A0E());
    }

    private InterfaceC33370S A00() {
        InterfaceC33370S funnel = this.A03.get();
        if (funnel == null) {
            return new C5542ay();
        }
        return funnel;
    }

    @JavascriptInterface
    public void alert(String str) {
        Log.e(this.A00, str);
    }

    @JavascriptInterface
    public String getAnalogInfo() {
        return C4559L0.A01(C379386.A02());
    }

    @JavascriptInterface
    public void logFunnel(int i2, String str) {
        A00().AGE(i2, str);
    }

    @JavascriptInterface
    public void onMainAssetLoaded() {
        A00().AGF();
        if (this.A06.get() == null || this.A01.get() == null || this.A02.get() == null) {
            return;
        }
        boolean z = this.A02.get().get();
        String[] strArr = A07;
        if (strArr[4].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        A07[1] = "xXjDpbk5Vvc7CvrBd08NYXaJ46SIZN7q";
        if (z) {
            this.A01.get().set(true);
            A00().AGG();
            if (this.A06.get().isShown()) {
                A00().AGH();
                new Handler(Looper.getMainLooper()).post(new C5067TC(this.A05));
            }
            InterfaceC4697NE interfaceC4697NE = this.A04.get();
            if (interfaceC4697NE != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC4695NC(this, interfaceC4697NE));
            }
        }
    }

    @JavascriptInterface
    public void onPageInitialized() {
        C5065TA webView = this.A06.get();
        if (webView == null || webView.A06()) {
            A00().AGI(true);
            return;
        }
        InterfaceC4697NE listener = this.A04.get();
        if (listener == null) {
            A00().AGI(true);
        } else {
            A00().AGI(false);
            listener.ACH();
        }
    }
}
