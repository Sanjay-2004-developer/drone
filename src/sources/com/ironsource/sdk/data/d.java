package com.ironsource.sdk.data;

/* loaded from: classes3.dex */
public class d {

    public enum a {
        None,
        Device,
        Controller
    }

    public enum b {
        None,
        Loading,
        Loaded,
        Ready,
        Failed
    }

    public enum c {
        Web,
        Native,
        None
    }

    /* renamed from: com.ironsource.sdk.data.d$d, reason: collision with other inner class name */
    public enum EnumC0244d {
        MODE_0(0),
        MODE_1(1),
        MODE_2(2),
        MODE_3(3);


        /* renamed from: a, reason: collision with root package name */
        private int f11766a;

        EnumC0244d(int i2) {
            this.f11766a = i2;
        }

        public int a() {
            return this.f11766a;
        }
    }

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
