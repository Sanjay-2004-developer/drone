package sg.bigo.ads.api;

import sg.bigo.ads.api.AbstractC9003b;
import sg.bigo.ads.api.AbstractC9004c;

/* renamed from: sg.bigo.ads.api.c */
/* loaded from: classes4.dex */
public abstract class AbstractC9004c<ARB extends AbstractC9004c, AR extends AbstractC9003b> {
    private long mActivatedTime;
    private int mAge;
    private int mGender;
    protected String mServerBidPayload;
    protected String mSlotId;

    public AR build() {
        AR createAdRequest = createAdRequest();
        if (createAdRequest != null) {
            int i2 = this.mAge;
            int i3 = this.mGender;
            long j2 = this.mActivatedTime;
            createAdRequest.f26030d = i2;
            createAdRequest.f26031e = i3;
            createAdRequest.f26032f = j2;
        }
        return createAdRequest;
    }

    protected abstract AR createAdRequest();

    public ARB withActivatedTime(long j2) {
        this.mActivatedTime = j2;
        return this;
    }

    public ARB withAge(int i2) {
        this.mAge = i2;
        return this;
    }

    public final ARB withBid(String str) {
        this.mServerBidPayload = str;
        return this;
    }

    public ARB withGender(int i2) {
        this.mGender = i2;
        return this;
    }

    public final ARB withSlotId(String str) {
        this.mSlotId = str;
        return this;
    }
}
