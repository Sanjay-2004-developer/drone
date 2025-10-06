package com.adcolony.sdk;

/* loaded from: classes.dex */
public class AdColonyAdOptions {

    /* renamed from: a */
    boolean f113a;

    /* renamed from: b */
    boolean f114b;

    /* renamed from: c */
    AdColonyUserMetadata f115c;

    /* renamed from: d */
    C0670f1 f116d = C0660c0.m323b();

    public AdColonyAdOptions enableConfirmationDialog(boolean z) {
        this.f113a = z;
        C0660c0.m329b(this.f116d, "confirmation_enabled", true);
        return this;
    }

    public AdColonyAdOptions enableResultsDialog(boolean z) {
        this.f114b = z;
        C0660c0.m329b(this.f116d, "results_enabled", true);
        return this;
    }

    public Object getOption(String str) {
        return C0660c0.m336g(this.f116d, str);
    }

    @Deprecated
    public AdColonyUserMetadata getUserMetadata() {
        return this.f115c;
    }

    public AdColonyAdOptions setOption(String str, boolean z) {
        if (C0711z0.m1082e(str)) {
            C0660c0.m329b(this.f116d, str, z);
        }
        return this;
    }

    @Deprecated
    public AdColonyAdOptions setUserMetadata(AdColonyUserMetadata adColonyUserMetadata) {
        this.f115c = adColonyUserMetadata;
        C0660c0.m319a(this.f116d, "user_metadata", adColonyUserMetadata.f193b);
        return this;
    }

    public AdColonyAdOptions setOption(String str, double d2) {
        if (C0711z0.m1082e(str)) {
            C0660c0.m317a(this.f116d, str, d2);
        }
        return this;
    }

    public AdColonyAdOptions setOption(String str, String str2) {
        if (str != null) {
            C0660c0.m320a(this.f116d, str, str2);
        }
        return this;
    }
}
