package com.applovin.exoplayer2.p051i;

import android.os.Bundle;
import android.os.Parcel;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1395c;
import java.util.ArrayList;

/* renamed from: com.applovin.exoplayer2.i.b */
/* loaded from: classes.dex */
public final class C1294b {
    /* renamed from: F */
    public AbstractC0992s<C1289a> m5270F(byte[] bArr) {
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        Bundle readBundle = obtain.readBundle(Bundle.class.getClassLoader());
        obtain.recycle();
        return C1395c.m5937a(C1289a.f4352br, (ArrayList) C1383a.checkNotNull(readBundle.getParcelableArrayList(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM)));
    }
}
