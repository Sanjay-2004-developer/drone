package com.ironsource.mediationsdk.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0005\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, m29324d2 = {"Lcom/ironsource/mediationsdk/model/b;", "", "", "a", "auctionData", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.model.b */
/* loaded from: classes3.dex */
public final /* data */ class C7071b {

    /* renamed from: a, reason: from kotlin metadata */
    private final String auctionData;

    /* JADX WARN: Multi-variable type inference failed */
    public C7071b() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C7071b(String auctionData) {
        Intrinsics.checkNotNullParameter(auctionData, "auctionData");
        this.auctionData = auctionData;
    }

    public /* synthetic */ C7071b(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str);
    }

    /* renamed from: a */
    public static /* synthetic */ C7071b m21892a(C7071b c7071b, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = c7071b.auctionData;
        }
        return c7071b.m21893a(str);
    }

    /* renamed from: a */
    public final C7071b m21893a(String auctionData) {
        Intrinsics.checkNotNullParameter(auctionData, "auctionData");
        return new C7071b(auctionData);
    }

    /* renamed from: a, reason: from getter */
    public final String getAuctionData() {
        return this.auctionData;
    }

    /* renamed from: b */
    public final String m21895b() {
        return this.auctionData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof C7071b) && Intrinsics.areEqual(this.auctionData, ((C7071b) other).auctionData);
    }

    public int hashCode() {
        return this.auctionData.hashCode();
    }

    public String toString() {
        return "ApplicationAuctionSettings(auctionData=" + this.auctionData + ')';
    }
}
