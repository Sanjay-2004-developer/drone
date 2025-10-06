package com.ironsource.sdk.data;

/* renamed from: com.ironsource.sdk.data.d */
/* loaded from: classes3.dex */
public class C7246d {

    /* renamed from: com.ironsource.sdk.data.d$a */
    public enum a {
        None,
        Device,
        Controller
    }

    /* renamed from: com.ironsource.sdk.data.d$b */
    public enum b {
        None,
        Loading,
        Loaded,
        Ready,
        Failed
    }

    /* renamed from: com.ironsource.sdk.data.d$c */
    public enum c {
        Web,
        Native,
        None
    }

    /* renamed from: com.ironsource.sdk.data.d$d */
    public enum d {
        MODE_0(0),
        MODE_1(1),
        MODE_2(2),
        MODE_3(3);


        /* renamed from: a */
        private int f18342a;

        d(int i2) {
            this.f18342a = i2;
        }

        /* renamed from: a */
        public int m23523a() {
            return this.f18342a;
        }
    }

    /* renamed from: com.ironsource.sdk.data.d$e */
    public enum e {
        Banner,
        OfferWall,
        Interstitial,
        OfferWallCredits,
        RewardedVideo,
        NativeAd,
        None
    }
}
