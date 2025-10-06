package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.EB */
/* loaded from: assets/audience_network.dex */
public class C4147EB extends C5416Yt {
    public static String[] A00 = {"ebBTtcDfrXbt7XUNv2xXXzukgR", "AfSrg72OINfokWlk8lEehE43rER54C5K", "DLWRAT6zkYb5ZQ4lVerhsjeXnJdmq546", "HcA6UXt4lgXnqoCqWVxSHZRcl", "xLJGdEWbtHtgosfXVcR1IwW", "KlZdBiYd7CYsgOQcQxjIKqODuE8wujbn", "gwTEk6Fa0GjLNEZ2sqovA8E7SRT86ppt", "mobLesdsIst7Z6gfBQK3QOgi9WAmLStS"};

    public C4147EB(C36345J c36345j) {
        super(c36345j, null);
    }

    public /* synthetic */ C4147EB(C36345J c36345j, C36305F c36305f) {
        this(c36345j);
    }

    @Override // com.facebook.ads.redexgen.p284X.C5416Yt, com.facebook.ads.redexgen.p284X.InterfaceC4614Lt
    public final void A3z(String str) {
        if (this.A00.get() == null) {
            return;
        }
        C36345J c36345j = this.A00.get();
        if (A00[1].charAt(12) != 'k') {
            throw new RuntimeException();
        }
        A00[0] = "wcnlDkVPCotGmNFV8gEH10X6";
        c36345j.A0F(str);
        String A02 = EnumC4855Pm.A08.A02();
        String rewardedVideoError = EnumC4855Pm.A09.A02();
        if (str.equals(A02)) {
            this.A00.get().finish(11);
        } else if (str.equals(rewardedVideoError)) {
            this.A00.get().finish(12);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.C5416Yt, com.facebook.ads.redexgen.p284X.InterfaceC4614Lt
    public final void A40(String str, C38208Y c38208y) {
        super.A40(str, c38208y);
    }
}
