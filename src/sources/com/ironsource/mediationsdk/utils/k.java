package com.ironsource.mediationsdk.utils;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b(\u0010)J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0003JI\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0005\u0010\u0019R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u0003\u0010\u001dR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u0003\u0010\u0019R\"\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\u0003\u0010\"R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%\"\u0004\b\u0005\u0010&R$\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010#\u001a\u0004\b'\u0010%\"\u0004\b\u0003\u0010&¨\u0006*"}, d2 = {"Lcom/ironsource/mediationsdk/utils/k;", "", "", "a", "", "b", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "", "d", "", "e", com.mbridge.msdk.c.f.f12324a, "pixelEventsEnabled", "pixelEventsUrl", "pixelEventsCompression", "pixelEventsCompressionLevel", "pixelOptOut", "pixelOptIn", "toString", "hashCode", "other", "equals", "Z", "i", "()Z", "(Z)V", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "g", "I", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "()I", "(I)V", "[I", "l", "()[I", "([I)V", CampaignEx.JSON_KEY_AD_K, "<init>", "(ZLjava/lang/String;ZI[I[I)V", "mediationsdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final /* data */ class k {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean pixelEventsEnabled;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String pixelEventsUrl;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean pixelEventsCompression;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int pixelEventsCompressionLevel;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int[] pixelOptOut;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int[] pixelOptIn;

    public k() {
        this(false, null, false, 0, null, null, 63, null);
    }

    public k(boolean z, String pixelEventsUrl, boolean z2, int i2, int[] iArr, int[] iArr2) {
        Intrinsics.checkNotNullParameter(pixelEventsUrl, "pixelEventsUrl");
        this.pixelEventsEnabled = z;
        this.pixelEventsUrl = pixelEventsUrl;
        this.pixelEventsCompression = z2;
        this.pixelEventsCompressionLevel = i2;
        this.pixelOptOut = iArr;
        this.pixelOptIn = iArr2;
    }

    public /* synthetic */ k(boolean z, String str, boolean z2, int i2, int[] iArr, int[] iArr2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? true : z, (i3 & 2) != 0 ? l.f10650a : str, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? -1 : i2, (i3 & 16) != 0 ? null : iArr, (i3 & 32) != 0 ? null : iArr2);
    }

    public static /* synthetic */ k a(k kVar, boolean z, String str, boolean z2, int i2, int[] iArr, int[] iArr2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = kVar.pixelEventsEnabled;
        }
        if ((i3 & 2) != 0) {
            str = kVar.pixelEventsUrl;
        }
        String str2 = str;
        if ((i3 & 4) != 0) {
            z2 = kVar.pixelEventsCompression;
        }
        boolean z3 = z2;
        if ((i3 & 8) != 0) {
            i2 = kVar.pixelEventsCompressionLevel;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            iArr = kVar.pixelOptOut;
        }
        int[] iArr3 = iArr;
        if ((i3 & 32) != 0) {
            iArr2 = kVar.pixelOptIn;
        }
        return kVar.a(z, str2, z3, i4, iArr3, iArr2);
    }

    public final k a(boolean pixelEventsEnabled, String pixelEventsUrl, boolean pixelEventsCompression, int pixelEventsCompressionLevel, int[] pixelOptOut, int[] pixelOptIn) {
        Intrinsics.checkNotNullParameter(pixelEventsUrl, "pixelEventsUrl");
        return new k(pixelEventsEnabled, pixelEventsUrl, pixelEventsCompression, pixelEventsCompressionLevel, pixelOptOut, pixelOptIn);
    }

    public final void a(int i2) {
        this.pixelEventsCompressionLevel = i2;
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pixelEventsUrl = str;
    }

    public final void a(boolean z) {
        this.pixelEventsCompression = z;
    }

    public final void a(int[] iArr) {
        this.pixelOptIn = iArr;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getPixelEventsEnabled() {
        return this.pixelEventsEnabled;
    }

    /* renamed from: b, reason: from getter */
    public final String getPixelEventsUrl() {
        return this.pixelEventsUrl;
    }

    public final void b(boolean z) {
        this.pixelEventsEnabled = z;
    }

    public final void b(int[] iArr) {
        this.pixelOptOut = iArr;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getPixelEventsCompression() {
        return this.pixelEventsCompression;
    }

    /* renamed from: d, reason: from getter */
    public final int getPixelEventsCompressionLevel() {
        return this.pixelEventsCompressionLevel;
    }

    /* renamed from: e, reason: from getter */
    public final int[] getPixelOptOut() {
        return this.pixelOptOut;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof k)) {
            return false;
        }
        k kVar = (k) other;
        return this.pixelEventsEnabled == kVar.pixelEventsEnabled && Intrinsics.areEqual(this.pixelEventsUrl, kVar.pixelEventsUrl) && this.pixelEventsCompression == kVar.pixelEventsCompression && this.pixelEventsCompressionLevel == kVar.pixelEventsCompressionLevel && Intrinsics.areEqual(this.pixelOptOut, kVar.pixelOptOut) && Intrinsics.areEqual(this.pixelOptIn, kVar.pixelOptIn);
    }

    /* renamed from: f, reason: from getter */
    public final int[] getPixelOptIn() {
        return this.pixelOptIn;
    }

    public final boolean g() {
        return this.pixelEventsCompression;
    }

    public final int h() {
        return this.pixelEventsCompressionLevel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    public int hashCode() {
        boolean z = this.pixelEventsEnabled;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int hashCode = ((r0 * 31) + this.pixelEventsUrl.hashCode()) * 31;
        boolean z2 = this.pixelEventsCompression;
        int i2 = (((hashCode + (z2 ? 1 : z2 ? 1 : 0)) * 31) + this.pixelEventsCompressionLevel) * 31;
        int[] iArr = this.pixelOptOut;
        int hashCode2 = (i2 + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
        int[] iArr2 = this.pixelOptIn;
        return hashCode2 + (iArr2 != null ? Arrays.hashCode(iArr2) : 0);
    }

    public final boolean i() {
        return this.pixelEventsEnabled;
    }

    public final String j() {
        return this.pixelEventsUrl;
    }

    public final int[] k() {
        return this.pixelOptIn;
    }

    public final int[] l() {
        return this.pixelOptOut;
    }

    public String toString() {
        return "PixelSettings(pixelEventsEnabled=" + this.pixelEventsEnabled + ", pixelEventsUrl=" + this.pixelEventsUrl + ", pixelEventsCompression=" + this.pixelEventsCompression + ", pixelEventsCompressionLevel=" + this.pixelEventsCompressionLevel + ", pixelOptOut=" + Arrays.toString(this.pixelOptOut) + ", pixelOptIn=" + Arrays.toString(this.pixelOptIn) + ')';
    }
}
