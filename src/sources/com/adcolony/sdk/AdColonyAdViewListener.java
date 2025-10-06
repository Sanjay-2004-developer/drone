package com.adcolony.sdk;

/* loaded from: classes.dex */
public abstract class AdColonyAdViewListener {

    /* renamed from: a */
    String f144a = "";

    /* renamed from: b */
    AdColonyAdSize f145b;

    /* renamed from: c */
    C0691p0 f146c;

    /* renamed from: a */
    AdColonyAdSize m82a() {
        return this.f145b;
    }

    /* renamed from: b */
    C0691p0 m86b() {
        return this.f146c;
    }

    /* renamed from: c */
    String m87c() {
        return this.f144a;
    }

    public void onClicked(AdColonyAdView adColonyAdView) {
    }

    public void onClosed(AdColonyAdView adColonyAdView) {
    }

    public void onLeftApplication(AdColonyAdView adColonyAdView) {
    }

    public void onOpened(AdColonyAdView adColonyAdView) {
    }

    public abstract void onRequestFilled(AdColonyAdView adColonyAdView);

    public void onRequestNotFilled(AdColonyZone adColonyZone) {
    }

    public void onShow(AdColonyAdView adColonyAdView) {
    }

    /* renamed from: a */
    void m84a(C0691p0 c0691p0) {
        this.f146c = c0691p0;
    }

    /* renamed from: a */
    void m85a(String str) {
        this.f144a = str;
    }

    /* renamed from: a */
    void m83a(AdColonyAdSize adColonyAdSize) {
        this.f145b = adColonyAdSize;
    }
}
