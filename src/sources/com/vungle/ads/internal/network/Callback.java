package com.vungle.ads.internal.network;

import androidx.core.app.NotificationCompat;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.mediationsdk.utils.C7152n;
import kotlin.Metadata;

/* compiled from: Callback.kt */
@Metadata(m29323d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\"\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J(\u0010\t\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH&¨\u0006\f"}, m29324d2 = {"Lcom/vungle/ads/internal/network/Callback;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/vungle/ads/internal/network/Call;", ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, "", "onResponse", C7152n.f16851Y1, "Lcom/vungle/ads/internal/network/Response;", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
/* loaded from: classes4.dex */
public interface Callback<T> {
    void onFailure(Call<T> call, Throwable t);

    void onResponse(Call<T> call, Response<T> response);
}
